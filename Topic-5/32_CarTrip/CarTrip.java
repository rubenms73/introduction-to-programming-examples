/**
 * A car trip with its distance, the fuel used and the price of the fuel.
 * Invalid values are ignored: the constructors keep the default ones
 * and the setters keep the previous ones.
 */
public class CarTrip
{
    /** The distance travelled, in kilometres. */
    private double kilometres;

    /** The fuel used, in litres. */
    private double litres;

    /** The price of the fuel, in euros per litre. */
    private double fuelCostPerLitre;

    /** Creates the default trip: 0 km, 0 litres and a price of 0. */
    public CarTrip()
    {
        kilometres = 0;
        litres = 0;
        fuelCostPerLitre = 0;
    }

    /**
     * Creates a trip.
     *
     * @param kilometres the distance; if it is negative, the default is kept
     * @param litres the fuel used; if it is negative, the default is kept
     * @param fuelCostPerLitre the price of the fuel; if it is negative, the default is kept
     */
    public CarTrip(double kilometres, double litres, double fuelCostPerLitre)
    {
        this();
        setKilometres(kilometres);
        setLitres(litres);
        setFuelCostPerLitre(fuelCostPerLitre);
    }

    /**
     * Copy constructor: creates a trip equal to other. If other is
     * null, the result is the default trip.
     *
     * @param other the trip to copy
     */
    public CarTrip(CarTrip other)
    {
        this();
        if (other != null)
        {
            kilometres = other.kilometres;
            litres = other.litres;
            fuelCostPerLitre = other.fuelCostPerLitre;
        }
    }

    /**
     * Returns the distance.
     *
     * @return the distance in kilometres
     */
    public double getKilometres()
    {
        return kilometres;
    }

    /**
     * Changes the distance. A negative value is ignored.
     *
     * @param kilometres the new distance
     */
    public void setKilometres(double kilometres)
    {
        if (kilometres >= 0)
            this.kilometres = kilometres;
    }

    /**
     * Returns the fuel used.
     *
     * @return the fuel used in litres
     */
    public double getLitres()
    {
        return litres;
    }

    /**
     * Changes the fuel used. A negative value is ignored.
     *
     * @param litres the new amount of fuel
     */
    public void setLitres(double litres)
    {
        if (litres >= 0)
            this.litres = litres;
    }

    /**
     * Returns the price of the fuel.
     *
     * @return the price in euros per litre
     */
    public double getFuelCostPerLitre()
    {
        return fuelCostPerLitre;
    }

    /**
     * Changes the price of the fuel. A negative value is ignored.
     *
     * @param fuelCostPerLitre the new price
     */
    public void setFuelCostPerLitre(double fuelCostPerLitre)
    {
        if (fuelCostPerLitre >= 0)
            this.fuelCostPerLitre = fuelCostPerLitre;
    }

    /**
     * Calculates the cost of the fuel used.
     *
     * @return the cost in euros
     */
    public double totalCost()
    {
        return litres * fuelCostPerLitre;
    }

    /**
     * Calculates the fuel used every 100 km.
     *
     * @return the litres per 100 km, or 0 if the distance is 0
     */
    public double consumptionPer100Km()
    {
        if (kilometres == 0)
            return 0;
        return litres * 100.0 / kilometres;
    }

    /**
     * Calculates the cost of each kilometre.
     *
     * @return the euros per kilometre, or 0 if the distance is 0
     */
    public double costPerKm()
    {
        if (kilometres == 0)
            return 0;
        return totalCost() / kilometres;
    }

    /**
     * Two trips are equal when they have the same distance, fuel and
     * fuel price.
     *
     * @param obj the object to compare with
     * @return true if obj is a trip with the same values
     */
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
            // The same object: it is equal to itself.
            return true;
        if (!(obj instanceof CarTrip))
            // null, or an object of another class.
            return false;
        CarTrip other = (CarTrip) obj;
        return kilometres == other.kilometres && litres == other.litres
                && fuelCostPerLitre == other.fuelCostPerLitre;
    }

    /**
     * Returns the data of the trip.
     *
     * @return the text that represents the trip
     */
    @Override
    public String toString()
    {
        return String.format("%s km, %s litres, %s euro/litre",
                kilometres, litres, fuelCostPerLitre);
    }
}
