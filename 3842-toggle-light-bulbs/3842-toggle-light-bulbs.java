class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer>s=new HashSet<>();
        int n=bulbs.size();
        for(int i=0;i<n;i++) {
            int x=bulbs.get(i);
            if(s.contains(x)) {
                s.remove(x);
            } else {
                s.add(x);
            }
        }
        List<Integer>l=new ArrayList<>(s);
        Collections.sort(l);
        return l;
    }
}