package me.bossm0n5t3r.leetcodegen

import java.nio.file.Path
import kotlin.io.path.createDirectories
import kotlin.io.path.exists
import kotlin.io.path.readText
import kotlin.io.path.writeText
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir

class LeetCodeProblemGeneratorTest {
    @TempDir private lateinit var root: Path

    private val problem =
        LeetCodeProblem(
            name = "1004. Max Consecutive Ones III",
            url = "https://leetcode.com/problems/max-consecutive-ones-iii/",
            sampleCodes = listOf("class Solution"),
            methodParametersAndResultAsString = "val result: Int = 0",
            exampleTestcases = "",
        )

    @Test
    fun `aliases and previous canonical packages are replaced with fresh canonical packages`() {
        val sourceRoot = root.resolve("main")
        val testRoot = root.resolve("test")
        val canonicalSource = sourceRoot.resolve(problem.filePath)
        val canonicalTest = testRoot.resolve(problem.filePath)
        val sourceAlias = sourceRoot.resolve("maxConsecutiveOnes3")
        val testAlias = testRoot.resolve("maxConsecutiveOnes3")
        val unrelated = sourceRoot.resolve("maxconsecutiveonesii1")
        for (directory in
            listOf(canonicalSource, canonicalTest, sourceAlias, testAlias, unrelated)) {
            directory.createDirectories().resolve("old.txt").writeText("keep only unrelated")
        }

        LeetCodeProblemGenerator.generateProblem(problem, false, false, sourceRoot, testRoot)

        assertFalse(sourceAlias.exists())
        assertFalse(testAlias.exists())
        assertFalse(canonicalSource.resolve("old.txt").exists())
        assertFalse(canonicalTest.resolve("old.txt").exists())
        assertTrue(unrelated.resolve("old.txt").exists())
        assertTrue(
            canonicalSource
                .resolve("MaxConsecutiveOnesIII.kt")
                .readText()
                .contains("class MaxConsecutiveOnesIII"),
        )
        assertTrue(
            canonicalTest
                .resolve("MaxConsecutiveOnesIIITest.kt")
                .readText()
                .contains("MaxConsecutiveOnesIII.Solution()"),
        )
    }

    @Test
    fun `a test alias alone also forces the existing problem to be regenerated`() {
        val sourceRoot = root.resolve("main")
        val testRoot = root.resolve("test")
        val canonicalSource = sourceRoot.resolve(problem.filePath)
        val originalSource = canonicalSource.createDirectories().resolve("old.kt")
        originalSource.writeText("previous source")
        val testAlias = testRoot.resolve("maxConsecutiveOnes3").createDirectories()

        LeetCodeProblemGenerator.generateProblem(problem, false, false, sourceRoot, testRoot)

        assertFalse(originalSource.exists())
        assertFalse(testAlias.exists())
        assertTrue(canonicalSource.resolve("MaxConsecutiveOnesIII.kt").exists())
        assertTrue(
            testRoot.resolve(problem.filePath).resolve("MaxConsecutiveOnesIIITest.kt").exists(),
        )
    }

    @Test
    fun `without aliases the flags apply independently and missing packages are created`() {
        val sourceRoot = root.resolve("main")
        val testRoot = root.resolve("test")
        val originalSource =
            sourceRoot.resolve(problem.filePath).createDirectories().resolve("original.kt")
        originalSource.writeText("original")

        LeetCodeProblemGenerator.generateProblem(problem, false, false, sourceRoot, testRoot)

        val canonicalTest = testRoot.resolve(problem.filePath)
        assertEquals("original", originalSource.readText())
        val generatedTest = canonicalTest.resolve("MaxConsecutiveOnesIIITest.kt")
        assertTrue(generatedTest.exists())
        generatedTest.writeText("preserved test")

        LeetCodeProblemGenerator.generateProblem(problem, true, false, sourceRoot, testRoot)

        assertFalse(originalSource.exists())
        assertTrue(
            sourceRoot.resolve(problem.filePath).resolve("MaxConsecutiveOnesIII.kt").exists(),
        )
        assertEquals("preserved test", generatedTest.readText())
    }
}
