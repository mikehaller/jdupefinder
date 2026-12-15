/**
 * A generic directory / folder interface.
 */
package de.haller.tools.vfs.api;

/**
 * @author patrick
 */
public interface IDirectory
    extends IResource
{
    /**
     * List resources contained in the current directory.
     * 
     * @return the found resources
     */
    IResource[] list();
}
