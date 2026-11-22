package mini;
import java.util.Random;

/**
* @author Батуев Цырен, АПК-25
*/
public class ArrayModule {
    /// метод возвращает массив, принимает массив, заполняет массив случайными значениями от -9999 до 9999
    public static double[] randMas(double[] mas){

        final int MAX =  9999; // максимальная граница
        final int MIN = -9999; // минимальная граница

        Random ran = new Random();
        mas = new double[mas.length];
        for (int i = 0; i < mas.length; i ++) mas[i] = MIN + ran.nextDouble() * (MAX - MIN) ;

        return mas;
    }

    /// метод принмиает double массив, возвращает действительное число, вычисляет значение по формуле:
    /// sqrt( abs(a1 * a2 * a3 * ... * an) )
    public static double productMas(double[] mas){

        double product = 1;
        for (int i = 0; i < mas.length; i++) product *= mas[i];
        product = Math.sqrt(Math.abs(product));

        return product;

    }
}
