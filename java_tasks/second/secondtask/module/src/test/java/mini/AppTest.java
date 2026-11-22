package mini;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    @Test
    void shouldAnswerZero(){
            double[] testmas = new double[]{0,1,2,3,4,5,6,8,9};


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

    public void shouldAnswerWithTrue() {
        assertTrue(true);
    }
}
