class VersionControl{

    private int badVersion=1;
    public boolean isBadVersion(int version){
        return version>=badVersion;
    }

    public int firstBadVersion(int n){
        int l=1;
        int r=n;
        while(l<r){
            int m=l+(r-l)/2;
            if(isBadVersion(m)){
                r=m;
            }
            else{
                l=m+1;
            }
        }
        return l;
    }
}

    public class FirstBadVersion{ 
        public static void main(String[] args) {
            VersionControl vc=new VersionControl();
            int n=5;
            System.out.println(vc.firstBadVersion(n));
            
        }
    }

    
    
    
        
