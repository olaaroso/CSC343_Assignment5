public class Scheduler {
    public static void main(String[] args) {
        int[] processIds = {1, 2, 3, 4, 5};
        int[] burstTimes = {2, 1, 8, 4, 5};

        System.out.println("FCFS");
        System.out.println("Process ID | Waiting Time | Turnaround Time");
        calculateFCFS(processIds, burstTimes);

        System.out.println("\nSJF");
        System.out.println("Process ID | Waiting Time | Turnaround Time");
        calculateSJF(processIds, burstTimes);
    }

    private static void calculateFCFS(int[] p, int[] bt) {
        int n = p.length;
        int[] wt = new int[n];
        int[] tat = new int[n];

        wt[0] = 0;
        tat[0] = bt[0];

        for (int i = 1; i < n; i++) {
            wt[i] = wt[i - 1] + bt[i - 1];
            tat[i] = wt[i] + bt[i];
        }

        for (int i = 0; i < n; i++) {
            System.out.printf("%10d | %12d | %15d\n", p[i], wt[i], tat[i]);
        }
    }

    private static void calculateSJF(int[] p, int[] bt) {
        int n = p.length;
        int[] wt = new int[n];
        int[] tat = new int[n];

        int[] sortedP = p.clone();
        int[] sortedBt = bt.clone();

        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (sortedBt[j] < sortedBt[minIdx]) {
                    minIdx = j;
                }
            }
            int tempBt = sortedBt[minIdx];
            sortedBt[minIdx] = sortedBt[i];
            sortedBt[i] = tempBt;

            int tempP = sortedP[minIdx];
            sortedP[minIdx] = sortedP[i];
            sortedP[i] = tempP;
        }

        wt[0] = 0;
        tat[0] = sortedBt[0];

        for (int i = 1; i < n; i++) {
            wt[i] = wt[i - 1] + sortedBt[i - 1];
            tat[i] = wt[i] + sortedBt[i];
        }

        for (int i = 0; i < n; i++) {
            System.out.printf("%10d | %12d | %15d\n", sortedP[i], wt[i], tat[i]);
        }
    }
}