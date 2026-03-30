package b0;

import android.content.Context;
import b0.d;
import java.io.File;

/* JADX INFO: compiled from: InternalCacheDiskCacheFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    /* JADX INFO: compiled from: InternalCacheDiskCacheFactory.java */
    class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f923b;

        a(Context context, String str) {
            this.f922a = context;
            this.f923b = str;
        }

        @Override // b0.d.a
        public File a() {
            File cacheDir = this.f922a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f923b != null ? new File(cacheDir, this.f923b) : cacheDir;
        }
    }

    public f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public f(Context context, String str, long j11) {
        super(new a(context, str), j11);
    }
}
