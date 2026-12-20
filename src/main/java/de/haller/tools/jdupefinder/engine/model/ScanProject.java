/**
 * $Id: ScanProject.java,v 1.5 2009/08/09 19:48:50 patrick Exp $ Copyright (c)
 * Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.model;

import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * @author patrick
 * 
 */
@XmlRootElement(namespace = "http://www.haller-consult.com/schemas/dupefinder-20090810")
public class ScanProject {

    /** support for bean property changes */
    private final PropertyChangeSupport propertyChangeSupport;

    /** the set of scan groups in this project */
    private final List<ScanGroup> scanGroups;

    /**
     * Constructor.<br>
     */
    public ScanProject() {
        super();
        this.propertyChangeSupport = new PropertyChangeSupport(this);
        this.scanGroups = new ArrayList<ScanGroup>();
    }

    /**
     * Return the list of <code>ScanGroup</code>s.
     * <p>
     * <b>Note:</b> this list is read-only and cannot be modified.
     * </p>
     * 
     * @return the list of <code>ScanGroup</code>s
     */
    @XmlElement(namespace = "http://www.haller-consult.com/schemas/dupefinder-20090810")
    public List<ScanGroup> getScanGroups() {
        return Collections.unmodifiableList(this.scanGroups);
    }

    /**
     * Add a <code>ScanGroup</code> to the group.
     * 
     * @param scanGroup
     *            the <code>ScanGroup</code> to add to the project.
     * @return <code>true</code> if added,<br>
     *         <code>false</code> if not added (since it was duplicate)
     */
    public boolean addScanGroup(final ScanGroup scanGroup) {
        return this.scanGroups.add(scanGroup);
    }
}
