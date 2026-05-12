import java.util.Scanner;
public class Principal {
    static void main() {

        int opcion;
        double num1, num2;

        Scanner sc = new Scanner(System.in);

        Metodos o = new Metodos();

        System.out.println("ingresa tu primer numero ");
        num1 = sc.nextDouble();

        System.out.println("ingresa tu segundo numero ");
        num2 = sc.nextDouble();

        o.num1 = num1;
        o.num2 = num2;

        System.out.println("---menu---");
        System.out.println("1.sumar");
        System.out.println("2.restar");
        System.out.println("3.dividir");
        System.out.println("4.multiplicar");
        System.out.println("------");
        System.out.println("que desea hacer? ");

        opcion=sc.nextInt();

        switch (opcion){
            case 1:
                o.sumar();
                break;
            case 2:
                o.restar();
                break;
            case 3:
                o.dividir();
                break;
            case 4:
                o.multiplicar();
                break;
        }

    }
}