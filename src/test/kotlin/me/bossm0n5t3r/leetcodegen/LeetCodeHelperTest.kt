package me.bossm0n5t3r.leetcodegen

import me.bossm0n5t3r.leetcodegen.LeetCodeHelper.romanNumeralPackageAlias
import me.bossm0n5t3r.leetcodegen.LeetCodeHelper.toLowerCase
import me.bossm0n5t3r.leetcodegen.LeetCodeHelper.toPascalCase
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class LeetCodeHelperTest {
    @Test
    fun `problem URL is trimmed and recreation answers are independent`() {
        val url = "https://leetcode.com/problems/two-sum/?source=CLI"

        val data = readProblemData("  $url  ", "n", "yes")

        assertEquals(GenerateProblemData(url, recreateExistingProblem = false), data)
    }

    @Test
    fun `invalid recreation answers are retried for the same prompt`() {
        val data = readProblemData("two-sum", "maybe", " YeS ", " nO ")

        assertEquals(GenerateProblemData("two-sum", recreateExistingTest = false), data)
    }

    @Test
    fun `blank lines select the displayed defaults`() {
        assertEquals(GenerateProblemData(), readProblemData("", " ", ""))
    }

    @Test
    fun `end of input after the URL uses the recreation defaults`() {
        val url = "https://leetcode.com/problems/two-sum/"

        assertEquals(GenerateProblemData(url), readProblemData(url, null, null))
    }

    @Test
    fun `end of input preserves previous recreation answers`() {
        val data = readProblemData("", "no", null)

        assertEquals(GenerateProblemData(recreateExistingProblem = false), data)
    }

    @Test
    fun `leading title digits become words for package and class names`() {
        val problemName = "15. 3Sum"

        assertEquals("threesum", problemName.toLowerCase())
        assertEquals("ThreeSum", problemName.toPascalCase())
    }

    @Test
    fun `multiple leading digits each become words`() {
        val problemName = "123Pattern"

        assertEquals("onetwothreepattern", problemName.toLowerCase())
        assertEquals("OneTwoThreePattern", problemName.toPascalCase())
    }

    @Test
    fun `package alias uses the roman numeral token at the end of the title`() {
        assertEquals("pathsum3", "437. Path Sum III".romanNumeralPackageAlias())
        assertEquals(
            "beautifularrangement2",
            "667. Beautiful Arrangement II".romanNumeralPackageAlias(),
        )
        assertEquals("searcha2dmatrix2", "240. Search a 2D Matrix II".romanNumeralPackageAlias())
        assertEquals("spiralmatrix4", "2326. Spiral Matrix IV".romanNumeralPackageAlias())
        assertEquals(null, "69. Sqrt(x)".romanNumeralPackageAlias())
        assertEquals(null, "726. Number of Atoms in XML".romanNumeralPackageAlias())
    }

    private fun readProblemData(vararg lines: String?): GenerateProblemData =
        LeetCodeHelper.loadGenerateProblemData(lines.iterator()::next)
}
