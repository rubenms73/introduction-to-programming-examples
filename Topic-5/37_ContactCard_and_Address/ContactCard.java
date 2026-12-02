/**
 * A contact with a name, an email and an address. The card keeps its own
 * copy of the address, so changes to the original object or to the
 * returned copies do not affect it.
 * Invalid values are ignored: the constructors keep the default ones
 * and the setters keep the previous ones.
 */
public class ContactCard
{
    /** The name of the contact. */
    private String name;

    /** The email, which identifies the contact. */
    private String email;

    /** The address; it is a copy that only this card uses. */
    private Address address;

    /** Creates the default card: "Unknown" name and email, default address. */
    public ContactCard()
    {
        name = "Unknown";
        email = "Unknown";
        address = new Address();
    }

    /**
     * Creates a contact card.
     *
     * @param name the name; if it is null or empty, the default is kept
     * @param email the email; if it is null or empty, the default is kept
     * @param address the address, which is copied; if it is null, the default is kept
     */
    public ContactCard(String name, String email, Address address)
    {
        this();
        setName(name);
        setEmail(email);
        setAddress(address);
    }

    /**
     * Copy constructor: creates a card equal to other. If other is
     * null, the result is the default card.
     *
     * @param other the card to copy
     */
    public ContactCard(ContactCard other)
    {
        this();
        if (other != null)
        {
            name = other.name;
            email = other.email;
            // Deep copy: the new card gets its own address
            address = new Address(other.address);
        }
    }

    /**
     * Returns the name.
     *
     * @return the name
     */
    public String getName()
    {
        return name;
    }

    /**
     * Changes the name. A null or empty value is ignored.
     *
     * @param name the new name
     */
    public void setName(String name)
    {
        if (name != null && name.length() > 0)
            this.name = name;
    }

    /**
     * Returns the email.
     *
     * @return the email
     */
    public String getEmail()
    {
        return email;
    }

    /**
     * Changes the email. A null or empty value is ignored.
     *
     * @param email the new email
     */
    public void setEmail(String email)
    {
        if (email != null && email.length() > 0)
            this.email = email;
    }

    /**
     * Returns a copy of the address, so the caller cannot change the
     * address of the card.
     *
     * @return a copy of the address
     */
    public Address getAddress()
    {
        return new Address(address);
    }

    /**
     * Changes the address. The card stores a copy; null is ignored.
     *
     * @param address the new address
     */
    public void setAddress(Address address)
    {
        if (address != null)
            this.address = new Address(address);
    }

    /**
     * Two contact cards are equal when they have the same email.
     *
     * @param object the object to compare with
     * @return true if object is a contact card with the same email
     */
    @Override
    public boolean equals(Object object)
    {
        if (this == object)
            // The same object: it is equal to itself.
            return true;
        if (!(object instanceof ContactCard))
            // null, or an object of another class.
            return false;
        ContactCard other = (ContactCard) object;
        if (email == null)
            // No email: equal only if the other one has no email either.
            return other.email == null;
        else
            // Compare the texts, not the references.
            return email.equals(other.email);
    }

    /**
     * Returns the name and email on one line and the address on the next.
     *
     * @return the text that represents the contact card
     */
    @Override
    public String toString()
    {
        return String.format("%s <%s>\n%s", name, email, address);
    }
}
