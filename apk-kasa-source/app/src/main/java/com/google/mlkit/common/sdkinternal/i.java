package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentRuntime;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReference<i> f8337b = new AtomicReference<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ComponentRuntime f8338a;

    private i(Context context) {
        ComponentRuntime componentRuntime = new ComponentRuntime(TaskExecutors.MAIN_THREAD, ComponentDiscovery.forContext(context, MlKitComponentDiscoveryService.class).discover(), (Component<?>[]) new Component[]{Component.of(context, Context.class, new Class[0]), Component.of(this, i.class, new Class[0])});
        this.f8338a = componentRuntime;
        componentRuntime.initializeEagerComponents(true);
    }

    @KeepForSdk
    public static i c() {
        i iVar = f8337b.get();
        Preconditions.checkState(iVar != null, "MlKitContext has not been initialized");
        return iVar;
    }

    public static i d(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        i iVar = new i(context);
        Preconditions.checkState(f8337b.getAndSet(iVar) == null, "MlKitContext is already initialized");
        return iVar;
    }

    @KeepForSdk
    public <T> T a(Class<T> cls) {
        Preconditions.checkState(f8337b.get() == this, "MlKitContext has been deleted");
        return (T) this.f8338a.get(cls);
    }

    @KeepForSdk
    public Context b() {
        return (Context) a(Context.class);
    }
}
