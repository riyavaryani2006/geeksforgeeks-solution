# [Reachable Rooms](https://www.geeksforgeeks.org/problems/kill-captain-america0228/1)
## Hard
Given a directed graph with n rooms and unidirectional gates represented by a 2D array gates[][], where each gate connects one room to another, find the number of rooms that are reachable from all other rooms.A room is considered reachable from another room if there exists a direct gate or a path consisting of one or more gates connecting them.Return the total number of rooms that can be reached from every other room.Examples:Input: n = 5, gates[][] = [[1, 2], [2, 3], [3, 4], [4, 3], [5, 4]]
Output:&nbsp;2
Explanation: Vertices 3 and 4 are reachable from all rooms.
 Rooms 3 and 4 form a cycle, so each of them is reachable from the other. Also, rooms 1, 2, and 5 can reach this group of rooms. Input: n = 2, gates[][] = [[1, 2]]
Output: 1Explanation: There is a directed gate from room 1 to room 2. Therefore, room 2 is reachable from every other room, whereas room 1 is not reachable from room 2. Hence, the answer is 1.