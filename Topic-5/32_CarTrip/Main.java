/** Tests the CarTrip class. */
public class Main
{
    /**
     * Creates a trip and displays its costs and consumption.
     *
     * @param args not used
     */
    public static void main(String[] args)
    {
        CarTrip trip = new CarTrip(200, 12, 1.50);
        System.out.println(trip);
        System.out.println("Equal to the same trip: "
                + trip.equals(new CarTrip(200, 12, 1.50)));
        System.out.printf("Total cost: %.2f euros\n", trip.totalCost());
        System.out.printf("Consumption: %.2f litres/100 km\n", trip.consumptionPer100Km());
        System.out.printf("Cost: %.2f euros/km\n", trip.costPerKm());

        // Default and copy constructors
        System.out.println("Default trip: " + new CarTrip());
        System.out.println("Copy equals the trip: " + new CarTrip(trip).equals(trip));
    }
}
