/**
 * 
 */
package de.haller.tools.jdupefinder.ui.dialogs;

import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.LookAndFeel;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;

import com.jgoodies.forms.builder.DefaultFormBuilder;
import com.jgoodies.forms.layout.CellConstraints;
import com.jgoodies.forms.layout.FormLayout;

import de.haller.tools.jdupefinder.config.ApplicationConfiguration;
import de.haller.tools.jdupefinder.config.ApplicationConfigurationManager;
import de.haller.tools.jdupefinder.ui.actions.ActionFactory;
import de.haller.tools.jdupefinder.ui.renderer.LookAndFeelListCellRenderer;
import de.haller.tools.jdupefinder.ui.resource.ResourceController;
import de.haller.tools.jdupefinder.utils.Utils;

/**
 * @author patrick
 */
public class PreferencesDialog
    extends JDialog
    implements ActionListener
{
    /**
     * <code>serialVersionUID</code>
     */
    private static final long serialVersionUID = 6993285324216546233L;

    /** The selection of Look & Feel */
    private JComboBox         cbLookAndFeel;

    /**
     * Constructor.
     * 
     * @param owner
     *            the owner frame
     */
    public PreferencesDialog( Frame owner )
    {
        super( owner );

        // setup the rest of the dialog properties
        setTitle( ResourceController.getText( "ui.dlg.preferences.title" ) );
        setResizable( true );

        // FIXME retrieve the current configuration and pre-select the values

        initializeDialog();
        pack();

        Utils.centerComponent( this );
    }

    /**
     * Initialize the <i>Look & Feel</i> dropdown.
     * 
     * @param cbLookAndFeel
     *            the component to receive the values and renderer
     */
    private void initializeLookAndFeel( final JComboBox cbLookAndFeel )
    {
        final List<Object> listOfLookAndFeels = new ArrayList<Object>();

        // 1 - determine available LaFs
        for ( final LookAndFeelInfo lafi : UIManager.getInstalledLookAndFeels() )
        {
            listOfLookAndFeels.add( lafi );
        }
        if( null != UIManager.getAuxiliaryLookAndFeels() )
            for ( final LookAndFeel laf : UIManager.getAuxiliaryLookAndFeels() )
            {
                listOfLookAndFeels.add( laf );
            }

        // 1.1 - install a LaF renderer for the list
        cbLookAndFeel.setRenderer( new LookAndFeelListCellRenderer() );

        final DefaultComboBoxModel model = new DefaultComboBoxModel( listOfLookAndFeels.toArray() );
        cbLookAndFeel.setModel( model );

        // 2 - pre-select the current LaF
        final LookAndFeel lookAndFeel = UIManager.getLookAndFeel();
        model.setSelectedItem( lookAndFeel );
    }

    /**
     * Initialize the dialog controls.
     */
    private void initializeDialog()
    {
        cbLookAndFeel = new JComboBox();
        initializeLookAndFeel( cbLookAndFeel );

        final JButton btnOK = new JButton( ActionFactory.createOK( this ) );
        final JButton btnCancel = new JButton( ActionFactory.createCancel( this ) );

        // 2 - layout them
        final FormLayout layout = new FormLayout( "right:pref, 10px, left:pref:grow", "" );

        final DefaultFormBuilder builder = new DefaultFormBuilder( layout );

        final CellConstraints cc = new CellConstraints();
        builder.appendSeparator( ResourceController.getText( "ui.dlg.preferences.appearance.title" ) );
        builder.append( ResourceController.getText( "ui.dlg.preferences.appearance.lookandfeel" ) );
        builder.append( cbLookAndFeel );
        builder.nextLine();

        // the action buttons
        builder.append( btnOK );
        builder.append( btnCancel );
        builder.nextLine();

        this.setLayout( new BorderLayout() );
        this.getContentPane().add( builder.getPanel(), BorderLayout.CENTER );
    }

    public void actionPerformed( ActionEvent e )
    {
        boolean dismissDialog = false;

        if( ActionFactory.ACTIONCOMMAND_OK.equals( e.getActionCommand() ) )
        {
            // apply the new values
            Object laf = cbLookAndFeel.getSelectedItem();
            if( null != laf )
            {
                try
                {
                    // push into the configuration
                    ApplicationConfiguration config = ApplicationConfigurationManager.getInstance().getDefaultConfiguration();

                    if( laf instanceof LookAndFeel )
                    {
                        final LookAndFeel lookAndFeel = (LookAndFeel)laf;
                        config.setLookAndFeelName( lookAndFeel.getName() );
                        UIManager.setLookAndFeel( lookAndFeel );
                    }
                    else if( laf instanceof LookAndFeelInfo )
                    {
                        final LookAndFeelInfo lookAndFeelInfo = (LookAndFeelInfo)laf;
                        config.setLookAndFeelName( lookAndFeelInfo.getName() );
                        UIManager.setLookAndFeel( ( (LookAndFeelInfo)laf ).getClassName() );
                    }
                    else
                        // unknown object type
                        ;

                }
                catch( final Exception x )
                {
                    // TODO
                    x.printStackTrace();
                }
            }

            dismissDialog = true;
        }
        else if( ActionFactory.ACTIONCOMMAND_CANCEL.equals( e.getActionCommand() ) )
        {
            dismissDialog = true;
        }

        if( dismissDialog )
        {
            this.dispose();
        }
    }
}
