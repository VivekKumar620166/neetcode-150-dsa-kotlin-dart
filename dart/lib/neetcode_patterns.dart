import 'dart:collection';

class NeetCodeDart {
  static List<int> twoSum(List<int> nums, int target) {
    final seen = <int, int>{};
    for (var i = 0; i < nums.length; i++) {
      final need = target - nums[i];
      final idx = seen[need];
      if (idx != null) return [idx, i];
      seen[nums[i]] = i;
    }
    return const [];
  }

  static int maxProfit(List<int> prices) {
    var minPrice = 1 << 30;
    var best = 0;
    for (final p in prices) {
      if (p < minPrice) minPrice = p;
      final profit = p - minPrice;
      if (profit > best) best = profit;
    }
    return best;
  }

  static bool isValidParentheses(String s) {
    final stack = <String>[];
    for (final codeUnit in s.codeUnits) {
      final ch = String.fromCharCode(codeUnit);
      switch (ch) {
        case '(':
          stack.add(')');
        case '[':
          stack.add(']');
        case '{':
          stack.add('}');
        default:
          if (stack.isEmpty || stack.removeLast() != ch) return false;
      }
    }
    return stack.isEmpty;
  }

  static int lengthOfLongestSubstring(String s) {
    final lastIndex = <int, int>{};
    var left = 0;
    var best = 0;
    for (var right = 0; right < s.length; right++) {
      final code = s.codeUnitAt(right);
      final prev = lastIndex[code];
      if (prev != null && prev >= left) {
        left = prev + 1;
      }
      lastIndex[code] = right;
      final window = right - left + 1;
      if (window > best) best = window;
    }
    return best;
  }

  static int coinChange(List<int> coins, int amount) {
    final dp = List<int>.filled(amount + 1, amount + 1);
    dp[0] = 0;
    for (var a = 1; a <= amount; a++) {
      for (final c in coins) {
        if (c <= a && dp[a - c] + 1 < dp[a]) {
          dp[a] = dp[a - c] + 1;
        }
      }
    }
    return dp[amount] > amount ? -1 : dp[amount];
  }

  static List<int> levelOrderBfs(List<List<int>> adj, int root) {
    final visited = <int>{root};
    final queue = Queue<int>()..add(root);
    final order = <int>[];
    while (queue.isNotEmpty) {
      final node = queue.removeFirst();
      order.add(node);
      for (final next in adj[node]) {
        if (visited.add(next)) queue.add(next);
      }
    }
    return order;
  }
}
