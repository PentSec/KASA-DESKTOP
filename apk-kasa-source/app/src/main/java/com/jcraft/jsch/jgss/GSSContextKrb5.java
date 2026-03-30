package com.jcraft.jsch.jgss;

import com.jcraft.jsch.GSSContext;
import com.jcraft.jsch.JSchException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.ietf.jgss.GSSCredential;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.GSSManager;
import org.ietf.jgss.MessageProp;
import org.ietf.jgss.Oid;

/* JADX INFO: loaded from: classes2.dex */
public class GSSContextKrb5 implements GSSContext {
    private static final String pUseSubjectCredsOnly = "javax.security.auth.useSubjectCredsOnly";
    private static String useSubjectCredsOnly = getSystemProperty(pUseSubjectCredsOnly);
    private org.ietf.jgss.GSSContext context = null;

    private static String getSystemProperty(String str) {
        try {
            return System.getProperty(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private static void setSystemProperty(String str, String str2) {
        try {
            System.setProperty(str, str2);
        } catch (Exception unused) {
        }
    }

    @Override // com.jcraft.jsch.GSSContext
    public void create(String str, String str2) throws JSchException {
        try {
            Oid oid = new Oid("1.2.840.113554.1.2.2");
            Oid oid2 = new Oid("1.2.840.113554.1.2.2.1");
            GSSManager gSSManager = GSSManager.getInstance();
            try {
                str2 = InetAddress.getByName(str2).getCanonicalHostName();
            } catch (UnknownHostException unused) {
            }
            org.ietf.jgss.GSSContext gSSContextCreateContext = gSSManager.createContext(gSSManager.createName("host/" + str2, oid2), oid, (GSSCredential) null, 0);
            this.context = gSSContextCreateContext;
            gSSContextCreateContext.requestMutualAuth(true);
            this.context.requestConf(true);
            this.context.requestInteg(true);
            this.context.requestCredDeleg(true);
            this.context.requestAnonymity(false);
        } catch (GSSException e11) {
            throw new JSchException(e11.toString());
        }
    }

    @Override // com.jcraft.jsch.GSSContext
    public void dispose() {
        try {
            this.context.dispose();
        } catch (GSSException unused) {
        }
    }

    @Override // com.jcraft.jsch.GSSContext
    public byte[] getMIC(byte[] bArr, int i11, int i12) {
        try {
            return this.context.getMIC(bArr, i11, i12, new MessageProp(0, true));
        } catch (GSSException unused) {
            return null;
        }
    }

    @Override // com.jcraft.jsch.GSSContext
    public byte[] init(byte[] bArr, int i11, int i12) throws JSchException {
        try {
            try {
                if (useSubjectCredsOnly == null) {
                    setSystemProperty(pUseSubjectCredsOnly, "false");
                }
                return this.context.initSecContext(bArr, 0, i12);
            } catch (GSSException e11) {
                throw new JSchException(e11.toString());
            } catch (SecurityException e12) {
                throw new JSchException(e12.toString());
            }
        } finally {
            if (useSubjectCredsOnly == null) {
                setSystemProperty(pUseSubjectCredsOnly, "true");
            }
        }
    }

    @Override // com.jcraft.jsch.GSSContext
    public boolean isEstablished() {
        return this.context.isEstablished();
    }
}
