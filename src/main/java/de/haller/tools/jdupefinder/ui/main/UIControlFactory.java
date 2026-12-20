/**
 * $Id$
 * Project JDupeFinder (c) 2008 Haller Consulting
 * Created 12.11.2008 00:28:23 by patrick
 */
package de.haller.tools.jdupefinder.ui.main;

import java.awt.event.ActionListener;

import javax.swing.Action;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;

import de.haller.tools.jdupefinder.ui.actions.ActionFactory;
import de.haller.tools.jdupefinder.ui.resource.ResourceController;

/**
 * The type <code>UIControlFactory</code> supplies useful helper methods for
 * user interface-specific tasks.
 * 
 * @author patrick
 * @since 12.11.2008
 */
public final class UIControlFactory
{
    /** the private singleton instance */
    private static final UIControlFactory   INSTANCE    = new UIControlFactory();

    /**
     * Return the UI control factory instance.
     * 
     * @return the UI control factory instance
     */
    public static UIControlFactory getInstance()
    {
        return INSTANCE;
    }

    /**
     * Create a configured, internationalized <code>JMenu</code>.
     * 
     * @param menuKey
     *            the resource key of the menu
     * @return the created menu object
     */
    public JMenu createMenu(final String menuKey)
    {
        final JMenu menu = new JMenu();
        menu.setName(menuKey);

        final String label = ResourceController.getText(menuKey + ".text");
        menu.setText(label);

        // look for a memonic
        final String mnemonic = ResourceController.getTextRaw(menuKey
                + ".mnemonic", null);
        if (null != mnemonic && mnemonic.length() > 0)
        {
            menu.setMnemonic(mnemonic.charAt(0));
        }

        // look for a tooltip
        final String tooltip = ResourceController.getTextRaw(menuKey
                + ".tooltip", null);
        if (null != tooltip)
        {
            menu.setToolTipText(tooltip);
        }

        // look for a keystroke
        final String keystroke = ResourceController.getTextRaw(menuKey
                + ".keystroke", null);
        if (null != keystroke)
        {
            final KeyStroke keyStroke = KeyStroke.getKeyStroke(keystroke);
            menu.setAccelerator(keyStroke);
        }

        return menu;
    }

    /**
     * Create a configured, internationalized <code>JMenu</code>.
     * 
     * @param menuitemKey
     *            the resource key of the menu
     * @return the created menu object
     */
    public JMenuItem createMenuItem(final String menuitemKey)
    {
        final JMenuItem menuitem = new JMenuItem();
        menuitem.setName(menuitemKey);

        final String label = ResourceController.getText(menuitemKey + ".text");
        menuitem.setText(label);

        // look for a memonic
        final String mnemonic = ResourceController.getTextRaw(menuitemKey
                + ".mnemonic", null);
        if (null != mnemonic && mnemonic.length() > 0)
        {
            menuitem.setMnemonic(mnemonic.charAt(0));
        }

        // look for a tooltip
        final String tooltip = ResourceController.getTextRaw(menuitemKey
                + ".tooltip", null);
        if (null != tooltip)
        {
            menuitem.setToolTipText(tooltip);
        }

        // look for a keystroke
        final String keystroke = ResourceController.getTextRaw(menuitemKey
                + ".keystroke", null);
        if (null != keystroke)
        {
            final KeyStroke keyStroke = KeyStroke.getKeyStroke(keystroke);
            menuitem.setAccelerator(keyStroke);
        }

        return menuitem;
    }

    /**
     * Create a configured, internationalized <code>Action</code>.
     * 
     * @param actionKey
     *            the resource key of the action
     * @param actionCommand
     *            the action's command to be sent within the events
     * @param actionListener
     *            the listener to receive the events
     * @return the created <code>Action</code> object
     */
    public Action createAction(final String actionKey,
            final String actionCommand, final ActionListener actionListener)
    {
        return ActionFactory.createAction(actionKey, actionCommand,
                actionListener);
    }
}
