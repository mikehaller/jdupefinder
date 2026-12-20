/**
 * 
 */
package de.haller.tools.jdupefinder.ui.actions;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.Icon;
import javax.swing.KeyStroke;

import de.haller.tools.jdupefinder.ui.resource.ImageController;
import de.haller.tools.jdupefinder.ui.resource.ResourceController;

/**
 * This action factory produces <code>Action</code> objectgs
 * for use within dialogs.
 * 
 * @author patrick
 */
public class ActionFactory
{
    /** action command key: OK */
    public static final String  ACTIONCOMMAND_OK        = "OK";

    /** action command key: Cancel */
    public static final String  ACTIONCOMMAND_CANCEL    = "Cancel";

    /**
     * Create a configured, internationalized <code>Action</code>.
     * 
     * @param actionKey
     *            the resource key of the action
     * @param actionListener
     * @return the created <code>Action</code> object
     */
    public static Action createAction(final String actionKey,
            final String actionCommand, final ActionListener actionListener)
    {
        final AbstractAction delegate = new AbstractAction()
        {
            /**
             * The <code>serialVersionUID</code> for serialization.
             */
            private static final long   serialVersionUID    = 2017105186351118515L;

            public void actionPerformed(final ActionEvent e)
            {
                // call the delegate
                actionListener.actionPerformed(e);
            }
        };

        delegate.putValue(Action.NAME, actionKey);
        delegate.putValue(Action.ACTION_COMMAND_KEY, actionCommand);

        final String label = ResourceController.getText(actionKey + ".text");
        delegate.putValue(Action.NAME, label);

        // look for a memonic
        final String mnemonic = ResourceController.getTextRaw(actionKey
                + ".mnemonic", null);
        if (null != mnemonic && mnemonic.length() > 0)
        {
            delegate.putValue(Action.MNEMONIC_KEY, Integer.valueOf(mnemonic
                    .charAt(0)));
        }

        // look for a tooltip
        final String tooltip = ResourceController.getTextRaw(actionKey
                + ".tooltip", null);
        if (null != tooltip)
        {
            delegate.putValue(Action.SHORT_DESCRIPTION, tooltip);
        }

        // look for a keystroke
        final String keystroke = ResourceController.getTextRaw(actionKey
                + ".keystroke", null);
        if (null != keystroke)
        {
            final KeyStroke keyStroke = KeyStroke.getKeyStroke(keystroke);
            delegate.putValue(Action.ACCELERATOR_KEY, keyStroke);
        }

        // look for icons
        final String largeIcon = ResourceController.getTextRaw(actionKey
                + ".largeicon", null);
        if (null != largeIcon)
        {
            final Icon icon = ImageController.getInstance().getIcon(largeIcon);
            delegate.putValue(Action.LARGE_ICON_KEY, icon);
        }

        final String smallIcon = ResourceController.getTextRaw(actionKey
                + ".smallicon", null);
        if (null != smallIcon)
        {
            final Icon icon = ImageController.getInstance().getIcon(smallIcon);
            delegate.putValue(Action.SMALL_ICON, icon);
        }

        return delegate;
    }

    public static Action createOK(final ActionListener listener)
    {
        final Action okAction = createAction("ui.dlg.action.ok",
                ACTIONCOMMAND_OK, listener);
        return okAction;
    }

    public static Action createCancel(final ActionListener listener)
    {
        final Action cancelAction = createAction("ui.dlg.action.cancel",
                ACTIONCOMMAND_CANCEL, listener);
        return cancelAction;
    }

}
