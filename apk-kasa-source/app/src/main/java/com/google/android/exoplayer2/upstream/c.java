package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import s3.r;

/* JADX INFO: compiled from: DefaultDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<r> f6434b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f6435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private a f6436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private a f6437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private a f6438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private a f6439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private a f6440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private a f6441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private a f6442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private a f6443k;

    public c(Context context, a baseDataSource) {
        this.f6433a = context.getApplicationContext();
        this.f6435c = (a) com.google.android.exoplayer2.util.a.e(baseDataSource);
    }

    private void n(a dataSource) {
        for (int i11 = 0; i11 < this.f6434b.size(); i11++) {
            dataSource.f(this.f6434b.get(i11));
        }
    }

    private a o() {
        if (this.f6437e == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f6433a);
            this.f6437e = assetDataSource;
            n(assetDataSource);
        }
        return this.f6437e;
    }

    private a p() {
        if (this.f6438f == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.f6433a);
            this.f6438f = contentDataSource;
            n(contentDataSource);
        }
        return this.f6438f;
    }

    private a q() {
        if (this.f6441i == null) {
            s3.g gVar = new s3.g();
            this.f6441i = gVar;
            n(gVar);
        }
        return this.f6441i;
    }

    private a r() {
        if (this.f6436d == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.f6436d = fileDataSource;
            n(fileDataSource);
        }
        return this.f6436d;
    }

    private a s() {
        if (this.f6442j == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f6433a);
            this.f6442j = rawResourceDataSource;
            n(rawResourceDataSource);
        }
        return this.f6442j;
    }

    private a t() {
        if (this.f6439g == null) {
            try {
                a aVar = (a) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.f6439g = aVar;
                n(aVar);
            } catch (ClassNotFoundException unused) {
                s.h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e11) {
                throw new RuntimeException("Error instantiating RTMP extension", e11);
            }
            if (this.f6439g == null) {
                this.f6439g = this.f6435c;
            }
        }
        return this.f6439g;
    }

    private a u() {
        if (this.f6440h == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.f6440h = udpDataSource;
            n(udpDataSource);
        }
        return this.f6440h;
    }

    private void v(@Nullable a dataSource, r listener) {
        if (dataSource != null) {
            dataSource.f(listener);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(b dataSpec) throws IOException {
        com.google.android.exoplayer2.util.a.g(this.f6443k == null);
        String scheme = dataSpec.f6412a.getScheme();
        if (s0.o0(dataSpec.f6412a)) {
            String path = dataSpec.f6412a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f6443k = r();
            } else {
                this.f6443k = o();
            }
        } else if ("asset".equals(scheme)) {
            this.f6443k = o();
        } else if (FirebaseAnalytics.Param.CONTENT.equals(scheme)) {
            this.f6443k = p();
        } else if ("rtmp".equals(scheme)) {
            this.f6443k = t();
        } else if ("udp".equals(scheme)) {
            this.f6443k = u();
        } else if ("data".equals(scheme)) {
            this.f6443k = q();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f6443k = s();
        } else {
            this.f6443k = this.f6435c;
        }
        return this.f6443k.a(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Map<String, List<String>> b() {
        a aVar = this.f6443k;
        return aVar == null ? Collections.emptyMap() : aVar.b();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws IOException {
        a aVar = this.f6443k;
        if (aVar != null) {
            try {
                aVar.close();
            } finally {
                this.f6443k = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void f(r transferListener) {
        com.google.android.exoplayer2.util.a.e(transferListener);
        this.f6435c.f(transferListener);
        this.f6434b.add(transferListener);
        v(this.f6436d, transferListener);
        v(this.f6437e, transferListener);
        v(this.f6438f, transferListener);
        v(this.f6439g, transferListener);
        v(this.f6440h, transferListener);
        v(this.f6441i, transferListener);
        v(this.f6442j, transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        a aVar = this.f6443k;
        if (aVar == null) {
            return null;
        }
        return aVar.getUri();
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) throws IOException {
        return ((a) com.google.android.exoplayer2.util.a.e(this.f6443k)).read(buffer, offset, length);
    }
}
