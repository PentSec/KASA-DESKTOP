package i90;

import androidx.annotation.RequiresApi;
import java.net.Socket;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: ClientSslContextFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f77932a;

    static {
        ArrayList arrayList = new ArrayList();
        f77932a = arrayList;
        arrayList.add("-----BEGIN CERTIFICATE-----\nMIIE0zCCA7ugAwIBAgIQGNrRniZ96LtKIVjNzGs7SjANBgkqhkiG9w0BAQUFADCB\nyjELMAkGA1UEBhMCVVMxFzAVBgNVBAoTDlZlcmlTaWduLCBJbmMuMR8wHQYDVQQL\nExZWZXJpU2lnbiBUcnVzdCBOZXR3b3JrMTowOAYDVQQLEzEoYykgMjAwNiBWZXJp\nU2lnbiwgSW5jLiAtIEZvciBhdXRob3JpemVkIHVzZSBvbmx5MUUwQwYDVQQDEzxW\nZXJpU2lnbiBDbGFzcyAzIFB1YmxpYyBQcmltYXJ5IENlcnRpZmljYXRpb24gQXV0\naG9yaXR5IC0gRzUwHhcNMDYxMTA4MDAwMDAwWhcNMzYwNzE2MjM1OTU5WjCByjEL\nMAkGA1UEBhMCVVMxFzAVBgNVBAoTDlZlcmlTaWduLCBJbmMuMR8wHQYDVQQLExZW\nZXJpU2lnbiBUcnVzdCBOZXR3b3JrMTowOAYDVQQLEzEoYykgMjAwNiBWZXJpU2ln\nbiwgSW5jLiAtIEZvciBhdXRob3JpemVkIHVzZSBvbmx5MUUwQwYDVQQDEzxWZXJp\nU2lnbiBDbGFzcyAzIFB1YmxpYyBQcmltYXJ5IENlcnRpZmljYXRpb24gQXV0aG9y\naXR5IC0gRzUwggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQCvJAgIKXo1\nnmAMqudLO07cfLw8RRy7K+D+KQL5VwijZIUVJ/XxrcgxiV0i6CqqpkKzj/i5Vbex\nt0uz/o9+B1fs70PbZmIVYc9gDaTY3vjgw2IIPVQT60nKWVSFJuUrjxuf6/WhkcIz\nSdhDY2pSS9KP6HBRTdGJaXvHcPaz3BJ023tdS1bTlr8Vd6Gw9KIl8q8ckmcY5fQG\nBO+QueQA5N06tRn/Arr0PO7gi+s3i+z016zy9vA9r911kTMZHRxAy3QkGSGT2RT+\nrCpSx4/VBEnkjWNHiDxpg8v+R70rfk/Fla4OndTRQ8Bnc+MUCH7lP59zuDMKz10/\nNIeWiu5T6CUVAgMBAAGjgbIwga8wDwYDVR0TAQH/BAUwAwEB/zAOBgNVHQ8BAf8E\nBAMCAQYwbQYIKwYBBQUHAQwEYTBfoV2gWzBZMFcwVRYJaW1hZ2UvZ2lmMCEwHzAH\nBgUrDgMCGgQUj+XTGoasjY5rw8+AatRIGCx7GS4wJRYjaHR0cDovL2xvZ28udmVy\naXNpZ24uY29tL3ZzbG9nby5naWYwHQYDVR0OBBYEFH/TZafC3ey78DAJ80M5+gKv\nMzEzMA0GCSqGSIb3DQEBBQUAA4IBAQCTJEowX2LP2BqYLz3q3JktvXf2pXkiOOzE\np6B4Eq1iDkVwZMXnl2YtmAl+X6/WzChl8gGqCBpH3vn5fJJaCGkgDdk+bW48DW7Y\n5gaRQBi5+MHt39tBquCWIMnNZBU4gcmU7qKEKQsTb47bDN0lAtukixlE0kF6BWlK\nWE9gyn6CagsCqiUXObXbf+eEZSqVir2G3l6BFoMtEMze/aiCKm0oHw0LxOXnGiYZ\n4fQRbxC1lfznQgUy286dUV4otp6F01vvpX1FQHKOtw5rDgb7MzVIcbidJ4vEZV8N\nhnacRHr2lVz2XTIIM6RUthg/aFzyQkqFOFSDX9HoLPKsEdao7WNq\n-----END CERTIFICATE-----");
        arrayList.add("-----BEGIN CERTIFICATE-----\nMIICPDCCAaUCEHC65B0Q2Sk0tjjKewPMur8wDQYJKoZIhvcNAQECBQAwXzELMAkG\nA1UEBhMCVVMxFzAVBgNVBAoTDlZlcmlTaWduLCBJbmMuMTcwNQYDVQQLEy5DbGFz\ncyAzIFB1YmxpYyBQcmltYXJ5IENlcnRpZmljYXRpb24gQXV0aG9yaXR5MB4XDTk2\nMDEyOTAwMDAwMFoXDTI4MDgwMTIzNTk1OVowXzELMAkGA1UEBhMCVVMxFzAVBgNV\nBAoTDlZlcmlTaWduLCBJbmMuMTcwNQYDVQQLEy5DbGFzcyAzIFB1YmxpYyBQcmlt\nYXJ5IENlcnRpZmljYXRpb24gQXV0aG9yaXR5MIGfMA0GCSqGSIb3DQEBAQUAA4GN\nADCBiQKBgQDJXFme8huKARS0EN8EQNvjV69qRUCPhAwL0TPZ2RHP7gJYHyX3KqhE\nBarsAx94f56TuZoAqiN91qyFomNFx3InzPRMxnVx0jnvT0Lwdd8KkMaOIG+YD/is\nI19wKTakyYbnsZogy1Olhec9vn2a/iRFM9x2Fe0PonFkTGUugWhFpwIDAQABMA0G\nCSqGSIb3DQEBAgUAA4GBALtMEivPLCYATxQT3ab7/AoRhIzzKBxnki98tsX63/Do\nlbwdj2wsqFHMc9ikwFPwTtYmwHYBV4GSXiHx0bH/59AhWM1pF+NEHJwZRDmJXNyc\nAA9WjQKZ7aKQRUzkuxCkPfAyAw7xzvjoyVGM5mKf5p/AfbdynMk2OmufTqj/ZA1k\n-----END CERTIFICATE-----");
        arrayList.add("-----BEGIN CERTIFICATE-----\nMIIDBzCCAe+gAwIBAgIQT5x0ma7QnINHCQvhnmzR9zANBgkqhkiG9w0BAQsFADAV\nMRMwEQYDVQQDEwp0cC1saW5rLUNBMCAXDTE4MDExOTA4Mjc1MloYDzIwNjgwMTE5\nMDgzNzUyWjAVMRMwEQYDVQQDEwp0cC1saW5rLUNBMIIBIjANBgkqhkiG9w0BAQEF\nAAOCAQ8AMIIBCgKCAQEAuGG8n5zEUN1j5wuvUz4pAIMurhKHbpfUUu+b2acFHKS6\niU9hNJWvDyhXcihY5Wz6aq9m4D5SZcgW3k31YoNNtrztDjdg2qw7AaX85S99/G0B\nVbIXktrhs34OW19WA/haDwut3dFhLem+gCRRKUXcmuqchZc84dY7JFVfhPcJci4m\nsRjLCFNO0ho9OX+MZwfO4BLaeAqKVoAor6rf4BXVtO0xjYHDKO0fb3AWLLJ4EjGe\nq6YieqPiYlPFEqRm5PrvBXTm0IuQogygyVpK4LHr/K207ZLyV33DxLLbsUgSEJVn\npZUv/WUujXjlIDgxIvyZZCYiXO3dle2/MEvpmZk6JQIDAQABo1EwTzALBgNVHQ8E\nBAMCAYYwDwYDVR0TAQH/BAUwAwEB/zAdBgNVHQ4EFgQUxu2iBRTsef5iNnsADVhM\nJDQWi6kwEAYJKwYBBAGCNxUBBAMCAQAwDQYJKoZIhvcNAQELBQADggEBAB52Majd\n+wo3cb5BsTo63z2Psbbyl4ACMUaw68NxUMy61Oihx3mcLzLJqiIZcKePiHskLqLJ\nF7QfT9TqjvizMjFJVgsLuVubUBXKBzqyN+3KKlQci0PO3mH+ObhyaE7BzV+qrS3P\ndVTgsCWFv8DkgLTRudSWxL7VwVoedc7lRz5EroGgJ33nRGCR0ngcW919tLTARDQO\npULmzulcdWeZgG+0PLX0xjJQIjFEvbOxR1Z+gxMupBz0rWFokmWYrcga8eWiWzjQ\nIa3/ASBVJ69srV77trWlfLumkChbXk9i64NXBKnce0Jmll0Y9OC1nMPqrbQKnzcn\ndSAA4fejD/qMQn0=\n-----END CERTIFICATE-----");
        arrayList.add("-----BEGIN CERTIFICATE-----\nMIIDBzCCAe+gAwIBAgIQT5x0ma7QnINHCQvhnmzR9zANBgkqhkiG9w0BAQsFADAV\nMRMwEQYDVQQDEwp0cC1saW5rLUNBMCAXDTE4MDExOTA4Mjc1MloYDzIwNjgwMTE5\nMDgzNzUyWjAVMRMwEQYDVQQDEwp0cC1saW5rLUNBMIIBIjANBgkqhkiG9w0BAQEF\nAAOCAQ8AMIIBCgKCAQEAuGG8n5zEUN1j5wuvUz4pAIMurhKHbpfUUu+b2acFHKS6\niU9hNJWvDyhXcihY5Wz6aq9m4D5SZcgW3k31YoNNtrztDjdg2qw7AaX85S99/G0B\nVbIXktrhs34OW19WA/haDwut3dFhLem+gCRRKUXcmuqchZc84dY7JFVfhPcJci4m\nsRjLCFNO0ho9OX+MZwfO4BLaeAqKVoAor6rf4BXVtO0xjYHDKO0fb3AWLLJ4EjGe\nq6YieqPiYlPFEqRm5PrvBXTm0IuQogygyVpK4LHr/K207ZLyV33DxLLbsUgSEJVn\npZUv/WUujXjlIDgxIvyZZCYiXO3dle2/MEvpmZk6JQIDAQABo1EwTzALBgNVHQ8E\nBAMCAYYwDwYDVR0TAQH/BAUwAwEB/zAdBgNVHQ4EFgQUxu2iBRTsef5iNnsADVhM\nJDQWi6kwEAYJKwYBBAGCNxUBBAMCAQAwDQYJKoZIhvcNAQELBQADggEBAB52Majd\n+wo3cb5BsTo63z2Psbbyl4ACMUaw68NxUMy61Oihx3mcLzLJqiIZcKePiHskLqLJ\nF7QfT9TqjvizMjFJVgsLuVubUBXKBzqyN+3KKlQci0PO3mH+ObhyaE7BzV+qrS3P\ndVTgsCWFv8DkgLTRudSWxL7VwVoedc7lRz5EroGgJ33nRGCR0ngcW919tLTARDQO\npULmzulcdWeZgG+0PLX0xjJQIjFEvbOxR1Z+gxMupBz0rWFokmWYrcga8eWiWzjQ\nIa3/ASBVJ69srV77trWlfLumkChbXk9i64NXBKnce0Jmll0Y9OC1nMPqrbQKnzcn\ndSAA4fejD/qMQn0=\n-----END CERTIFICATE-----");
        arrayList.add("-----BEGIN CERTIFICATE-----\nMIICEjCCAXugAwIBAgIJALxD2HptRx86MA0GCSqGSIb3DQEBBQUAMDsxCzAJBgNV\nBAYTAlVTMQswCQYDVQQIEwJDQTENMAsGA1UEChMEVFBSSTEQMA4GA1UEAxMHVFBS\nSS1DQTAeFw0xNDA3MDQwNTQ3NTNaFw0yNDA3MDEwNTQ3NTNaMD8xCzAJBgNVBAYT\nAlVTMQswCQYDVQQIEwJDQTENMAsGA1UEChMEVFBSSTEUMBIGA1UEAxMLVFBSSS1E\nRVZJQ0UwgZ8wDQYJKoZIhvcNAQEBBQADgY0AMIGJAoGBALeHEIL8mfQFjAaxAttR\nfvikLvwnVHF9njEh1zqzzPgO5oaDsCgDu+ie08Tk5wd8Jw7BWDwP+vvRhafIEXvr\nPQjs4a5z+oM84mcCA5vx51rk9rWaFBbeN84pNWzZSdKtke5B9oda95DIbg8D4eE/\nd2t/RJlN8+4SGGA3309x9IJTAgMBAAGjGjAYMAkGA1UdEwQCMAAwCwYDVR0PBAQD\nAgXgMA0GCSqGSIb3DQEBBQUAA4GBAHjxpluTqxD1wZcOy88x2zIIXKHx3noAM8hP\nLQTCoxRoXXlrqrx99lrBFzhrbwCeBTQlGP36O/d5bCac69ADxNmkfNDa/X2f+yRp\nNUr2Rc2Q/YLMQuuoKHvDizlVePQjQUcroqER7ncjp5niWJpR03pGEFwvH0uYgFoG\nzzX2VvfA\n-----END CERTIFICATE-----");
        arrayList.add("-----BEGIN CERTIFICATE-----\nMIICxTCCAa0CFA/XDjDjC6CMHbznfjXxkSM/HJVlMA0GCSqGSIb3DQEBCwUAMB8x\nCzAJBgNVBAYTAkNOMRAwDgYDVQQDDAdUUC1MaW5rMB4XDTIxMDcwNjAxMzE0M1oX\nDTMxMDcwNDAxMzE0M1owHzELMAkGA1UEBhMCQ04xEDAOBgNVBAMMB1RQLUxpbmsw\nggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQDyi47k/iWZEULuj8sRs7Dn\njSEdmD5V1wEdWTiKzXWiAwdZW30NNt1UFXpgGDUZ1J6SCB/ww54CRydtOlNbNMGD\nYyakDafGqn9IXguynLd9YC+DBWBhYKSqMzXDFHqf9cWv+vGkCk/plqcyeuBc3Lp/\nN73Zwq9WINUsnXC5WywFUxCVf2yCBlJRpFXYwaxfRvPShGlA4vgawIUzCg0KruSU\nGs782/rjvo5rkb9SEXB6BhxG8gzDm5pGw0TtMI9xo2JllM0dqWM6UesVfyImUl9h\nJgQSC+90R7W2adqiR15UhTcD901EetvHO6MNc3u0H5Ntfs+idpfr8gnMXP8sQJiv\nAgMBAAEwDQYJKoZIhvcNAQELBQADggEBAEhoB59aiDFo7qbYSEDp5DiTn9O3D2ae\nkr84rYD5bG83atDpCP2y/YlVsi5kNm0xZ2u6vN/LDjka9vxAeTc8HLbYmB/Jj0fo\nf64mrxQLSqGugHHJNzy/5z4l6P/g9kStbSZpGNKV4GY1qt4uMi6ieEMKGq+VahwU\n23tGCfQ52p/amBCBB9ec3JNGW2nlRZQ9RkZ2KsFRjAuxbcrIGsi8iS3TPxq1t+Qa\nJiXt4J54p7xD75wqEajoDEYHuTTUjmMQt9/fXCcSma/wOygDQjj4FfAcarpo6OQM\nqxm62E4UyqUQ4zsNR/wsYk1GiNqxKQMetv2M3G59/9FysoVWh4v+0Pw=\n-----END CERTIFICATE-----");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static X509TrustManager b(TrustManager[] trustManagers) {
        for (TrustManager trustManager : trustManagers) {
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0095 A[Catch: IOException -> 0x007d, TRY_ENTER, TRY_LEAVE, TryCatch #7 {IOException -> 0x007d, blocks: (B:34:0x0095, B:17:0x0079), top: B:51:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static javax.net.ssl.SSLContext c() throws java.lang.Throwable {
        /*
            r0 = 0
            java.lang.String r1 = "X.509"
            java.security.cert.CertificateFactory r1 = java.security.cert.CertificateFactory.getInstance(r1)     // Catch: java.lang.Throwable -> L8a java.lang.Exception -> L8e
            java.lang.String r2 = java.security.KeyStore.getDefaultType()     // Catch: java.lang.Throwable -> L8a java.lang.Exception -> L8e
            java.security.KeyStore r2 = java.security.KeyStore.getInstance(r2)     // Catch: java.lang.Throwable -> L8a java.lang.Exception -> L8e
            r2.load(r0)     // Catch: java.lang.Throwable -> L8a java.lang.Exception -> L8e
            r3 = 0
            r5 = r0
            r4 = r3
        L15:
            java.util.List<java.lang.String> r6 = i90.a.f77932a     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            int r7 = r6.size()     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            if (r4 >= r7) goto L51
            java.io.ByteArrayInputStream r7 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            java.lang.Object r6 = r6.get(r4)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            byte[] r6 = r6.getBytes(r8)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            java.security.cert.Certificate r5 = r1.generateCertificate(r7)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r6.<init>()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            java.lang.String r8 = "cloud_cert"
            r6.append(r8)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r6.append(r4)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r2.setCertificateEntry(r6, r5)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            int r4 = r4 + 1
            r5 = r7
            goto L15
        L4a:
            r0 = move-exception
            r5 = r7
            goto L99
        L4d:
            r1 = move-exception
            r2 = r0
            r0 = r7
            goto L90
        L51:
            java.lang.String r1 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            javax.net.ssl.TrustManagerFactory r1 = javax.net.ssl.TrustManagerFactory.getInstance(r1)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            r1.init(r2)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            javax.net.ssl.TrustManager[] r1 = r1.getTrustManagers()     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            java.lang.String r2 = "TLSv1.2"
            javax.net.ssl.SSLContext r2 = javax.net.ssl.SSLContext.getInstance(r2)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L86
            javax.net.ssl.X509TrustManager r1 = b(r1)     // Catch: java.lang.Exception -> L82 java.lang.Throwable -> L84
            i90.a$a r4 = new i90.a$a     // Catch: java.lang.Exception -> L82 java.lang.Throwable -> L84
            r4.<init>(r1)     // Catch: java.lang.Exception -> L82 java.lang.Throwable -> L84
            r1 = 1
            javax.net.ssl.TrustManager[] r1 = new javax.net.ssl.TrustManager[r1]     // Catch: java.lang.Exception -> L82 java.lang.Throwable -> L84
            r1[r3] = r4     // Catch: java.lang.Exception -> L82 java.lang.Throwable -> L84
            r2.init(r0, r1, r0)     // Catch: java.lang.Exception -> L82 java.lang.Throwable -> L84
            if (r5 == 0) goto L98
            r5.close()     // Catch: java.io.IOException -> L7d
            goto L98
        L7d:
            r0 = move-exception
            r0.printStackTrace()
            goto L98
        L82:
            r1 = move-exception
            goto L88
        L84:
            r0 = move-exception
            goto L99
        L86:
            r1 = move-exception
            r2 = r0
        L88:
            r0 = r5
            goto L90
        L8a:
            r1 = move-exception
            r5 = r0
            r0 = r1
            goto L99
        L8e:
            r1 = move-exception
            r2 = r0
        L90:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L98
            r0.close()     // Catch: java.io.IOException -> L7d
        L98:
            return r2
        L99:
            if (r5 == 0) goto La3
            r5.close()     // Catch: java.io.IOException -> L9f
            goto La3
        L9f:
            r1 = move-exception
            r1.printStackTrace()
        La3:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i90.a.c():javax.net.ssl.SSLContext");
    }

    /* JADX INFO: renamed from: i90.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClientSslContextFactory.java */
    @RequiresApi(api = 24)
    public static class C0528a extends X509ExtendedTrustManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X509TrustManager f77933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final X509TrustManager f77934b;

        public C0528a(X509TrustManager localTrustManager) throws NoSuchAlgorithmException, KeyStoreException {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            this.f77933a = a.b(trustManagerFactory.getTrustManagers());
            this.f77934b = localTrustManager;
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
            try {
                this.f77933a.checkClientTrusted(chain, authType);
            } catch (CertificateException unused) {
                this.f77934b.checkClientTrusted(chain, authType);
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
            try {
                this.f77933a.checkServerTrusted(chain, authType);
            } catch (CertificateException unused) {
                this.f77934b.checkServerTrusted(chain, authType);
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkClientTrusted(X509Certificate[] chain, String authType, Socket socket) throws CertificateException {
            try {
                X509TrustManager x509TrustManager = this.f77933a;
                if (x509TrustManager instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager).checkClientTrusted(chain, authType, socket);
                } else {
                    x509TrustManager.checkClientTrusted(chain, authType);
                }
            } catch (CertificateException unused) {
                X509TrustManager x509TrustManager2 = this.f77934b;
                if (x509TrustManager2 instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager2).checkClientTrusted(chain, authType, socket);
                } else {
                    x509TrustManager2.checkClientTrusted(chain, authType);
                }
            }
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkServerTrusted(X509Certificate[] chain, String authType, Socket socket) throws CertificateException {
            try {
                X509TrustManager x509TrustManager = this.f77933a;
                if (x509TrustManager instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager).checkServerTrusted(chain, authType, socket);
                } else {
                    x509TrustManager.checkServerTrusted(chain, authType);
                }
            } catch (CertificateException unused) {
                X509TrustManager x509TrustManager2 = this.f77934b;
                if (x509TrustManager2 instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager2).checkServerTrusted(chain, authType, socket);
                } else {
                    x509TrustManager2.checkServerTrusted(chain, authType);
                }
            }
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkClientTrusted(X509Certificate[] chain, String authType, SSLEngine engine) throws CertificateException {
            try {
                X509TrustManager x509TrustManager = this.f77933a;
                if (x509TrustManager instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager).checkClientTrusted(chain, authType, engine);
                } else {
                    x509TrustManager.checkClientTrusted(chain, authType);
                }
            } catch (CertificateException unused) {
                X509TrustManager x509TrustManager2 = this.f77934b;
                if (x509TrustManager2 instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager2).checkClientTrusted(chain, authType, engine);
                } else {
                    x509TrustManager2.checkClientTrusted(chain, authType);
                }
            }
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkServerTrusted(X509Certificate[] chain, String authType, SSLEngine engine) throws CertificateException {
            try {
                X509TrustManager x509TrustManager = this.f77933a;
                if (x509TrustManager instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager).checkServerTrusted(chain, authType, engine);
                } else {
                    x509TrustManager.checkServerTrusted(chain, authType);
                }
            } catch (CertificateException unused) {
                X509TrustManager x509TrustManager2 = this.f77934b;
                if (x509TrustManager2 instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager2).checkServerTrusted(chain, authType, engine);
                } else {
                    x509TrustManager2.checkServerTrusted(chain, authType);
                }
            }
        }
    }
}
