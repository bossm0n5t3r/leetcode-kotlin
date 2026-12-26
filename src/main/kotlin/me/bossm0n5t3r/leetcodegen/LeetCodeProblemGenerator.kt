package me.bossm0n5t3r.leetcodegen

import java.nio.file.Files
import java.nio.file.LinkOption.NOFOLLOW_LINKS
import java.nio.file.Path
import kotlin.io.path.ExperimentalPathApi
import kotlin.io.path.createDirectories
import kotlin.io.path.deleteRecursively
import kotlin.io.path.exists
import kotlin.io.path.isDirectory
import kotlin.io.path.listDirectoryEntries
import kotlin.io.path.name
import kotlin.io.path.writeText
import kotlinx.coroutines.runBlocking
import me.bossm0n5t3r.leetcodegen.LeetCodeHelper.loadGenerateProblemData
import me.bossm0n5t3r.leetcodegen.LeetCodeHelper.normalizeExistingPackageToLowercase
import me.bossm0n5t3r.leetcodegen.LeetCodeHelper.romanNumeralPackageAlias
import me.bossm0n5t3r.leetcodegen.LeetCodeHelper.toPascalCase

object LeetCodeProblemGenerator {

    fun generateProblem(data: GenerateProblemData = loadGenerateProblemData()) {
        val titleSlug = data.rawInput.toTitleSlug()
        val problem = if (titleSlug.isBlank()) readProblem() else readProblem(titleSlug)
        generateProblem(problem, data.recreateExistingProblem, data.recreateExistingTest)
    }

    private fun String.toTitleSlug(): String {
        val trimmed = this.trim()
        return if ("/problems/" in trimmed) {
            trimmed.substringAfter("/problems/").substringBefore("/").substringBefore("?")
        } else {
            trimmed
        }
    }

    private fun readProblem(): LeetCodeProblem = runBlocking {
        LeetCodeClient.getDailyLeetCodeProblem()
    }

    private fun readProblem(titleSlug: String): LeetCodeProblem = runBlocking {
        LeetCodeClient.getLeetCodeProblemByTitleSlug(titleSlug)
    }

    @OptIn(ExperimentalPathApi::class)
    internal fun generateProblem(
        problem: LeetCodeProblem,
        recreateExistingProblem: Boolean,
        recreateExistingTest: Boolean,
        problemRoot: Path = problemPath,
        testRoot: Path = testPath,
    ) {
        println()
        println("Problem: ${problem.name}")
        println("URL: ${problem.url}")
        println()

        val packageName = problem.filePath
        val arabicAlias = problem.name.romanNumeralPackageAlias()
        val source = problemRoot.resolve(packageName).normalizeWhenNoRomanAlias(arabicAlias)
        val test = testRoot.resolve(packageName).normalizeWhenNoRomanAlias(arabicAlias)
        val aliases =
            if (arabicAlias == null) {
                emptyList()
            } else {
                source.findPackageAliases(arabicAlias) + test.findPackageAliases(arabicAlias)
            }

        if (aliases.isNotEmpty()) {
            // Remove the canonical paths first so a retry still detects any remaining aliases.
            for (path in listOf(source, test)) {
                check(!path.exists(NOFOLLOW_LINKS) || path.isDirectory(NOFOLLOW_LINKS)) {
                    "Package path is not a directory: $path"
                }
            }
            (listOf(source, test) + aliases).forEach { it.deleteRecursively() }
        }

        if (source.exists() && !recreateExistingProblem) {
            println("Existing problem kept. Skipping problem generation.")
        } else {
            source.replacePackage { problem.writeProblem(it) }
        }

        if (test.exists() && !recreateExistingTest) {
            println("Existing test kept. Skipping test generation.")
        } else {
            test.replacePackage { problem.writeTest(it) }
        }

        println("Done!")
    }

    private fun Path.normalizeWhenNoRomanAlias(arabicAlias: String?): Path =
        if (arabicAlias == null) normalizeExistingPackageToLowercase() else this

    private fun Path.findPackageAliases(arabicAlias: String): List<Path> {
        if (!parent.exists()) return emptyList()
        return parent.listDirectoryEntries().filter { entry ->
            entry.name != name &&
                (entry.name.equals(name, ignoreCase = true) ||
                    entry.name.equals(arabicAlias, ignoreCase = true)) &&
                entry.isDirectory(NOFOLLOW_LINKS)
        }
    }

    @OptIn(ExperimentalPathApi::class)
    private fun Path.replacePackage(writeFiles: (Path) -> Unit) {
        val temporaryDirectory = Files.createTempDirectory(parent.createDirectories(), ".$name-")
        try {
            writeFiles(temporaryDirectory)
            deleteRecursively()
            Files.move(temporaryDirectory, this)
            println("Created directory: ${toAbsolutePath()}\n")
        } finally {
            temporaryDirectory.deleteRecursively()
        }
    }

    private fun LeetCodeProblem.writeProblem(directory: Path) {
        directory.resolve("README.md").writeText("# $name\n\n- [$url]($url)\n")

        val className = name.toPascalCase()
        val sampleCodeString =
            sampleCodes.joinToString("\n") {
                if (it.isNotEmpty()) "    ${it.ifBlank { "${it}TODO()" }}" else ""
            }
        directory
            .resolve("$className.kt")
            .writeText(
                "package me.bossm0n5t3r.leetcode.$filePath\n\n" +
                    "class $className {\n" +
                    "$sampleCodeString\n" +
                    "}\n",
            )
    }

    private fun LeetCodeProblem.writeTest(directory: Path) {
        val className = name.toPascalCase()
        val testClassName = "${className}Test"
        directory
            .resolve("$testClassName.kt")
            .writeText(
                generateTestFileContent(
                    packageName = "me.bossm0n5t3r.leetcode.$filePath",
                    problemClassName = className,
                    testClassName = testClassName,
                    methodParametersAndResultAsString = methodParametersAndResultAsString,
                    exampleTestcases = exampleTestcases,
                ),
            )
    }
}
