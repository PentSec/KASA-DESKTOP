package com.google.mlkit.common.sdkinternal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.h;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class g<T, S extends h> extends k {
    @KeepForSdk
    @WorkerThread
    public abstract T h(S s11) throws MlKitException;
}
