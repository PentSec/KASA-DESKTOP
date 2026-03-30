package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @KeepForSdk
    public static final Component<?> f8346b = Component.builder(l.class).add(Dependency.required(i.class)).add(Dependency.required(Context.class)).factory(z.f8373a).build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8347a;

    private l(@NonNull Context context) {
        this.f8347a = context;
    }

    private final SharedPreferences e() {
        return this.f8347a.getSharedPreferences("com.google.mlkit.internal", 0);
    }

    static final /* synthetic */ l f(ComponentContainer componentContainer) {
        return new l((Context) componentContainer.get(Context.class));
    }

    @KeepForSdk
    public synchronized String a() {
        String string = e().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        e().edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }

    @KeepForSdk
    public synchronized long b(@NonNull c4.a aVar) {
        return e().getLong(String.format("downloading_begin_time_%s", aVar.c()), 0L);
    }

    @KeepForSdk
    public synchronized long c(@NonNull c4.a aVar) {
        return e().getLong(String.format("model_first_use_time_%s", aVar.c()), 0L);
    }

    @KeepForSdk
    public synchronized void d(@NonNull c4.a aVar, long j11) {
        e().edit().putLong(String.format("model_first_use_time_%s", aVar.c()), j11).apply();
    }
}
