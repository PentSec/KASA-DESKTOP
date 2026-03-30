package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.a;
import java.io.IOException;
import s3.r;

/* JADX INFO: compiled from: DummyDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f6551a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a.InterfaceC0085a f6552b = new a.InterfaceC0085a() { // from class: s3.m
        @Override // com.google.android.exoplayer2.upstream.a.InterfaceC0085a
        public final com.google.android.exoplayer2.upstream.a a() {
            return com.google.android.exoplayer2.upstream.h.n();
        }
    };

    private h() {
    }

    public static /* synthetic */ h n() {
        return new h();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(b dataSpec) throws IOException {
        throw new IOException("DummyDataSource cannot be opened");
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        return null;
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() {
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void f(r transferListener) {
    }
}
