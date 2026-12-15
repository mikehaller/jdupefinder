/**
 * $Id$
 * Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.path;

import java.io.File;
import java.io.FileFilter;

/**
 * The <code>IScanFilter</code> is an extension of the standard
 * <code>FileFilter</code> so that it also can control whether the scanner
 * recurses into a specific directory or not.
 * 
 * @author patrick
 */
public interface IScanFilter
    extends FileFilter
{
    /**
     * Check whether to recurse into the specified directory or not.
     * 
     * @return <code>true</code> to recurse into the specified directory,<br>
     *         <code>false</code> to skip this directory.
     */
    boolean recurseInto( final File directory );
}
