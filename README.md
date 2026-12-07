# NeetCode 250 in Java

My journey through the [NeetCode 250](https://neetcode.io/roadmap) roadmap, solved in Java.
Each problem has a pattern, the idea, complexity, and the mistakes I made along the way.

**Progress: 1 / 250**

## How to run a solution

Each file is self-contained and has a `main` method with test cases.
Run these from the root of the repo:

```bash
javac -d out arrays-hashing/ContainsDuplicate.java
java -cp out ContainsDuplicate
```

## Repo layout

```
<roadmap-node>/              one folder per node of the NeetCode roadmap
    ProblemName.java         solution + header comment (pattern, idea, complexity, mistakes)
    notes/problem-name.md    optional longer notes
templates/                   copy these when starting a new problem
```

## Roadmap

Arrays & Hashing, then Two Pointers (and Stack), then Binary Search, Sliding Window, Linked List,
then Trees, then Tries, Heap, Backtracking, then Intervals, Greedy, Graphs, Advanced Graphs,
1-D DP, 2-D DP, Bit Manipulation, Math & Geometry.

---

## Arrays & Hashing

Status key: ✅ solved and could redo it alone, 🔁 needed lots of help (revisit), ⬜ not started

| # | Problem | Pattern | Difficulty | Status |
|---|---------|---------|------------|--------|
| 1 | [Concatenation of Array](https://neetcode.io/problems/concatenation-of-array/question?list=neetcode250) | Index mapping | Easy | ✅ |
| 2 | [Contains Duplicate](https://neetcode.io/problems/duplicate-integer/question?list=neetcode250) | Seen-set | Easy | ⬜ |
| 3 | [Valid Anagram](https://neetcode.io/problems/is-anagram/question?list=neetcode250) | Frequency counting | Easy | ⬜ |
| 4 | [Two Sum](https://neetcode.io/problems/two-integer-sum/question?list=neetcode250) | Partner lookup | Easy | ⬜ |
| 5 | [Longest Common Prefix](https://neetcode.io/problems/longest-common-prefix/question?list=neetcode250) | String scan | Easy | ⬜ |
| 6 | [Group Anagrams](https://neetcode.io/problems/anagram-groups/question?list=neetcode250) | Signature key | Medium | ⬜ |
| 7 | [Remove Element](https://neetcode.io/problems/remove-element/question?list=neetcode250) | Read/write pointers | Easy | ⬜ |
| 8 | [Majority Element](https://neetcode.io/problems/majority-element/question?list=neetcode250) | Frequency counting | Easy | ⬜ |
| 9 | [Top K Frequent Elements](https://neetcode.io/problems/top-k-elements-in-list/question?list=neetcode250) | Bucket by frequency | Medium | ⬜ |
| 10 | [Product of Array Except Self](https://neetcode.io/problems/products-of-array-discluding-self/question?list=neetcode250) | Prefix / suffix | Medium | ⬜ |
| 11 | [Valid Sudoku](https://neetcode.io/problems/valid-sudoku/question?list=neetcode250) | Seen-set on a grid | Medium | ⬜ |
| 12 | [Longest Consecutive Sequence](https://neetcode.io/problems/longest-consecutive-sequence/question?list=neetcode250) | Set lookup | Medium | ⬜ |
| 13 | [Encode and Decode Strings](https://neetcode.io/problems/string-encode-and-decode/question?list=neetcode250) | String handling | Medium | ⬜ |
| 14 | [Sort Colors](https://neetcode.io/problems/sort-colors/question?list=neetcode250) | In-place pointers | Medium | ⬜ |
| 15 | [Range Sum Query 2D Immutable](https://neetcode.io/problems/range-sum-query-2d-immutable/question?list=neetcode250) | Prefix sums | Medium | ⬜ |
| 16 | [Subarray Sum Equals K](https://neetcode.io/problems/subarray-sum-equals-k/question?list=neetcode250) | Prefix sum + map | Medium | ⬜ |
| 17 | [Best Time to Buy And Sell Stock II](https://neetcode.io/problems/best-time-to-buy-and-sell-stock-ii/question?list=neetcode250) | Greedy | Medium | ⬜ |
| 18 | [Majority Element II](https://neetcode.io/problems/majority-element-ii/question?list=neetcode250) | Counting / voting | Medium | ⬜ |
| 19 | [First Missing Positive](https://neetcode.io/problems/first-missing-positive/question?list=neetcode250) | Array as hash | Hard | ⬜ |
| 20 | [Design HashSet](https://neetcode.io/problems/design-hashset/question?list=neetcode250) | Revisit after Linked List | Easy | ⬜ |
| 21 | [Design HashMap](https://neetcode.io/problems/design-hashmap/question?list=neetcode250) | Revisit after Linked List | Easy | ⬜ |
| 22 | [Sort an Array](https://neetcode.io/problems/sort-an-array/question?list=neetcode250) | Revisit after recursion (merge sort) | Medium | ⬜ |

---

## Pattern cheat sheet

Add to this every time a new pattern clicks.

### Index mapping
Clue: build an output array from an input array.
Work out where each input element lands in the output, and check the loop bound against the array you're **reading** from.
```java
for (int i = 0; i < n; i++) { out[i] = nums[i]; out[i + n] = nums[i]; }
```

### Seen-set
Clue: duplicates, "have I seen this before?"
```java
Set<Integer> seen = new HashSet<>();
for (int x : nums) if (!seen.add(x)) { /* repeat */ }
```

### Frequency counting
Clue: "how many times", anagrams, most common.
```java
Map<Integer,Integer> freq = new HashMap<>();
for (int x : nums) freq.put(x, freq.getOrDefault(x, 0) + 1);

int[] cnt = new int[26];                       // lowercase letters
for (char c : s.toCharArray()) cnt[c - 'a']++;
```

### Partner lookup
Clue: find two things that relate, like a pair summing to a target.
```java
Map<Integer,Integer> seenAt = new HashMap<>();   // value -> index
for (int i = 0; i < nums.length; i++) {
    int partner = target - nums[i];
    if (seenAt.containsKey(partner)) { /* found */ }
    seenAt.put(nums[i], i);
}
```

### Signature key
Clue: group items that are equivalent.
```java
char[] a = word.toCharArray(); Arrays.sort(a);
String key = new String(a);        // "eat" and "tea" both give "aet"
```

### Bucket by frequency
Clue: top K, most frequent. Make an array where the index is a count (size n + 1) and read it from the high end.

### Prefix sums
Clue: range sums, "everything before or after i".
```java
int[] prefix = new int[n + 1];
for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];
// sum of nums[l..r] = prefix[r + 1] - prefix[l]
```

### Read / write pointers
Clue: modify an array in place.
```java
int w = 0;
for (int r = 0; r < n; r++) if (/* keep nums[r] */) nums[w++] = nums[r];
```

---

## Java gotchas I've hit

- `length` is for arrays, `length()` is for Strings, `size()` is for collections.
- Compare Strings with `.equals()`, never `==`.
- `map.get(missingKey)` returns `null` and crashes when unboxed, so use `getOrDefault`.
- An `int[]` can't be a `HashMap` key (it hashes by address), so convert it to a String first.
- `'d' - 'a'` is `3`, because chars are numbers.
- Check a loop's upper bound against the array you're reading, or you get `ArrayIndexOutOfBoundsException`.
