/**
 * 
 */
package de.haller.tools.jdupefinder.persistence;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

import de.haller.tools.jdupefinder.config.ApplicationConfiguration;

/**
 * This class provides functions to store and retrieve the <i>user's application
 * configuration</i> to
 * an XML file.
 * 
 * @author patrick
 */
public class ConfigurationXMLPersister
{

    /** the JAX-B context configured for persisting the configuration model */
    private final JAXBContext   jaxbContext;

    /** a JAX-B marshaller for writing XML structures */
    private final Marshaller    jaxbMarshaller;

    /** a JAX-B unmarshaller for reading XML structures */
    private final Unmarshaller  jaxbUnmarshaller;

    /**
     * Constructor.
     * 
     * @throws JAXBException
     */
    public ConfigurationXMLPersister() throws JAXBException
    {
        super();

        // create the JAX-B context
        this.jaxbContext = JAXBContext
                .newInstance(ApplicationConfiguration.class);
        this.jaxbMarshaller = jaxbContext.createMarshaller();
        this.jaxbUnmarshaller = jaxbContext.createUnmarshaller();
    }

    /**
     * Save the specified <i>application configuration</i> to the <i>target
     * file</i>.
     * 
     * @param targetFile
     *            the target file to save the configuration to
     * @param applicationConfiguration
     *            the configuration to save
     * @throws JAXBException
     *             if the marshalling fails
     * @throws FileNotFoundException
     */
    public void save(final File targetFile,
            final ApplicationConfiguration applicationConfiguration)
            throws JAXBException, FileNotFoundException
    {
        final FileOutputStream fos = new FileOutputStream(targetFile);
        try
        {
            this.jaxbMarshaller.marshal(applicationConfiguration, fos);
        }
        finally
        {
            try
            {
                fos.close();
            }
            catch (IOException e)
            {
                // don't care
            }
        }
    }

    /**
     * Read a <i>application configuration</i> from the given file.
     * 
     * @param sourceFile
     *            the input file
     * @return the created <code>ApplicationConfiguration</cod> object
     * @throws JAXBException
     *             if unmarshalling fails
     */
    public ApplicationConfiguration load(final File sourceFile)
            throws JAXBException
    {
        final ApplicationConfiguration applicationConfiguration = (ApplicationConfiguration) this.jaxbUnmarshaller
                .unmarshal(sourceFile);
        return applicationConfiguration;
    }
}
