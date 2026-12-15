/**
 * $Id$
 */
package de.haller.tools.vfs.api;

import java.util.Date;

/**
 * The <code>AbstractResourceMetaData</code> provides access to the common
 * standard attributes such as
 * <ul>
 * <li>size</li>
 * <li>last modification date</li>
 * <li>read-only</li>
 * </ul>
 * 
 * @author patrick
 */
public abstract class AbstractResourceMetaData
    implements IResourceMetaData
{
    /** pre-defined attribute: the <i>size</i> of the resource */
    public final static ResourceAttribute<Long>    ATTR_SIZE              = new ResourceAttribute<Long>( "size" );

    /** pre-defined attribute: the <i>last-modification</i> date of the resource */
    public final static ResourceAttribute<Date>    ATTR_LAST_MODIFICATION = new ResourceAttribute<Date>( "lastModified" );

    /** pre-defined attribute: the <i>creation</i> date of the resource */
    public final static ResourceAttribute<Date>    ATTR_CREATION          = new ResourceAttribute<Date>( "created" );

    /** pre-defined attribute: the <i>canRead</i> flag of the resource */
    public final static ResourceAttribute<Boolean> ATTR_CANREAD           = new ResourceAttribute<Boolean>( "canRead" );

    /** pre-defined attribute: the <i>canWrite</i> flag of the resource */
    public final static ResourceAttribute<Boolean> ATTR_CANWRITE          = new ResourceAttribute<Boolean>( "canWrite" );

    /** pre-defined attribute: the <i>canExecute</i> flag of the resource */
    public final static ResourceAttribute<Boolean> ATTR_CANEXECUTE        = new ResourceAttribute<Boolean>( "canExecute" );

    /** pre-defined attribute: the <i>isHidden</i> flag of the resource */
    public final static ResourceAttribute<Boolean> ATTR_ISHIDDEN          = new ResourceAttribute<Boolean>( "isHidden" );

    /**
     * Return the size of the resource in bytes. If no size could be determined,
     * the method returns <code>-1</code>.
     * 
     * @return the size of the resource in bytes
     */
    public long getSize()
    {
        final Long size = ATTR_SIZE.getValue( this );
        if( null == size )
        {
            // no size attribute available
            return -1;
        }
        else
        {
            return size.longValue();
        }
    }

    /**
     * Return the <i>last-modification date</i> of the resource. If no
     * last-modification date could be determined, the method returns
     * <code>null</code>.
     * 
     * @return the <i>last-modification date</i> of the resource
     */
    public Date getLastModification()
    {
        return ATTR_LAST_MODIFICATION.getValue( this );
    }
}
