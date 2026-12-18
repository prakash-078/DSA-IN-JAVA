class Solution {
    public boolean lemonadeChange(int[] bills) {
        return check(bills);
    }

    public boolean check(int[] bills)
    {
        int five=0,ten=0;
        for(int bill:bills)
        {
            if(bill==5)
            {
                five++;
            }
            else if(bill==10)
            {
                if(five==0) 
                {
                    return false;
                }
                else
                {
                    ten++;
                    five--;
                }
            }
            else
            {
                if(five>0 && ten>0)
                {
                    five--;
                    ten--;
                }
                else if(five>=3)
                {
                    five=five-3;
                }
                else
                {
                    return false;
                }
            }
        }
        return true;
    }
}