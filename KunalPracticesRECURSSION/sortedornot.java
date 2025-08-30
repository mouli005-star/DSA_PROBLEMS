
public class sortedornot {
    public static void main(String[] args) {
        int [] nums = {10,20,30};
        System.out.println(arraychecker(nums, 0));
    }

    static boolean arraychecker(int [] nums, int i) {
        // base case: if we reach the last element
        if (i == nums.length - 1) {
            return true;
        }

        // check current pair
       

        // check the rest of the array
        return arraychecker(nums, i + 1) && nums[i] > nums[i + 1];
    }
}
