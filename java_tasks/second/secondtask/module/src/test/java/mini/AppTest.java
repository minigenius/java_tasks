package mini;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Здесь используется фреймворк Junit для написания тестов
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    @Test // все тесты помечаются @Test, один тест - один метод, название по шаблону shouldAnswerX
    void shouldAnswerZero(){
            // подготовка данных
            double[] testmas = new double[]{0,1,2,3,4,5,6,8,9};

            // сравниваем числа с плавающей точкой, поэтому сравниваем с некоторой точностью
            // junit 5, есть перегруженный метод для double assertEquals(double Expected, double Actual, double delta)
            // первый аргумент истинное ожидаемое значение, второй возвращаемое с метода значение, третий - допустимая погрешность(точность))
            assertEquals(0.0, ArrayModule.productMas(testmas), 0.0001);
    }

    @Test
    public void shouldAnswer1904_94(){

        double[] testmas = new double[]{1,2,3,4,5,6,7,8,9,10};

        assertEquals(1904.940943966, ArrayModule.productMas(testmas), 0.00001);

    }


    @Test
    public void secondShouldAnswer1904_94(){

        double[] testmas = new double[]{-1,2,-3,4,-5,6,-7,8,-9,10};

        assertEquals(1904.940943966, ArrayModule.productMas(testmas), 0.00001);

    }


    @Test
    public void shouldAnswer214_66252583(){

        double[] testmas = new double[]{-2,4,6,8,10,12};

        assertEquals(214.6625258, ArrayModule.productMas(testmas), 0.0000001);

    }


}
