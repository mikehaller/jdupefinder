/**
 * $Id$
 */
package de.haller.tools.vfs.impl.fs;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import de.haller.tools.vfs.api.IDirectory;
import de.haller.tools.vfs.api.IPath;
import de.haller.tools.vfs.api.IResource;

/**
 * @author patrick
 */
public class FSResource
    implements IResource, IDirectory
{
    /** the file in the filesystem */
    private final File         file;

    /** resource metadata (created on-demand) */
    private FSResourceMetaData metaData;

    /**
     * Constructor.
     * 
     * @param file
     *            the file in the filesystem
     */
    public FSResource( final File file )
    {
        this.file = file;
    }

    /**
     * Return an input stream to this resource.
     * 
     * @return an input stream to this resource
     */
    public InputStream getInputStream()
        throws IOException
    {
        final FileInputStream fis = new FileInputStream( this.file );
        return fis;
    }

    /**
     * Return <code>true</code> if the current resource is a directory and can
     * be looked up further, <code>false</code> if otherwise.
     * 
     * @return <code>true</code> if the current resource is a directory,<br>
     *         <code>false</code> if not.
     */
    public boolean isDirectory()
    {
        return this.file.isDirectory();
    }

    /**
     * List embedded resources
     * 
     * @return array of embedded resources
     */
    public IResource[] list()
    {
        final FSResource[] resources;

        if( this.file.isDirectory() )
        {
            final File[] files = this.file.listFiles();
            resources = FSResourceSystem.files2resources( files );
        }
        else
        {
            // no result
            resources = new FSResource[ 0 ];
        }
        return resources;
    }

    public synchronized FSResourceMetaData getMetaData()
    {
        if( null == this.metaData )
        {
            this.metaData = new FSResourceMetaData( this );
        }

        return this.metaData;
    }

    /**
     * Return the internal file.
     * 
     * @return the internal file
     */
    File getFile()
    {
        return this.file;
    }

    /*
     * (non-Javadoc)
     * @see de.haller.tools.vfs.api.IResource#getPath()
     */
    public IPath getPath()
    {
        final IPath result = new IPath()
        {
            public String getPathName()
            {
                return getFile().getAbsolutePath();
            }
        };
        return result;
    }

}
