package d0;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.netty.util.internal.StringUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LazyHeaders.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<i>> f74137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map<String, String> f74138d;

    /* JADX INFO: compiled from: LazyHeaders.java */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f74139d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map<String, List<i>> f74140e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f74141a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, List<i>> f74142b = f74140e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f74143c = true;

        static {
            String strB = b();
            f74139d = strB;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strB)) {
                map.put("User-Agent", Collections.singletonList(new b(strB)));
            }
            f74140e = Collections.unmodifiableMap(map);
        }

        @VisibleForTesting
        static String b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = property.charAt(i11);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append('?');
                }
            }
            return sb2.toString();
        }

        public j a() {
            this.f74141a = true;
            return new j(this.f74142b);
        }
    }

    /* JADX INFO: compiled from: LazyHeaders.java */
    static final class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final String f74144a;

        b(@NonNull String str) {
            this.f74144a = str;
        }

        @Override // d0.i
        public String a() {
            return this.f74144a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f74144a.equals(((b) obj).f74144a);
            }
            return false;
        }

        public int hashCode() {
            return this.f74144a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f74144a + "'}";
        }
    }

    j(Map<String, List<i>> map) {
        this.f74137c = Collections.unmodifiableMap(map);
    }

    @NonNull
    private String b(@NonNull List<i> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            String strA = list.get(i11).a();
            if (!TextUtils.isEmpty(strA)) {
                sb2.append(strA);
                if (i11 != list.size() - 1) {
                    sb2.append(StringUtil.COMMA);
                }
            }
        }
        return sb2.toString();
    }

    private Map<String, String> c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<i>> entry : this.f74137c.entrySet()) {
            String strB = b(entry.getValue());
            if (!TextUtils.isEmpty(strB)) {
                map.put(entry.getKey(), strB);
            }
        }
        return map;
    }

    @Override // d0.h
    public Map<String, String> a() {
        if (this.f74138d == null) {
            synchronized (this) {
                if (this.f74138d == null) {
                    this.f74138d = Collections.unmodifiableMap(c());
                }
            }
        }
        return this.f74138d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f74137c.equals(((j) obj).f74137c);
        }
        return false;
    }

    public int hashCode() {
        return this.f74137c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f74137c + '}';
    }
}
