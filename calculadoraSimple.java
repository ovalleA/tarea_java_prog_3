import java.util.Scanner;

public class calculadoraSimple {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite un numero: ");
        int n1 = input.nextInt();

        System.out.println("Digite un segundo numero: ");
        int n2 = input.nextInt();

        input.nextLine(); // <-- Consumir el salto de línea, entender mejor esto

        System.out.println("que operacion desea realizar? ");
        System.out.println("   +  -   *   /  ");

        String operation = input.nextLine();

        switch (operation) {
            case "+" -> {
                double result = n1 + n2;
                System.out.println("el resultado es :" + result);
            }
            case "-" -> {
                double result = n1 - n2;
                System.out.println("el resultado es :" + result);
            }
            case "*" -> {
                double result = n1 * n2;
                System.out.println("el resultado es :" + result);
            }
            case "/" -> {
                double result =  (double) n2 /n1;
                System.out.println("el resultado es :" + result);
            }
            default -> System.out.println("introduzca una operacion valida");
        }
    }
}
