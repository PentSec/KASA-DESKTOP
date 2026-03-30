package pd0;

import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;

/* JADX INFO: compiled from: NbuSignatureInterceptor.java */
/* JADX INFO: loaded from: classes6.dex */
public class v implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicInteger f86494a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f86495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f86496c;

    v(String str, String str2) {
        this.f86495b = str;
        this.f86496c = str2;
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
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f86496c.getBytes(), "HmacSHA1");
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(secretKeySpec);
        return ac0.a.l(mac.doFinal(sb2.toString().getBytes()));
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        String strHeader = request.header("nbu-signature-required");
        String strMethod = request.method();
        if (!"true".equals(strHeader)) {
            return chain.proceed(request);
        }
        Headers.Builder builderNewBuilder = null;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strValueOf = String.valueOf(this.f86494a.getAndAdd(1));
            String strEncodedPath = request.url().encodedPath();
            RequestBody requestBodyBody = request.body();
            String strB = b(SSLClient.HTTP_GET.equals(strMethod) ? ac0.a.d(ac0.a.g("".getBytes())) : (requestBodyBody == null || requestBodyBody.contentLength() <= 0) ? a(RequestBody.create(MediaType.parse(HttpHeaders.Values.APPLICATION_JSON), "{}")) : a(requestBodyBody), jCurrentTimeMillis, strValueOf, strEncodedPath);
            builderNewBuilder = request.headers().newBuilder();
            builderNewBuilder.add(SSLClient.X_AUTHORIZATION, String.format("Id=%1$s,Timestamp=%2$s,AccessKey=%3$s,Signature=%4$s", strValueOf, Long.valueOf(jCurrentTimeMillis), this.f86495b, strB));
        } catch (InvalidKeyException | NoSuchAlgorithmException e11) {
            e11.printStackTrace();
        }
        Request.Builder builderNewBuilder2 = request.newBuilder();
        if (builderNewBuilder != null) {
            builderNewBuilder2.headers(builderNewBuilder.build());
        }
        builderNewBuilder2.removeHeader("nbu-signature-required");
        return chain.proceed(builderNewBuilder2.build());
    }
}
