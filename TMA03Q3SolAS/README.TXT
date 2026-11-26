Project "CarDealer"
Author: Andriele Sales

This project is part of M250 module TMA02 from The Open University.

Date 06/05/2026

This is a very simple project simulating an organisation, in this case
a car dealer that stores car objects in a map where the key is the car's
registration number.

The methods available to use prior populate() method or addCar() method, are:

    - getOrganisationName() method that return the name of the organisation.
    - toString() describing all the cars in this dealership.
    - clear() that clears the map.
    - display(HashMap<String, Car> map) that displays all the cars within a 
    given map and its attributes.
    
Once populate() or addCar() method is executed and the map is not empty,
following methods are available:

    - removeCar(String key) method that removes a key from the map.
    - changeIsSold(String key, boolean isSold) method that can change whether
    a car has been sold or not.
    - totalYear(int year) method that return how many cars from that given year
    - displayCarsFrom(int year) method that displays all the cars from that given
    year included.

If these two methods are called prior populating the map, the method will not 
be effective.


