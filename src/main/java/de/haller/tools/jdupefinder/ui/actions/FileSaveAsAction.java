/**
 * $Id: FileSaveAsAction.java,v 1.4 2009/08/24 08:27:41 patrick Exp $
 * Project JDupeFinder (c) 2008 Haller Consulting
 * Created 12.11.2008 00:53:38 by patrick
 */
package de.haller.tools.jdupefinder.ui.actions;

import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileNotFoundException;

import javax.swing.AbstractAction;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.xml.bind.JAXBException;

import de.haller.tools.jdupefinder.persistence.ProjectXMLPersister;
import de.haller.tools.jdupefinder.ui.actions.filter.DupeFinderProjectFileFilter;
import de.haller.tools.jdupefinder.ui.components.MainStatusBar;
import de.haller.tools.jdupefinder.ui.main.UI;
import de.haller.tools.jdupefinder.ui.model.UIModel;
import de.haller.tools.jdupefinder.ui.resource.ResourceController;

/**
 * The type <code>FileSaveAsAction</code> handles the <i>File&rarr;SaveAs</i>
 * menu item.
 * 
 * @author patrick
 * @since 2009-08-10
 */
public class FileSaveAsAction extends AbstractAction
{
    /**
     * serialVersionUID
     */
    private static final long   serialVersionUID    = -8724465020724409399L;

    /*
     * (non-Javadoc)
     * @see
     * java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
     */
    public void actionPerformed(final ActionEvent e)
    {
        final UIModel uiModel = UIModel.getInstance();
        final JFrame mainFrame = UI.getUserInterface().getMainFrame();

        try
        {
            saveFile(uiModel, mainFrame);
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
    private void saveFile(final UIModel uiModel, final JFrame mainFrame)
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

        final String title = ResourceController.getText("ui.dlg.saveas.title");
        fileChooser.setDialogTitle(title);

        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setMultiSelectionEnabled(false);

        fileChooser.setFileFilter(new DupeFinderProjectFileFilter());

        final String statusText;
        final MainStatusBar.EStatusType statusType;

        final int rc = fileChooser.showSaveDialog(mainFrame);
        switch (rc)
        {
            case JFileChooser.APPROVE_OPTION:
                final File selectedFile = fileChooser.getSelectedFile();

                // TODO check for overwriting existing files

                final ProjectXMLPersister persister = new ProjectXMLPersister();
                try
                {
                    persister.save(selectedFile, uiModel.getScanProject());
                }
                catch (FileNotFoundException e)
                {
                    // TODO handle exceptions
                    e.printStackTrace();
                }

                // if this succeeded, accept the selected file as new current
                // project file
                uiModel.setCurrentProjectFile(selectedFile);

                statusText = ResourceController.format(
                        "ui.dlg.saveas.result.save_succeeded", selectedFile
                                .getName());
                statusType = MainStatusBar.EStatusType.SUCCESS;

                break;

            case JFileChooser.CANCEL_OPTION:
                statusText = ResourceController
                        .getText("ui.dlg.saveas.result.save_cancelled");
                statusType = MainStatusBar.EStatusType.INFO;
                break;

            default:
                // shouldn't happen
            case JFileChooser.ERROR_OPTION:
                statusText = ResourceController
                        .getText("ui.dlg.saveas.result.save_error");
                statusType = MainStatusBar.EStatusType.ERROR;
                break;

        }

        // set status message
        UI.getUserInterface().getStatusBar().setStatus(statusType, statusText);
    }
}
