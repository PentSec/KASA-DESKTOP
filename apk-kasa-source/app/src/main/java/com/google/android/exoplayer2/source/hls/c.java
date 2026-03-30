package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.upstream.a;

/* JADX INFO: compiled from: DefaultHlsDataSourceFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.InterfaceC0085a f5400a;

    public c(a.InterfaceC0085a dataSourceFactory) {
        this.f5400a = dataSourceFactory;
    }

    @Override // com.google.android.exoplayer2.source.hls.f
    public com.google.android.exoplayer2.upstream.a a(int dataType) {
        return this.f5400a.a();
    }
}
