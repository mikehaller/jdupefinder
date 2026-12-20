/**
 * 
 */
package de.haller.tools.jdupefinder.ui.renderer;

import java.awt.Component;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.LookAndFeel;
import javax.swing.UIManager.LookAndFeelInfo;

/**
 * A renderer for <code>ListBoxModel</code> and <code>ComboBoxModel</code>
 * objects containing <code>LookAndFeel</code> objects.
 * 
 * @author patrick
 */
public class LookAndFeelListCellRenderer extends DefaultListCellRenderer
{

    @Override
    public Component getListCellRendererComponent(JList list, Object value,
            int index, boolean isSelected, boolean cellHasFocus)
    {
        final Object v;

        final String strText;
        final String strTooltip;

        if (value instanceof LookAndFeel)
        {
            final LookAndFeel lookAndFeel = (LookAndFeel) value;
            strText = lookAndFeel.getName();
            strTooltip = lookAndFeel.getDescription();
        }
        else if ( value instanceof LookAndFeelInfo )
        {
            final LookAndFeelInfo lookAndFeelInfo = (LookAndFeelInfo) value;
            strText = lookAndFeelInfo.getName();
            strTooltip = lookAndFeelInfo.getClassName();            
        }
        else
        {
            strText = String.valueOf(value);
            strTooltip = null;
        }

        final JLabel c = (JLabel) super.getListCellRendererComponent(list,
                value, index, isSelected, cellHasFocus);

        c.setText(strText);
        c.setToolTipText(strTooltip);

        return c;
    }

}
