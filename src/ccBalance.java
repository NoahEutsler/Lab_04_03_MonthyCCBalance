public class ccBalance {
    void main(){
        double rate = 1.17;
        double ccBalance = 5000;
        System.out.println("Your initial balance is " + ccBalance + ".");
        ccBalance = ccBalance * rate;
        System.out.println("Your balance after one month is " + ccBalance + ".");
        ccBalance = ccBalance * rate;
        System.out.println("Your balance after two months is " + ccBalance + ".");

    }
}
