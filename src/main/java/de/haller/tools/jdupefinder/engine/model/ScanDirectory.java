/*
 * ScanDirectory.java
 * 
 * Created on 22. August 2007, 09:26
 * 
 * To change this template, choose Tools | Template Manager and open the
 * template in the editor.
 */

package de.haller.tools.jdupefinder.engine.model;

import java.beans.PropertyChangeSupport;
import java.io.File;

/**
 * 
 * @author patrick
 */
public class ScanDirectory {
    /** support for bean property changes */
    private final PropertyChangeSupport propertyChangeSupport;

    /** the root path to scan */
    private String path;

    /**
     * Creates a new instance of ScanDirectory
     */
    public ScanDirectory() {
        this(null);
    }

    /**
     * Creates a new instance of ScanDirectory
     * 
     * @param path
     *            the path to scan
     */
    public ScanDirectory(final String path) {
        super();
        this.propertyChangeSupport = new PropertyChangeSupport(this);
        this.path = path;
    }

    /**
     * Return the absolute path to the scan directory. The filesystem APIs can
     * directly use the returned <code>File</code> object. However, this method
     * has no guarantees about accessibility or even existence of the path.
     * 
     * @return the absolute path to the scan directory
     */
    public File getAbsolutePath() {
        return new File(path);
    }

    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#hashCode()
     */
    @Override
    public int hashCode() {
        return this.path.hashCode();
    }

    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#equals(java.lang.Object)
     */
    @Override
    public boolean equals(final Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        final ScanDirectory other = (ScanDirectory) obj;
        if (this.path == null) {
            if (other.path != null)
                return false;
        } else if (!this.path.equals(other.path))
            return false;
        return true;
    }

}
