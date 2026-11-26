import java.util.HashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.io.FileWriter;
import java.util.Collections;
import java.io.IOException;
import java.util.List;

/**
 * Write a description of class CarDealer here.
 *
 * @author (Andriele Sales)
 * @version (05/05/2026)
 */
public class CarDealer
{
    // A field that will store the cars available within a car dealer shop.
    private HashMap <String, Car> cars;
    // A field that stores the car dealer’s name.
    private String organisationName;

    /**
     * Create a new car dealer with an empty Map and the organisation's name.
     */
    public CarDealer(String name)
    {
        cars = new HashMap<>();
        organisationName = name;
    }

    /**
     * Return a the oranisation's name.
     * @return organisationName The organisation's name.
     * 
     * Q4a
     */
    public String getOrganisationName()
    {
        return organisationName;
    }

    /**
     * Return a string describing all the cars in this dealership.
     * 
     * Q4a
     */
    @Override
    public String toString()
    {
        return cars.toString();
    }

    /**
     * Creates a new car and puts it in the map using the provided key.
     * @param key The key to be added to cars.
     * @return true if the entry was already in use, false otherwise.
     * 
     * Q4b(i)
     */
    public boolean addCar(String key, String model, int year)
    {
        Car car = new Car(key, model, year);

        if (!(cars.containsKey(key))) {
            cars.put(key, car);
            return false; //car was not already in the Map.
        }

        return true; //car was already in the Map.
    }

    /**
     * Clears all the entries from the map
     * 
     * Q4b(ii)
     */
    public void clear()
    {
        for (String key : cars.keySet()) {
            cars.remove(key);
        }
    }

    /**
     * Clear the map and populate with entries' examples.
     * 
     * Q4b(iii)
     */
    public void populate()
    {
        clear();
        addCar("FL19OKF", "Audi A6", 2019);
        addCar("WG11FCJ", "Volkswagen Polo", 2011);
        addCar("LD15LJY", "Vauxhall Corsa", 2015);
        addCar("OY18ASO", "BMW 5 series", 2018);
        addCar("YP21LKE", "Mercedez E-class", 2021 );
    }

    /**
     * Removes a car from the map using the provided key.
     * @param key The key to be removed.
     * @return true if the entry was succesfully removed, false otherwise.
     * 
     * Q4b(iv)
     */
    public boolean removeCar(String key)
    {
        if (cars.containsKey(key)) {
            cars.remove(key);
            return true; //entry found
        }

        return false; //entry not found
    }

    /**
     * Change a car state's to whether it is sold or not.
     * @param key The key from where the value will be changed.
     * @param isSold If a car has been sold or not.
     * @return false if the field was not found or could not be changed.
     * true otherwise.
     * 
     * Q4b(v)
     */
    public boolean changeIsSold(String key, boolean isSold)
    {
        if (cars.containsKey(key)) {
            cars.get(key).setIsSold(isSold);
            return true; //succesfully changed
        }

        return false; //not found nor changed
    }

    /**
     * Return the number of cars from the given year.
     * @param year The year  of car to be counted.
     * @return count The number of cars from the given year.
     * @throws IllegalArgumentException if the year is invalid.
     * 
     * Q4b(vi)
     */
    public int  totalYear(int year)
    {
        if (year < 1960 && year >= 2026) {
            throw new IllegalArgumentException("Invalid year");
        }

        else {
            int count = 0;

            for (String key : cars.keySet()) {

                if (cars.get(key).getYear() == year) {
                    count++;
                }
            }

            return count;
        }
    }

    /**
     * Display information about the car's objects within a given map.
     * @param map The map  of cars to be displayed.
     * 
     * Q4b(vii)
     */
    public void display(HashMap<String, Car> map) 
    {
        System.out.println(String.format("%-20s  %-20s  %-10s %-5s \n",
                "Car registration", "Model", "Year", "Sold"));

        for (String key : map.keySet()) {
            System.out.println(String.format("%-20s  %-20s  %-10d %-10s\n", map.get(key).getRegistrationNumber(), 
                    map.get(key).getModel(), map.get(key).getYear(), map.get(key).getIsSold()));
        }
    }

    /**
     * A helper method that populates a new map and returns its reference.
     * @return test The test HashMap.
     */
    public HashMap<String, Car> createHashMap()
    {
        HashMap<String, Car> test = new HashMap<>();

        Car car = new Car("FL19OKF", "Audi A6", 2019);
        Car car1 = new Car("WG11FCJ", "Volkswagen Polo", 2011);
        Car car2 = new Car("LD15LJY", "Vauxhall Corsa", 2015);
        Car car3 = new Car("OY18ASO", "BMW 5 series", 2018);
        Car car4 = new Car("YP21LKE", "Mercedez E-Class", 2021 );

        test.put("1", car);
        test.put("2", car1);
        test.put("3", car2);
        test.put("4", car3);

        return test;
    }

    /**
     * Display information about the cars from a given year included.
     * @param year The year from which to display cars.
     * 
     * Q4b(viii)
     */
    public void displayCarsFrom(int year) 
    {
        System.out.println(String.format("%-20s  %-20s  %-10s %-5s \n",
                "Car registration", "Model", "Year", "Sold"));
        ArrayList<Car> carSearch = new ArrayList<>();

        for (String key : cars.keySet()) {

            if (cars.get(key).getYear() >= year) {
                carSearch.add(cars.get(key));
            }
        }

        Iterator<Car> it = carSearch.iterator();

        while (it.hasNext()) {
            Car c = it.next();
            System.out.println(String.format("%-20s  %-20s  %-10d %-10s\n", 
                    c.getRegistrationNumber(), c.getModel(), c.getYear(), c.getIsSold()));
        }
    }

    /**
     * Create a file with one line per object within the given map.
     * @param filename The file to write.
     * @param map The map used to create the file.
     * @return true if successful, false otherwise.
     * 
     * Q4c
     */
    public boolean writeCSVFile(String filename, HashMap<String, Car> map) throws java.io.IOException
    {
        boolean success = false;

        try(FileWriter writer = new FileWriter(filename)) {
            List<Car> sortedList = new ArrayList<>();

            for (String key : map.keySet()) {
                sortedList.add(map.get(key));
            }

            Collections.sort(sortedList);
            Iterator<Car> it = sortedList.iterator();

            while (it.hasNext()) {
                Car c = it.next();
                writer.write(c.getRegistrationNumber() + "," + c.getModel() 
                +  "," + c.getYear() +  "," + c.getIsSold());
                writer.write('\n');
            }

            success = true;  
        }
        catch (IOException e) {
            System.err.println("There was a problem writing to " + filename);
        }

        return success;
    }

}