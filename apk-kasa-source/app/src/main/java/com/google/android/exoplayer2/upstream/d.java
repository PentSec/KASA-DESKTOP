package com.google.android.exoplayer2.upstream;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.e;
import s3.r;

/* JADX INFO: compiled from: DefaultDataSourceFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements a.InterfaceC0085a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final r f6520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.InterfaceC0085a f6521c;

    public d(Context context) {
        this(context, (String) null, (r) null);
    }

    @Override // com.google.android.exoplayer2.upstream.a.InterfaceC0085a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c a() {
        c cVar = new c(this.f6519a, this.f6521c.a());
        r rVar = this.f6520b;
        if (rVar != null) {
            cVar.f(rVar);
        }
        return cVar;
    }

    public d(Context context, @Nullable String userAgent, @Nullable r listener) {
        this(context, listener, new e.b().c(userAgent));
    }

    public d(Context context, @Nullable r listener, a.InterfaceC0085a baseDataSourceFactory) {
        this.f6519a = context.getApplicationContext();
        this.f6520b = listener;
        this.f6521c = baseDataSourceFactory;
    }
}
