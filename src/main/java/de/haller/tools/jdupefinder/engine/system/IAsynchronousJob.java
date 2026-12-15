/**
 * $Id: IAsynchronousJob.java,v 1.1 2008/01/07 05:38:14 patrick Exp $ Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.system;

/**
 * The <code>IAsynchronousJob</code> is an extension over the standard
 * <code>Runnable</code>. There are more management methods and the interface
 * allows e. g. for a controlled abort of the background operation.
 * 
 * @author patrick
 */
public interface IAsynchronousJob
    extends Runnable
{
    /**
     * Abort the running background operation.
     */
    void abort();
}
