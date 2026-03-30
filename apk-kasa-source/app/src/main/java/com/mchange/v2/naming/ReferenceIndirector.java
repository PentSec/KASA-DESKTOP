package com.mchange.v2.naming;

import com.mchange.v2.ser.IndirectlySerialized;
import i6.d;
import i6.g;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.util.Hashtable;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.Name;
import javax.naming.NamingException;
import javax.naming.Reference;
import javax.naming.Referenceable;

/* JADX INFO: loaded from: classes3.dex */
public class ReferenceIndirector implements m6.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final g f10116d = d.e(ReferenceIndirector.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Name f10117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Name f10118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Hashtable f10119c;

    private static class ReferenceSerialized implements IndirectlySerialized {
        Name contextName;
        Hashtable env;
        Name name;
        Reference reference;

        ReferenceSerialized(Reference reference, Name name, Name name2, Hashtable hashtable) {
            this.reference = reference;
            this.name = name;
            this.contextName = name2;
            this.env = hashtable;
        }

        @Override // com.mchange.v2.ser.IndirectlySerialized
        public Object getObject() throws ClassNotFoundException, IOException {
            try {
                InitialContext initialContext = this.env == null ? new InitialContext() : new InitialContext(this.env);
                Name name = this.contextName;
                return c.a(this.reference, this.name, name != null ? (Context) initialContext.lookup(name) : null, this.env);
            } catch (NamingException e11) {
                g gVar = ReferenceIndirector.f10116d;
                i6.c cVar = i6.c.f77867l;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, "Failed to acquire the Context necessary to lookup an Object.", e11);
                }
                throw new InvalidObjectException("Failed to acquire the Context necessary to lookup an Object: " + e11.toString());
            }
        }
    }

    @Override // m6.b
    public IndirectlySerialized a(Object obj) throws Exception {
        return new ReferenceSerialized(((Referenceable) obj).getReference(), this.f10117a, this.f10118b, this.f10119c);
    }
}
