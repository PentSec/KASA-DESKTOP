package hi;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.f;
import com.google.android.exoplayer2.upstream.j;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.x0;
import g3.d;
import g3.e;
import s3.r;

/* JADX INFO: compiled from: MediaSourceFactory.java */
/* JADX INFO: loaded from: classes3.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f77290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a.InterfaceC0085a f77291c;

    /* JADX INFO: compiled from: MediaSourceFactory.java */
    class a implements e {
        a() {
        }

        @Override // g3.e
        public j.a<d> a(com.google.android.exoplayer2.source.hls.playlist.c cVar, @Nullable com.google.android.exoplayer2.source.hls.playlist.d dVar) {
            return null;
        }

        @Override // g3.e
        public j.a<d> b() {
            return new HlsPlaylistParser();
        }
    }

    c(Context context, r rVar) {
        this.f77289a = context.getApplicationContext();
        this.f77290b = rVar;
    }

    private a.InterfaceC0085a a(com.google.android.exoplayer2.upstream.d dVar) {
        return new hi.a(this.f77289a, dVar);
    }

    private a.InterfaceC0085a b(boolean z11, boolean z12) {
        com.google.android.exoplayer2.upstream.d dVar = new com.google.android.exoplayer2.upstream.d(this.f77289a, this.f77290b, c(z11));
        return z12 ? a(dVar) : dVar;
    }

    private HttpDataSource.b c(boolean z11) {
        return new f(s0.f0(this.f77289a, "Kasa"), z11 ? this.f77290b : null);
    }

    public k d(Uri uri, String str, boolean z11) {
        int iI0;
        if (TextUtils.isEmpty(str)) {
            iI0 = s0.h0(uri);
        } else {
            iI0 = s0.i0("." + str);
        }
        a.InterfaceC0085a interfaceC0085aB = b(true, z11);
        this.f77291c = interfaceC0085aB;
        if (iI0 == 2) {
            return new HlsMediaSource.Factory(interfaceC0085aB).c(new a()).a(new x0.c().m(uri).a());
        }
        throw new IllegalStateException("Unsupported type: " + iI0);
    }
}
