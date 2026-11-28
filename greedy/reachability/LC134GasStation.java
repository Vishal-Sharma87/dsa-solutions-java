package greedy.reachability;

/*
 * Created at: 28-November-2026
 * Last revised at: 28-November-2026
 * Link: https://leetcode.com/problems/gas-station/
 */

/*
Problem Description:
--------------------
There are n gas stations along a circular route.

At station i:
- gas[i] represents the amount of gas available.
- cost[i] represents the gas required to travel to the next station.

You have an initially empty tank with unlimited capacity.

Return the starting gas station's index if you can travel
around the circuit once in the clockwise direction.
Otherwise, return -1.

Example:
--------
Input:
gas  = [1,2,3,4,5]
cost = [3,4,5,1,2]

Output: 3

Explanation:
Starting at station 3:
- Fill 4 units, spend 1, remaining = 3
- Fill 5 units, spend 2, remaining = 6
- Fill 1 unit, spend 3, remaining = 4
- Fill 2 units, spend 4, remaining = 2
- Fill 3 units, spend 5, remaining = 0

Constraints:
------------
1 <= gas.length == cost.length <= 10^5
0 <= gas[i], cost[i] <= 10^4
*/

/*
Approach 1: Brute Force

Idea:
-----
Try every station as a potential starting point.

Simulate the complete circular journey and maintain
the available fuel balance.

If the balance becomes negative, discard that starting
point and try the next one.

Time Complexity:
----------------
O(n^2)

Space Complexity:
-----------------
O(1)

Drawbacks:
----------
Repeatedly simulates overlapping journey segments.
*/

/*
Approach 2: Greedy - Deficit Accumulation

Idea:
-----
Maintain three variables:
- balance: Current surplus fuel from the candidate start.
- deficit: Accumulated negative balance from discarded segments.
- start: Next candidate starting station.

1. Calculate the net fuel gained at every station.
2. Accumulate the net gain into balance.
3. If balance becomes negative, the current candidate
   cannot reach the next station.
4. Accumulate the negative balance into deficit.
5. Move the candidate starting station to i + 1
   and reset balance.
6. After processing all stations, check whether the
   total fuel surplus is non-negative.
7. Return the candidate start if feasible, otherwise -1.

Key Insight:
------------
If starting from a station cannot reach the next station,
none of the stations within that failed segment can be
a valid starting point.

The total circuit is feasible only when the overall
gas surplus is non-negative.

Time Complexity:
----------------
O(n) - Single traversal of both arrays.

Space Complexity:
-----------------
O(1) - Constant auxiliary variables.

Drawbacks:
----------
The deficit and balance must be maintained separately
because resetting the current balance must not discard
the accumulated negative surplus.
*/

/*
Method to Solve:
----------------
1. Initialize balance, deficit and start to zero.
2. Iterate through all gas stations.
3. Calculate the net fuel gained at the current station.
4. Add the net gain to balance.
5. If balance becomes negative:
   - Accumulate it into deficit.
   - Move start to the next station.
   - Reset balance to zero.
6. Check whether balance + deficit is non-negative.
7. Return start if feasible, otherwise return -1.
*/

class LC134GasStation {

    /**
     * Finds a starting gas station from which the complete
     * circular route can be traversed.
     *
     * @param gas  available gas at each station
     * @param cost fuel required to reach the next station
     * @return valid starting station index, or -1 if impossible
     */
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int length = gas.length;
        int deficit = 0;
        int balance = 0;
        int start = 0;

        for (int i = 0; i < length; i++) {
            balance += gas[i] - cost[i];

            if (balance < 0) {
                deficit += balance;
                start = i + 1;
                balance = 0;
            }
        }

        if (balance + deficit >= 0)
            return start;

        return -1;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)