class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int second_largest=-1;
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num=ch-'0';
                if(num>largest){
                    second_largest=largest;
                    largest=num;
                }else if(num<largest && num>=second_largest){
                    second_largest=num;
                }
            }
        }
        
        return second_largest;
    }
}