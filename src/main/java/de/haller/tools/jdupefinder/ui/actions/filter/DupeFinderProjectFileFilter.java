/**
 * $Id$
 *
 * Project JDupeFinder
 * (c) 2009 Haller Consulting
 *
 * Created 12.08.2009 23:05:09
 *      by patrick
 */
package de.haller.tools.jdupefinder.ui.actions.filter;

import java.io.File;

import javax.swing.filechooser.FileFilter;

import de.haller.tools.jdupefinder.ui.resource.ResourceController;

/**
 * The type <code>DupeFinderProjectFileFilter</code> is used to support the
 * <i>file open</i> and <i>file save as</i> dialogs and let .dfp files be
 * selected.
 * 
 * @author patrick
 * @since 12.08.2009
 */
public class DupeFinderProjectFileFilter
    extends FileFilter
{
    /** the filter's description */
    private final String description = ResourceController.getText( "ui.file.filter.dupefinderproject.description" );

    /** the filter's file name suffix */
    private final String suffix      = ResourceController.getText( "ui.file.filter.dupefinderproject.suffix" );

    /*
     * (non-Javadoc)
     * @see javax.swing.filechooser.FileFilter#accept(java.io.File)
     */
    @Override
    public boolean accept( final File f )
    {
        if( null != f )
        {
            final String fileName = f.getName();

            if( fileName.endsWith( suffix ) )
                return true;

            // further examine the filename extension
            final int pos = fileName.lastIndexOf( '.' );
            if( pos >= 0 )
            {
                final String extension = fileName.substring( pos );
                if( suffix.equalsIgnoreCase( extension ) )
                    return true;
            }
        }

        // didn't match
        return false;
    }

    /*
     * (non-Javadoc)
     * @see javax.swing.filechooser.FileFilter#getDescription()
     */
    @Override
    public String getDescription()
    {
        return this.description;
    }

}
