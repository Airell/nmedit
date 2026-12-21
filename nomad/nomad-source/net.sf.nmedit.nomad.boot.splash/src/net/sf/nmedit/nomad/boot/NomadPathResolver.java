/* Copyright (C) 2026 CyberImpXIII
 *
 * This file is part of Nomad.
 *
 * Nomad is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 *
 * Nomad is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with Nomad; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin St, Fifth Floor, Boston, MA  02110-1301  USA
 */
package net.sf.nmedit.nomad.boot;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;

import org.java.plugin.standard.StandardPathResolver;

/**
 * Path resolver that keeps JPF 1.5.1 plug-in class visibility working on
 * Java 9 and later.
 *
 * JPF keys the export filters of a library by its jar:file:...!/ URL.
 * Since Java 9 the class loader reports the code source of such a class path
 * entry as file:..., so the filters are not found and classes of other
 * plug-ins can't be loaded. Giving the jar URL a handler of its own makes the
 * class loader keep the jar:file:...!/ URL as code source, as Java 8 did.
 */
public class NomadPathResolver extends StandardPathResolver
{

    private static final URLStreamHandler JAR_HANDLER = new URLStreamHandler()
    {
        protected URLConnection openConnection(URL u) throws IOException
        {
            return new URL(u.toExternalForm()).openConnection();
        }
    };

    protected URL maybeJarUrl(URL url) throws MalformedURLException
    {
        URL result = super.maybeJarUrl(url);
        if (result != url)
            result = new URL(null, result.toExternalForm(), JAR_HANDLER);
        return result;
    }

}
