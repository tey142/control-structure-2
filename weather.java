public class weather{
    public static void main(String[] args){
        boolean hot=false;
        boolean sunny=true;
        if(sunny){
            if(hot){
                System.out.println("use a hat and shortsleeves");
            }
            else{
                System.out.println("wear a hat");
            }
        }
        else{
            System.out.println("bring an umbrella just in case");
        }
    }
}