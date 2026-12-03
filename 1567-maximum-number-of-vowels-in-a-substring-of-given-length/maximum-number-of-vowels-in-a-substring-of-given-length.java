class Solution {
    public int maxVowels(String s, int k) {
        int sum =0;
        int max = 0;
        int left = 0;
        char[] arr = s.toCharArray();
        for(int i = 0; i < arr.length; i++){
        
            if (arr[i]=='a' || arr[i]=='e' || arr[i]=='i' ||
                arr[i]=='o' || arr[i]=='u') {
                sum++;
            }

        
            if (i-left+1 == k) {

                max = Math.max(max, sum);
                
                if (arr[left]=='a' || arr[left]=='e' ||
                    arr[left]=='i' || arr[left]=='o' ||
                    arr[left]=='u') {
                    sum--;
                }

                left++;
            }
        }
        return max;
        
    }
}