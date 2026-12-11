class Solution {
    public int[] sumZero(int n) {
        int[] arr=new int[n];
        int range=0;
        if(n%2==0){
            range=n;
        }
        else{
            range=n-1;
        }
        int half=range/2;
        int j=1;
        for(int i=0;i<range;i++){
            if(i<half){
                arr[i]=-(i+1);
            }
            else{
                arr[i]=j;
                j++;
            }
        }
        if(range==n-1){
            arr[n-1]=0;
        }
        return arr;
    }
}