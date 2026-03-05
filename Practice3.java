import java.util.*;
public class Practice3 {
	//method
	public static int[] checkTwoSum(int[] nums,int target) {
		Arrays.sort(nums);
		List<int[]> list=new ArrayList<>();
		int left=0;
		int right=nums.length-1;
		while(left<right) {
			int sum=nums[left]+nums[right];
			if(sum==target) {
				return new int[] {nums[left],nums[right]};
			}else if(sum>target) {
				right--;
			}else {
				left++;
			}
		}
		return new int[] {};
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] nums=new int[6];
		for(int i=0;i<6;i++) {
			nums[i]=sc.nextInt();
		}
		int target=sc.nextInt();
		int[] res=checkTwoSum(nums,target);
		System.out.println("[" + res[0] + "," +  res[1] + "]");
		sc.close();
	}
}
