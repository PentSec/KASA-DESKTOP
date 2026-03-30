package com.google.mlkit.common.sdkinternal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.inject.Provider;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<? extends Executor> f8333a;

    public d(Provider<? extends Executor> provider) {
        this.f8333a = provider;
    }

    @KeepForSdk
    public Executor a(@Nullable Executor executor) {
        return executor != null ? executor : this.f8333a.get();
    }
}
