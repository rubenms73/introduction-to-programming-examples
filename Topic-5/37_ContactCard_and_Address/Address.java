/**
 * A postal address.
 * Invalid values are ignored: the constructors keep the default ones
 * and the setters keep the previous ones.
 */
public class Address
{
    /** The street and number. */
    private String street;

    /** The city. */
    private String city;

    /** The postal code. */
    private String postalCode;

    /** Creates the default address: "Unknown" street, city and postal code. */
    public Address()
    {
        street = "Unknown";
        city = "Unknown";
        postalCode = "Unknown";
    }

    /**
     * Creates an address.
     *
     * @param street the street; if it is null or empty, the default is kept
     * @param city the city; if it is null or empty, the default is kept
     * @param postalCode the postal code; if it is null or empty, the default is kept
     */
    public Address(String street, String city, String postalCode)
    {
        this();
        setStreet(street);
        setCity(city);
        setPostalCode(postalCode);
    }

    /**
     * Copy constructor: creates an address equal to other. If other is null,
     * the result is the default address.
     *
     * @param other the address to copy
     */
    public Address(Address other)
    {
        this();
        if (other != null)
        {
            street = other.street;
            city = other.city;
            postalCode = other.postalCode;
        }
    }

    /**
     * Returns the street.
     *
     * @return the street
     */
    public String getStreet()
    {
        return street;
    }

    /**
     * Changes the street. A null or empty value is ignored.
     *
     * @param street the new street
     */
    public void setStreet(String street)
    {
        if (street != null && street.length() > 0)
            this.street = street;
    }

    /**
     * Returns the city.
     *
     * @return the city
     */
    public String getCity()
    {
        return city;
    }

    /**
     * Changes the city. A null or empty value is ignored.
     *
     * @param city the new city
     */
    public void setCity(String city)
    {
        if (city != null && city.length() > 0)
            this.city = city;
    }

    /**
     * Returns the postal code.
     *
     * @return the postal code
     */
    public String getPostalCode()
    {
        return postalCode;
    }

    /**
     * Changes the postal code. A null or empty value is ignored.
     *
     * @param postalCode the new postal code
     */
    public void setPostalCode(String postalCode)
    {
        if (postalCode != null && postalCode.length() > 0)
            this.postalCode = postalCode;
    }

    /**
     * Two addresses are equal when they have the same postal code, street
     * and city.
     *
     * @param obj the object to compare with
     * @return true if obj is an address with the same values
     */
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
            // The same object: it is equal to itself.
            return true;
        if (!(obj instanceof Address))
            // null, or an object of another class.
            return false;
        Address other = (Address) obj;
        return sameText(postalCode, other.postalCode) && sameText(street, other.street)
                && sameText(city, other.city);
    }

    /**
     * Compares two texts that may be null, as equals does for each of the
     * three values of the address.
     *
     * @param a a text, or null
     * @param b another text, or null
     * @return true if both are null or both hold the same text
     */
    private static boolean sameText(String a, String b)
    {
        if (a == null)
            // No text: equal only if the other one has no text either.
            return b == null;
        else
            // Compare the texts, not the references.
            return a.equals(b);
    }

    /**
     * Returns the address on one line, for example
     * "1 Main Street, 33001 Oviedo".
     *
     * @return the text that represents the address
     */
    @Override
    public String toString()
    {
        return String.format("%s, %s %s", street, postalCode, city);
    }
}
