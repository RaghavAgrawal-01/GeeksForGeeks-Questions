class Solution {
    public static int findEquilibrium(int arr[]) {
        // code here
        int totalSum=0, leftSum=0;
        for(int num:arr)
        {
            totalSum+=num;
        }
        for(int i=0; i<arr.length; i++)
        {
            int rightSum = totalSum-leftSum-arr[i];
            if(leftSum==rightSum)
            {
                return i;
            }
            leftSum += arr[i];
        }
        return -1;
    }
}
