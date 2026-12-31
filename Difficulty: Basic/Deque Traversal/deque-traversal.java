import java.util.ArrayDeque;

class Solution
{
    public void printDeque(ArrayDeque<Integer> dq)
    {
        StringBuilder sb = new StringBuilder();
        for(int x : dq)
        {
            sb.append(x).append(' ');
        }
        if(sb.length() > 0)
        {
            sb.setLength(sb.length() - 1);
        }
        sb.append('\n');
        System.out.print(sb.toString());
    }
}