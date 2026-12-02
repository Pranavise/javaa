public class AppTest {
    public static void main(String[] args){
        float a = 20.1;
        float b = 9.9;
        float sum = a+b;

        System.out.println("testing Java Application");
        System.out.println("Value of a is:"+a);
        System.out.println("Value of b is:"+b);
        System.out.println("The calculated Sum is:"+sum);

        if(sum == 30){
            System.out.println("test Passed");
        }
        else{
            throw new RuntimeException("test Failed");
        }
    }
    
}
