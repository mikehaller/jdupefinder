/**
 * 
 */
package de.haller.tools.jdupefinder.ui.main;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.File;

import de.haller.tools.jdupefinder.ui.model.UIModel;

/**
 * This class encapsulates all listeners and automatic updates that affect the
 * <i>user interface</i>, especially the main frame and it's embedded controls.
 * 
 * @author patrick
 */
public class UIListenerController
{

    /** reference to the main user interface */
    private final UI        ui;

    /** reference to the main user interface model */
    private final UIModel   uiModel;

    /**
     * Constructor.
     * 
     * @param ui
     *            reference to the main user interface
     */
    public UIListenerController(final UI ui)
    {
        super();
        this.ui = ui;
        this.uiModel = UIModel.getInstance();

        // create listeners for the UI model
        createProjectChangeListener();
    }

    /**
     * Install change listener on the project file.
     */
    private void createProjectChangeListener()
    {
        final PropertyChangeListener listener = new PropertyChangeListener()
        {

            public void propertyChange(PropertyChangeEvent evt)
            {

                // update the project title whenever the file changes
                if (UIModel.PROJECTFILE_NAME.equals(evt.getPropertyName()))
                {

                    // Note: when this gets called, the new value has not yet
                    // been set in the model
                    final File projectFile = (File) evt.getNewValue();
                    UIListenerController.this.ui.getMainFrame().setTitle(
                            UIListenerController.this.uiModel
                                    .queryProjectTitle(projectFile));

                    // Enable actions:
                    // also update the action enablement state depending on
                    // whether the current project file is null, read-only or
                    // not
                    if (null == projectFile)
                    {
                        UIListenerController.this.ui.enableAction(
                                UI.ACTION_FILE_SAVE, false);
                    }
                    else
                    {
                        if (projectFile.canWrite())
                        {
                            UIListenerController.this.ui.enableAction(
                                    UI.ACTION_FILE_SAVE, true);
                        }
                        else
                        {
                            UIListenerController.this.ui.enableAction(
                                    UI.ACTION_FILE_SAVE, false);
                        }
                    }
                }
            }
        };
        this.uiModel.propertyChangeSupport()
                .addPropertyChangeListener(listener);
    }
}
