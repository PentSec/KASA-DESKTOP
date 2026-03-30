package s1;

import androidx.annotation.Nullable;
import com.google.android.datatransport.Priority;
import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class c<T> {
    public static <T> c<T> d(T t11) {
        return new a(null, t11, Priority.DEFAULT);
    }

    public static <T> c<T> e(T t11) {
        return new a(null, t11, Priority.VERY_LOW);
    }

    public static <T> c<T> f(T t11) {
        return new a(null, t11, Priority.HIGHEST);
    }

    @Nullable
    public abstract Integer a();

    public abstract T b();

    public abstract Priority c();
}
