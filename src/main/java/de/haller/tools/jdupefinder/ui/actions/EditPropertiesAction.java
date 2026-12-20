/**
 * $Id: EditPropertiesAction.java,v 1.1 2009/08/16 08:45:00 patrick Exp $
 * Project JDupeFinder (c) 2008 Haller Consulting
 * Created 12.11.2008 00:53:38 by patrick
 */
package de.haller.tools.jdupefinder.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JOptionPane;

import de.haller.tools.jdupefinder.ui.main.UI;

/**
 * The type <code>EditPropertiesAction</code> handles the
 * <i>Edit&rarr;Properties</i> menu
 * item.
 * 
 * @author patrick
 * @since 12.11.2008
 */
public class EditPropertiesAction extends AbstractAction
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
        // TODO open properties dialog for the current project
        JOptionPane.showConfirmDialog(UI.getUserInterface().getMainFrame(),
                "Not yet supported");
    }
}
