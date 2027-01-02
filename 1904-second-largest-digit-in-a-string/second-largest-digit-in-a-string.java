// class Solution {
//     public int secondHighest(String s) {
//         // first nan first largrsest ans second largerst ku -1 nu assume pandren question la num illana -1 print pann aoslllli irukanga ;;
//         int fl = -1;
//         int sl = -1;

//         //ipo enna panna poren ella thium chacter ahh store panna poren;
//         for (int i = 0; i < s.length(); i++) {

//             char ch = s.charAt(i);

//             if (Character.isDigit(ch)) {
//                 int num = ch - '0';

//                 if (num > fl) {
//                     sl = fl;
//                     fl = num;
//                 } else if (num > sl && num != fl) {
//                     sl = num;
//                 }
//             }
//         }

//         return sl;

//     }
// }



class Solution {
     public int secondHighest(String s) {

        int fl=Integer.MIN_VALUE;
        int sl=Integer.MIN_VALUE;


        for(int i=0;i<s.length();i++){
            int num=(int)s.charAt(i);

            if(num >=48 && num<=57){
                num=num-48;
                if(num>fl){
                    sl=fl;
                    fl=num;
                }
                else if(num>sl && num!=fl){
                    sl=num;
                }
                
            }
        }
        if(sl == Integer.MIN_VALUE) return -1;
        return sl;
     }
}