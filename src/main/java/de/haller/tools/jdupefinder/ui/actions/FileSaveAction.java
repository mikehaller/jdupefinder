/**
 * $Id: FileSaveAction.java,v 1.3 2009/08/24 08:27:41 patrick Exp $
 * Project JDupeFinder (c) 2008 Haller Consulting
 * Created 12.11.2008 00:53:38 by patrick
 */
package de.haller.tools.jdupefinder.ui.actions;

import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileNotFoundException;

import javax.swing.AbstractAction;
import javax.xml.bind.JAXBException;

import de.haller.tools.jdupefinder.persistence.ProjectXMLPersister;
import de.haller.tools.jdupefinder.ui.components.MainStatusBar;
import de.haller.tools.jdupefinder.ui.main.UI;
import de.haller.tools.jdupefinder.ui.model.UIModel;
import de.haller.tools.jdupefinder.ui.resource.ResourceController;

/**
 * The type <code>FileSaveAction</code> handles the <i>File&rarr;Save</i>
 * menu item.
 * 
 * @author patrick
 * @since 2009-08-10
 */
public class FileSaveAction extends AbstractAction
{
    /**
     * serialVersionUID
     */
    // private static final long serialVersionUID = 8547614823875360634L;

    /*
     * (non-Javadoc)
     * @see
     * java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
     */
    public void actionPerformed(final ActionEvent e)
    {
        // Check for known filename
        final UIModel uiModel = UIModel.getInstance();
        final File projectFile = uiModel.getCurrentProjectFile();
        if (null == projectFile || null == uiModel.getScanProject())
        {
            throw new IllegalStateException(
                    "Current project file or Scan Project must not be null");
        }

        try
        {
            saveFile(uiModel, projectFile);
        }
        catch (FileNotFoundException e1)
        {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
        catch (JAXBException e1)
        {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
    }

    /**
     * Save the current project file.
     * 
     * @param uiModel
     *            the current UI model
     * @param projectFile
     *            the project file to save
     * @throws JAXBException
     *             if any JAX-B error occurs
     * @throws FileNotFoundException
     *             if the target file was not found
     */
    private void saveFile(final UIModel uiModel, final File projectFile)
            throws JAXBException, FileNotFoundException
    {
        // Save the project
        final ProjectXMLPersister persister = new ProjectXMLPersister();
        persister.save(projectFile, uiModel.getScanProject());

        final String statusText = ResourceController.format(
                "ui.dlg.saveas.result.save_succeeded", projectFile.getName());
        final MainStatusBar.EStatusType statusType = MainStatusBar.EStatusType.SUCCESS;

        // set status message
        UI.getUserInterface().getStatusBar().setStatus(statusType, statusText);
    }
}
