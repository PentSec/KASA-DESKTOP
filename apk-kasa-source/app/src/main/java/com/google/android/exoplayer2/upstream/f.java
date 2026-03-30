package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import s3.r;

/* JADX INFO: compiled from: DefaultHttpDataSourceFactory.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class f extends HttpDataSource.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f6545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final r f6546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f6549f;

    public f(@Nullable String userAgent, @Nullable r listener) {
        this(userAgent, listener, 8000, 8000, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.upstream.HttpDataSource.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e b(HttpDataSource.c defaultRequestProperties) {
        e eVar = new e(this.f6545b, this.f6547d, this.f6548e, this.f6549f, defaultRequestProperties);
        r rVar = this.f6546c;
        if (rVar != null) {
            eVar.f(rVar);
        }
        return eVar;
    }

    public f(@Nullable String userAgent, @Nullable r listener, int connectTimeoutMillis, int readTimeoutMillis, boolean allowCrossProtocolRedirects) {
        this.f6545b = userAgent;
        this.f6546c = listener;
        this.f6547d = connectTimeoutMillis;
        this.f6548e = readTimeoutMillis;
        this.f6549f = allowCrossProtocolRedirects;
    }
}
