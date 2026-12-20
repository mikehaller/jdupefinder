/**
 * $Id: FileOpenAction.java,v 1.3 2009/08/24 08:27:41 patrick Exp $
 * Project JDupeFinder (c) 2008 Haller Consulting
 * Created 12.11.2008 00:53:38 by patrick
 */
package de.haller.tools.jdupefinder.ui.actions;

import java.awt.event.ActionEvent;
import java.io.File;

import javax.swing.AbstractAction;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.xml.bind.JAXBException;

import de.haller.tools.jdupefinder.engine.model.ScanProject;
import de.haller.tools.jdupefinder.persistence.ProjectXMLPersister;
import de.haller.tools.jdupefinder.ui.actions.filter.DupeFinderProjectFileFilter;
import de.haller.tools.jdupefinder.ui.components.MainStatusBar;
import de.haller.tools.jdupefinder.ui.main.UI;
import de.haller.tools.jdupefinder.ui.model.UIModel;
import de.haller.tools.jdupefinder.ui.resource.ResourceController;

/**
 * The type <code>FileOpenAction</code> handles the <i>File&rarr;Open</i> menu
 * item.
 * 
 * @author patrick
 * @since 2009-08-10
 */
public class FileOpenAction extends AbstractAction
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
        // TODO check for unsaved changes
        // TODO check for running scans

        // Open and read the scan project
        final UIModel uiModel = UIModel.getInstance();
        final JFrame mainFrame = UI.getUserInterface().getMainFrame();

        try
        {
            openFile(uiModel, mainFrame);
        }
        catch (JAXBException e1)
        {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
    }

    /**
     * @param uiModel
     * @param mainFrame
     * @throws JAXBException
     */
    private void openFile(final UIModel uiModel, final JFrame mainFrame)
            throws JAXBException
    {
        // 1 - open file requester
        final JFileChooser fileChooser;
        if (null != uiModel.getCurrentProjectFile())
        {
            // open the requester in the last directory
            fileChooser = new JFileChooser(uiModel.getCurrentProjectFile()
                    .getParentFile());
            fileChooser.setSelectedFile(uiModel.getCurrentProjectFile());
        }
        else
        {
            // leave it to the system of where to open the requester
            fileChooser = new JFileChooser();
        }

        final String title = ResourceController.getText("ui.dlg.open.title");
        fileChooser.setDialogTitle(title);

        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setMultiSelectionEnabled(false);

        fileChooser.setFileFilter(new DupeFinderProjectFileFilter());

        final String statusText;
        final MainStatusBar.EStatusType statusType;

        final int rc = fileChooser.showOpenDialog(mainFrame);
        final File selectedFile = fileChooser.getSelectedFile();
        switch (rc)
        {
            case JFileChooser.APPROVE_OPTION:
                final ProjectXMLPersister persister = new ProjectXMLPersister();
                final ScanProject loadedProject = persister.load(selectedFile);
                uiModel.setScanProject(loadedProject);

                // if this succeeded, accept the selected file as new current
                // project file
                uiModel.setCurrentProjectFile(selectedFile);

                statusText = ResourceController.format(
                        "ui.dlg.open.result.open_succeeded", selectedFile
                                .getName());
                statusType = MainStatusBar.EStatusType.SUCCESS;

                break;

            case JFileChooser.CANCEL_OPTION:
                statusText = ResourceController
                        .getText("ui.dlg.open.result.open_cancelled");
                statusType = MainStatusBar.EStatusType.INFO;
                break;

            default:
                // shouldn't happen
            case JFileChooser.ERROR_OPTION:
                statusText = ResourceController
                        .format("ui.dlg.open.result.open_error", selectedFile
                                .getName());
                statusType = MainStatusBar.EStatusType.ERROR;
                break;

        }

        // set status message
        UI.getUserInterface().getStatusBar().setStatus(statusType, statusText);
    }
}
