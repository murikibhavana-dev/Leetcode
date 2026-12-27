class Solution {
    public int findComplement(int num) {
       int len = (int)(Math.log(num)/Math.log(2))+1;
       int shift = (1 << len)-1;
       return shift ^num; 

    }
}