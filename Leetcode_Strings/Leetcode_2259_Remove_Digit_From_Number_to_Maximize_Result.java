package LeetCode;

public class Leetcode_2259_Remove_Digit_From_Number_to_Maximize_Result {

	public static void main(String[] args) {
		
		String s = "2132";
		
		System.out.println(removeDigit(s, '2'));

	}
	
	public static String removeDigit(String number, char digit) {

        int i=1;
        for(;i<number.length();i++)
        {
            if(number.charAt(i-1) == digit)
            {
            	if(number.charAt(i) > number.charAt(i-1))
            	{
            		return (number.substring(0, i-1) + number.substring(i));
            	}
            }
        }
        
        int lastIndex = number.lastIndexOf(digit);
        return (number.substring(0, lastIndex) + number.substring(lastIndex + 1));
        
    }

}
 