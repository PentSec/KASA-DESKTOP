package f0;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import java.security.MessageDigest;

/* JADX INFO: compiled from: UnitTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public final class l<T> implements y.h<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y.h<?> f75615b = new l();

    private l() {
    }

    @NonNull
    public static <T> l<T> c() {
        return (l) f75615b;
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
    }

    @Override // y.h
    @NonNull
    public s<T> a(@NonNull Context context, @NonNull s<T> sVar, int i11, int i12) {
        return sVar;
    }
}
