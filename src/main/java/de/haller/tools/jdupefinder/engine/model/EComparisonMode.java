/*
 * EComparisonMode.java
 *
 * Created on 22. August 2007, 09:30
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package de.haller.tools.jdupefinder.engine.model;

/**
 *
 * @author patrick
 */
public enum EComparisonMode {
    
    /**
     * Compare two files by first their size and then by their contents' MD5 checksum
     */
    CHECKSUM_SIZE_AND_MD5,
    
    /**
     * Compare two files by building a [0..255] histogram table containing percentages
     * of occurances of each value within the file. Computes the <i>similarity</i> by
     * comparing the two histogram tables.
     */
    BINARY_SIMILARITY,
    
    MP3_TAGS,
    
    FILENAME_AND_EXTENSION
}
