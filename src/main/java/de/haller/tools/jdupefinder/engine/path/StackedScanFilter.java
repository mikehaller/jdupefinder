/**
 * $Id$
 * Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.path;

import java.io.File;
import java.util.List;

/**
 * The filter is non-public since it is more an internal implementation detail
 * of the <code>DirectoryScanner</code> than a publically re-usable class.
 * 
 * @author patrick
 */
class StackedScanFilter
    implements IScanFilter
{
    /** the list of (delegate) filters to apply during scanning */
    private final IScanFilter[] filters;

    /**
     * Constructor.
     * 
     * @param filters
     *            the list of (delegate) filters to apply during scanning
     */
    public StackedScanFilter( final List<IScanFilter> filters )
    {
        this.filters = filters.toArray( new IScanFilter[ filters.size() ] );
    }

    /*
     * (non-Javadoc)
     * 
     * @see de.haller.tools.jdupefinder.engine.path.IScanFilter#recurseInto(java.io.File)
     */
    public boolean recurseInto( final File directory )
    {
        for ( int index = 0; index < this.filters.length; ++index )
        {
            // abort on the first reject
            if( !this.filters[index].recurseInto( directory ) )
                return false;
        }

        // OK, all filters accepted the recursion
        return true;
    }

    /*
     * (non-Javadoc)
     * 
     * @see java.io.FileFilter#accept(java.io.File)
     */
    public boolean accept( final File pathname )
    {
        for ( int index = 0; index < this.filters.length; ++index )
        {
            // abort on the first reject
            if( !this.filters[index].accept( pathname ) )
                return false;
        }

        // OK, all filters accepted the pathname
        return true;
    }

}
