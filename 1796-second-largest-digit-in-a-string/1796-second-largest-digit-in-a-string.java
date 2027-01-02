class Solution {
    public int secondHighest(String s) {
        StringBuilder sb = new StringBuilder();
        int n=s.length();
        for(int i=0;i<n;i++) {
            char ch=s.charAt(i);
            if(Character.isDigit(ch)) {
                sb.append(ch);
            }
        }
        String k=sb.toString();
        int p=k.length();
        int arr[]=new int[p];
        for(int i=0;i<p;i++) {
            arr[i]=k.charAt(i)-'0';
        }
        Arrays.sort(arr);
        for(int i=p-1;i>0;i--) {
            if(arr[i]>arr[i-1]) {
                return arr[i-1];
            }
        }
        return -1;
    }
}