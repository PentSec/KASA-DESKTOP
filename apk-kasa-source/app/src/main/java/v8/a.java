package v8;

import androidx.annotation.CallSuper;
import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: AbstractInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0004J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0017R\"\u0010\b\u001a\u00020\u00078\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lv8/a;", "Lv8/b;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Ljava/util/concurrent/Callable;", "task", "Ldo/b;", "L0", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "k", "Lkotlinx/coroutines/j0;", "M0", "()Lkotlinx/coroutines/j0;", "N0", "(Lkotlinx/coroutines/j0;)V", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a implements b {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    protected j0 scope;

    protected final <V> p000do.b<V> L0(Callable<V> task) {
        j.h(task, "task");
        p000do.b<V> bVarC = p000do.a.c(task);
        j.g(bVarC, "submit(task)");
        return bVarC;
    }

    protected final j0 M0() {
        j0 j0Var = this.scope;
        if (j0Var != null) {
            return j0Var;
        }
        j.y("scope");
        return null;
    }

    protected final void N0(j0 j0Var) {
        j.h(j0Var, "<set-?>");
        this.scope = j0Var;
    }

    @Override // v8.b, io.a
    @CallSuper
    public void c(j0 scope) {
        j.h(scope, "scope");
        N0(scope);
    }
}
