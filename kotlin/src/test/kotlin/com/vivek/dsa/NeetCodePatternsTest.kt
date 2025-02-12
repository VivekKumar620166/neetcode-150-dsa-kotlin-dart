package com.vivek.dsa

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NeetCodePatternsTest {

    @Test
    fun `verifies core Blind 75 and NeetCode algorithms`() {
        assertArrayEquals(intArrayOf(0, 1), NeetCodePatterns.twoSum(intArrayOf(2, 7, 11, 15), 9))
        assertEquals(5, NeetCodePatterns.maxProfit(intArrayOf(7, 1, 5, 3, 6, 4)))
        assertTrue(NeetCodePatterns.isValidParentheses("({[]})"))
        assertFalse(NeetCodePatterns.isValidParentheses("(]"))
        assertEquals(4, NeetCodePatterns.searchRotated(intArrayOf(4, 5, 6, 7, 0, 1, 2), 0))
        assertEquals(5, NeetCodePatterns.findKthLargest(intArrayOf(3, 2, 1, 5, 6, 4), 2))
        assertEquals(12, NeetCodePatterns.rob(intArrayOf(2, 7, 9, 3, 1)))

        val grid = arrayOf(
            charArrayOf('1', '1', '0', '0'),
            charArrayOf('1', '0', '0', '0'),
            charArrayOf('0', '0', '1', '1'),
        )
        assertEquals(2, NeetCodePatterns.numIslands(grid))
    }
}
