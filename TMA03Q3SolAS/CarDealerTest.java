

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class CarDealerTest.
 *
 * @author  (Andriele Sales)
 * @version (06/05/2026)
 */
public class CarDealerTest
{
    private CarDealer carDeale1;

    /**
     * Default constructor for test class CarDealerTest
     */
    public CarDealerTest()
    {
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
        carDeale1 = new CarDealer("CarSales");
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }

    @Test
    public void removeCar()
    {
        carDeale1.populate();
        assertEquals(true, carDeale1.removeCar("LD15LJY"));
    }

    @Test
    public void changeIsSold()
    {
        carDeale1.populate();
        assertEquals(true, carDeale1.changeIsSold("OY18ASO", true));
    }

    @Test
    public void totalYear()
    {
        carDeale1.populate();
        assertEquals(1, carDeale1.totalYear(2021));
    }
}



