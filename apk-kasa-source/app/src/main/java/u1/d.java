package u1;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.datatransport.Priority;
import java.util.Arrays;
import u1.o;

/* JADX INFO: compiled from: AutoValue_TransportContext.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f90358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Priority f90359c;

    /* JADX INFO: compiled from: AutoValue_TransportContext.java */
    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f90360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f90361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Priority f90362c;

        b() {
        }

        @Override // u1.o.a
        public o a() {
            String str = "";
            if (this.f90360a == null) {
                str = " backendName";
            }
            if (this.f90362c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.f90360a, this.f90361b, this.f90362c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // u1.o.a
        public o.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f90360a = str;
            return this;
        }

        @Override // u1.o.a
        public o.a c(@Nullable byte[] bArr) {
            this.f90361b = bArr;
            return this;
        }

        @Override // u1.o.a
        public o.a d(Priority priority) {
            if (priority == null) {
                throw new NullPointerException("Null priority");
            }
            this.f90362c = priority;
            return this;
        }
    }

    @Override // u1.o
    public String b() {
        return this.f90357a;
    }

    @Override // u1.o
    @Nullable
    public byte[] c() {
        return this.f90358b;
    }

    @Override // u1.o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Priority d() {
        return this.f90359c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f90357a.equals(oVar.b())) {
            if (Arrays.equals(this.f90358b, oVar instanceof d ? ((d) oVar).f90358b : oVar.c()) && this.f90359c.equals(oVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f90357a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f90358b)) * 1000003) ^ this.f90359c.hashCode();
    }

    private d(String str, @Nullable byte[] bArr, Priority priority) {
        this.f90357a = str;
        this.f90358b = bArr;
        this.f90359c = priority;
    }
}
