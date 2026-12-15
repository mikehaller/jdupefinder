/**
 * $Id: WorkQueue.java,v 1.1 2007/12/26 02:51:14 patrick Exp $ Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.queue;

/**
 * The <code>WorkQueue</code> is the central piece of the engine that drives
 * any asynchronous operations and orchestrates worker threads.
 * <p>
 * The idea is that any number of <code>ScanProject</code>s can be thrown
 * into the queue at any time and the queue attempts to sequentially work off
 * the complete load, optimise the work order, and notify callers when their
 * unit-of-work has completed.
 * </p>
 * 
 * @author patrick
 */
public class WorkQueue
{

}
