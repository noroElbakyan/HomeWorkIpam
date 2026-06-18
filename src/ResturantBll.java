import java.util.Scanner;

public class ResturantBll {
    Scanner sc = new Scanner(System.in);

    int amount;
    int friends;
    int eachFriends;
    String errorMessage;


    void validator(int am ,int fr){
        if(am<=0||fr<=0){
            errorMessage="Enter the correct number";

        }

    }
    void calculator(){
        amount = sc.nextInt();
        friends= sc.nextInt();
        validator(amount,friends);
        if (errorMessage==null){
            amount+=(amount*10)/100;

        }else {
            System.out.println(errorMessage);
            return;
        }
        eachFriends=amount/friends;
        System.out.println("From each "+eachFriends);
    }
}
