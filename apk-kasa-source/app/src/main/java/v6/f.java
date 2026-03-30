package v6;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: LogcatLogStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements e {
    @Override // v6.e
    public void a(int i11, @Nullable String str, @NonNull String str2) {
        k.a(str2);
        if (str == null) {
            str = "NO_TAG";
        }
        Log.println(i11, str, str2);
    }
}
