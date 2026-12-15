/**
 * $Id$
 * Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.path;

import java.io.File;

/**
 * This class is used then no filter arguments were registered with the
 * <code>DirectoryScanner</code>. It simply accepts any files and recurses
 * into every directory.
 * 
 * @author patrick
 */
final class NoFilter
    implements IScanFilter
{
    /** static instance */
    public final static IScanFilter INSTANCE = new NoFilter();

    /**
     * Private constructor.
     */
    private NoFilter()
    {
    // Nothing
    }

    /*
     * (non-Javadoc)
     * 
     * @see de.haller.tools.jdupefinder.engine.path.IScanFilter#recurseInto(java.io.File)
     */
    final public boolean recurseInto( final File directory )
    {
        return true;
    }

    /*
     * (non-Javadoc)
     * 
     * @see java.io.FileFilter#accept(java.io.File)
     */
    final public boolean accept( final File pathname )
    {
        return true;
    }
}
