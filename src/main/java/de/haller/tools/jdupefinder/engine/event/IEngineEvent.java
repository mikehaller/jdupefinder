/**
 * $Id: IEngineEvent.java,v 1.1 2007/12/26 02:51:14 patrick Exp $ Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.event;

import java.io.Serializable;

/**
 * A simple engine event.
 * 
 * @author patrick
 */
public interface IEngineEvent
    extends Serializable
{
    /**
     * The type of event:
     * <ol>
     * <li>normal</li>
     * <li>error</li>
     * <li>abort - the sending operation has been aborted</li>
     * </ol>
     */
    public enum EventType
    {
        /** normal <i>data</i> event */
        Normal,

        /** an <i>Error</i> event */
        Error,

        /** an <i>Abort</i> event */
        Abort,
    }

    /**
     * Returns the sender of the event
     * 
     * @return the sender of the event
     */
    Object getSender();

    /**
     * Return the event type
     * 
     * @return the event type
     */
    EventType getEventType();
}
