/**
 * $Id: FileNewAction.java,v 1.4 2009/08/14 07:43:50 patrick Exp $
 * Project JDupeFinder (c) 2008 Haller Consulting
 * Created 12.11.2008 00:53:38 by patrick
 */
package de.haller.tools.jdupefinder.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

import de.haller.tools.jdupefinder.engine.model.ScanProject;
import de.haller.tools.jdupefinder.ui.components.MainStatusBar;
import de.haller.tools.jdupefinder.ui.main.UI;
import de.haller.tools.jdupefinder.ui.model.UIModel;
import de.haller.tools.jdupefinder.ui.resource.ResourceController;

/**
 * The type <code>FileNewAction</code> handles the <i>File&rarr;New</i> menu
 * item.
 * 
 * @author patrick
 * @since 12.11.2008
 */
public class FileNewAction extends AbstractAction
{
    /**
     * serialVersionUID
     */
    private static final long   serialVersionUID    = 8547614823875360634L;

    /*
     * (non-Javadoc)
     * @see
     * java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
     */
    public void actionPerformed(final ActionEvent e)
    {
        // TODO check for unsaved changes
        // TODO check for running scans

        UIModel.getInstance().setScanProject(new ScanProject());
        UIModel.getInstance().setCurrentProjectFile(null);

        // set status message
        final String statusText = ResourceController
                .getText("ui.dlg.new.result.new_succeeded");
        final MainStatusBar.EStatusType statusType = MainStatusBar.EStatusType.SUCCESS;

        UI.getUserInterface().getStatusBar().setStatus(statusType, statusText);

    }
}
