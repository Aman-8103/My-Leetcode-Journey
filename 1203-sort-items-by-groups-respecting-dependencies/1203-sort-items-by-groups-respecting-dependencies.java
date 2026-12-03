import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to ungrouped items (-1)
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        // 2. Count total edges and bucket items by group using flat arrays
        int edgeCount = 0;
        int[] groupSize = new int[groupCount];
        for (int i = 0; i < n; i++) {
            groupSize[group[i]]++;
            edgeCount += beforeItems.get(i).size();
        }

        int[] groupStart = new int[groupCount + 1];
        for (int g = 0; g < groupCount; g++) {
            groupStart[g + 1] = groupStart[g] + groupSize[g];
        }

        int[] groupedItems = new int[n];
        int[] groupCursor = Arrays.copyOf(groupStart, groupCount);
        for (int i = 0; i < n; i++) {
            groupedItems[groupCursor[group[i]]++] = i;
        }

        // 3. Build flat adjacency lists (Forward-Star) for groups and intra-group items
        int[] gHead = new int[groupCount];
        Arrays.fill(gHead, -1);
        int[] gTo = new int[edgeCount];
        int[] gNext = new int[edgeCount];
        int[] gIndegree = new int[groupCount];
        int gEdgeIdx = 0;

        int[] iHead = new int[n];
        Arrays.fill(iHead, -1);
        int[] iTo = new int[edgeCount];
        int[] iNext = new int[edgeCount];
        int[] iIndegree = new int[n];
        int iEdgeIdx = 0;

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            List<Integer> prevList = beforeItems.get(curr);
            for (int j = 0, len = prevList.size(); j < len; j++) {
                int prev = prevList.get(j);
                int prevGroup = group[prev];

                if (prevGroup != currGroup) {
                    gTo[gEdgeIdx] = currGroup;
                    gNext[gEdgeIdx] = gHead[prevGroup];
                    gHead[prevGroup] = gEdgeIdx++;
                    gIndegree[currGroup]++;
                } else {
                    iTo[iEdgeIdx] = curr;
                    iNext[iEdgeIdx] = iHead[prev];
                    iHead[prev] = iEdgeIdx++;
                    iIndegree[curr]++;
                }
            }
        }

        // 4. Topological sort on groups using a primitive array queue
        int[] queue = new int[Math.max(n, groupCount)];
        int head = 0, tail = 0;

        for (int g = 0; g < groupCount; g++) {
            if (gIndegree[g] == 0) {
                queue[tail++] = g;
            }
        }

        int[] sortedGroups = new int[groupCount];
        int sortedGroupCount = 0;

        while (head < tail) {
            int g = queue[head++];
            sortedGroups[sortedGroupCount++] = g;
            for (int e = gHead[g]; e != -1; e = gNext[e]) {
                int nextG = gTo[e];
                if (--gIndegree[nextG] == 0) {
                    queue[tail++] = nextG;
                }
            }
        }

        if (sortedGroupCount != groupCount) {
            return new int[0]; // Cycle detected among groups
        }

        // 5. Topological sort on items within each sorted group
        int[] result = new int[n];
        int resIdx = 0;

        for (int idx = 0; idx < groupCount; idx++) {
            int g = sortedGroups[idx];
            int start = groupStart[g];
            int end = groupStart[g + 1];
            int size = end - start;

            if (size == 0) continue;
            if (size == 1) {
                result[resIdx++] = groupedItems[start];
                continue;
            }

            head = 0;
            tail = 0;
            for (int k = start; k < end; k++) {
                int item = groupedItems[k];
                if (iIndegree[item] == 0) {
                    queue[tail++] = item;
                }
            }

            int processedInGroup = 0;
            while (head < tail) {
                int curr = queue[head++];
                result[resIdx++] = curr;
                processedInGroup++;
                for (int e = iHead[curr]; e != -1; e = iNext[e]) {
                    int nextItem = iTo[e];
                    if (--iIndegree[nextItem] == 0) {
                        queue[tail++] = nextItem;
                    }
                }
            }

            if (processedInGroup != size) {
                return new int[0]; // Cycle detected within a group
            }
        }

        return result;
    }
}
