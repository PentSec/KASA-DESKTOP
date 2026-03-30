package r7;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.Interceptor;
import okhttp3.RequestBody;
import okio.Buffer;

/* JADX INFO: compiled from: SignatureInterceptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class o implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f87756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f87757b;

    public o(String str, String str2) {
        this.f87756a = str;
        this.f87757b = str2;
    }

    private String a(RequestBody requestBody) throws NoSuchAlgorithmException, IOException {
        byte[] bytes;
        if (requestBody != null) {
            Buffer buffer = new Buffer();
            requestBody.writeTo(buffer);
            bytes = buffer.readByteArray();
            if (bytes.length <= 0) {
                bytes = "{}".getBytes();
            }
        } else {
            bytes = "{}".getBytes();
        }
        return ac0.a.d(ac0.a.g(bytes));
    }

    private String b(String str, long j11, String str2, String str3) throws NoSuchAlgorithmException, InvalidKeyException {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(str);
            sb2.append("\n");
        }
        sb2.append(j11);
        sb2.append("\n");
        if (str2 != null) {
            sb2.append(str2);
            sb2.append("\n");
        }
        sb2.append(str3);
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f87757b.getBytes(), "HmacSHA1");
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(secretKeySpec);
        return ac0.a.l(mac.doFinal(sb2.toString().getBytes()));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    @Override // okhttp3.Interceptor
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r13) throws java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            r12 = this;
            okhttp3.Request r0 = r13.request()
            java.lang.String r1 = "signature-required"
            java.lang.String r2 = r0.header(r1)
            java.lang.String r3 = "true"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto Lc2
            r2 = 0
            java.util.UUID r3 = java.util.UUID.randomUUID()     // Catch: java.security.InvalidKeyException -> L99 java.security.NoSuchAlgorithmException -> L9b
            java.lang.String r3 = r3.toString()     // Catch: java.security.InvalidKeyException -> L99 java.security.NoSuchAlgorithmException -> L9b
            okhttp3.HttpUrl r4 = r0.url()     // Catch: java.security.InvalidKeyException -> L99 java.security.NoSuchAlgorithmException -> L9b
            java.lang.String r9 = r4.encodedPath()     // Catch: java.security.InvalidKeyException -> L99 java.security.NoSuchAlgorithmException -> L9b
            okhttp3.RequestBody r4 = r0.body()     // Catch: java.security.InvalidKeyException -> L99 java.security.NoSuchAlgorithmException -> L9b
            if (r4 == 0) goto L3c
            long r5 = r4.contentLength()     // Catch: java.security.InvalidKeyException -> L99 java.security.NoSuchAlgorithmException -> L9b
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 > 0) goto L35
            goto L3c
        L35:
            java.lang.String r4 = r12.a(r4)     // Catch: java.security.InvalidKeyException -> L99 java.security.NoSuchAlgorithmException -> L9b
            r11 = r2
            r10 = r4
            goto L4f
        L3c:
            java.lang.String r4 = "application/json"
            okhttp3.MediaType r4 = okhttp3.MediaType.parse(r4)     // Catch: java.security.InvalidKeyException -> L99 java.security.NoSuchAlgorithmException -> L9b
            java.lang.String r5 = "{}"
            okhttp3.RequestBody r4 = okhttp3.RequestBody.create(r4, r5)     // Catch: java.security.InvalidKeyException -> L99 java.security.NoSuchAlgorithmException -> L9b
            java.lang.String r5 = r12.a(r4)     // Catch: java.security.InvalidKeyException -> L94 java.security.NoSuchAlgorithmException -> L96
            r11 = r4
            r10 = r5
        L4f:
            r6 = 9999999999(0x2540be3ff, double:4.940656458E-314)
            r4 = r12
            r5 = r10
            r8 = r3
            java.lang.String r4 = r4.b(r5, r6, r8, r9)     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
            okhttp3.Headers r5 = r0.headers()     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
            okhttp3.Headers$Builder r2 = r5.newBuilder()     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
            if (r10 == 0) goto L6a
            java.lang.String r5 = "Content-MD5"
            r2.add(r5, r10)     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
        L6a:
            java.lang.String r5 = "X-Authorization"
            java.lang.String r6 = "Timestamp=%1$s, Nonce=%2$s, AccessKey=%3$s, Signature=%4$s"
            r7 = 4
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
            r8 = 9999999999(0x2540be3ff, double:4.940656458E-314)
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
            r9 = 0
            r7[r9] = r8     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
            r8 = 1
            r7[r8] = r3     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
            java.lang.String r3 = r12.f87756a     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
            r8 = 2
            r7[r8] = r3     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
            r3 = 3
            r7[r3] = r4     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
            java.lang.String r3 = java.lang.String.format(r6, r7)     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
            r2.add(r5, r3)     // Catch: java.security.InvalidKeyException -> L90 java.security.NoSuchAlgorithmException -> L92
            goto La0
        L90:
            r3 = move-exception
            goto L9d
        L92:
            r3 = move-exception
            goto L9d
        L94:
            r3 = move-exception
            goto L97
        L96:
            r3 = move-exception
        L97:
            r11 = r4
            goto L9d
        L99:
            r3 = move-exception
            goto L9c
        L9b:
            r3 = move-exception
        L9c:
            r11 = r2
        L9d:
            r3.printStackTrace()
        La0:
            okhttp3.Request$Builder r3 = r0.newBuilder()
            if (r2 == 0) goto Lad
            okhttp3.Headers r2 = r2.build()
            r3.headers(r2)
        Lad:
            r3.removeHeader(r1)
            if (r11 == 0) goto Lb9
            java.lang.String r0 = r0.method()
            r3.method(r0, r11)
        Lb9:
            okhttp3.Request r0 = r3.build()
            okhttp3.Response r13 = r13.proceed(r0)
            return r13
        Lc2:
            okhttp3.Response r13 = r13.proceed(r0)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: r7.o.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
