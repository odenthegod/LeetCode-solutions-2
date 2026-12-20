class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        for(int i:asteroids){
            boolean isalive=true;

            while( isalive && !st.isEmpty() && st.peek()>0 && i <0){
                int top=st.peek();
                if(top< -i){
                    st.pop();
                }else if(top == -i){
                    st.pop();
                    isalive=false;
                }else{
                    isalive=false;
                }
            }
            if(isalive){
                st.push(i);
            }
        }
        int[] result=new int[st.size()];
        for (int i = result.length - 1; i >= 0; i--) {
            result[i] = st.pop();
        }
        return result;

    }
}