/**
 * 
 */
package de.haller.tools.jdupefinder.ui.components;

import java.awt.BorderLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JTextArea;
import javax.swing.border.EtchedBorder;

/**
 * @author patrick
 * 
 */
public class MainStatusBar extends JComponent {

    public enum EStatusType {
        /** used for pure information messages */
        INFO,

        /** used for success messages */
        SUCCESS,

        /** used to warn the user of a problem */
        WARNING,

        /** used to indicate an error */
        ERROR;
    }

    /** the control display the status text in */
    private JTextArea statusText;

    /**
     * Constructor.
     */
    public MainStatusBar() {
        createEmbeddedComponents();
    }

    /**
     * Set the status type and text. The component may decide itself how to
     * display this information.
     * 
     * @param type
     *            the status type, see <code>EStatusType</code>
     * @param statusText
     *            the status text to display
     */
    public void setStatus(final EStatusType type, final String statusText) {
        this.statusText.setText(statusText);
    }

    @Override
    public void setSize(int width, int height) {
        super.setSize(width, height);

        // resize the embedded components
        this.statusText.setSize(width, height);
    }

    private void createEmbeddedComponents() {
        this.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED));

        this.statusText = new JTextArea();
        this.statusText.setMargin(new Insets(2, 2, 2, 2));

        this.setLayout(new BorderLayout());
        this.add(this.statusText, BorderLayout.CENTER);
    }
}
