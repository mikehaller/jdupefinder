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

import de.haller.tools.jdupefinder.engine.model.ScanDirectory;
import de.haller.tools.jdupefinder.engine.model.ScanGroup;
import de.haller.tools.jdupefinder.engine.model.ScanProject;

/**
 * This class provides functions to store and retrieve a <i>scan project</i> to
 * an XML file.
 * 
 * @author patrick
 */
public class ProjectXMLPersister
{

    /** the JAX-B context configured for persisting the project model */
    private final JAXBContext  jaxbContext;

    /** a JAX-B marshaller for writing XML structures */
    private final Marshaller   jaxbMarshaller;

    /** a JAX-B unmarshaller for reading XML structures */
    private final Unmarshaller jaxbUnmarshaller;

    /**
     * Constructor.
     * 
     * @throws JAXBException
     */
    public ProjectXMLPersister()
        throws JAXBException
    {
        super();

        // create the JAX-B context
        this.jaxbContext = JAXBContext.newInstance( ScanProject.class, ScanGroup.class, ScanDirectory.class );
        this.jaxbMarshaller = jaxbContext.createMarshaller();
        this.jaxbUnmarshaller = jaxbContext.createUnmarshaller();
    }

    /**
     * Save the specified <i>scan project</i> to the <i>target file</i>.
     * 
     * @param targetFile
     *            the target file to save the project to
     * @param scanProject
     *            the project to save
     * @throws JAXBException
     *             if the marshalling fails
     * @throws FileNotFoundException
     */
    public void save( final File targetFile, final ScanProject scanProject )
        throws JAXBException, FileNotFoundException
    {
        final FileOutputStream fos = new FileOutputStream( targetFile );
        try
        {
            this.jaxbMarshaller.marshal( scanProject, fos );
        }
        finally
        {
            try
            {
                fos.close();
            }
            catch( IOException e )
            {
                // don't care
            }
        }
    }

    /**
     * Read a <i>scan project</i> from the given file.
     * 
     * @param sourceFile
     *            the input file
     * @return the created <code>ScanProject</cod> object
     * @throws JAXBException
     *             if unmarshalling fails
     */
    public ScanProject load( final File sourceFile )
        throws JAXBException
    {
        final ScanProject project = (ScanProject)this.jaxbUnmarshaller.unmarshal( sourceFile );
        return project;
    }
}
