/**
 * $Id$
 */
package de.haller.tools.vfs.impl.fs;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import de.haller.tools.vfs.api.IPath;
import de.haller.tools.vfs.api.IResourceSystem;

/**
 * The <code>FSResourceSystem</code> provides access to standard filesystem
 * resources.
 * 
 * @author patrick
 */
public class FSResourceSystem
    implements IResourceSystem
{
    /**
     * Return the name of the <code>IResourceSystem</code> implementation
     * 
     * @return the name of the <code>IResourceSystem</code> implementation
     */
    public String getName()
    {
        return "Standard Filesystem";
    }

    /**
     * Enumerate the filesystem roots.
     * 
     * @return array of root resources
     */
    public FSResource[] getRoots()
    {
        final File[] listRoots = File.listRoots();
        final FSResource[] result = files2resources( listRoots );

        return result;
    }

    /**
     * Locate a specific <i>resource</i> by it's unique <i>path</i>.
     * 
     * @param path
     *            the unique path to the resource
     * @return the located resource
     * @throws FileNotFoundException
     *             if the specified path does not point to an existing resource
     */
    public FSResource locate( final IPath path )
        throws IOException
    {
        // TODO check out file:// URLs

        final File file = new File( path.getPathName() );
        if( !file.exists() )
        {
            throw new FileNotFoundException( path.getPathName() );
        }

        final FSResource resource = new FSResource( file );
        return resource;
    }

    /**
     * Convert an array of <code>File</code>s to an array of
     * <code>FSResource</code>s.
     * 
     * @param files
     *            the input array of <code>File</code>s
     * @return an array of <code>FSResource</code>s
     */
    static FSResource[] files2resources( final File[] files )
    {
        final FSResource[] resources;

        if( null != files )
        {
            resources = new FSResource[ files.length ];
            for ( int i = 0; i < files.length; ++i )
            {
                resources[i] = new FSResource( files[i] );
            }
        }
        else
        {
            // no result
            resources = new FSResource[ 0 ];
        }
        return resources;
    }
}
