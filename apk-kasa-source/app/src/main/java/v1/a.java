package v1;

import androidx.annotation.Nullable;
import java.util.Arrays;
import v1.e;

/* JADX INFO: compiled from: AutoValue_BackendRequest.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable<u1.i> f91033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f91034b;

    /* JADX INFO: compiled from: AutoValue_BackendRequest.java */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable<u1.i> f91035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f91036b;

        b() {
        }

        @Override // v1.e.a
        public e a() {
            String str = "";
            if (this.f91035a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f91035a, this.f91036b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // v1.e.a
        public e.a b(Iterable<u1.i> iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f91035a = iterable;
            return this;
        }

        @Override // v1.e.a
        public e.a c(@Nullable byte[] bArr) {
            this.f91036b = bArr;
            return this;
        }
    }

    @Override // v1.e
    public Iterable<u1.i> b() {
        return this.f91033a;
    }

    @Override // v1.e
    @Nullable
    public byte[] c() {
        return this.f91034b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f91033a.equals(eVar.b())) {
            if (Arrays.equals(this.f91034b, eVar instanceof a ? ((a) eVar).f91034b : eVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f91033a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f91034b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f91033a + ", extras=" + Arrays.toString(this.f91034b) + "}";
    }

    private a(Iterable<u1.i> iterable, @Nullable byte[] bArr) {
        this.f91033a = iterable;
        this.f91034b = bArr;
    }
}
