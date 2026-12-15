/**
 * $Id: DirectoryScanner.java,v 1.2 2007/12/27 02:57:33 patrick Exp $
 * Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.path;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import de.haller.tools.jdupefinder.engine.event.EngineEventDispatcher;
import de.haller.tools.jdupefinder.engine.event.IEngineEvent;
import de.haller.tools.jdupefinder.engine.model.ScanDirectory;
import de.haller.tools.jdupefinder.engine.model.ScanGroup;

/**
 * The <code>DirectoryScanner</code> synchronously scans a specified directory
 * and applies optional filters. For each processed <i>unit-of-work</i> an
 * event is sent.
 * 
 * @author patrick
 */
public class DirectoryScanner
    implements Runnable
{
    /** the scan group to process */
    private final ScanGroup             scanGroup;

    /** post events to the specified dispatcher */
    private final EngineEventDispatcher dispatcher;

    /** list of filters to apply, initially <code>null</code> */
    private final List<IScanFilter>     filters = new ArrayList<IScanFilter>();

    /**
     * The effectve filter to use during scanning. <br>
     * This is internal only and is initialized when entering the
     * <code>run()</code> method.
     */
    private IScanFilter                 effectiveFilter;

    /**
     * Constructor.<br>
     * 
     * @param dispatcher
     *            post events to the specified dispatcher
     * @param scanGroup
     *            the scan group to process
     */
    public DirectoryScanner( final EngineEventDispatcher dispatcher, final ScanGroup scanGroup )
    {
        this.dispatcher = dispatcher;
        this.scanGroup = scanGroup;
    }

    /**
     * Add a specific filter to the list of filters.
     * 
     * @param filter
     *            the filter to add
     */
    public void addScanFiter( final IScanFilter filter )
    {
        this.filters.add( filter );
    }

    /**
     * Return the scan group.
     * 
     * @return the scan group
     */
    public ScanGroup getScanGroup()
    {
        return this.scanGroup;
    }

    /**
     * Do the work.
     */
    public void run()
    {
        boolean success = false;

        // 0 - start the process
        {
            final IEngineEvent event = new DirectoryScannerEvent( this, IEngineEvent.EventType.Normal,
                    DirectoryScannerEvent.EventCode.Starting );
            this.dispatcher.post( event );

            // setup the filter(s)
            if( this.filters.isEmpty() )
                this.effectiveFilter = NoFilter.INSTANCE;
            else
            {
                // create a stacked filter then
                this.effectiveFilter = new StackedScanFilter( this.filters );
            }
        }

        try
        {
            // 1 - iterate over all directories in the scanGroup
            final List<ScanDirectory> scanDirectories = this.scanGroup.getScanDirectories();
            final Iterator<ScanDirectory> iterDirectories = scanDirectories.iterator();
            while( iterDirectories.hasNext() )
            {
                final ScanDirectory scanDirectory = iterDirectories.next();
                final File path = scanDirectory.getAbsolutePath();

                scan( path );
            }

            // 1.9 - OK, completed successfully
            success = true;
        }
        finally
        {
            // 2 - send completed event
            final IEngineEvent event;
            if( success )
            {
                event = new DirectoryScannerEvent( this, IEngineEvent.EventType.Normal,
                        DirectoryScannerEvent.EventCode.CompletedSuccessfully );
            }
            else
            {
                event = new DirectoryScannerEvent( this, IEngineEvent.EventType.Abort, DirectoryScannerEvent.EventCode.Aborted );
            }

            // synchronously send the event
            this.dispatcher.send( event );
        }
    }

    /**
     * Scan a directory and recurse into child directories.
     * 
     * @param path
     *            the current path to scan
     */
    private void scan( final File path )
    {
        // 1.1 - scan the directory
        {
            if( !path.exists() )
            {
                this.dispatcher.post( new DirectoryScannerEvent( this, IEngineEvent.EventType.Error,
                        DirectoryScannerEvent.EventCode.PathNotFound, path ) );
            }
            else if( !path.canRead() )
            {
                this.dispatcher.post( new DirectoryScannerEvent( this, IEngineEvent.EventType.Error,
                        DirectoryScannerEvent.EventCode.AccessDenied, path ) );
            }
            else
            {
                // 1.2 - apply filters
                final File[] currentFiles = path.listFiles( this.effectiveFilter );

                // 1.3 - post events
                if( null != currentFiles )
                {
                    this.dispatcher.post( new DirectoryScannerEvent( this, IEngineEvent.EventType.Normal,
                            DirectoryScannerEvent.EventCode.Scanned, path, currentFiles ) );

                    // 1.4 - recurse into subdirectories
                    for ( final File dir : currentFiles )
                    {
                        if( dir.isDirectory() && this.effectiveFilter.recurseInto( dir ) )
                        {
                            scan( dir );
                        }
                    }
                }
            }
        }
    }
}
