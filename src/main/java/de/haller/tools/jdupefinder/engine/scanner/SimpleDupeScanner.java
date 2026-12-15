/**
 * $Id: SimpleDupeScanner.java,v 1.2 2008/11/12 01:49:38 patrick Exp $ Copyright
 * (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.scanner;

import java.io.IOException;
import java.io.InputStream;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.CRC32;

import de.haller.tools.jdupefinder.engine.model.types.ChecksumCRC32;
import de.haller.tools.jdupefinder.engine.model.types.ChecksumMD5;
import de.haller.tools.vfs.api.AbstractResourceMetaData;
import de.haller.tools.vfs.api.IResource;

/**
 * Very basic and simple scanner that just returns CRC32 and MD5 checksums
 * without any transient or persistent caching.
 * 
 * @author patrick
 */
public class SimpleDupeScanner
    implements IDupeScanner
{
    /**
     * Determine the best buffer size for the specified resource.
     * 
     * @param resource
     *            the resource to get a buffer for
     * @return the best buffer size in bytes
     */
    private int determineBufferSize( final IResource resource )
    {
        final long length = resource.getMetaData().getAttributeValue( AbstractResourceMetaData.ATTR_SIZE );
        final int bufferSize = (int)Math.min( length, 65536l );
        return bufferSize;
    }

    /**
     * Return a scan buffer for the specified resource.
     * 
     * @param resource
     *            the resource to get a buffer for
     * @return a scan buffer
     */
    private byte[] getBuffer( final IResource resource )
    {
        return new byte[ determineBufferSize( resource ) ];
    }

    /*
     * (non-Javadoc)
     * @see
     * de.haller.tools.jdupefinder.engine.scanner.IDupeScanner#getCRC32(java
     * .io.File)
     */
    public synchronized ChecksumCRC32 getCRC32( final IResource resource )
        throws IOException
    {
        final ChecksumCRC32 result;
        final CRC32 crc32 = new CRC32();

        final InputStream in = resource.getInputStream();
        try
        {
            final byte[] buffer = getBuffer( resource );
            int read;
            do
            {
                read = in.read( buffer );
                if( read > 0 )
                {
                    // update the digest
                    crc32.update( buffer, 0, read );
                }
            }
            while( read > 0 );

            // finalize the buffer
            final long temp = crc32.getValue();
            result = new ChecksumCRC32( (int)temp );
        }
        finally
        {
            in.close();
        }
        return result;
    }

    /*
     * (non-Javadoc)
     * @see
     * de.haller.tools.jdupefinder.engine.scanner.IDupeScanner#getMD5(java.io
     * .File)
     */
    public synchronized ChecksumMD5 getMD5( final IResource resource )
        throws IOException, DigestException
    {
        final ChecksumMD5 result;
        final MessageDigest md5;
        try
        {
            md5 = MessageDigest.getInstance( "MD5" );
        }
        catch( final NoSuchAlgorithmException e )
        {
            // rethrow as runtime exception
            throw new RuntimeException( e );
        }

        final InputStream in = resource.getInputStream();
        try
        {
            final byte[] buffer = getBuffer( resource );
            int read;
            do
            {
                read = in.read( buffer );
                if( read > 0 )
                {
                    // update the digest
                    md5.digest( buffer, 0, read );
                }
            }
            while( read > 0 );

            // finalize the buffer
            final byte[] digest = md5.digest();
            result = new ChecksumMD5( digest );
        }
        finally
        {
            in.close();
        }
        return result;
    }
}
