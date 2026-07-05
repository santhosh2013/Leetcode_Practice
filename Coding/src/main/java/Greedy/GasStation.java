package Greedy;

public class GasStation {

    public static void main(String[] args) {
        System.out.println("Test 1: " + canCompleteCircuit(
                new int[]{1,2,3,4,5}, new int[]{3,4,5,1,2}));
        System.out.println("Test 2: " + canCompleteCircuit(
                new int[]{2,3,4}, new int[]{3,4,3}));
        System.out.println("Test 3: " + canCompleteCircuit(
                new int[]{5,1,2,3,4}, new int[]{4,4,1,5,1}));
    }

    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int totalTank = 0;
        int currentTank = 0;
        int startStation = 0;

        for (int i = 0; i < gas.length; i++) {
            int net = gas[i] - cost[i];
            totalTank += net;
            currentTank += net;

            if (currentTank < 0) {
                startStation = i + 1;
                currentTank = 0;
            }
        }

        return totalTank >= 0 ? startStation : -1;
    }
}

   //134
  //T.C:O(n)
 //S.C:O(1)
//Greedy (Total Gas Check + Start Reset) approach