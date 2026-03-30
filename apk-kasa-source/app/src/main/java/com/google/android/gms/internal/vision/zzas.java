package com.google.android.gms.internal.vision;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class zzas {

    @GuardedBy("DirectBootUtils.class")
    private static UserManager zzfn;
    private static volatile boolean zzfo = !zzt();

    @GuardedBy("DirectBootUtils.class")
    private static boolean zzfp = false;

    private zzas() {
    }

    public static boolean isUserUnlocked(Context context) {
        return !zzt() || zzd(context);
    }

    @RequiresApi(24)
    @TargetApi(24)
    @GuardedBy("DirectBootUtils.class")
    private static boolean zzc(Context context) {
        boolean z11;
        boolean z12 = true;
        int i11 = 1;
        while (true) {
            z11 = false;
            if (i11 > 2) {
                break;
            }
            if (zzfn == null) {
                zzfn = (UserManager) context.getSystemService(UserManager.class);
            }
            UserManager userManager = zzfn;
            if (userManager == null) {
                return true;
            }
            try {
                if (userManager.isUserUnlocked()) {
                    break;
                }
                if (userManager.isUserRunning(Process.myUserHandle())) {
                    z12 = false;
                }
            } catch (NullPointerException e11) {
                Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e11);
                zzfn = null;
                i11++;
            }
        }
        z11 = z12;
        if (z11) {
            zzfn = null;
        }
        return z11;
    }

    @RequiresApi(24)
    @TargetApi(24)
    private static boolean zzd(Context context) {
        if (zzfo) {
            return true;
        }
        synchronized (zzas.class) {
            if (zzfo) {
                return true;
            }
            boolean zZzc = zzc(context);
            if (zZzc) {
                zzfo = zZzc;
            }
            return zZzc;
        }
    }

    public static boolean zzt() {
        return true;
    }
}
