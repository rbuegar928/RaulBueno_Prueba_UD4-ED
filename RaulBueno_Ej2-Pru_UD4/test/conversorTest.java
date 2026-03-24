
import static junit.framework.Assert.assertEquals;
import org.junit.Test;
import raulbueno_ej2.pru_ud4.conversor;

/** 
 * En primer lugar he añadido los imports para todo aquello lo cual daba error
 * pre-ejecucuión, con tan solo poner el código y después he quitado todas las 
 * llamadas a fail:  fail("The test case is a prototype.");
 * /
 * 
/**
 * @author Raúl Bueno
 */
public class conversorTest {
    
    public conversorTest() {
    }
    /**
     * Test of main method, of class conversor.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] argumentos = null;
        conversor.main(argumentos);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of celsiusAFahrenheit method, of class conversor.
     */
    @Test
    public void testCelsiusAFahrenheit() {
        System.out.println("celsiusAFahrenheit");
        float celsius = 0.0f;
        float expResult = 32.0f;
        float result = conversor.celsiusAFahrenheit(celsius);
        assertEquals(expResult, result, 0.0);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of fahrenheitACelsius method, of class conversor.
     */
    @Test
    public void testFahrenheitACelsius() {
        System.out.println("fahrenheitACelsius");
        float fahrenheit = 0.0f;
        float expResult = -17.777779f;
        float result = conversor.fahrenheitACelsius(fahrenheit);
        assertEquals(expResult, result, 0.0);
        // TODO review the generated test code and remove the default call to fail.
    }
    
}