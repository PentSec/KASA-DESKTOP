package l8;

import androidx.annotation.CallSuper;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: AbstractRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Ll8/a;", "Ll8/b;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "k", "Lkotlinx/coroutines/j0;", "L0", "()Lkotlinx/coroutines/j0;", "M0", "(Lkotlinx/coroutines/j0;)V", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a implements b {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    protected j0 scope;

    protected final j0 L0() {
        j0 j0Var = this.scope;
        if (j0Var != null) {
            return j0Var;
        }
        j.y("scope");
        return null;
    }

    protected final void M0(j0 j0Var) {
        j.h(j0Var, "<set-?>");
        this.scope = j0Var;
    }

    @Override // l8.b, io.a
    @CallSuper
    public void c(j0 scope) {
        j.h(scope, "scope");
        M0(scope);
    }
}
