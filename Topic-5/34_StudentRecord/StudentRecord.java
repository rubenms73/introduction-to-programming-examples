/**
 * The record of a student with a theory mark and a lab mark.
 * Invalid values are ignored: the constructors keep the default ones
 * and the setters keep the previous ones.
 */
public class StudentRecord
{
    /** The name of the student. */
    private String name;

    /** The theory mark, from 0 to 10. */
    private double theoryMark;

    /** The lab mark, from 0 to 10. */
    private double labMark;

    /** Creates the default record: "Unknown" with both marks 0. */
    public StudentRecord()
    {
        name = "Unknown";
        theoryMark = 0;
        labMark = 0;
    }

    /**
     * Creates a record.
     *
     * @param name the name; if it is null or empty, the default is kept
     * @param theoryMark the theory mark; outside 0 to 10, the default is kept
     * @param labMark the lab mark; outside 0 to 10, the default is kept
     */
    public StudentRecord(String name, double theoryMark, double labMark)
    {
        this();
        setName(name);
        setTheoryMark(theoryMark);
        setLabMark(labMark);
    }

    /**
     * Copy constructor: creates a record equal to other. If other is
     * null, the result is the default record.
     *
     * @param other the record to copy
     */
    public StudentRecord(StudentRecord other)
    {
        this();
        if (other != null)
        {
            name = other.name;
            theoryMark = other.theoryMark;
            labMark = other.labMark;
        }
    }

    /**
     * Returns the name.
     *
     * @return the name of the student
     */
    public String getName()
    {
        return name;
    }

    /**
     * Changes the name. A null or empty name is ignored.
     *
     * @param name the new name
     */
    public void setName(String name)
    {
        if (name != null && name.length() > 0)
            this.name = name;
    }

    /**
     * Returns the theory mark.
     *
     * @return the theory mark
     */
    public double getTheoryMark()
    {
        return theoryMark;
    }

    /**
     * Changes the theory mark. Values outside [0, 10] are ignored.
     *
     * @param theoryMark the new mark
     */
    public void setTheoryMark(double theoryMark)
    {
        if (theoryMark >= 0 && theoryMark <= 10)
            this.theoryMark = theoryMark;
    }

    /**
     * Returns the lab mark.
     *
     * @return the lab mark
     */
    public double getLabMark()
    {
        return labMark;
    }

    /**
     * Changes the lab mark. Values outside [0, 10] are ignored.
     *
     * @param labMark the new mark
     */
    public void setLabMark(double labMark)
    {
        if (labMark >= 0 && labMark <= 10)
            this.labMark = labMark;
    }

    /**
     * Calculates the final mark: 60% theory and 40% lab.
     *
     * @return the final mark
     */
    public double finalMark()
    {
        // Same as 0.6 * theory + 0.4 * lab, but without rounding errors such as 7.199999999999999.
        return (6 * theoryMark + 4 * labMark) / 10;
    }

    /**
     * Decides whether the student has passed: at least 4 in each part and
     * at least 5 in the final mark.
     *
     * @return true if the student has passed, false otherwise
     */
    public boolean hasPassed()
    {
        return theoryMark >= 4.0 && labMark >= 4.0 && finalMark() >= 5.0;
    }

    /**
     * Returns the name, the final mark and the result, for example
     * "Alex: 7.4 (PASS)".
     *
     * @return the report of the student
     */
    public String report()
    {
        String result = hasPassed() ? "PASS" : "FAIL";
        return String.format("%s: %s (%s)", name, finalMark(), result);
    }

    /**
     * Two records are equal when they have the same name and marks.
     *
     * @param obj the object to compare with
     * @return true if obj is a record with the same name and marks
     */
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
            // The same object: it is equal to itself.
            return true;
        if (!(obj instanceof StudentRecord))
            // null, or an object of another class.
            return false;
        StudentRecord other = (StudentRecord) obj;
        if (theoryMark != other.theoryMark || labMark != other.labMark)
            return false;
        if (name == null)
            // No name: equal only if the other one has no name either.
            return other.name == null;
        else
            // Compare the texts, not the references.
            return name.equals(other.name);
    }

    /**
     * Returns the same text as report().
     *
     * @return the text that represents the record
     */
    @Override
    public String toString()
    {
        return report();
    }
}
