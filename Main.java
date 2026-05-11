import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner kb = new Scanner(System.in);
        //Don't look at this!!!
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        System.out.print("""
                         __       __
                       ,     '_'     ,
                       ,             ,
                        ',         ,'
                           '  _  '
                      Happy Mother's Day!
                       I love you mom!! :)
                      
                      Here's some digits of pi I calculated!
                      (input something for it to start)
                      >""");
        kb.nextLine();
        System.out.println("""
                
                There was a small bug where it just keeps printing 7's after a while
                so I made it exit as soon as it thought there was a 7
                """);

        double approx = 0.0;
        int goodDigits = 0;
        boolean yuh = true;
        double pi = 3.14159265358979323846264338327950288419716939937510;
        for(int i=0;i<Math.pow(2,31)-1;i++){
            if(goodDigits == 1 && yuh) {
                System.out.print(".");
                yuh = false;
            }
            approx += 4*(Math.pow(-1,i))/(2*i+1);
            if(i%1000000 == 0 && ((int)(Math.pow(10,goodDigits)*approx))%10 == ((int)(Math.pow(10,goodDigits)*pi))%10) {
                if(((int)(Math.pow(10,goodDigits)*approx))%10 == 7)
                    break;
                System.out.print(((int)(Math.pow(10,goodDigits)*approx))%10);
                goodDigits++;
            }
        }

    }
}
























