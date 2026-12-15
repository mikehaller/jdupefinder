/**
 * $Id: ChecksumMD5.java,v 1.1 2007/08/23 02:22:57 patrick Exp $ Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.model.types;

/**
 * @author patrick
 * 
 */
public class ChecksumMD5
    implements IScanChecksum<ChecksumMD5>
{

    /**
     * The <code>serialVersionUID</code>.
     */
    private static final long serialVersionUID = -4485275617585638488L;

    /** the MD5 checksum binary representation */
    private final byte[]      md5;

    /**
     * Constructor.<br>
     * 
     * @param cbMD5
     *            the MD5 checksum
     */
    public ChecksumMD5( final byte[] cbMD5 )
    {
        if( cbMD5.length != 16 )
        {
            throw new IllegalArgumentException( "MD5 byte array is not 16 bytes, but " + cbMD5.length + " bytes in length" );
        }

        this.md5 = new byte[ 16 ];
        System.arraycopy( cbMD5, 0, this.md5, 0, 16 );
    }

    /**
     * Return the byte array representation of the checksum
     * 
     * @return the byte array representation of the checksum
     */
    public byte[] getRepresentation()
    {
        return this.md5;
    }

    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Comparable#compareTo(java.lang.Object)
     */
    public int compareTo( final ChecksumMD5 o )
    {
        if( null == o )
            return 1;

        for ( int i = 0; i <= 16; ++i )
        {
            final int rc = this.md5[i] - o.md5[i];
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
        final ChecksumMD5 clone = (ChecksumMD5)super.clone();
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
        for ( int i = 0; i <= 16; ++i )
        {
            final int b = this.md5[i];
            sb.append( Integer.toHexString( b ) );
        }
        return sb.toString();
    }
}
