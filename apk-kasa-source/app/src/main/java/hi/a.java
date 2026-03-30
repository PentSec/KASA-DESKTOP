package hi;

import android.content.Context;
import android.util.Log;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.upstream.cache.g;
import com.google.android.exoplayer2.upstream.d;
import java.io.File;
import t3.h;

/* JADX INFO: compiled from: CacheDataSourceFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements a.InterfaceC0085a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f77269e = "a";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static g f77270f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77271a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f77274d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f77273c = 104857600;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f77272b = 10485760;

    a(Context context, d dVar) {
        this.f77271a = context;
        this.f77274d = dVar;
    }

    private static g b(Context context, long j11) {
        if (f77270f == null) {
            f77270f = new g(new File(context.getCacheDir(), "media"), new h(j11));
        }
        return f77270f;
    }

    @Override // com.google.android.exoplayer2.upstream.a.InterfaceC0085a
    public com.google.android.exoplayer2.upstream.a a() {
        Log.v(f77269e, "createDataSource()");
        g gVarB = b(this.f77271a, this.f77273c);
        return new com.google.android.exoplayer2.upstream.cache.a(gVarB, this.f77274d.a(), new FileDataSource(), new CacheDataSink(gVarB, this.f77272b), 3, null);
    }
}
