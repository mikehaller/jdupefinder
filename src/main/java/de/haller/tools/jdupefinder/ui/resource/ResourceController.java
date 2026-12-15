/**
 * $Id$
 * 
 * Project JDupeFinder
 * (c) 2008 Haller Consulting
 * 
 * Created 12.11.2008 00:01:50
 *      by patrick
 */
package de.haller.tools.jdupefinder.ui.resource;

import java.text.MessageFormat;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/**
 * The type <code>ResourceController</code> is used to lookup resources
 * (internationalized texts and graphics) from the resource files.
 * 
 * @author patrick
 * @since 12.11.2008
 */
public class ResourceController
{
    /** the basename for resource lookup */
    private final static String basename = ResourceController.class.getPackage().getName() + ".texts";

    /**
     * Lookup an internationalized resource text by the specified
     * <code>key</code>.
     * 
     * @param key
     *            the resource key to lookup
     * @return the retrieved text
     */
    public static String getText( final String key )
    {
        try
        {
            final ResourceBundle bundle = ResourceBundle.getBundle( basename );
            return bundle.getString( key );
        }
        catch( final MissingResourceException e )
        {
            return "Missing Resource [" + key + "]";
        }
    }

    /**
     * Lookup an internationalized resource text by the specified
     * <code>key</code>. If the resource is not available, return the specified
     * <code>defaultValue</code> instead. This allows to detect whether a
     * resource is available or not without handling any
     * <code>MissingResourceException</code>.
     * 
     * @param key
     *            the resource key to lookup
     * @param defaultValue
     *            the default value to return if the requested resource is not
     *            available
     * @return the retrieved text or the default text if the requested resource
     *         is not available
     */
    public static String getTextRaw( final String key, final String defaultText )
    {
        try
        {
            final ResourceBundle bundle = ResourceBundle.getBundle( basename );
            return bundle.getString( key );
        }
        catch( final MissingResourceException e )
        {
            return defaultText;
        }
    }

    /**
     * Return an internationalized, formatted text.
     * 
     * @param key
     *            the resource key to lookup
     * @param params
     *            the parameters to format into the message
     * @return the formatted message
     */
    public static String format( final String key, final Object... params )
    {
        final String raw = getText( key );
        final String result = MessageFormat.format( raw, params );
        return result;
    }
}
