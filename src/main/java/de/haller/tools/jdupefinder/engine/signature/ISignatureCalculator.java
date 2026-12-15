/**
 * $Id: ISignatureCalculator.java,v 1.1 2008/01/07 05:38:14 patrick Exp $ Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.signature;

import java.io.IOException;

/**
 * A common interface for any registered signature calculator.
 * 
 * @author patrick
 */
public interface ISignatureCalculator
{
    /**
     * Return the supported <code>IFileSignature</code>
     * 
     * @return the supported <code>IFileSignature</code>
     */
    EFileSignatureId supportedFileSignatureId();

    /**
     * Update the file signature internal representation by the specified data.
     * 
     * @param data
     *            the binary data
     * @param offset
     *            any offset into the data array
     * @param length
     *            the length of the valid data part
     * @throws IOException
     *             for any i/o related problem
     */
    void update( byte[] data, int offset, int length )
        throws IOException;

    /**
     * Finish the signature calculation and return the representation.
     * 
     * @return the finished <code>IFileSignature</code>
     * @throws IOException
     *             for any i/o related problem
     */
    IFileSignature finish()
        throws IOException;
}
