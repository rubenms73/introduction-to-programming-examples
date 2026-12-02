/**
 * A patient with a name, weight, height and membership number.
 * Weight is in kilograms and height in metres; zero means unknown.
 */
public class Patient
{
    /** The first name. */
    private String firstName;

    /** The last name. */
    private String lastName;

    /** The weight in kilograms; zero means unknown. */
    private double weight;

    /** The height in metres; zero means unknown. */
    private double height;

    /** The membership number. */
    private String memberNumber;

    /** Creates a patient whose data are unknown. */
    public Patient()
    {
        firstName = "";
        lastName = "";
        weight = 0;
        height = 0;
        memberNumber = "";
    }

    /**
     * Creates a patient with the given data. A null text keeps the empty
     * default, and a negative weight or height stays unknown (zero).
     *
     * @param firstName the first name
     * @param lastName the last name
     * @param weight the weight in kilograms
     * @param height the height in metres
     * @param memberNumber the membership number
     */
    public Patient(String firstName, String lastName,
            double weight, double height,
            String memberNumber)
    {
        this();
        if (firstName != null)
            this.firstName = firstName;
        if (lastName != null)
            this.lastName = lastName;
        setWeight(weight);   // the setters filter the values
        setHeight(height);
        if (memberNumber != null)
            this.memberNumber = memberNumber;
    }

    /**
     * Copy constructor: creates a patient equal to other. If other is null,
     * the result is the patient whose data are unknown.
     *
     * @param other the patient to copy
     */
    public Patient(Patient other)
    {
        this();
        if (other != null)
        {
            firstName = other.firstName;
            lastName = other.lastName;
            weight = other.weight;
            height = other.height;
            memberNumber = other.memberNumber;
        }
    }

    /**
     * Returns the first name.
     *
     * @return the first name
     */
    public String getFirstName()
    {
        return firstName;
    }

    /**
     * Returns the last name.
     *
     * @return the last name
     */
    public String getLastName()
    {
        return lastName;
    }

    /**
     * Returns the weight.
     *
     * @return the weight in kilograms, or zero if it is unknown
     */
    public double getWeight()
    {
        return weight;
    }

    /**
     * Returns the height.
     *
     * @return the height in metres, or zero if it is unknown
     */
    public double getHeight()
    {
        return height;
    }

    /**
     * Returns the membership number.
     *
     * @return the membership number
     */
    public String getMemberNumber()
    {
        return memberNumber;
    }

    /**
     * Changes the weight. Negative values are ignored.
     *
     * @param weight the new weight in kilograms
     */
    public void setWeight(double weight)
    {
        if (weight >= 0)
            this.weight = weight;
    }

    /**
     * Changes the height. Negative values are ignored.
     *
     * @param height the new height in metres
     */
    public void setHeight(double height)
    {
        if (height >= 0)
            this.height = height;
    }

    /**
     * Calculates the body mass index. Call it only when weight and height
     * are positive.
     *
     * @return the weight divided by the square of the height
     */
    public double bmi()
    {
        return weight / (height * height);
    }

    /**
     * Two patients are equal when they have the same membership number,
     * which identifies the patient.
     *
     * @param obj the object to compare with
     * @return true if obj is a patient with the same membership number
     */
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
            // The same object: it is equal to itself.
            return true;
        if (!(obj instanceof Patient))
            // null, or an object of another class.
            return false;
        Patient other = (Patient) obj;
        // Compare the texts, not the references.
        return memberNumber.equals(other.memberNumber);
    }

    /**
     * Returns the name and the membership number, for example
     * "Ana García (A-1024)".
     *
     * @return the text that represents the patient
     */
    @Override
    public String toString()
    {
        return String.format("%s %s (%s)",
                firstName, lastName, memberNumber);
    }
}
