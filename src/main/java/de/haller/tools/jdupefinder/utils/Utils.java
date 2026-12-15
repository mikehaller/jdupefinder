/**
 * 
 */
package de.haller.tools.jdupefinder.utils;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Point;

/**
 * @author patrick
 */
public class Utils
{

    /**
     * Determine if <code>text</code> is an empty string.
     * 
     * @param text
     *            the text to examine
     * @return <code>true</code> if <code>text</code> is empty or only consists
     *         of white-spaces,<br>
     *         <code>false</code> if otherwise
     */
    public static boolean isEmpty( String text )
    {
        if( null == text )
            return true;

        if( 0 == text.length() )
            return true;

        if( 0 == text.trim().length() )
            return true;

        return false;
    }

    /**
     * Center the child component <code>c</code> relative to the size and
     * position of it's <code>parent</code>. If the component or it's parent is
     * <code>null</code> the method does nothing.
     * 
     * @param c
     *            the child component to center
     */
    public static void centerComponent( final Component c )
    {
        if( null == c || null == c.getParent() )
            return;

        final Dimension parentSize = c.getParent().getSize();
        final Dimension childSize = c.getSize();
        final Point parentPos = c.getParent().getLocation();

        final double dx = 0.5d * ( parentSize.getWidth() - childSize.getWidth() ) + parentPos.getX();
        final double dy = 0.5d * ( parentSize.getHeight() - childSize.getHeight() ) + parentPos.getY();

        c.setLocation( (int)dx, (int)dy );
    }
}
