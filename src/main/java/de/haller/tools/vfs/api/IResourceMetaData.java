/**
 * 
 */
package de.haller.tools.vfs.api;

/**
 * @author patrick
 */
public interface IResourceMetaData
{
    /**
     * Return an array with the current attributes
     * 
     * @return an array with the current attributes
     */
    ResourceAttribute<?>[] getAttributes();

    /**
     * Lookup the attribute and return it's value. If the attribute is not
     * found, <code>null</code> is returned.
     * 
     * @param attribute
     *            the attribute to lookup
     * @return the attribute's value or <code>null</code>
     */
    <T> T getAttributeValue( final ResourceAttribute<T> attribute );
}
