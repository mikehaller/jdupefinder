/*
 * ScanProject.java
 * 
 * Created on 22. August 2007, 09:25
 * 
 * To change this template, choose Tools | Template Manager and open the
 * template in the editor.
 */

package de.haller.tools.jdupefinder.engine.model;

import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.xml.bind.annotation.XmlType;

/**
 * 
 * @author patrick
 */
@XmlType
public class ScanGroup {
    /** support for bean property changes */
    private final PropertyChangeSupport propertyChangeSupport;

    /** the name of the scan project (as displayed) */
    private String name;

    /** an optional description string for this project */
    private String description;

    // TODO Filter Expressions: date, size, attributes, regex's on names, etc.
    // TODO Filter Expressions: special file content (ID3 Tags, etc)

    /** mode of comparison */
    private EComparisonMode comparisonMode;

    /** a set of directories to scan */
    private final List<ScanDirectory> scanDirectories;

    /**
     * Constructor.<br>
     * Creates a new instance of ScanGroup.
     */
    public ScanGroup() {
        this(null, null);
    }

    /**
     * Constructor.<br>
     * Creates a new instance of ScanGroup.
     * 
     * @param name
     *            the name of the scan project (as displayed)
     * @param description
     *            an optional description string for this project
     */
    public ScanGroup(final String name, final String description) {
        super();

        this.propertyChangeSupport = new PropertyChangeSupport(this);
        this.name = name;
        this.description = description;
        this.scanDirectories = new ArrayList<ScanDirectory>();
    }

    /**
     * Return the list of <code>ScanDirectories</code>.
     * <p>
     * <b>Note:</b> this list is read-only and cannot be modified.
     * </p>
     * 
     * @return the list of <code>ScanDirectories</code>
     */
    public List<ScanDirectory> getScanDirectories() {
        return Collections.unmodifiableList(this.scanDirectories);
    }

    /**
     * Add a <code>ScanDirectory</code> to the group.
     * 
     * @param scanDirectory
     *            the <code>ScanDirectory</code> to add to the group.
     * @return <code>true</code> if added,<br>
     *         <code>false</code> if not added (since it was duplicate)
     */
    public boolean addScanDirectory(final ScanDirectory scanDirectory) {
        return this.scanDirectories.add(scanDirectory);
    }

    /**
     * Return the name of the scan project (as displayed).
     * 
     * @return the name of the scan project (as displayed)
     */
    public final String getName() {
        return this.name;
    }

    /**
     * Return an optional description string for this project.
     * 
     * @return an optional description string for this project.
     */
    public final String getDescription() {
        return this.description;
    }

    /**
     * Set he name of the scan project (as displayed)
     * 
     * @param name
     *            the name to set
     */
    public final void setName(final String name) {
        this.name = name;
    }

    /**
     * Set an optional description string for this project.
     * 
     * @param description
     *            the description to set
     */
    public final void setDescription(final String description) {
        this.description = description;
    }

}
