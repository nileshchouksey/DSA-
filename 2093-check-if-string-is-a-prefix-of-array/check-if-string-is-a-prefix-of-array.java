
class Solution {
    public boolean isPrefixString(String s, String[] words) 
    {
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < words.length; i++)
        {
            sb.append(words[i]);

            if(sb.toString().equals(s))
            {
                return true;
            }

            // If concatenated string becomes longer than s
            if(sb.length() > s.length())
            {
                return false;
            }
        }

        return false;
    }
}
