// 831. Masking Personal Information
// https://leetcode.com/problems/masking-personal-information/

class Solution {
    public String maskPII(String s) {
        String ans=new String();
        if(s.contains("@")) //email
        {
            s=s.toLowerCase();
            int ind=s.indexOf("@");
            String name=s.substring(0,ind);
            String domain=s.substring(ind);
            ans=name.charAt(0)+"*****"+name.charAt(name.length()-1)+domain;
        }
        else //phone number
        {
            StringBuilder res=new StringBuilder();
            int i=0;
            while(i<s.length())
            {
                char ch=s.charAt(i);
                if(ch!='+' && ch!='-' && ch!='(' && ch!=')' && ch!=' ')
                    res.append(ch);
                i++;
            }
            int n=res.length();
            String last=res.substring(n-4);
            if(n==10)
                ans="***-***-"+last;
            else if(n==11)
                ans="+*-***-***-"+last;
            else if(n==12)
                ans="+**-***-***-"+last;
            else
                ans="+***-***-***-"+last;
        }
        return ans;
    }
}