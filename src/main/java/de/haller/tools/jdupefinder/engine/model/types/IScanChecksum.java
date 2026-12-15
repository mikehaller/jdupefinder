/**
 * $Id: IScanChecksum.java,v 1.1 2007/08/23 02:22:57 patrick Exp $ Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.model.types;

import java.io.Serializable;

/**
 * This interface has to be implemented by all <code>ScanChecksum</code>
 * implementers.
 * 
 * @author patrick
 * @param <T>
 *            the concrete type of checksum implementation
 */
public interface IScanChecksum<T>
    extends Serializable, Cloneable, Comparable<T>
{
    /**
     * Return the byte array representation of the checksum
     * 
     * @return the byte array representation of the checksum
     */
    byte[] getRepresentation();
}
