class Solution {
    public static boolean Prime(int n) {
    if(n<=1){
        return false;
    }
    for(int i=2;i*i<=n;i++){
        if(n%i==0){
            return false;
        }
    }
    return true;
        
    }
    
    public static int isreverse(int n){
        int r=0;
    int d;
        while(n>0){
            d=n%10;
            r=r*10+d;
            n=n/10;
        }
        return r;
    }
    public boolean isTwistedPrime(int n){
        
        if(Prime(n) && Prime(isreverse(n))){
            return true;
        }
        return false;
    }
   
}