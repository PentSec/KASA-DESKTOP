package y;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: MultiTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public class c<T> implements h<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection<? extends h<T>> f92955b;

    @SafeVarargs
    public c(@NonNull h<T>... hVarArr) {
        if (hVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f92955b = Arrays.asList(hVarArr);
    }

    @Override // y.h
    @NonNull
    public s<T> a(@NonNull Context context, @NonNull s<T> sVar, int i11, int i12) {
        Iterator<? extends h<T>> it = this.f92955b.iterator();
        s<T> sVar2 = sVar;
        while (it.hasNext()) {
            s<T> sVarA = it.next().a(context, sVar2, i11, i12);
            if (sVar2 != null && !sVar2.equals(sVar) && !sVar2.equals(sVarA)) {
                sVar2.recycle();
            }
            sVar2 = sVarA;
        }
        return sVar2;
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        Iterator<? extends h<T>> it = this.f92955b.iterator();
        while (it.hasNext()) {
            it.next().b(messageDigest);
        }
    }

    @Override // y.b
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f92955b.equals(((c) obj).f92955b);
        }
        return false;
    }

    @Override // y.b
    public int hashCode() {
        return this.f92955b.hashCode();
    }
}
