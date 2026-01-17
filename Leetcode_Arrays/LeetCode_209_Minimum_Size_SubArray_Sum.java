package LeetCode;

public class LeetCode_209_Minimum_Size_SubArray_Sum {

	public static void main(String[] args) {
		
		int ar[] = {1,2,3,4,5};
		
		System.out.println(minSubArrayLen(11, ar));

	}
	
    public static int minSubArrayLen(int target, int[] nums) {
        
    	int minLenWindow = Integer.MAX_VALUE;
    	int currentSum = 0;
    	
    	int low = 0;
    	int high = 0;
    	
    	while(high < nums.length)
    	{
    		currentSum += nums[high];
    		high++;
    		
    		while(currentSum >= target)
    		{
    			int currentWindowSize = high - low;
    			
    			minLenWindow = Math.min(currentWindowSize, minLenWindow);
    			
    			currentSum -= nums[low];
    			low++;
    		}
    	}
    	
    	return minLenWindow == Integer.MAX_VALUE ? 0 : minLenWindow;
    	
    }

}
