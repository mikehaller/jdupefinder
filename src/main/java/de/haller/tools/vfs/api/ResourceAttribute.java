/**
 * $Id$ Project JDupeFinder (c) 2008 Haller Consulting Created 11.11.2008
 * 22:59:00 by patrick
 */
package de.haller.tools.vfs.api;

/**
 * The type ResourceAttribute is models a type-safe adapter to a specific
 * <i>attribute</i>.
 * 
 * @author patrick
 * @since 11.11.2008
 */
public class ResourceAttribute<T>
{
    /** the internal name of the <code>ResourceAttribute</code> */
    private final String name;

    /**
     * Constructor.
     * 
     * @param name
     *            the internal name of the <code>ResourceAttribute</code>
     */
    public ResourceAttribute( final String name )
    {
        super();
        this.name = name;
    }

    /**
     * Return the internal name of the <code>ResourceAttribute</code>.
     * 
     * @return the internal name of the <code>ResourceAttribute</code>
     */
    public String getName()
    {
        return this.name;
    }

    /**
     * Return the value of the managed attribute
     * 
     * @param metaData
     *            the <code>IResourceMetaData</code> object to retrieve data
     *            from
     * @return a type-safe value of the attribute or <code>null</code> if the
     *         attribute value is not available or not supported
     */
    public T getValue( final IResourceMetaData metaData )
    {
        final T value = (T)metaData.getAttributeValue( this );
        return value;
    }
}
