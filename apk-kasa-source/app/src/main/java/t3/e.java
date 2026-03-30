package t3;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ContentMetadataMutations.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f89885a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f89886b = new ArrayList();

    private e a(String name, Object value) {
        this.f89885a.put((String) com.google.android.exoplayer2.util.a.e(name), com.google.android.exoplayer2.util.a.e(value));
        this.f89886b.remove(name);
        return this;
    }

    public static e g(e mutations, long length) {
        return mutations.e("exo_len", length);
    }

    public static e h(e mutations, @Nullable Uri uri) {
        return uri == null ? mutations.d("exo_redir") : mutations.f("exo_redir", uri.toString());
    }

    public Map<String, Object> b() {
        HashMap map = new HashMap(this.f89885a);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public List<String> c() {
        return Collections.unmodifiableList(new ArrayList(this.f89886b));
    }

    public e d(String name) {
        this.f89886b.add(name);
        this.f89885a.remove(name);
        return this;
    }

    public e e(String name, long value) {
        return a(name, Long.valueOf(value));
    }

    public e f(String name, String value) {
        return a(name, value);
    }
}
