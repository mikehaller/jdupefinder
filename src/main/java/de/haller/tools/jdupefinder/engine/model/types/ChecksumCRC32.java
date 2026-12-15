/**
 * $Id: ChecksumCRC32.java,v 1.1 2007/08/23 02:22:57 patrick Exp $ Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.model.types;

/**
 * @author patrick
 * 
 */
public class ChecksumCRC32
    implements IScanChecksum<ChecksumCRC32>
{

    /**
     * The <code>serialVersionUID</code>.
     */
    private static final long serialVersionUID = -635617613337484888L;

    /** the CRC32 checksum binary representation */
    private final byte[]      crc32;

    /**
     * Constructor.<br>
     * 
     * @param iCrc32
     *            the crc 32 checksum
     */
    public ChecksumCRC32( final int iCrc32 )
    {
        this.crc32 = new byte[ 4 ];
        this.crc32[0] = (byte)( ( iCrc32 & 0xff000000 ) >> 24 );
        this.crc32[1] = (byte)( ( iCrc32 & 0x00ff0000 ) >> 16 );
        this.crc32[2] = (byte)( ( iCrc32 & 0x0000ff00 ) >> 8 );
        this.crc32[3] = (byte)( ( iCrc32 & 0x000000ff ) );
    }

    /**
     * Constructor.<br>
     * 
     * @param cbCrc32
     *            the crc 32 checksum
     */
    public ChecksumCRC32( final byte[] cbCrc32 )
    {
        if( cbCrc32.length != 4 )
        {
            throw new IllegalArgumentException( "CRC32 byte array is not 4 bytes, but " + cbCrc32.length + " bytes in length" );
        }

        this.crc32 = new byte[ 4 ];
        System.arraycopy( cbCrc32, 0, this.crc32, 0, 4 );
    }

    /**
     * Return the byte array representation of the checksum
     * 
     * @return the byte array representation of the checksum
     */
    public byte[] getRepresentation()
    {
        return this.crc32;
    }

    /**
     * Return a 32-bit representation of the CRC32 checksum.
     * 
     * @return a 32-bit representation of the CRC32 checksum
     */
    public int toInteger()
    {
        final int result = ( this.crc32[0] << 24 ) | ( this.crc32[1] << 16 ) | ( this.crc32[2] << 8 ) | this.crc32[3];
        return result;
    }

    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Comparable#compareTo(java.lang.Object)
     */
    public int compareTo( final ChecksumCRC32 o )
    {
        if( null == o )
            return 1;

        for ( int i = 0; i <= 3; ++i )
        {
            final int rc = this.crc32[i] - o.crc32[i];
            if( rc < 0 )
            {
                return -1;
            }
            else if( rc > 0 )
            {
                return 1;
            }
        }

        // they're actually equal
        return 0;
    }

    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#clone()
     */
    @Override
    protected Object clone()
        throws CloneNotSupportedException
    {
        final ChecksumCRC32 clone = (ChecksumCRC32)super.clone();
        return clone;
    }

    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString()
    {
        final StringBuilder sb = new StringBuilder();
        for ( int i = 0; i <= 3; ++i )
        {
            final int b = this.crc32[i];
            sb.append( Integer.toHexString( b ) );
        }
        return sb.toString();
    }
}
