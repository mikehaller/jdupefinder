/**
 * $Id$
 *
 * Project JDupeFinder
 * (c) 2008 Haller Consulting
 *
 * Created 11.11.2008 23:03:44
 *      by patrick
 */
package de.haller.tools.vfs.api;

/**
 * The type VFSException is used for VFS-specific errors and exceptions.
 * 
 * @author patrick
 * @since 11.11.2008
 */
public class VFSException
    extends Exception
{
    /**
     * The <code>serialVersionUID</code> for serialization.
     */
    private static final long serialVersionUID = -2723510161928715529L;

    /**
     * Constructor.
     * 
     * @param message
     *            the exception message
     */
    public VFSException( final String message )
    {
        super( message );
    }

    /**
     * Constructor.
     * 
     * @param cause
     *            the exception cause
     */
    public VFSException( final Throwable cause )
    {
        super( cause );
    }

    /**
     * Constructor.
     * 
     * @param message
     *            the exception message
     * @param cause
     *            the exception cause
     */
    public VFSException( final String message, final Throwable cause )
    {
        super( message, cause );
    }
}
