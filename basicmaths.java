// public class basicmaths {
//     void main(int num){
// // agar mere num = 0,to me ruk jaungi
// // agar mere num!=0,to me processing krte rhungi

//     while(num!=0){
//         int digit=num%10;
//         System.out.println(digit);
//         // last digit remove
//         num=num/10;
//     }
//     }
//     void main(){
//         int num=53127;
//         main(num);
//     }

// }





public class basicmaths {

    int countDigit(int num) {

        int count = 0;

        while (num != 0) {

            int digit = num % 10;
            System.out.println(digit);

            count++;

            // Last digit remove
            num = num / 10;
        }

        return count;
    }

    public static void main(String[] args) {

        basicmaths obj = new basicmaths();

        int num = 53127;

        int ans = obj.countDigit(num);

        System.out.println("Total digits: " + ans);
    }
}
