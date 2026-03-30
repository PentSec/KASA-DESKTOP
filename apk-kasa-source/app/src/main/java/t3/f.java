package t3;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: DefaultContentMetadata.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f89887c = new f(Collections.emptyMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, byte[]> f89889b;

    public f() {
        this(Collections.emptyMap());
    }

    private static void e(HashMap<String, byte[]> metadata, Map<String, Object> values) {
        for (Map.Entry<String, Object> entry : values.entrySet()) {
            metadata.put(entry.getKey(), i(entry.getValue()));
        }
    }

    private static Map<String, byte[]> f(Map<String, byte[]> otherMetadata, e mutations) {
        HashMap map = new HashMap(otherMetadata);
        k(map, mutations.c());
        e(map, mutations.b());
        return map;
    }

    private static byte[] i(Object value) {
        if (value instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) value).longValue()).array();
        }
        if (value instanceof String) {
            return ((String) value).getBytes(com.google.common.base.c.f7131c);
        }
        if (value instanceof byte[]) {
            return (byte[]) value;
        }
        throw new IllegalArgumentException();
    }

    private static boolean j(Map<String, byte[]> first, Map<String, byte[]> second) {
        if (first.size() != second.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : first.entrySet()) {
            if (!Arrays.equals(entry.getValue(), second.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static void k(HashMap<String, byte[]> metadata, List<String> names) {
        for (int i11 = 0; i11 < names.size(); i11++) {
            metadata.remove(names.get(i11));
        }
    }

    @Override // t3.d
    public final long a(String key, long defaultValue) {
        byte[] bArr = this.f89889b.get(key);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : defaultValue;
    }

    @Override // t3.d
    @Nullable
    public final String b(String key, @Nullable String defaultValue) {
        byte[] bArr = this.f89889b.get(key);
        return bArr != null ? new String(bArr, com.google.common.base.c.f7131c) : defaultValue;
    }

    public boolean equals(@Nullable Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || f.class != o11.getClass()) {
            return false;
        }
        return j(this.f89889b, ((f) o11).f89889b);
    }

    public f g(e mutations) {
        Map<String, byte[]> mapF = f(this.f89889b, mutations);
        return j(this.f89889b, mapF) ? this : new f(mapF);
    }

    public Set<Map.Entry<String, byte[]>> h() {
        return this.f89889b.entrySet();
    }

    public int hashCode() {
        if (this.f89888a == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.f89889b.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f89888a = iHashCode;
        }
        return this.f89888a;
    }

    public f(Map<String, byte[]> metadata) {
        this.f89889b = Collections.unmodifiableMap(metadata);
    }
}
