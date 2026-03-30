package qz;

import com.tplink.libbasenetwork.utils.DeviceOfflineReasonException;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import qz.b;

/* JADX INFO: compiled from: DeviceStateRefreshUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\tJ\u0006\u0010\u0003\u001a\u00020\u0002R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lqz/c;", "", "Lqz/b;", "b", "", "a", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "setThrowable", "(Ljava/lang/Throwable;)V", "throwable", "<init>", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Throwable throwable;

    public c(Throwable throwable) {
        j.h(throwable, "throwable");
        this.throwable = throwable;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final b b() {
        Throwable th2 = this.throwable;
        return th2 instanceof DeviceOfflineReasonException ? new b.C0694b(((DeviceOfflineReasonException) th2).getMsg()) : b.g.f87393b;
    }
}
