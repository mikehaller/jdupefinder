/**
 * 
 */
package de.haller.tools.jdupefinder.config;

import java.io.File;
import java.io.FileNotFoundException;

import javax.xml.bind.JAXBException;

import de.haller.tools.jdupefinder.io.path.Path;
import de.haller.tools.jdupefinder.persistence.ConfigurationXMLPersister;

/**
 * @author patrick
 */
public class ApplicationConfigurationManager
{
    /** self-reference */
    private final static ApplicationConfigurationManager self = new ApplicationConfigurationManager();

    /** managed instance of a configuration repository */
    private ApplicationConfiguration                     configuration;

    /**
     * Get an instance of the <code>ApplicationConfigurationManager</code>.
     * 
     * @return an instance of the <code>ApplicationConfigurationManager</code>
     */
    public static ApplicationConfigurationManager getInstance()
    {
        return self;
    }

    /**
     * Private constructor.
     */
    private ApplicationConfigurationManager()
    {
        super();
    }

    /**
     * Return the filename for the user's application configuration.
     * 
     * @return the filename for the user's application configuration
     */
    public String queryUserConfigurationFileName()
    {
        final Path userPrefFile = Path.getUserDirectory();
        userPrefFile.appendDirectory( ".jdupefinder" );
        userPrefFile.makeDirectory();
        
        userPrefFile.append( "config.xml" );

        return userPrefFile.getAbsolutePath();
    }

    /**
     * Return a reference to the managed configuration repository.
     * 
     * @return a reference to the managed configuration repository
     * @throws JAXBException
     *             if the default configuration cannot be read
     */
    public synchronized ApplicationConfiguration getDefaultConfiguration()
        throws JAXBException
    {
        if( null == this.configuration )
        {
            final String configFile = queryUserConfigurationFileName();
            final ConfigurationXMLPersister configPersister = new ConfigurationXMLPersister();
            try
            {
                this.configuration = configPersister.load( new File( configFile ) );
            }
            catch( final Exception e )
            {
                e.printStackTrace();

                // failed to read configuration, use a blank default
                this.configuration = new ApplicationConfiguration();
            }
        }

        return this.configuration;
    }

    /**
     * Save user's configuration.
     * 
     * @throws JAXBException
     *             if saving the configuration failed
     * @throws FileNotFoundException
     *             if the destination file was not found
     */
    public void saveUserConfiguration()
        throws JAXBException, FileNotFoundException
    {
        if( null != this.configuration )
        {
            // @@@PH only save if configuration was modified

            final String configFile = queryUserConfigurationFileName();
            final ConfigurationXMLPersister configPersister = new ConfigurationXMLPersister();
            configPersister.save( new File( configFile ), this.configuration );
        }
    }

    // TODO saveUserConfiguration (automatically if changed)
    // TODO loadUserConfiguration
    // TODO safeDefaultUserConfiguration
    // TODO attach listeners to user configuration
}
