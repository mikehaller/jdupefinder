/**
 * $Id: ImageController.java,v 1.1 2008/11/13 01:45:57 patrick Exp $ Copyright (c) Haller Consulting. All rights reserved.
 */
package de.haller.tools.jdupefinder.ui.resource;

import java.awt.Image;
import java.awt.Toolkit;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import javax.swing.Icon;
import javax.swing.ImageIcon;

/**
 * @author patrick
 * 
 */
public class ImageController
{
    /** the image cache */
    private final Map<String, Image>     cacheImages;

    /** the icon cache */
    private final Map<String, Icon>      cacheIcons;

    /** private singleton instance */
    private final static ImageController INSTANCE           = new ImageController();

    /** built-in image: help-browser */
    public final static String           IMAGE_HELP_BROWSER = "help-browser.png";

    /**
     * Constructor.<br>
     */
    @SuppressWarnings( "unchecked" )
    private ImageController()
    {
        super();

        this.cacheImages = new HashMap<>();
        this.cacheIcons = new HashMap<>();
    }

    /**
     * Get a reference to the <code>ImageController</code>.
     * 
     * @return a reference to the <code>ImageController</code>
     */
    public static ImageController getInstance()
    {
        return INSTANCE;
    }

    /**
     * Fetch a cached image
     * 
     * @param key
     *            the image key
     * @return the retrieved <code>Image</code> or <code>null</code> if not
     *         found
     */
    public synchronized Image getImage22x22( final String key )
    {
        Image image = this.cacheImages.get( key );
        if( null == image )
        {
            image = loadImage22x22( key );
            this.cacheImages.put( key, image );
        }

        return image;
    }

    /**
     * Load an image from the resources.
     * 
     * @param key
     *            the key which is used as resource name
     * @return the retrieved <code>Image</code> or <code>null</code> if not
     *         found
     */
    private Image loadImage22x22( final String key )
    {
        final String imagePath = "images22x22/" + key;

        final URL urlImage = ImageController.class.getResource( imagePath );
        final Image image = Toolkit.getDefaultToolkit().createImage( urlImage );

        return image;
    }

    /**
     * Fetch a cached <code>Icon</code>.
     * 
     * @param key
     *            the icon key
     * @return the retrieved <code>Icon</code> or <code>null</code> if not found
     */
    public synchronized Icon getIcon( final String key )
    {
        Icon icon = this.cacheIcons.get( key );
        if( null == icon )
        {
            final Image imageLarge = getImage22x22( key );
            if( null != imageLarge )
            {
                // scale the image?
                // imageLarge.getScaledInstance( 0, 0, 0 )
                icon = new ImageIcon( imageLarge );

                this.cacheIcons.put( key, icon );
            }
        }

        return icon;
    }
}
