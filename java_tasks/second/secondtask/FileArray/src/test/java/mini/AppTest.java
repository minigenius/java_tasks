package mini;
import mini.ArrayF;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */

    @Test
    public void shouldReturnTxtArray() throws IOException{
        double[] mas = new double[0];

        mas = ArrayF.loadArrayF("file.txt");

        double[] testmas = new double[]{ 1.9, 3, 4, 9.2, 4.2};

        assertArrayEquals(testmas, mas, 0.000001);
    }
    @Test
    public void shouldAnswerWithTrue() {
        assertTrue(true);
    }
}
