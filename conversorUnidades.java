import java.util.Scanner;

public class conversorUnidades {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Este es un programa que se especializa en convertir unidades de temperatura");
        System.out.println("Que convercion desea hacer? ");

        String text = input.nextLine();
        if (text.equals("farenheit")) {

            System.out.println("Cuantos grados celcius tiene: ");
            double amout = input.nextDouble();

            double f = amout * 1.8 + 32;
            System.out.println("los " + amout + "grados celcius llevados a farenheit equivalen a " + f);

        }else if (text.equals("celcius")) {
            System.out.println("Cuantos grados farenheit tiene: ");
            double amout = input.nextDouble();

            double c = (amout - 32) / 1.8;
            System.out.println("los " + amout + " grados celcius llevados a farenheit equivalen a " + c);
        } else {
            System.out.println("introduzca una unidad valida para el programa");
        }

    }
}
