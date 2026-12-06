import java.util.Scanner;
class grade{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int mark = sc.nextInt();

        if(mark >= 50){
            System.out.println("Pass");
        }
        else{
            System.out.println("Failed");
        }
        sc.close();
    }
}
