package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import s3.p;

/* JADX INFO: compiled from: ParsingLoadable.java */
/* JADX INFO: loaded from: classes.dex */
public final class j<T> implements Loader.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f6564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f6566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<? extends T> f6567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private volatile T f6568f;

    /* JADX INFO: compiled from: ParsingLoadable.java */
    public interface a<T> {
        T a(Uri uri, InputStream inputStream) throws IOException;
    }

    public j(com.google.android.exoplayer2.upstream.a dataSource, Uri uri, int type, a<? extends T> parser) {
        this(dataSource, new b.C0086b().i(uri).b(1).a(), type, parser);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void a() throws IOException {
        this.f6566d.q();
        s3.i iVar = new s3.i(this.f6566d, this.f6564b);
        try {
            iVar.b();
            this.f6568f = this.f6567e.a((Uri) com.google.android.exoplayer2.util.a.e(this.f6566d.getUri()), iVar);
        } finally {
            s0.n(iVar);
        }
    }

    public long b() {
        return this.f6566d.n();
    }

    public Map<String, List<String>> d() {
        return this.f6566d.p();
    }

    @Nullable
    public final T e() {
        return this.f6568f;
    }

    public Uri f() {
        return this.f6566d.o();
    }

    public j(com.google.android.exoplayer2.upstream.a dataSource, b dataSpec, int type, a<? extends T> parser) {
        this.f6566d = new p(dataSource);
        this.f6564b = dataSpec;
        this.f6565c = type;
        this.f6567e = parser;
        this.f6563a = d3.h.a();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void c() {
    }
}
