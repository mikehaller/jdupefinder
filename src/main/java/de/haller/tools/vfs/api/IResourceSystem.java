/**
 * A generic interface to a resource- / filesystem.
 */
package de.haller.tools.vfs.api;

import java.io.IOException;

/**
 * @author patrick
 */
public interface IResourceSystem
{
    /**
     * Get a name for the current resource system instance.
     * 
     * @return a name for the current resource system instance
     */
    String getName();

    /**
     * Locate the resource by the specified path.
     * 
     * @param path
     *            the path to lookup
     * @return the located resource
     * @throws IOException
     *             if the path does not resolve
     */
    IResource locate( IPath path )
        throws IOException;

    /**
     * Return the filesystem root directory or directories.
     * 
     * @return the filesystem root directory or directories
     */
    IDirectory[] getRoots();
}
