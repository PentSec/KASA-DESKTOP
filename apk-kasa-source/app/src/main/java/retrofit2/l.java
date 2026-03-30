package retrofit2;

import java.io.IOException;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: compiled from: OkHttpCall.java */
/* JADX INFO: loaded from: classes8.dex */
final class l<T> implements retrofit2.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f88112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f88113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Call.Factory f88114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f<ResponseBody, T> f88115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f88116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Call f88117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Throwable f88118g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f88119i;

    /* JADX INFO: compiled from: OkHttpCall.java */
    class a implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f88120a;

        a(d dVar) {
            this.f88120a = dVar;
        }

        private void a(Throwable th2) {
            try {
                this.f88120a.a(l.this, th2);
            } catch (Throwable th3) {
                a0.s(th3);
                th3.printStackTrace();
            }
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            a(iOException);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            try {
                try {
                    this.f88120a.b(l.this, l.this.g(response));
                } catch (Throwable th2) {
                    a0.s(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                a0.s(th3);
                a(th3);
            }
        }
    }

    /* JADX INFO: compiled from: OkHttpCall.java */
    static final class b extends ResponseBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ResponseBody f88122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BufferedSource f88123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        IOException f88124c;

        /* JADX INFO: compiled from: OkHttpCall.java */
        class a extends ForwardingSource {
            a(Source source) {
                super(source);
            }

            @Override // okio.ForwardingSource, okio.Source
            public long read(Buffer buffer, long j11) throws IOException {
                try {
                    return super.read(buffer, j11);
                } catch (IOException e11) {
                    b.this.f88124c = e11;
                    throw e11;
                }
            }
        }

        b(ResponseBody responseBody) {
            this.f88122a = responseBody;
            this.f88123b = Okio.buffer(new a(responseBody.source()));
        }

        void a() throws IOException {
            IOException iOException = this.f88124c;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f88122a.close();
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.f88122a.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.f88122a.contentType();
        }

        @Override // okhttp3.ResponseBody
        public BufferedSource source() {
            return this.f88123b;
        }
    }

    /* JADX INFO: compiled from: OkHttpCall.java */
    static final class c extends ResponseBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaType f88126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f88127b;

        c(MediaType mediaType, long j11) {
            this.f88126a = mediaType;
            this.f88127b = j11;
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.f88127b;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.f88126a;
        }

        @Override // okhttp3.ResponseBody
        public BufferedSource source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    l(u uVar, Object[] objArr, Call.Factory factory, f<ResponseBody, T> fVar) {
        this.f88112a = uVar;
        this.f88113b = objArr;
        this.f88114c = factory;
        this.f88115d = fVar;
    }

    private Call e() throws IOException {
        Call callNewCall = this.f88114c.newCall(this.f88112a.a(this.f88113b));
        if (callNewCall != null) {
            return callNewCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    private Call f() throws IOException {
        Call call = this.f88117f;
        if (call != null) {
            return call;
        }
        Throwable th2 = this.f88118g;
        if (th2 != null) {
            if (th2 instanceof IOException) {
                throw ((IOException) th2);
            }
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            throw ((Error) th2);
        }
        try {
            Call callE = e();
            this.f88117f = callE;
            return callE;
        } catch (IOException | Error | RuntimeException e11) {
            a0.s(e11);
            this.f88118g = e11;
            throw e11;
        }
    }

    @Override // retrofit2.b
    public void cancel() {
        Call call;
        this.f88116e = true;
        synchronized (this) {
            call = this.f88117f;
        }
        if (call != null) {
            call.cancel();
        }
    }

    @Override // retrofit2.b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public l<T> clone() {
        return new l<>(this.f88112a, this.f88113b, this.f88114c, this.f88115d);
    }

    @Override // retrofit2.b
    public v<T> execute() throws IOException {
        Call callF;
        synchronized (this) {
            if (this.f88119i) {
                throw new IllegalStateException("Already executed.");
            }
            this.f88119i = true;
            callF = f();
        }
        if (this.f88116e) {
            callF.cancel();
        }
        return g(callF.execute());
    }

    v<T> g(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        Response responseBuild = response.newBuilder().body(new c(responseBodyBody.contentType(), responseBodyBody.contentLength())).build();
        int iCode = responseBuild.code();
        if (iCode < 200 || iCode >= 300) {
            try {
                return v.c(a0.a(responseBodyBody), responseBuild);
            } finally {
                responseBodyBody.close();
            }
        }
        if (iCode == 204 || iCode == 205) {
            responseBodyBody.close();
            return v.h(null, responseBuild);
        }
        b bVar = new b(responseBodyBody);
        try {
            return v.h(this.f88115d.convert(bVar), responseBuild);
        } catch (RuntimeException e11) {
            bVar.a();
            throw e11;
        }
    }

    @Override // retrofit2.b
    public void i(d<T> dVar) {
        Call call;
        Throwable th2;
        Objects.requireNonNull(dVar, "callback == null");
        synchronized (this) {
            if (this.f88119i) {
                throw new IllegalStateException("Already executed.");
            }
            this.f88119i = true;
            call = this.f88117f;
            th2 = this.f88118g;
            if (call == null && th2 == null) {
                try {
                    Call callE = e();
                    this.f88117f = callE;
                    call = callE;
                } catch (Throwable th3) {
                    th2 = th3;
                    a0.s(th2);
                    this.f88118g = th2;
                }
            }
        }
        if (th2 != null) {
            dVar.a(this, th2);
            return;
        }
        if (this.f88116e) {
            call.cancel();
        }
        call.enqueue(new a(dVar));
    }

    @Override // retrofit2.b
    public boolean isCanceled() {
        boolean z11 = true;
        if (this.f88116e) {
            return true;
        }
        synchronized (this) {
            Call call = this.f88117f;
            if (call == null || !call.isCanceled()) {
                z11 = false;
            }
        }
        return z11;
    }

    @Override // retrofit2.b
    public synchronized Request request() {
        try {
        } catch (IOException e11) {
            throw new RuntimeException("Unable to create request.", e11);
        }
        return f().request();
    }
}
