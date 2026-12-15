class Solution {

    private boolean isGood(int num){
        boolean changed=false;
        while(num>0){
            int dig=num%10;
            if(dig==3 || dig==4 || dig==7){
                return false;
            }
            if(dig==2 || dig==5 || dig==6 || dig==9){
                changed=true;
            }
            num=num/10;
        }
        return changed;
    }
    public int rotatedDigits(int n) {
        int count=0;
        for(int num=1;num<=n;num++){
            if(isGood(num)){
                count++;
            }
        }
        return count;
    }
}