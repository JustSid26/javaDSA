import java.util.*;
class JobSequencing{
    private static class Job{
        char id;
        int deadline, profit;
        Job(char id, int deadline, int profit){
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }
        static void printJobs(ArrayList<Job> arr, int deadline){
            int n = arr.size();
            Collections.sort(arr, (a,b) -> b.profit - a.profit);
            char jobs[] = new char[deadline];
            boolean time[] = new boolean[deadline];
            int profit = 0;
            for(int i = 0;i < n; i++){
                for(int j = Math.min(deadline-1, arr.get(i).deadline -1); j >= 0; --j){

                    if(time[j] == false){
                        time[j] = true;
                        profit += arr.get(i).profit;
                        jobs[j] = arr.get(i).id;
                        break;
                    }
                }
            }
            System.out.println("Sequence: ");
            for(char job:jobs){
                System.out.print(job+" -> ");
            }
            System.out.println("\n Profit = "+profit);
        }
    public static void main(String args[]){
        ArrayList<Job> arr = new ArrayList<>();
         arr.add(new Job('a', 3, 80));
         arr.add(new Job('b', 2, 70));
         arr.add(new Job('c', 2, 60));
         arr.add(new Job('d', 1, 40));
         arr.add(new Job('e', 2, 30));
         printJobs(arr, 3);
    }
}
