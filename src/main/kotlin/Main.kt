import me.bossm0n5t3r.leetcodegen.LeetCodeProblemGenerator
import me.bossm0n5t3r.leetcodegen.SolvedProblemListGenerator

fun main() {
    print("URL: ")
    System.out.flush()
    val rawUrl = readlnOrNull()?.trim().orEmpty()
    LeetCodeProblemGenerator.generateProblem(rawUrl)
    SolvedProblemListGenerator.generate()
}
