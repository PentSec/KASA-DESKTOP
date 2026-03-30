package com.google.android.gms.vision.clearcut;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.gms.clearcut.ClearcutLogger;
import com.google.android.gms.internal.vision.zzdx;
import com.google.android.gms.internal.vision.zzef;
import com.google.android.gms.internal.vision.zzgi;
import com.google.android.gms.vision.L;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public class VisionClearcutLogger {
    private final ClearcutLogger zzcd;
    private boolean zzce = true;

    public VisionClearcutLogger(Context context) {
        this.zzcd = new ClearcutLogger(context, "VISION", null);
    }

    public final void zzb(int i11, zzef.zzo zzoVar) {
        byte[] byteArray = zzoVar.toByteArray();
        if (i11 < 0 || i11 > 3) {
            L.i("Illegal event code: %d", Integer.valueOf(i11));
            return;
        }
        try {
            if (this.zzce) {
                this.zzcd.newEvent(byteArray).setEventCode(i11).log();
                return;
            }
            zzef.zzo.zza zzaVarZzdj = zzef.zzo.zzdj();
            try {
                zzaVarZzdj.zza(byteArray, 0, byteArray.length, zzgi.zzfn());
                L.e("Would have logged:\n%s", zzaVarZzdj.toString());
            } catch (Exception e11) {
                L.e(e11, "Parsing error", new Object[0]);
            }
        } catch (Exception e12) {
            zzdx.zza(e12);
            L.e(e12, "Failed to log", new Object[0]);
        }
    }
}
