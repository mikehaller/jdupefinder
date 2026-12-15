/**
 * $Id: AsynchronousEngine.java,v 1.1 2007/12/26 02:51:14 patrick Exp $ Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.integration;

import de.haller.tools.jdupefinder.engine.model.ScanProject;

/**
 * The <code>AsynchronousEngine</code> can be tasked with complete
 * <code>ScanProject</code>s which are executed asynchronously. The engine
 * can be monitored using listeners and will dynamically write its findings to a
 * specified model.
 * 
 * @author patrick
 * 
 */
public class AsynchronousEngine
{
    public void startProject( final ScanProject scanProject )
    {
        // TODO start processing the scanProject
    }
    
    public void stopProject( final ScanProject scanProject )
    {
        // TODO stop the processing of the scanProject
    }
}
