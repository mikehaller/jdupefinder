/**
 * $Id: IDupeScanner.java,v 1.2 2008/11/12 01:49:38 patrick Exp $ Copyright (c)
 * Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.scanner;

import java.io.IOException;
import java.security.DigestException;

import de.haller.tools.jdupefinder.engine.model.types.ChecksumCRC32;
import de.haller.tools.jdupefinder.engine.model.types.ChecksumMD5;
import de.haller.tools.vfs.api.IResource;

/**
 * @author patrick
 */
public interface IDupeScanner
{
    /**
     * Get the CRC32 checksum for a specific resource. The underlying
     * implementation may chose itself how to handle, cache, or update the
     * checksums.
     * 
     * @param resource
     *            the resource to get a checksum for
     * @return the retrieved CRC32 checksum
     * @throws IOException
     *             for any i/o-related exception
     */
    ChecksumCRC32 getCRC32( final IResource resource )
        throws IOException;

    /**
     * Get the MD5 checksum for a specific resource. The underlying
     * implementation may chose itself how to handle, cache, or update the
     * checksums.
     * 
     * @param resource
     *            the resource to get a checksum for
     * @return the retrieved MD5 checksum
     * @throws IOException
     *             for any i/o-related exception
     * @throws DigestException
     */
    ChecksumMD5 getMD5( final IResource resource )
        throws IOException, DigestException;
}
