import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner tec = new Scanner(System.in);

        System.out.println("-----Escolha a opção-----");
        System.out.println("1- capuccino");
        System.out.println("2- café com leite");
        System.out.println("3- expresso");
        System.out.println("4- café forte");
        System.out.println("5- cancelar");
        System.out.println("-------------------------");
        int option = tec.nextInt();

        switch(option) {
            case 1:
                Cafeteira capuccino = new Cafeteira();
                
                break;
        
            default:
                break;
        }


        tec.close();
    }
}
