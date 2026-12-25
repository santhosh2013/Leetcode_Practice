package Problems;

import java.util.*;

public class NmeetingsInOneRoom {

    static class Meet {
        int start, end, pos;
        Meet(int start, int end, int pos) {
            this.start = start;
            this.end   = end;
            this.pos   = pos;
        }
    }

    static class MeetComparator implements Comparator<Meet> {
        @Override
        public int compare(Meet o1, Meet o2) {
            if (o1.end < o2.end) return -1;
            else if (o1.end > o2.end) return 1;
            else if (o1.pos < o2.pos) return -1;
            return 1;
        }
    }

    public static void main(String[] args) {
        maxMeetings(new int[]{1,3,0,5,8,5}, new int[]{2,4,6,7,9,9}); // 1 2 4 5 → 4
        maxMeetings(new int[]{10,12,20},    new int[]{20,25,30});    // 1 3 → 2
        maxMeetings(new int[]{1,3,5},       new int[]{2,4,6});       // 1 2 3 → 3
        maxMeetings(new int[]{1},           new int[]{10});          // 1 → 1
        maxMeetings(new int[]{1,2,3},       new int[]{10,10,10});    // 1 → 1
        maxMeetings(new int[]{},            new int[]{});            // (none)
    }

    static void maxMeetings(int[] start, int[] end) {
        int n = start.length;

        System.out.print("start=" + Arrays.toString(start)
                + " end=" + Arrays.toString(end) + "  →  ");

        if (n == 0) { System.out.println("none (0 meetings)"); return; }

        List<Meet> meet = new ArrayList<>();
        for (int i = 0; i < n; i++) meet.add(new Meet(start[i], end[i], i + 1));

        Collections.sort(meet, new MeetComparator());

        List<Integer> answer = new ArrayList<>();
        answer.add(meet.get(0).pos);
        int limit = meet.get(0).end;

        for (int i = 1; i < n; i++) {
            if (meet.get(i).start > limit) {   // strict: no touching endpoints
                limit = meet.get(i).end;
                answer.add(meet.get(i).pos);
            }
        }

        for (int pos : answer) System.out.print(pos + " ");
        System.out.println("  (max = " + answer.size() + ")");
    }
}


  //T.C:O(n log n)
 //S.C:O(n)
//Greedy — sort by end time, take if 'start > limit' approach