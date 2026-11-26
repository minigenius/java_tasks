package mini;
import java.util.Scanner;
import mini.ArrayModule;
/**
 *      Автор: Батуев Цырен
 *     Задача: Даны натуральное число n, действительные числа a1,..., an. Вычислить:
                                                            sqrt( abs(a1 * a2 * a3 ... * an) )
 */
public class Masfor {
    public static void main(String[] args) {
        // args режим
        if (args.length > 0) {
            // Вызов помощи
            if (args[0].equals("help") || args[0].equals("--help" )) {
                System.out.println("Usage: Masfor.exe number [options] " );
                System.out.println("number - length of array, programm counts a formula a[n]: sqrt( abs(a1 * a2 * a3 ... * an) ) " );
                System.out.println("Options: %n -r           fills array with a random value [ -9999 ; 9999 ]" );
                System.exit(0);
                return;
            }
            // если второй аргумент -r, программа вводит рандомные числа в массив
            if (args[1].equals("-r")) {

                // размер массива
                int n = 0;

                // валидация введенного числа
                try {
                    n = Integer.parseInt(args[0]);
                } catch (NumberFormatException e) {
                    System.out.println(args[0] + " не целое число");
                    System.exit(1);
                }


                if (n <= 0){
                    System.out.println("Число должно быть положительным");
                    System.exit(1);
                    return;
                }
                //если программа дошла до этого момента, n - intовое число + положительное
                double[] mas = new double[n];

                mas = ArrayModule.randMas(mas);
                double productAnswer = ArrayModule.productMas(mas);


                System.out.printf("Произведение всех элементов массива: %f", productAnswer);
                System.exit(0);
                return;
            }

           }

           Scanner sc = new Scanner(System.in);
           System.out.print("Введите целое число больше нуля: ");
           int n = sc.nextInt();
           double mas[] = new double[n];
           for (int i = 0; i < n; i ++) {
               System.out.printf("Введите действительное число №%d: ", i);
               mas[i] = sc.nextDouble();
           }
           sc.close();

           double productAnswer = ArrayModule.productMas(mas);

           System.out.printf("Произведение всех элементов массива: %f", productAnswer);
           System.exit(0);
           return;

    }
}
