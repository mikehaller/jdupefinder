/**
 * A generic resource interface
 */
package de.haller.tools.vfs.api;

import java.io.IOException;
import java.io.InputStream;

/**
 * @author patrick
 */
public interface IResource
{
    /**
     * Return the unique <i>path</i> to the current resource. A <i>path</i> can
     * be a simple, absolute filesystem path or even an <code>URL</code>.
     * 
     * @return the unique path to the current resource
     */
    IPath getPath();

    /**
     * Return an <i>InputStream</i> to the current resource.
     * 
     * @return a created <code>InputStream</code>
     * @throws IOException
     *             if creation of the <code>InputStream</code> fails
     */
    InputStream getInputStream()
        throws IOException;

    /**
     * Return <code>true</code> if the current resource is a directory and can
     * be looked up further, <code>false</code> if otherwise.
     * 
     * @return <code>true</code> if the current resource is a directory,<br>
     *         <code>false</code> if not.
     */
    boolean isDirectory();

    /**
     * Return the resource metadata
     * 
     * @return the resource metadata
     */
    IResourceMetaData getMetaData();
}
