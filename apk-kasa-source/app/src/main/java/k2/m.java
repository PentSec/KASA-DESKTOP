package k2;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ExtractorsFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f80525a = new m() { // from class: k2.l
        @Override // k2.m
        public final h[] c() {
            return m.a();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ h[] a() {
        return new h[0];
    }

    default h[] b(Uri uri, Map<String, List<String>> responseHeaders) {
        return c();
    }

    h[] c();
}
