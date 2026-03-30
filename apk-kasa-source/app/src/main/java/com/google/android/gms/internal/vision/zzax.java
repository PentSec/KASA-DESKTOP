package com.google.android.gms.internal.vision;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzax extends ContentObserver {
    private final /* synthetic */ zzav zzfy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzax(zzav zzavVar, Handler handler) {
        super(null);
        this.zzfy = zzavVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z11) {
        this.zzfy.zzw();
    }
}
