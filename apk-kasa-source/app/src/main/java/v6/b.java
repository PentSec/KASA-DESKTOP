package v6;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: DiskLogStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Handler f91228a;

    public b(@NonNull Handler handler) {
        this.f91228a = (Handler) k.a(handler);
    }

    @Override // v6.e
    public void a(int i11, @Nullable String str, @NonNull String str2) {
        k.a(str2);
        Handler handler = this.f91228a;
        handler.sendMessage(handler.obtainMessage(i11, str2));
    }
}
