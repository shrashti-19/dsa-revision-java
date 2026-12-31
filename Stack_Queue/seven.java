class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map = new HashMap<>(); // current element, next greater element

        Stack<Integer> stack = new Stack<>();
        int n2 = nums2.length;

        for (int i = n2 - 1; i >= 0; i--) {
           while (!stack.isEmpty() && stack.peek() <= nums2[i]) {
               stack.pop();
            }


           if (!stack.isEmpty()) {
               map.put(nums2[i], stack.peek());
             }

            stack.push(nums2[i]);
        }

        int[] result = new int[nums1.length];

        for(int i=0; i<nums1.length ; i++){
            if(map.containsKey(nums1[i])){
                result[i] = map.get(nums1[i]);
            }else{
                result[i] = -1;
            }
        }
        return result;
    }
}