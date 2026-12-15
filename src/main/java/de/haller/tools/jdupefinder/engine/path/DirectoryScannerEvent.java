/**
 * $Id: DirectoryScannerEvent.java,v 1.1 2007/12/26 02:51:14 patrick Exp $ Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.path;

import java.io.File;

import de.haller.tools.jdupefinder.engine.event.IEngineEvent;

/**
 * A <i>DirectoryScanner-specific</i> event.
 * 
 * @author patrick
 */
public class DirectoryScannerEvent
    implements IEngineEvent
{
    /**
     * The <code>serialVersionUID</code>.
     */
    private static final long      serialVersionUID = 4715652785694671612L;

    /** the type of the event */
    private final EventType        type;

    /** the source of the event */
    private final DirectoryScanner sender;

    /** the <code>DirectoryScanner</code>-specific event code */
    private final EventCode        code;

    /** Optional argument: the affected path */
    private final File             path;

    /** Optional arguments: the scanned filed */
    private final File[]           files;

    /**
     * Definitions of <code>DirectoryScanner</code>-specific events.
     */
    public enum EventCode
    {
        /** the scanning process is about to start */
        Starting,

        /** the scanning process has completed successfully */
        CompletedSuccessfully,

        /** the scanning process failed fatally and was aborted */
        Aborted,

        /** the path to be scanned doesn't exist */
        PathNotFound,

        /** access to the path to be scanned is denied */
        AccessDenied,

        /**
         * Scanned a bunch of files from the current path (normal progress
         * event)
         */
        Scanned,
    }

    /**
     * Constructor.<br>
     * 
     * @param scanner
     *            the source of the event
     * @param type
     *            the type of the event
     * @param code
     *            the <code>DirectoryScanner</code>-specific event code
     */
    public DirectoryScannerEvent( final DirectoryScanner scanner, final EventType type, final EventCode code )
    {
        this( scanner, type, code, null, null );
    }

    /**
     * Constructor.<br>
     * 
     * @param scanner
     *            the source of the event
     * @param type
     *            the type of the event
     * @param code
     *            the <code>DirectoryScanner</code>-specific event code
     * @param path
     *            the affected path
     */
    public DirectoryScannerEvent( final DirectoryScanner scanner, final EventType type, final EventCode code, final File path )
    {
        this( scanner, type, code, path, null );
    }

    /**
     * Constructor.<br>
     * 
     * @param scanner
     *            the source of the event
     * @param type
     *            the type of the event
     * @param code
     *            the <code>DirectoryScanner</code>-specific event code
     * @param path
     *            the affected path
     * @param files
     *            the scanned files
     */
    public DirectoryScannerEvent( final DirectoryScanner scanner,
            final EventType type,
            final EventCode code,
            final File path,
            final File[] files )
    {
        super();

        this.sender = scanner;
        this.type = type;
        this.code = code;
        this.path = path;
        this.files = files;
    }

    /*
     * (non-Javadoc)
     * 
     * @see de.haller.tools.jdupefinder.engine.event.IEngineEvent#getEventType()
     */
    public EventType getEventType()
    {
        return this.type;
    }

    /*
     * (non-Javadoc)
     * 
     * @see de.haller.tools.jdupefinder.engine.event.IEngineEvent#getSender()
     */
    public Object getSender()
    {
        return this.sender;
    }

    /**
     * Return the the <code>DirectoryScanner</code>-specific event code.
     * 
     * @return the <code>DirectoryScanner</code>-specific event code
     */
    public EventCode getEventCode()
    {
        return this.code;
    }

    /**
     * Return the affected path, which may be <code>null</code>.
     * 
     * @return the affected path or <code>null</code>
     */
    public File getPath()
    {
        return this.path;
    }

    /**
     * Return the scanned files. <br>
     * Depending on the event code this may be <code>null</code>. For
     * <code>EventCode.Scanned</code> it is safe to assume that usable data is
     * contained.
     * 
     * @return the scanned files
     */
    public File[] getFiles()
    {
        return this.files;
    }
}
