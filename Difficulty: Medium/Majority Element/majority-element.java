class Solution
{
    int majorityElement(int arr[])
    {
        int n = arr.length;
        if(n == 0)
        {
            return -1;
        }

        int candidate = 0;
        int count = 0;

        for(int val : arr)
        {
            if(count == 0)
            {
                candidate = val;
                count = 1;
            }
            else if(val == candidate)
            {
                count++;
            }
            else
            {
                count--;
            }
        }
        int freq = 0;
        for(int val : arr)
        {
            if(val == candidate)
            {
                freq++;
            }
        }

        if(freq > n / 2)
        {
            return candidate;
        }
        return -1;
    }
}