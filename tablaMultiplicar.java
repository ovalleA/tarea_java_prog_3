import java.util.Scanner;

public class tablaMultiplicar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite el numero que desea ver la tabla: ");
        int num = input.nextInt();

        for (int i = 1; i < 11; i++) {
            int operation = num * i;
            System.out.println(num + "*" + i + "=" + operation);
        }
    }
}
