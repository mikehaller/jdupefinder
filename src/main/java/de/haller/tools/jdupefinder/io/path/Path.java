/**
 * $Id$
 * Project JDupeFinder
 * (c) 2009 Haller Consulting
 * Created 02.11.2009 23:27:42
 * by patrick
 */
package de.haller.tools.jdupefinder.io.path;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;


/**
 * The type <code>Path</code> is used to build and break filesystem paths.
 * <p>
 * FIXME implementation is ugly, clean up and do it right
 * 
 * @author patrick
 * @since 02.11.2009
 */
public class Path
{
    private static class PathComponent
    {

        /** the local system's file separator character */
        public static final String          FILE_SEPARATOR  = System
                                                                    .getProperty(
                                                                            "file.separator",
                                                                            "/");

        /** a <code>PathComponent</code> version of the file separator */
        public static final PathComponent   SEPARATOR       = new PathComponent(
                                                                    false,
                                                                    FILE_SEPARATOR);

        /** flag indicating if this path component is a 'root' */
        private final boolean               isRoot;

        /** the path component (value) */
        private final String                component;

        /**
         * Constructor.
         * 
         * @param isRoot
         *            flag indicating if the current path component is the root
         *            of the path
         * @param component
         *            the path component <i>value</i>
         */
        PathComponent(final boolean isRoot, final String component)
        {
            super();
            this.isRoot = isRoot;

            if (FILE_SEPARATOR.equals(component))
                this.component = FILE_SEPARATOR;
            else
                this.component = component;
        }

        /**
         * Returns <code>true</code> if the current path component is a root,
         * <code>false</code> if the current path is not the root.
         * 
         * @return the isRoot <code>true</code> if the current path component is
         *         a root, <code>false</code> if the current path is not the
         *         root.
         */
        public boolean isRoot()
        {
            return isRoot;
        }

        /**
         * Returns <code>true</code> if the current path component is a
         * separator only, <code>false</code> if not.
         * 
         * @return
         *         <code>true</code> if the current path component is a
         *         separator only, <code>false</code> if not.
         */
        public boolean isSeparator()
        {
            return this.component == FILE_SEPARATOR;
        }

        /**
         * Return the <i>value</i> of the path component.
         * 
         * @return the <i>value</i> of the path component.
         */
        public String getComponent()
        {
            return component;
        }
    }

    /** a list of path-building components */
    private final List<PathComponent>   components;

    /**
     * Constructor.
     */
    public Path()
    {
        super();
        this.components = new ArrayList<PathComponent>();
    }

    /**
     * Constructor.
     */
    public Path(final String path)
    {
        super();
        this.components = parse(path);
    }

    /**
     * Append a <code>component</code> to a list of components.
     * When adding take care that no successive separators are added.
     * 
     * @param componentList
     *            the source and target list of components
     * @param component
     *            the component to add
     * @return
     *         the target component list
     */
    private static List<PathComponent> appendComponent(
            final List<PathComponent> componentList,
            final PathComponent component)
    {
        // don't add successive separators
        if (component.isSeparator())
        {
            if (!componentList.isEmpty())
            {
                if (componentList.get(componentList.size() - 1).isSeparator())
                {
                    // don't add this, abort early
                    return componentList;
                }
            }
        }
        componentList.add(component);

        return componentList;
    }

    /**
     * Break the specified <i>path</i> into tokens.
     * 
     * @param path
     *            the raw input path
     * @return an array of broken-up path tokens
     */
    private static List<PathComponent> parse(final String path)
    {
        final List<PathComponent> result = new ArrayList<PathComponent>();
        final StringTokenizer strtok = new StringTokenizer(path,
                PathComponent.FILE_SEPARATOR, true);
        while (strtok.hasMoreTokens())
        {
            final String token = strtok.nextToken();
            if (token.length() > 0)
            {
                // FIXME determine root
                final PathComponent pcToken = new PathComponent(false, token);
                appendComponent(result, pcToken);
            }
        }

        return result;
    }

    /**
     * @param component
     */
    public void append(final String component)
    {
        final List<PathComponent> addtlComponents = parse(component);
        this.components.addAll(addtlComponents);
    }

    /**
     * @return
     */
    public static Path getUserDirectory()
    {
        return new Path(System.getProperty("user.dir"));
    }

    /**
     * @return
     */
    public String getAbsolutePath()
    {
        final StringBuilder sb = new StringBuilder();
        for (final PathComponent token : this.components)
        {
            sb.append(token.getComponent());
        }

        return sb.toString();
    }

    /**
     * @return
     */
    public File getAbsoluteFile()
    {
        final String fileName = getAbsolutePath();
        return new File(fileName);
    }

    /**
     * @return
     */
    public boolean makeDirectory()
    {
        final File file = getAbsoluteFile();
        return file.mkdirs();
    }

    //
    // // TODO need a PathBuilder
    // final StringBuilder sb = new StringBuilder();
    // sb.append( userDir ).append( fileSeparator ).append( ".jdupefinder"
    // ).append(
    // fileSeparator ).append( "config.xml" );
    //
    // return sb.toString();

    /**
     * Append a directory token to the current path.
     * 
     * @param dir
     *            the directory token to add
     */
    public void appendDirectory(final String dir)
    {
        appendComponent(components, PathComponent.SEPARATOR);
        append(dir);
        appendComponent(components, PathComponent.SEPARATOR);
    }

}
