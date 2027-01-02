class Solution {
    public int[] plusOne(int[] digits) {
        ArrayList<Integer> arr = new ArrayList<>();
        int carry =1;
        int i = digits.length-1;
        while(i>=0){
            if(digits[i]+carry<10){
            arr.add(digits[i]+carry);
            carry =0;
            }

            else {
            arr.add(0);
            
            }
            i--;
        }
         
        if(carry==1)
        arr.add(1);
        int[] arrAns = new int[arr.size()]; 
        int k=0;
        int j = arr.size()-1;
        while(k < arr.size()){
            arrAns[k++]=arr.get(j--);
        }

        return arrAns;
    }
}