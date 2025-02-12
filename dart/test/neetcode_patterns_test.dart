import 'package:neetcode_dsa_dart/neetcode_patterns.dart';
import 'package:test/test.dart';

void main() {
  test('verifies Dart DSA solutions across HashMap, SlidingWindow, Stack, DP, and BFS', () {
    expect(NeetCodeDart.twoSum([2, 7, 11, 15], 9), [0, 1]);
    expect(NeetCodeDart.maxProfit([7, 1, 5, 3, 6, 4]), 5);
    expect(NeetCodeDart.isValidParentheses('({[]})'), isTrue);
    expect(NeetCodeDart.lengthOfLongestSubstring('abcabcbb'), 3);
    expect(NeetCodeDart.coinChange([1, 2, 5], 11), 3);
    expect(NeetCodeDart.levelOrderBfs([[1, 2], [3], [], []], 0), [0, 1, 2, 3]);
  });
}
