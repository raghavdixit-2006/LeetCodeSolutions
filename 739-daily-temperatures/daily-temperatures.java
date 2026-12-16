class Solution {
    public int[] dailyTemperatures(int[] temp) {
        Stack<Integer> stack = new Stack<>();
        int[] arr = new int[temp.length];
        for(int i = 0; i < temp.length; i++){
            while(!stack.isEmpty() && temp[i] > temp[stack.peek()]){
                arr[stack.peek()] = i-stack.pop();
            }
            stack.push(i);
        }
        return arr;
    }
}