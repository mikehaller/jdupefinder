/**
 * $Id: SignatureFactory.java,v 1.1 2008/01/07 05:38:14 patrick Exp $ Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.engine.signature;

import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

/**
 * A factory that takes a file and synchronously calculates a set of requested
 * <code>IFileSignature</code>s.
 * 
 * @author patrick
 */
public class SignatureFactory
{
    /**
     * map of registered <code>ISignatureCalculator</code> by their supported
     * <code>EFileSignatureId</code>s.
     */
    private final Map<EFileSignatureId, ISignatureCalculator> mapOfCalculators;

    /**
     * Constructor.<br>
     */
    public SignatureFactory()
    {
        this.mapOfCalculators = new HashMap<EFileSignatureId, ISignatureCalculator>();
    }

    /**
     * Register the specified calculator
     * 
     * @param calculator
     *            the calculator to register
     */
    void registerSignatureCalculator( final ISignatureCalculator calculator )
    {
        this.mapOfCalculators.put( calculator.supportedFileSignatureId(), calculator );
    }

    /**
     * Calculate the requested <code>IFileSignature</code>s.
     * 
     * @param inputFile
     *            the input file
     * @param signatureIds
     *            an array of <code>EFileSignatureId</code>
     * @return an array of calculated <code>IFileSignature</code>
     * @throws IOException
     *             for any i/o-related problem
     * @throws NoSuchAlgorithmException
     *             if a non-satisfieable request for a signature was encountered
     */
    public IFileSignature[] calculateSignatures( final File inputFile, final EFileSignatureId[] signatureIds )
        throws IOException, NoSuchAlgorithmException
    {
        // 1 - aggregate the registered signature calculators
        final ISignatureCalculator[] calculators = new ISignatureCalculator[ signatureIds.length ];
        {
            for ( int index = 0; index < signatureIds.length; ++index )
            {
                // get the requested signature calculator
                final ISignatureCalculator calculator = this.mapOfCalculators.get( signatureIds[index] );
                if( null == calculator )
                {
                    // an unknown signature calculator was encountered
                    throw new NoSuchAlgorithmException( String.valueOf( signatureIds[index] ) );
                }

                calculators[index] = calculator;
            }
        }

        // 2 - open the file
        // (@todo NIO file channel?)
        
        // @todo fixme
        return null;
    }
}
