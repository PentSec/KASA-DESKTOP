package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzho implements zzky {
    final /* synthetic */ zzia zza;

    zzho(zzia zziaVar) {
        this.zza = zziaVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzky
    public final void zza(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.zza.zzD(CurrentSmartMode.AUTO_MODE, "_err", bundle);
        } else {
            this.zza.zzF(CurrentSmartMode.AUTO_MODE, "_err", bundle, str);
        }
    }
}
