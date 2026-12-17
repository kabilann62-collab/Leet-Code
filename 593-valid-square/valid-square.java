class Solution {
    public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<1;i++){
            if(p1[i]==p2[i]&&p2[i+1]==p1[i+1]){
                return false;
            }
            if(p1[i]==p3[i]&&p3[i+1]==p1[i+1]){
                return false;
            }
            if(p1[i]==p4[i]&&p4[i+1]==p1[i+1]){
                return false;
            }
            if(p2[i]==p3[i]&&p2[i+1]==p3[i+1]){
                return false;
            }
            if(p4[i]==p2[i]&&p2[i+1]==p4[i+1]){
                return false;
            }
            if(p3[i]==p4[i]&&p3[i+1]==p4[i+1]){
                return false;
            }
        }
        int n1 = cal(p1,p2);
        map.put(n1,map.getOrDefault(n1,0)+1);
        int n2 = cal(p1,p3);
        map.put(n2,map.getOrDefault(n2,0)+1);
        int n3 = cal(p1,p4);
        map.put(n3,map.getOrDefault(n3,0)+1);
        int n4 = cal(p2,p3);
        map.put(n4,map.getOrDefault(n4,0)+1);
        int n5 = cal(p2,p4);
        map.put(n5,map.getOrDefault(n5,0)+1);
        int n6 = cal(p3,p4);
        map.put(n6,map.getOrDefault(n6,0)+1);
        int count1 =0,count2=0;
        for(Map.Entry<Integer,Integer> e:map.entrySet()){
            if(e.getValue()==4){
                count1++;
            }
            if(e.getValue()==2){
                count2++;
            }
        }
        if(count1==1&&count2==1){
        return true;
        }
        return false;
    }
    static int cal(int[]a,int[]b){
        return((a[0]-b[0])*(a[0]-b[0])+(a[1]-b[1])*(a[1]-b[1]));
    }
}