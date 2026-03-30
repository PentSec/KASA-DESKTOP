package v1;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: CreationContext.java */
/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class f {
    public static f a(Context context, f2.a aVar, f2.a aVar2, String str) {
        return new b(context, aVar, aVar2, str);
    }

    public abstract Context b();

    @NonNull
    public abstract String c();

    public abstract f2.a d();

    public abstract f2.a e();
}
