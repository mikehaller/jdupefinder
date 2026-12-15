/**
 * 
 */
package de.haller.tools.vfs.impl.fs;

import java.util.Date;

import de.haller.tools.vfs.api.AbstractResourceMetaData;
import de.haller.tools.vfs.api.ResourceAttribute;

/**
 * @author patrick
 */
public class FSResourceMetaData
    extends AbstractResourceMetaData
{
    /** array of supported attributes */
    private final static ResourceAttribute<?>[] SUPPORTED_ATTRIBUTES = new ResourceAttribute<?>[] { ATTR_CANREAD, ATTR_CANWRITE,
            ATTR_LAST_MODIFICATION, ATTR_SIZE, ATTR_CANEXECUTE, ATTR_ISHIDDEN };

    /** the associated resource */
    private final FSResource                    resource;

    /**
     * Constructor.
     * 
     * @param resource
     *            the resource to build metadata for
     */
    public FSResourceMetaData( final FSResource resource )
    {
        this.resource = resource;
    }

    public ResourceAttribute<?>[] getAttributes()
    {
        return SUPPORTED_ATTRIBUTES;
    }

    @SuppressWarnings( "unchecked" )
    public <T> T getAttributeValue( final ResourceAttribute<T> attribute )
    {
        final T result;

        if( ATTR_SIZE.equals( attribute ) )
        {
            result = (T)Long.valueOf( this.resource.getFile().length() );
        }
        else if( ATTR_CANREAD.equals( attribute ) )
        {
            result = (T)Boolean.valueOf( this.resource.getFile().canRead() );
        }
        else if( ATTR_CANWRITE.equals( attribute ) )
        {
            result = (T)Boolean.valueOf( this.resource.getFile().canWrite() );
        }
        else if( ATTR_CANREAD.equals( attribute ) )
        {
            result = (T)Boolean.valueOf( this.resource.getFile().canRead() );
        }
        else if( ATTR_CANEXECUTE.equals( attribute ) )
        {
            result = (T)Boolean.valueOf( this.resource.getFile().canExecute() );
        }
        else if( ATTR_ISHIDDEN.equals( attribute ) )
        {
            result = (T)Boolean.valueOf( this.resource.getFile().isHidden() );
        }
        else if( ATTR_LAST_MODIFICATION.equals( attribute ) )
        {
            result = (T)new Date( this.resource.getFile().lastModified() );
        }
        else
        {
            // not supported
            result = (T)null;
        }

        return result;
    }
}
