class Solution {
    public String minWindow(String s, String t) {
        int n=s.length();
        int m=t.length();

        int ct[]=new int[140];

        int big[]=new int[140];

        int st=-1;
        int end=n+1;

        int p1=0;

        char sch[]=s.toCharArray();
        char tch[]=t.toCharArray();

        //int p2=0;4

        for(int i=0;i<tch.length;i++){
            char c=tch[i];
            ct[c-'A']++;
        }

        for(int i=0;i<n;i++){
            char c=sch[i];
            big[c-'A']++;

            while(p1<=i && check(big,ct)){
                if(i-p1+1<end-st+1){
                    end=i;
                    st=p1;
                }
                c=sch[p1];
                big[c-'A']--;
                p1++;
            }
        }


    if(end-st==n+2) return "";
    return s.substring(st,end+1);
 
    }

    public boolean check(int big[], int ct[]){

        for(int i=0;i<ct.length;i++){
            if(ct[i]>big[i])  return false;
        }

        return true;
    }
}