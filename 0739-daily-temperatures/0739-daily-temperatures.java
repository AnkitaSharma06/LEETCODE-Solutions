class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st = new Stack<>();
        int[] arr = new int[temperatures.length];

        for(int i=0 ; i<arr.length ; i++){
            while(!st.isEmpty() && temperatures[st.peek()]<temperatures[i]){
                int index = st.pop();
                arr[index] = i-index;
            }
            st.push(i);
        }
        return arr;
    }
}