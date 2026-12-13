class Solution
{
    boolean isGoodOrBad(String s)
    {
        int cons = 0;
        int vow = 0;

        for(int i = 0; i < s.length(); i++)
        {
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
            {
                vow++;
                cons = 0;
            }
            else if(ch == '?')
            {
                vow++;
                cons++;
            }
            else
            {
                cons++;
                vow = 0;
            }

            if(cons > 3 || vow > 5)
            {
                return false;
            }
        }

        return true;
    }
}