import java.util.Objects;
/**
 * The Car class decribes a car's properties such as registration number,
 * model, manufacturing year and if it is sold.
 *
 * @author (Andriele Sales)
 * @version (05/05/2026)
 */
public class Car implements Comparable<Car>
{
    // A field that stores the car’s unique registration number. Q3c (i)
    private String registrationNumber;
    // A field that stores the car model name. Q3c (i)
    private String model;  
    // A field that stores the car year of manufacturing. Q3c (i)
    private int year;
    // A field that checks whether the car has been sold. Q3c (i)
    private boolean isSold;

    /**
     * Create a new car with given registration plate with default
     * model and year.
     * 
     * Q3c (i)
     */
    public Car(String plate, String aModel, int aYear)
    {
        registrationNumber = plate;
        model = aModel ;
        year = aYear;
        isSold = false;
    }

    /**
     * Return the car's registration number.
     * @return The car's registrationNumber
     * 
     * Q3c (i)
     */
    public String getRegistrationNumber()
    {
        return registrationNumber;
    }

    /**
     * Return the car's model.
     * @return The car's model
     * 
     * Q3c (i)
     */
    public String getModel()
    {
        return model;
    }

    /**
     * Return the car's manufacturing year.
     * @return The car's manufacturing year
     * 
     * Q3c (i)
     */
    public int getYear()
    {
        return year;
    }

    /**
     * Return whether a car is sold.
     * @return If the current car is already sold.
     * 
     * Q3c (i)
     */
    public boolean getIsSold()
    {
        return isSold;
    }

    /**
     * Change a car state's to whether it is sold or not.
     * 
     * Q3c (i)
     */
    public void setIsSold(boolean sold)
    {
        isSold= sold;
    }

    /**
     * Return a string describing this Car object
     * 
     * Q3c (i)
     */
    @Override
    public String toString()
    {
        String text = ("A car with registration number " + registrationNumber 
                + " of model " + model + " manufactured in " + year);
        if (isSold) {
            return text + " is sold." + "\n";
        }
        return text + " is not sold." + "\n";
    }

    /**
     * Compares if two car objects have the are equal.
     * 
     * Q3c (ii)
     */
    @Override
    public boolean equals(Object obj)
    {
        if (obj instanceof Car) {
            Car anotherCar = (Car) obj;
            return registrationNumber == anotherCar.registrationNumber;
        }
        return false;
    }

    /**
     * Return a hash code using the car's registration number.
     * @return The hashcode using registrationNumber.
     * 
     * Q3c (ii)
     */
    @Override
    public int hashCode()
    {
        return Objects.hash(registrationNumber);
    }

    /**
     * Return an integer as to whether this Car should come before or
     * after the argument car, or if it is equal to it in the ordering.
     * @return -1 if this Car comes before the argument Car, 0 if they
     * are equal, and +1 if this Car comes after the argument Car in order.
     * 
     * Q3c (ii)
     */
    @Override
    public int compareTo(Car anotherCar)
    {
        if (year < anotherCar.year) {
            return -1;
        }
        else if (year < anotherCar.year) {
            return 1;
        }
        else {
            return 0;
        }
    }
}