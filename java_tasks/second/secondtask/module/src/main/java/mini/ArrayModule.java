package mini;
import java.util.Random;

/**
 * Hello world!
 */
public class ArrayModule {
    public static double[] randMas(double[] mas){

        final int MAX =  9999;
        final int MIN = -9999;

        Random ran = new Random();
        mas = new double[mas.length];
        for (int i = 0; i < mas.length; i ++) mas[i] = MIN + ran.nextDouble() * (MAX - MIN) ;

        return mas;
    }

    public static double productMas(double[] mas){

        double product = 1;
        for (int i = 0; i < mas.length; i++) product *= mas[i];
        product = Math.sqrt(Math.abs(product));

        return product;

    }
}
