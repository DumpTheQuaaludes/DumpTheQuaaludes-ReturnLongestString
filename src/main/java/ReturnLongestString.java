
public class ReturnLongestString {
    /**
     * Return the longest String out of arr.
     * Remember that you can get the length of String with str.length().
     *
     * @param arr an array of Strings.
     * @return the longest String within arr. You can assume that there are no ties for the longest string.
     */
    public String longest(String[] arr)
    {
        int longest_value = Integer.MIN_VALUE;
        String longest_word = "";

        for(String i : arr)
        {
            if(i.length() > longest_value)
            {
                longest_word = i;
                longest_value = i.length();
            }
        }

        return longest_word;
    }
}
