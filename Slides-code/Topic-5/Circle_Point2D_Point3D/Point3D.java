/**
 * A point in space: a Point2D with a third coordinate.
 */
public class Point3D extends Point2D
{
    /**
     * The z coordinate. x and y are inherited from Point2D, where they are
     * private, so this class reads them with getX() and getY().
     */
    private int z;

    /** Creates the point (0, 0, 0). */
    public Point3D()
    {
        super();   // the superclass sets x and y to 0
        z = 0;
    }

    /**
     * Creates the point (x, y, z).
     *
     * @param x the x coordinate
     * @param y the y coordinate
     * @param z the z coordinate
     */
    public Point3D(int x, int y, int z)
    {
        super(x, y);   // the superclass initialises x and y
        this.z = z;
    }

    /**
     * Copy constructor: creates a point equal to other. If other is null,
     * the point stays at (0, 0, 0).
     *
     * @param other the point to copy
     */
    public Point3D(Point3D other)
    {
        super(other);
        if (other != null)
            this.z = other.z;
    }

    /**
     * Returns the z coordinate.
     *
     * @return the z coordinate
     */
    public int getZ()
    {
        return z;
    }

    /**
     * Changes the z coordinate.
     *
     * @param z the new z coordinate
     */
    public void setZ(int z)
    {
        this.z = z;
    }

    /**
     * Calculates the distance to the origin.
     *
     * @return the distance from the point to (0, 0, 0)
     */
    public double norm()
    {
        int x = getX();
        int y = getY();
        int sum = x * x + y * y + z * z;
        return Math.sqrt(sum);
    }

    /**
     * Two points in space are equal when they have the same three
     * coordinates.
     *
     * @param obj the object to compare with
     * @return true if obj is a point in space with the same coordinates
     */
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
            // The same object: it is equal to itself.
            return true;
        if (!(obj instanceof Point3D))
            // null, or an object of another class.
            return false;
        Point3D other = (Point3D) obj;
        // x and y are private in Point2D: its equals compares them.
        return super.equals(other) && z == other.z;
    }

    /**
     * Returns the coordinates, for example "(1, 2, 2)".
     *
     * @return the text that represents the point
     */
    @Override
    public String toString()
    {
        return String.format("(%d, %d, %d)", getX(), getY(), z);
    }
}
