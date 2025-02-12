package com.vivek.dsa

import java.util.PriorityQueue

object NeetCodePatterns {

    // Arrays & Hashing: Two Sum - O(n) time, O(n) space
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val seen = HashMap<Int, Int>(nums.size * 2)
        for (i in nums.indices) {
            val complement = target - nums[i]
            val idx = seen[complement]
            if (idx != null) return intArrayOf(idx, i)
            seen[nums[i]] = i
        }
        return intArrayOf()
    }

    // Sliding Window: Best Time to Buy & Sell Stock - O(n) time, O(1) space
    fun maxProfit(prices: IntArray): Int {
        var minPrice = Int.MAX_VALUE
        var best = 0
        for (price in prices) {
            if (price < minPrice) minPrice = price
            val profit = price - minPrice
            if (profit > best) best = profit
        }
        return best
    }

    // Stack: Valid Parentheses - O(n) time, O(n) space
    fun isValidParentheses(s: String): Boolean {
        val stack = ArrayDeque<Char>()
        for (ch in s) {
            when (ch) {
                '(' -> stack.addLast(')')
                '[' -> stack.addLast(']')
                '{' -> stack.addLast('}')
                else -> if (stack.isEmpty() || stack.removeLast() != ch) return false
            }
        }
        return stack.isEmpty()
    }

    // Binary Search: Search in Rotated Sorted Array - O(log n) time, O(1) space
    fun searchRotated(nums: IntArray, target: Int): Int {
        var left = 0
        var right = nums.lastIndex
        while (left <= right) {
            val mid = left + (right - left) / 2
            if (nums[mid] == target) return mid
            if (nums[left] <= nums[mid]) {
                if (target in nums[left] until nums[mid]) right = mid - 1 else left = mid + 1
            } else {
                if (target > nums[mid] && target <= nums[right]) left = mid + 1 else right = mid - 1
            }
        }
        return -1
    }

    // Heap / PriorityQueue: Kth Largest Element - O(n log k) time, O(k) space
    fun findKthLargest(nums: IntArray, k: Int): Int {
        val minHeap = PriorityQueue<Int>(k + 1)
        for (n in nums) {
            minHeap.offer(n)
            if (minHeap.size > k) minHeap.poll()
        }
        return minHeap.peek() ?: 0
    }

    // Dynamic Programming: House Robber - O(n) time, O(1) space
    fun rob(nums: IntArray): Int {
        var prev2 = 0
        var prev1 = 0
        for (n in nums) {
            val take = prev2 + n
            val next = maxOf(prev1, take)
            prev2 = prev1
            prev1 = next
        }
        return prev1
    }

    // Graph DFS: Number of Islands - O(R * C) time
    fun numIslands(grid: Array<CharArray>): Int {
        if (grid.isEmpty()) return 0
        val rows = grid.size
        val cols = grid[0].size
        var islands = 0

        fun sink(r: Int, c: Int) {
            if (r !in 0 until rows || c !in 0 until cols || grid[r][c] != '1') return
            grid[r][c] = '0'
            sink(r + 1, c)
            sink(r - 1, c)
            sink(r, c + 1)
            sink(r, c - 1)
        }

        for (r in 0 until rows) {
            for (c in 0 until cols) {
                if (grid[r][c] == '1') {
                    islands++
                    sink(r, c)
                }
            }
        }
        return islands
    }
}
