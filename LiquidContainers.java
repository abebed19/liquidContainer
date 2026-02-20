
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int first = 0;
        int second = 0;
        


        while (true) {
             
            System.out.println("First: "+ first +"/100");
            System.out.println("Second: "+ second +"/100");      
            System.out.print("> ");

            String input = scan.nextLine();       
            if (input.equals("quit")) {
                break;
            }
            //here am reading input and type of commmand from the user
            String[] commandAndAmmount = input.split(" ");
            int ammount = Integer.valueOf(commandAndAmmount[1]);
            
            if(ammount > 0){ // ammount to move or add must be positive or do nothing
       
            switch(commandAndAmmount[0]){
                case "add":
                    if(first + ammount > 100)
                        first = 100;
                    else 
                        first = first + ammount;
                    break;
                case "move":
                    int toBeMoved = 0;
                    //removing from first container
                    if (first == 0){
                        toBeMoved = 0;
                    }
                    else if( ammount >= 100 ){
                        toBeMoved = first;
                        first = 0;
                    }else if( ammount >= first){
                        toBeMoved = first;
                        first = 0;
                    }else{
                        first = first - ammount;
                        toBeMoved = ammount;
                    }
                    //adding to second container
                    if(second + toBeMoved > 100)
                        second = 100;
                    else 
                        second = second + toBeMoved;
                    break;
                case "remove":
                    if(second - ammount < 0)
                        second = 0;
                    else 
                        second = second - ammount;
                    break;
                default:
                    break;
            }
            
           }
        }
    }

}
