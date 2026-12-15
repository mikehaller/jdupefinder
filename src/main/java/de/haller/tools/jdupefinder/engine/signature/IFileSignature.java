/**
 * $Id: IFileSignature.java,v 1.1 2008/01/07 05:38:14 patrick Exp $ Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.signature;

/**
 * Abstract <i>signature</i> of a file. This can be e. g.
 * <ul>
 * <li>CRC32</li>
 * <li>MD5</li>
 * <li>Filename (variations in casing, extension,etc.)</li>
 * <li>File Size</li>
 * <li>similarity characteristics ...</li>
 * </ul>
 * 
 * @author patrick
 */
public interface IFileSignature
{
    /**
     * Return the unique signature identifier of the current instance.
     * 
     * @return the unique signature identifier of the current instance
     */
    EFileSignatureId getSignatureId();

    /**
     * Compare with another <code>IFileSignature</code> and return
     * <code>true</code> if the signatures are exactly identical.
     * 
     * @param other
     *            the other signature to compare with
     * @return <code>true</code> if the signatures are exactly identical,<br>
     *         <code>false</code> for any other case, even if the signatures
     *         are <i>similar</i>.
     */
    boolean isIdentical( IFileSignature other );
}
