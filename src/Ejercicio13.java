import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            int auxneg = 0,auxpos = 0;
            System.out.println("Introduce una lista de 10 numeros: ");
            for (int i = 0; i < 10; i++) {
                int num = sc.nextInt();
                if (num < 0) {
                    auxneg++;
                }else{
                    auxpos++;
                }
            }   System.out.printf("La cantidad de nº positivos es %d \n",auxpos);
            System.out.printf("La cantidad de nº negativos es %d",auxneg);
        }
    }
}
