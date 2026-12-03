// Time Complexity :
// Space Complexity :
// Did this code successfully run on Leetcode :
// Any problem you faced while coding this :


// Your code here along with comments explaining your approach


// Approach:
//  1. Use a Boolean array to track whether each key exists.
//  2. The index represents the key, so insertion, deletion, and lookup take constant time.
//  3. Initially, every position is False, and adding or removing a key updates its corresponding position.

class MyHashSet:

    def __init__(self):
        self.storage = [False] * 1000001

    def add(self, key: int) -> None:
        self.storage[key] = True

    def remove(self, key: int) -> None:
        self.storage[key] = False

    def contains(self, key: int) -> bool:
        return self.storage[key]


// Time Complexity:
// add: O(1)
// remove: O(1)
// contains: O(1)

// Space Complexity: O(1) with respect to the fixed-size array.

// Did this code successfully run on LeetCode: Yes

// Any problem you faced while coding this:
// No major issues.

