/**
 * 
 */
package de.haller.tools.jdupefinder.ui.model;

import java.beans.PropertyChangeSupport;
import java.io.File;

import de.haller.tools.jdupefinder.engine.model.ScanProject;
import de.haller.tools.jdupefinder.ui.resource.ResourceController;

/**
 * @author patrick
 * 
 */
public class UIModel {

    /** property name: scan project */
    public static final String SCANPROJECT_NAME = "ScanProject";

    /** property name: (current) project file */
    public static final String PROJECTFILE_NAME = "ProjectFile";

    /** UI data model instance */
    private static UIModel self;

    /**
     * property change support that enables listener getting notified of changes
     * to the UI model
     */
    private final PropertyChangeSupport propertyChangeSupport;

    /** the current scan project, can be <code>null</code> */
    private ScanProject scanProject;

    /**
     * If a project has been opened or <i>saved as</i> this is the file pointing
     * to the project. If a new project has been created, it may be
     * <code>null</code>.
     */
    private File fileCurrentProject;

    /**
     * Constructor.
     */
    private UIModel() {
        super();

        this.propertyChangeSupport = new PropertyChangeSupport(this);
    }

    /**
     * Return an instance of the UI data model.
     * 
     * @return an instance of the UI data model
     */
    public static synchronized UIModel getInstance() {
        if (null == self)
            self = new UIModel();

        return self;
    }

    /**
     * Return the reference to the property change support.
     * 
     * @return the reference to the property change support
     */
    public PropertyChangeSupport propertyChangeSupport() {
        return this.propertyChangeSupport;
    }

    /**
     * Return the current scan project, can be <code>null</code>.
     * 
     * @return the current scan project, can be <code>null</code>
     */
    public ScanProject getScanProject() {
        return this.scanProject;
    }

    /**
     * Set the current scan project, can be <code>null</code>.
     * 
     * @param scanProject
     *            the current scan project, can be <code>null</code>
     */
    public void setScanProject(final ScanProject scanProject) {
        this.propertyChangeSupport.firePropertyChange(SCANPROJECT_NAME,
                this.scanProject, scanProject);
        this.scanProject = scanProject;
    }

    /**
     * If a project has been opened or <i>saved as</i> this is the file pointing
     * to the project. If a new project has been created, it may be
     * <code>null</code>.
     * 
     * @return the current project file
     */
    public File getCurrentProjectFile() {
        return fileCurrentProject;
    }

    /**
     * Set the current project files
     * 
     * @param fileCurrentProject
     *            the new <i>current project files</i>
     */
    public void setCurrentProjectFile(File fileCurrentProject) {
        this.propertyChangeSupport.firePropertyChange(PROJECTFILE_NAME,
                this.fileCurrentProject, fileCurrentProject);
        this.fileCurrentProject = fileCurrentProject;
    }

    /**
     * Return a title string for the current project.
     * 
     * @return a title string for the current project
     */
    public String getCurrentProjectTitle() {
        return queryProjectTitle(this.fileCurrentProject);
    }

    /**
     * Return a title string for the current project.
     * 
     * @param projectFile
     *            the project file to create a title string for
     * @return a title string for the current project
     */
    public String queryProjectTitle(File projectFile) {
        final String title;

        if (null == projectFile) {
            title = ResourceController
                    .getText("ui.main.frame.title.unnamed_project");
        } else {
            title = ResourceController.format(
                    "ui.main.frame.title.named_project", projectFile.getName());
        }

        return title;
    }
}
