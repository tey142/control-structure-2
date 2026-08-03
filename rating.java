import java.util.Scanner;
public class rating{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your rating as an integer from 1-10 of the following movies/series where 1 is the worst and 10 is the best:");
        System.out.println(" ");
        System.out.println("Star wars:");
        int sw=sc.nextInt();
        if(sw>=1&&sw<=3){
            System.out.println("bad movie");
        }
        else if(sw>=4&&sw<=7){
            System.out.println("average movie");
        }
        else if(sw>=8&&sw<=10){
            System.out.println("good movie");
        }
        else{
            System.out.println("the rating you have entered is invalid. try running the program again with a valid input.");
        }
        System.out.println(" ");
        System.out.println("Avatar:");
        int a=sc.nextInt();
        if(a>=1&&a<=3){
            System.out.println("bad movie");
        }
        else if(a>=4&&a<=7){
            System.out.println("average movie");
        }
        else if(a>=8&&a<=10){
            System.out.println("good movie");
        }
        else{
            System.out.println("the rating you have entered is invalid. run the program again with a valid input.");
        }
        System.out.println(" ");
        System.out.println("extraordinary attorney woo");
        int eaw=sc.nextInt();
        if(eaw>=1&&eaw<=3){
            System.out.println("bad movie");
        }
        else if(eaw>=4&&eaw<=7){
            System.out.println("average movie");
        }
        else if(eaw>=8&&eaw<=10){
            System.out.println("good movie");
        }
        else{
            System.out.println("the rating you have entered is invalid. run the program again with a valid input.");
        }
        System.out.println(" ");
        System.out.println("please enter your own movie to rate:");
        sc.nextLine();
        String m=sc.nextLine();
        System.out.println(" ");
        System.out.println("enter your rating of "+m+":");
        int r=sc.nextInt();
        if(r>=1&&r<=3){
            System.out.println("bad movie");
        }
        else if(r>=4&&r<=7){
            System.out.println("average movie");
        }
        else if(r>=8&&r<=10){
            System.out.println("good movie");
        }
        else{
            System.out.println("the rating you have entered is invalid. run the program again with a valid input.");
        }
        System.out.println(" ");
        System.out.println("~~~~overview~~~~");
        System.out.println(" ");
        System.out.println("you rated starwars: "+sw);
        System.out.println("you rated avatar: "+a);
        System.out.println("you rated extraordinary attorney woo: "+eaw);
        System.out.println("you rated "+m+" :"+r);
    }
}