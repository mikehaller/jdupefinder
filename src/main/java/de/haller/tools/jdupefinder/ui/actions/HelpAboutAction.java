/**
 * $Id$
 *
 * Project JDupeFinder
 * (c) 2008 Haller Consulting
 *
 * Created 12.11.2008 00:53:38
 *      by patrick
 */
package de.haller.tools.jdupefinder.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JOptionPane;

import de.haller.tools.jdupefinder.ui.main.UI;

/**
 * The type <code>FileExitAction</code> handles the <i>File&rarr;Exit</i> menu
 * item.
 * 
 * @author patrick
 * @since 12.11.2008
 */
public class HelpAboutAction
    extends AbstractAction
{

    /**
     * serialVersionUID
     */
    private static final long serialVersionUID = -1282942509331892711L;

    /*
     * (non-Javadoc)
     * @see
     * java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
     */
    public void actionPerformed( final ActionEvent e )
    {
        JOptionPane.showConfirmDialog( UI.getUserInterface().getMainFrame(),
                                       "Operation not yet supported",
                                       "Operation not yet supported",
                                       JOptionPane.OK_OPTION );
    }
}
