public class basicmaths {
    void main(int num){
// agar mere num = 0,to me ruk jaungi
// agar mere num!=0,to me processing krte rhungi

    while(num!=0){
        int digit=num%10;
        System.out.println(digit);
        // last digit remove
        num=num/10;
    }

    }
    void main(){
        int num=53127;
        main(num);
    }

}
