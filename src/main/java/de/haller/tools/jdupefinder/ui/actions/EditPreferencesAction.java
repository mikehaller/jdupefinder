/**
 * $Id: EditPreferencesAction.java,v 1.2 2009/08/17 16:21:19 patrick Exp $
 * Project JDupeFinder (c) 2008 Haller Consulting
 * Created 12.11.2008 00:53:38 by patrick
 */
package de.haller.tools.jdupefinder.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

import de.haller.tools.jdupefinder.ui.dialogs.PreferencesDialog;
import de.haller.tools.jdupefinder.ui.main.UI;

/**
 * The type <code>EditPreferencesAction</code> handles the
 * <i>Edit&rarr;Preferences</i> menu
 * item.
 * 
 * @author patrick
 * @since 12.11.2008
 */
public class EditPreferencesAction extends AbstractAction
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
        // Open properties dialog for the current project
        final PreferencesDialog dlg = new PreferencesDialog(UI
                .getUserInterface().getMainFrame());
        dlg.setVisible(true);

        // JOptionPane.showConfirmDialog(UI.getUserInterface().getMainFrame(),
        // "Not yet supported");
    }
}
