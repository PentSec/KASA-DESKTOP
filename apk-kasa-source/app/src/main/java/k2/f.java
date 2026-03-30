package k2;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import t2.h0;

/* JADX INFO: compiled from: DefaultExtractorsFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements m {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f80510m = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private static final Constructor<? extends h> f80511n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f80512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f80513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f80514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f80515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f80516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f80517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f80518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f80519i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f80521k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f80520j = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f80522l = 112800;

    static {
        Constructor<? extends h> constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(h.class).getConstructor(Integer.TYPE);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e11) {
            throw new RuntimeException("Error instantiating FLAC extension", e11);
        }
        f80511n = constructor;
    }

    private void e(int i11, List<h> list) {
        switch (i11) {
            case 0:
                list.add(new t2.b());
                return;
            case 1:
                list.add(new t2.e());
                return;
            case 2:
                list.add(new t2.h(this.f80513c | (this.f80512b ? 1 : 0)));
                return;
            case 3:
                list.add(new l2.b(this.f80514d | (this.f80512b ? 1 : 0)));
                return;
            case 4:
                Constructor<? extends h> constructor = f80511n;
                if (constructor == null) {
                    list.add(new m2.d(this.f80515e));
                    return;
                }
                try {
                    list.add(constructor.newInstance(Integer.valueOf(this.f80515e)));
                    return;
                } catch (Exception e11) {
                    throw new IllegalStateException("Unexpected error creating FLAC extractor", e11);
                }
            case 5:
                list.add(new com.google.android.exoplayer2.extractor.flv.b());
                return;
            case 6:
                list.add(new p2.e(this.f80516f));
                return;
            case 7:
                list.add(new q2.f(this.f80519i | (this.f80512b ? 1 : 0)));
                return;
            case 8:
                list.add(new r2.g(this.f80518h));
                list.add(new r2.k(this.f80517g));
                return;
            case 9:
                list.add(new s2.d());
                return;
            case 10:
                list.add(new t2.a0());
                return;
            case 11:
                list.add(new h0(this.f80520j, this.f80521k, this.f80522l));
                return;
            case 12:
                list.add(new u2.b());
                return;
            case 13:
            default:
                return;
            case 14:
                list.add(new o2.a());
                return;
        }
    }

    @Override // k2.m
    public synchronized h[] b(Uri uri, Map<String, List<String>> responseHeaders) {
        ArrayList arrayList;
        arrayList = new ArrayList(14);
        int iB = com.google.android.exoplayer2.util.k.b(responseHeaders);
        if (iB != -1) {
            e(iB, arrayList);
        }
        int iC = com.google.android.exoplayer2.util.k.c(uri);
        if (iC != -1 && iC != iB) {
            e(iC, arrayList);
        }
        for (int i11 : f80510m) {
            if (i11 != iB && i11 != iC) {
                e(i11, arrayList);
            }
        }
        return (h[]) arrayList.toArray(new h[arrayList.size()]);
    }

    @Override // k2.m
    public synchronized h[] c() {
        return b(Uri.EMPTY, new HashMap());
    }
}
