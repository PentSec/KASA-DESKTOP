package cq;

import java.security.cert.Certificate;

/* JADX INFO: compiled from: MqttSSLUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Certificate f74028a;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.security.cert.Certificate a(java.lang.String r4) throws java.lang.Exception {
        /*
            r0 = 0
            r1 = 0
            java.lang.String r2 = "X.509"
            java.security.cert.CertificateFactory r2 = java.security.cert.CertificateFactory.getInstance(r2)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2b
            okio.Buffer r3 = new okio.Buffer     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2b
            r3.<init>()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2b
            okio.Buffer r4 = r3.writeUtf8(r4)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2b
            java.io.InputStream r4 = r4.inputStream()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2b
            java.security.cert.Certificate r2 = r2.generateCertificate(r4)     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L3f
            if (r4 == 0) goto L25
            r4.close()     // Catch: java.io.IOException -> L1f
            goto L25
        L1f:
            r4 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r0]
            qb0.a.h(r4, r1, r0)
        L25:
            return r2
        L26:
            r2 = move-exception
            goto L2d
        L28:
            r2 = move-exception
            r4 = r1
            goto L40
        L2b:
            r2 = move-exception
            r4 = r1
        L2d:
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L3f
            qb0.a.h(r2, r1, r3)     // Catch: java.lang.Throwable -> L3f
            if (r4 == 0) goto L3e
            r4.close()     // Catch: java.io.IOException -> L38
            goto L3e
        L38:
            r4 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r0]
            qb0.a.h(r4, r1, r0)
        L3e:
            return r1
        L3f:
            r2 = move-exception
        L40:
            if (r4 == 0) goto L4c
            r4.close()     // Catch: java.io.IOException -> L46
            goto L4c
        L46:
            r4 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r0]
            qb0.a.h(r4, r1, r0)
        L4c:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cq.c.a(java.lang.String):java.security.cert.Certificate");
    }

    public static Certificate b() throws Exception {
        if (f74028a == null) {
            f74028a = a("-----BEGIN CERTIFICATE-----\nMIIDBzCCAe+gAwIBAgIQT5x0ma7QnINHCQvhnmzR9zANBgkqhkiG9w0BAQsFADAV\nMRMwEQYDVQQDEwp0cC1saW5rLUNBMCAXDTE4MDExOTA4Mjc1MloYDzIwNjgwMTE5\nMDgzNzUyWjAVMRMwEQYDVQQDEwp0cC1saW5rLUNBMIIBIjANBgkqhkiG9w0BAQEF\nAAOCAQ8AMIIBCgKCAQEAuGG8n5zEUN1j5wuvUz4pAIMurhKHbpfUUu+b2acFHKS6\niU9hNJWvDyhXcihY5Wz6aq9m4D5SZcgW3k31YoNNtrztDjdg2qw7AaX85S99/G0B\nVbIXktrhs34OW19WA/haDwut3dFhLem+gCRRKUXcmuqchZc84dY7JFVfhPcJci4m\nsRjLCFNO0ho9OX+MZwfO4BLaeAqKVoAor6rf4BXVtO0xjYHDKO0fb3AWLLJ4EjGe\nq6YieqPiYlPFEqRm5PrvBXTm0IuQogygyVpK4LHr/K207ZLyV33DxLLbsUgSEJVn\npZUv/WUujXjlIDgxIvyZZCYiXO3dle2/MEvpmZk6JQIDAQABo1EwTzALBgNVHQ8E\nBAMCAYYwDwYDVR0TAQH/BAUwAwEB/zAdBgNVHQ4EFgQUxu2iBRTsef5iNnsADVhM\nJDQWi6kwEAYJKwYBBAGCNxUBBAMCAQAwDQYJKoZIhvcNAQELBQADggEBAB52Majd\n+wo3cb5BsTo63z2Psbbyl4ACMUaw68NxUMy61Oihx3mcLzLJqiIZcKePiHskLqLJ\nF7QfT9TqjvizMjFJVgsLuVubUBXKBzqyN+3KKlQci0PO3mH+ObhyaE7BzV+qrS3P\ndVTgsCWFv8DkgLTRudSWxL7VwVoedc7lRz5EroGgJ33nRGCR0ngcW919tLTARDQO\npULmzulcdWeZgG+0PLX0xjJQIjFEvbOxR1Z+gxMupBz0rWFokmWYrcga8eWiWzjQ\nIa3/ASBVJ69srV77trWlfLumkChbXk9i64NXBKnce0Jmll0Y9OC1nMPqrbQKnzcn\ndSAA4fejD/qMQn0=\n-----END CERTIFICATE-----");
        }
        return f74028a;
    }
}
