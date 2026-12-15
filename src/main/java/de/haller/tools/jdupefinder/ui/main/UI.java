/**
 * $Id$ Project JDupeFinder (c) 2008 Haller Consulting Created 11.11.2008
 * 23:59:08 by patrick
 */
package de.haller.tools.jdupefinder.ui.main;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.FileNotFoundException;

import javax.swing.Action;
import javax.swing.ActionMap;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JToolBar;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.xml.bind.JAXBException;

import de.haller.tools.jdupefinder.config.ApplicationConfiguration;
import de.haller.tools.jdupefinder.config.ApplicationConfigurationManager;
import de.haller.tools.jdupefinder.ui.actions.EditPreferencesAction;
import de.haller.tools.jdupefinder.ui.actions.EditPropertiesAction;
import de.haller.tools.jdupefinder.ui.actions.FileExitAction;
import de.haller.tools.jdupefinder.ui.actions.FileNewAction;
import de.haller.tools.jdupefinder.ui.actions.FileOpenAction;
import de.haller.tools.jdupefinder.ui.actions.FileSaveAction;
import de.haller.tools.jdupefinder.ui.actions.FileSaveAsAction;
import de.haller.tools.jdupefinder.ui.actions.HelpAboutAction;
import de.haller.tools.jdupefinder.ui.components.MainStatusBar;
import de.haller.tools.jdupefinder.ui.resource.ResourceController;
import de.haller.tools.jdupefinder.utils.Utils;

/**
 * The type <code>UI</code> is used to startup the graphical user interface of
 * <i>JDupeFinder</i>.
 * 
 * @author patrick
 * @since 11.11.2008
 */
public class UI
{
    /** the main frame */
    private final JFrame         mainFrame;

    /** the main status bar */
    private MainStatusBar        statusBar;

    /** static main UI reference */
    private static UI            ui;

    /** action handle: File&rarr;New */
    public final static String   ACTION_FILE_NEW         = "action.file_new";

    /** action handle: File&rarr;Open ... */
    public final static String   ACTION_FILE_OPEN        = "action.file_open";

    /** action handle: File&rarr;Save */
    public final static String   ACTION_FILE_SAVE        = "action.file_save";

    /** action handle: File&rarr;Save as ... */
    public final static String   ACTION_FILE_SAVEAS      = "action.file_saveas";

    /** action handle: File&rarr;Exit */
    public final static String   ACTION_FILE_EXIT        = "action.file_exit";

    /** action handle: Edit&rarr;Properties */
    public final static String   ACTION_EDIT_PROPERTIES  = "action.edit_properties";

    /** action handle: Edit&rarr;Preferences */
    public final static String   ACTION_EDIT_PREFERENCES = "action.edit_preferences";

    /** action handle: Help&rarr;About */
    public final static String   ACTION_HELP_ABOUT       = "action.help_about";

    /** map of registered actions */
    private ActionMap            actionMap;

    /**
     * Associated controller for all the listeners and property change support
     * that affect the main user interface.
     */
    private UIListenerController uiListenerController;

    /**
     * Main program entry.
     * 
     * @param args
     *            array of command-line arguments
     * @throws JAXBException
     */
    public static void main( final String[] args )
        throws JAXBException
    {
        ui = new UI();
        ui.show();
    }

    /**
     * Return a reference to the main user interface.
     * 
     * @return a reference to the main user interface
     */
    public static UI getUserInterface()
    {
        return ui;
    }

    /**
     * Return a reference to the current appication main frame.
     * 
     * @return a reference to the current appication main frame
     */
    public JFrame getMainFrame()
    {
        return this.mainFrame;
    }

    /**
     * Return a reference to the main status bar.
     * 
     * @return a reference to the main status bar.
     */
    public MainStatusBar getStatusBar()
    {
        return this.statusBar;
    }

    /**
     * Constructor.
     * 
     * @throws JAXBException
     *             if reading the configuration failed
     */
    private UI()
        throws JAXBException
    {
        super();

        // Initialize the application configuration
        final ApplicationConfiguration configuration = ApplicationConfigurationManager.getInstance().getDefaultConfiguration();

        // Apply the configuration, e. g. set the layout
        final UIInitializer initializer = new UIInitializer( configuration );
        initializer.initialize();

        this.mainFrame = createMainFrame();
        this.uiListenerController = new UIListenerController( this );
    }

    /**
     * Setup the main window frame.
     * 
     * @return the main window frame
     */
    private JFrame createMainFrame()
    {
        final String i18nTitle = ResourceController.getText( "ui.main.frame.title" );
        final JFrame mainFrame = new JFrame( i18nTitle );

        // standard properties of the main frame
        mainFrame.setLocationByPlatform( true );
        mainFrame.setDefaultCloseOperation( JFrame.DISPOSE_ON_CLOSE );
        installWindowListener( mainFrame );

        // setup the main menu
        mainFrame.setJMenuBar( createMenuBar() );

        // setup the window layout and add some components
        final BorderLayout layout = new BorderLayout();
        mainFrame.setLayout( layout );

        mainFrame.add( createToolBar(), BorderLayout.NORTH );

        // create a status bar and add it to the SOUTH
        this.statusBar = new MainStatusBar();
        mainFrame.add( this.statusBar, BorderLayout.SOUTH );

        final Dimension preferredSize = new Dimension( 640, 480 );
        mainFrame.setPreferredSize( preferredSize );
        mainFrame.setSize( preferredSize );

        return mainFrame;
    }

    /**
     * Lookup the requested <i>action</i> by the specified <code>id</code>.
     * 
     * @param id
     *            the identifier of the action to lookup
     * @return the found <code>Action</code> or <code>null</code> if not found
     */
    public Action getAction( final String id )
    {
        if( null == this.actionMap )
        {
            this.actionMap = createActions();
        }

        return this.actionMap.get( id );
    }

    /**
     * Enable or disable an action identified by the specified <code>id</code>.
     * 
     * @param id
     *            the identifier of the action to enable or disable
     * @param state
     *            <code>true</code> to enable the action,<br>
     *            <code>false</code> to disable the action
     */
    public void enableAction( final String id, final boolean state )
    {
        final Action action = getAction( id );
        action.setEnabled( state );
    }

    /**
     * Instanciate the known actions.
     * 
     * @return a map of known actions
     */
    private ActionMap createActions()
    {
        final UIControlFactory ui = UIControlFactory.getInstance();
        final ActionMap am = new ActionMap();

        // File actions
        final Action actionFileNew = ui.createAction( "ui.main.menu.file_new", ACTION_FILE_NEW, new FileNewAction() );
        am.put( ACTION_FILE_NEW, actionFileNew );

        final Action actionFileOpen = ui.createAction( "ui.main.menu.file_open", ACTION_FILE_OPEN, new FileOpenAction() );
        am.put( ACTION_FILE_OPEN, actionFileOpen );

        final Action actionFileSave = ui.createAction( "ui.main.menu.file_save", ACTION_FILE_SAVE, new FileSaveAction() );
        am.put( ACTION_FILE_SAVE, actionFileSave );

        final Action actionFileSaveAs = ui.createAction( "ui.main.menu.file_saveas", ACTION_FILE_SAVEAS, new FileSaveAsAction() );
        am.put( ACTION_FILE_SAVEAS, actionFileSaveAs );

        final Action actionFileExit = ui.createAction( "ui.main.menu.file_exit", ACTION_FILE_EXIT, new FileExitAction() );
        am.put( ACTION_FILE_EXIT, actionFileExit );

        final Action actionEditPreferences = ui.createAction( "ui.main.menu.edit_preferences",
                                                              ACTION_EDIT_PREFERENCES,
                                                              new EditPreferencesAction() );
        am.put( ACTION_EDIT_PREFERENCES, actionEditPreferences );

        final Action actionEditProperties = ui.createAction( "ui.main.menu.edit_properties",
                                                             ACTION_EDIT_PROPERTIES,
                                                             new EditPropertiesAction() );
        am.put( ACTION_EDIT_PROPERTIES, actionEditProperties );

        // Help actions
        final Action actionHelpAbout = ui.createAction( "ui.main.menu.help_about", ACTION_HELP_ABOUT, new HelpAboutAction() );
        am.put( ACTION_HELP_ABOUT, actionHelpAbout );

        return am;
    }

    /**
     * Create the main toolbar.
     * 
     * @return the created toolbar
     */
    private JToolBar createToolBar()
    {
        final JToolBar toolBar = new JToolBar( JToolBar.HORIZONTAL );

        toolBar.add( getAction( ACTION_FILE_NEW ) );
        toolBar.add( getAction( ACTION_FILE_OPEN ) );
        toolBar.addSeparator();
        toolBar.add( getAction( ACTION_FILE_SAVE ) );
        toolBar.addSeparator();
        toolBar.add( getAction( ACTION_HELP_ABOUT ) );

        return toolBar;
    }

    /**
     * Create the main menu bar.
     * 
     * @return the created menu bar
     */
    private JMenuBar createMenuBar()
    {
        final JMenuBar menuBar = new JMenuBar();
        final UIControlFactory ui = UIControlFactory.getInstance();

        // File
        {
            final JMenu menuFile = ui.createMenu( "ui.main.menu.file" );

            final JMenuItem menuitemFileNew = new JMenuItem();
            menuitemFileNew.setAction( getAction( ACTION_FILE_NEW ) );
            menuFile.add( menuitemFileNew );

            final JMenuItem menuitemFileOpen = ui.createMenuItem( "ui.main.menu.file_open" );
            menuitemFileOpen.setAction( getAction( ACTION_FILE_OPEN ) );
            menuFile.add( menuitemFileOpen );

            menuFile.addSeparator();

            final JMenuItem menuitemFileSave = ui.createMenuItem( "ui.main.menu.file_save" );
            menuitemFileSave.setAction( getAction( ACTION_FILE_SAVE ) );
            menuFile.add( menuitemFileSave );

            final JMenuItem menuitemFileSaveAs = ui.createMenuItem( "ui.main.menu.file_saveas" );
            menuitemFileSaveAs.setAction( getAction( ACTION_FILE_SAVEAS ) );
            menuFile.add( menuitemFileSaveAs );

            final JMenuItem menuitemFileExit = new JMenuItem();
            {
                menuFile.addSeparator();
                menuFile.add( menuitemFileExit );

                menuitemFileExit.setAction( getAction( ACTION_FILE_EXIT ) );
            }

            menuBar.add( menuFile );
        }

        // Edit
        {
            final JMenu menuEdit = ui.createMenu( "ui.main.menu.edit" );

            final JMenuItem menuitemEditProperties = new JMenuItem();
            menuitemEditProperties.setAction( getAction( ACTION_EDIT_PROPERTIES ) );
            menuEdit.add( menuitemEditProperties );

            menuEdit.addSeparator();

            final JMenuItem menuitemEditPreferences = new JMenuItem();
            menuitemEditPreferences.setAction( getAction( ACTION_EDIT_PREFERENCES ) );
            menuEdit.add( menuitemEditPreferences );

            menuBar.add( menuEdit );
        }

        // Help
        {
            final JMenu menuHelp = ui.createMenu( "ui.main.menu.help" );

            final JMenuItem menuitemHelpAbout = new JMenuItem();
            menuHelp.add( menuitemHelpAbout );

            menuitemHelpAbout.setAction( getAction( ACTION_HELP_ABOUT ) );

            menuBar.add( menuHelp );
        }

        return menuBar;
    }

    /**
     * Install essential operations upon window behavior.
     * 
     * @param mainFrame
     *            the main frame to install the listener on
     */
    private void installWindowListener( final JFrame mainFrame )
    {
        final WindowListener windowListener = new WindowAdapter()
        {
            /**
             * Invoked when a window is in the process of being closed. The
             * close operation can be overridden at this point.
             */
            public void windowClosing( WindowEvent e )
            {
                UI.getUserInterface().terminate();
            }
        };
        mainFrame.addWindowListener( windowListener );
    }

    /**
     * Show the main window.
     */
    private void show()
    {
        this.mainFrame.setVisible( true );
    }

    /**
     * Shut down the application.
     * 
     * @return <code>true</code> if the application may really close,<br>
     *         <code>false</code> if the application may not close and the
     *         operation is aborted.
     */
    public boolean terminate()
    {
        // TODO check for any pending jobs
        // TODO display a discardable safety confirmation dialog

        // save the configuration
        try
        {
            ApplicationConfigurationManager.getInstance().saveUserConfiguration();
        }
        catch( Exception e )
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        // finally terminate
        System.exit( 0 );

        return true;
    }
}
