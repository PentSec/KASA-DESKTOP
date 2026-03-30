package v1;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import v1.a;

/* JADX INFO: compiled from: BackendRequest.java */
/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class e {

    /* JADX INFO: compiled from: BackendRequest.java */
    @AutoValue.Builder
    public static abstract class a {
        public abstract e a();

        public abstract a b(Iterable<u1.i> iterable);

        public abstract a c(@Nullable byte[] bArr);
    }

    public static a a() {
        return new a.b();
    }

    public abstract Iterable<u1.i> b();

    @Nullable
    public abstract byte[] c();
}
