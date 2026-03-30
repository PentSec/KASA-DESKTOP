package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.iot.Utils.glide.TapoGlideModule;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TapoGlideModule f2654a = new TapoGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.tplink.iot.Utils.glide.TapoGlideModule");
        }
    }

    @Override // m0.c
    public void a(@NonNull Context context, @NonNull c cVar, @NonNull Registry registry) {
        this.f2654a.a(context, cVar, registry);
    }

    @Override // m0.a
    public void b(@NonNull Context context, @NonNull d dVar) {
        this.f2654a.b(context, dVar);
    }

    @Override // m0.a
    public boolean c() {
        return this.f2654a.c();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    public Set<Class<?>> d() {
        return Collections.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a e() {
        return new a();
    }
}
