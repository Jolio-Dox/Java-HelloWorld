import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Digite o numero:");
        System.out.println("1 - Hello World");
        System.out.println("2 - Hello World com Array");
        System.out.println("3 - Hello World com Array Aumentando ");
        Scanner numb = new Scanner(System.in);
        int number = numb.nextInt();
        switch(number){
            case 1:
                String spaceH = "Hello World";
                for (int i = 0; i < spaceH.length(); i++){
                    System.out.println(spaceH.charAt(i) + "\n");

                }
                break;
                
            
            case 2:
                String[] array = {"H", "E", "L", "L", "O", "W", "O", "R", "L", "D"};
                String nameHello = array[0];
                for (int i = 0; i < array.length; i++){
                    nameHello = array[i];
                    System.out.println(nameHello + " \n");
                }
                break;
            case 3:// Hello World com Array Aumentando
                String[] array3 = {"H", "E", "L", "L", "O", "W", "O", "R", "L", "D"};
                String nameHello3 = array3[0];
                for (int i = 0; i < array3.length; i++){
                    nameHello3 += array3[i];
                    System.out.println(nameHello3 + " \n");
                }
                break;
            default:
                    System.out.println("Numero invalido");
        }
        
    }
}
