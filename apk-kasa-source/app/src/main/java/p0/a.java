package p0;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: compiled from: DrawableCrossFadeFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements e<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f86117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f86118c;

    /* JADX INFO: renamed from: p0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DrawableCrossFadeFactory.java */
    public static class C0669a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f86119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f86120b;

        public C0669a() {
            this(300);
        }

        public a a() {
            return new a(this.f86119a, this.f86120b);
        }

        public C0669a(int i11) {
            this.f86119a = i11;
        }
    }

    protected a(int i11, boolean z11) {
        this.f86116a = i11;
        this.f86117b = z11;
    }

    private d<Drawable> b() {
        if (this.f86118c == null) {
            this.f86118c = new b(this.f86116a, this.f86117b);
        }
        return this.f86118c;
    }

    @Override // p0.e
    public d<Drawable> a(DataSource dataSource, boolean z11) {
        return dataSource == DataSource.MEMORY_CACHE ? c.b() : b();
    }
}
