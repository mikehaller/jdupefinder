/**
 * $Id$
 *
 * Project JDupeFinder
 * (c) 2009 Haller Consulting
 *
 * Created 02.11.2009 22:31:35
 *      by patrick
 */
package de.haller.tools.jdupefinder.ui.main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.LookAndFeel;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;

import de.haller.tools.jdupefinder.config.ApplicationConfiguration;
import de.haller.tools.jdupefinder.utils.Utils;

/**
 * The type <code>UIInitializer</code> is used to initialize the application
 * from a given <i>configurationr repository</i>.
 * 
 * @author patrick
 * @since 02.11.2009
 */
public class UIInitializer
{

    /** reference to the configuration repository */
    private final ApplicationConfiguration configuration;

    /**
     * Constructor.<br>
     * Initialize the application from the supplied configuration.
     * 
     * @param configuration
     *            the configuration repository
     */
    public UIInitializer( final ApplicationConfiguration configuration )
    {
        super();
        this.configuration = configuration;
    }

    /**
     * Initialize the look and feel. We use the default Look & Feel in all cases
     * where a special Look & Feel cannot be determined.
     */
    private void initializeLookAndFeel()
    {
        // 1 - Look & Feel
        if( !Utils.isEmpty( configuration.getLookAndFeelName() ) )
        {
            final String lafiName = configuration.getLookAndFeelName();
            final List<LookAndFeelInfo> listOfLAFs = new ArrayList<LookAndFeelInfo>();
            listOfLAFs.addAll( Arrays.asList( UIManager.getInstalledLookAndFeels() ) );

            final LookAndFeel[] auxiliaryLAFs = UIManager.getAuxiliaryLookAndFeels();
            if( null != auxiliaryLAFs )
            {
                for ( final LookAndFeel laf : auxiliaryLAFs )
                {
                    final LookAndFeelInfo lafi = new LookAndFeelInfo( laf.getName(), laf.getClass().getName() );
                    listOfLAFs.add( lafi );
                }
            }

            // scan for a matching LAFInfo
            LookAndFeelInfo selectedLookAndFeelInfo = null;
            for ( final LookAndFeelInfo lafi : listOfLAFs )
            {
                if( lafi.getName().equals( lafiName ) )
                {
                    selectedLookAndFeelInfo = lafi;
                    break;
                }
            }

            if( null != selectedLookAndFeelInfo )
            {
                try
                {
                    UIManager.setLookAndFeel( selectedLookAndFeelInfo.getClassName() );
                }
                catch( Exception e )
                {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Do the initialization.
     */
    public void initialize()
    {
        initializeLookAndFeel();
    }

}
