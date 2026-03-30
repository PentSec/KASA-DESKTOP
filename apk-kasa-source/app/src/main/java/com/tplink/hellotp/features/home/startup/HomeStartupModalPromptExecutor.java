package com.tplink.hellotp.features.home.startup;

import android.app.Activity;
import io.a;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import pf0.f;

/* JADX INFO: compiled from: HomeStartupModalPromptExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u000eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/tplink/hellotp/features/home/startup/HomeStartupModalPromptExecutor;", "Lio/a;", "Landroid/app/Activity;", "activity", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "O0", "N0", "k", "Lkotlinx/coroutines/j0;", "getScope", "()Lkotlinx/coroutines/j0;", "setScope", "(Lkotlinx/coroutines/j0;)V", "Lcom/tplink/hellotp/features/home/startup/HomeStartupModalPromptRegistry;", "l", "Lpf0/f;", "P0", "()Lcom/tplink/hellotp/features/home/startup/HomeStartupModalPromptRegistry;", "registry", "<init>", "m", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HomeStartupModalPromptExecutor implements a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f17787n = HomeStartupModalPromptExecutor.class.getSimpleName();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private j0 scope;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final f registry;

    public HomeStartupModalPromptExecutor(j0 scope) {
        j.h(scope, "scope");
        this.scope = scope;
        this.registry = b.b(new yf0.a<HomeStartupModalPromptRegistry>() { // from class: com.tplink.hellotp.features.home.startup.HomeStartupModalPromptExecutor$registry$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final HomeStartupModalPromptRegistry invoke() {
                return new HomeStartupModalPromptRegistry();
            }
        });
    }

    private final void O0(Activity activity, j0 j0Var) {
        l.d(j0Var, null, null, new HomeStartupModalPromptExecutor$execute$1(this, j0Var, activity, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeStartupModalPromptRegistry P0() {
        return (HomeStartupModalPromptRegistry) this.registry.getValue();
    }

    public final void N0(Activity activity) {
        j.h(activity, "activity");
        O0(activity, this.scope);
    }
}
