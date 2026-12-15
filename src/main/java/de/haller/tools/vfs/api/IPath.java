/**
 * A generic path to a resource.<br>
 * It's a <i>universal resource locator</i> actually.
 */
package de.haller.tools.vfs.api;

/**
 * @author patrick
 */
public interface IPath
{
    /**
     * Get a text representation of the current path.
     * 
     * @return a text representation of the current path
     */
    String getPathName();
}
