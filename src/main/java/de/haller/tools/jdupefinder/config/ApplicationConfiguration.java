/**
 * 
 */
package de.haller.tools.jdupefinder.config;

import java.beans.PropertyChangeSupport;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 * User-dependent configuration information.
 * 
 * @author patrick
 */
@XmlRootElement(namespace = "http://www.haller-consult.com/schemas/dupefinder-20090810")
@XmlAccessorType(XmlAccessType.NONE)
public class ApplicationConfiguration
{
    /** property name constant: Look and Feel name */
    public static final String          LOOKANDFEELNAME_NAME    = "lookAndFeelName";

    /** the selected Look and Feel name */
    private String                      lookAndFeelName;

    /** property change support for notification on data value changes */
    @XmlTransient()
    private final PropertyChangeSupport propertyChangeSupport;

    /**
     * Default constructor.
     */
    public ApplicationConfiguration()
    {
        super();
        this.propertyChangeSupport = new PropertyChangeSupport(this);
    }

    /**
     * Return the <code>PropertyChangeSupport</code> instance to allow
     * listeners to register for changes.
     * 
     * @return
     *         the <code>PropertyChangeSupport</code> instance
     */
    public PropertyChangeSupport propertyChangeSupport()
    {
        return this.propertyChangeSupport;
    }

    /**
     * Return the configured <i>Look and Feel</i> name.
     * 
     * @return
     *         the configured <i>Look and Feel</i> name or <code>null</code>
     */
    @XmlElement(name = "lookAndFeel")
    public String getLookAndFeelName()
    {
        return lookAndFeelName;
    }

    /**
     * Set a new <i>Look and Feel</i> name.
     * 
     * @param lookAndFeelName
     *            the new <i>Look and Feel</i> name
     */
    public void setLookAndFeelName(String lookAndFeelName)
    {
        final String oldValue = this.lookAndFeelName;
        this.lookAndFeelName = lookAndFeelName;
        propertyChangeSupport.firePropertyChange(LOOKANDFEELNAME_NAME,
                oldValue, lookAndFeelName);
    }

}
