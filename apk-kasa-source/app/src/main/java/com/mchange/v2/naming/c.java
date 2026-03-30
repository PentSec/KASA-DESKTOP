package com.mchange.v2.naming;

import i6.d;
import i6.g;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Hashtable;
import javax.naming.Context;
import javax.naming.Name;
import javax.naming.NamingException;
import javax.naming.Reference;
import javax.naming.spi.ObjectFactory;

/* JADX INFO: compiled from: ReferenceableUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final g f10129a = d.e(c.class);

    private c() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
    public static Object a(Reference reference, Name name, Context context, Hashtable hashtable) throws NamingException {
        try {
            String factoryClassName = reference.getFactoryClassName();
            String factoryClassLocation = reference.getFactoryClassLocation();
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader == null) {
                contextClassLoader = c.class.getClassLoader();
            }
            if (factoryClassLocation != null) {
                contextClassLoader = new URLClassLoader(new URL[]{new URL(factoryClassLocation)}, contextClassLoader);
            }
            return ((ObjectFactory) Class.forName(factoryClassName, true, contextClassLoader).newInstance()).getObjectInstance(reference, name, context, hashtable);
        } catch (Exception e11) {
            g gVar = f10129a;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not resolve Reference to Object!", e11);
            }
            NamingException namingException = new NamingException("Could not resolve Reference to Object!");
            namingException.setRootCause(e11);
            throw namingException;
        }
    }
}
