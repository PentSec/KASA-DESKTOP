package r7;

import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;

/* JADX INFO: compiled from: GzipRequestInterceptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class l implements Interceptor {

    /* JADX INFO: compiled from: GzipRequestInterceptor.java */
    class a extends RequestBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RequestBody f87750a;

        a(RequestBody requestBody) {
            this.f87750a = requestBody;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return -1L;
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.f87750a.contentType();
        }

        @Override // okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) throws IOException {
            BufferedSink bufferedSinkBuffer = Okio.buffer(new GzipSink(bufferedSink));
            this.f87750a.writeTo(bufferedSinkBuffer);
            bufferedSinkBuffer.close();
        }
    }

    private RequestBody a(RequestBody requestBody) {
        return new a(requestBody);
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        return request.body() == null ? chain.proceed(request) : "gzip".equalsIgnoreCase(request.header("Content-Encoding")) ? chain.proceed(request.newBuilder().method(request.method(), a(request.body())).build()) : chain.proceed(request);
    }
}
