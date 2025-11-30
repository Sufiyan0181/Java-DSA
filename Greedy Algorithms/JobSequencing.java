import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class JobSequencing {

    static class Job{
        int profit;
        int deadline;
        int id;

        public Job(int i, int p, int d){
            this.profit = p;
            this.deadline = d;
            this.id = i;
        }

    }
    public static void main(String[] args) {
        int[][] jobInfo = {{4, 20}, {1, 10}, {1, 40}, {1, 30}};
        ArrayList<Job> Jobs = new ArrayList<>();

        for (int i = 0; i < jobInfo.length; i++) {
            Jobs.add(new Job(i, jobInfo[i][1], jobInfo[i][0]));
        }

        Collections.sort(Jobs, (a,b) -> b.profit-a.profit);

        int time = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < Jobs.size(); i++) {
            Job curr = Jobs.get(i);
            if (curr.deadline > time) {
                ans.add(curr.id);
                time++;
            }
        }

        System.out.println("Max jobs: "+ ans.size());
        for (int i = 0; i < ans.size(); i++) {
            System.out.print(ans.get(i) + " ");
        }
        System.out.println();
    }
}
