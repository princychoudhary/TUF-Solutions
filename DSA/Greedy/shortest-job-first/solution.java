import java.util.Arrays;
class Solution {
    public long solve(int[] bt) {
        //your code goes here

        Arrays.sort(bt);

// to calc Waiting time now;
int[] wt = new int[(bt.length)];
wt[0]= 0;
for(int i = 1; i<bt.length;i++){
        wt[i]= bt[i-1]+ wt[i-1];
}

long sum = 0;
long avg;
int n = wt.length;
for(int j =0; j <wt.length; j++){
    sum += wt[j];
}
avg = sum/n;
return avg;

    }
}