package com.google.android.gms.internal.vision;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.util.Log;
import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzbh {
    private static volatile zzcs<Boolean> zzgd = zzcs.zzby();
    private static final Object zzge = new Object();

    public static boolean zza(Context context, Uri uri) {
        ProviderInfo providerInfoResolveContentProvider;
        String authority = uri.getAuthority();
        boolean z11 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(authority).length() + 91);
            sb2.append(authority);
            sb2.append(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported.");
            Log.e("PhenotypeClientHelper", sb2.toString());
            return false;
        }
        if (zzgd.isPresent()) {
            return zzgd.get().booleanValue();
        }
        synchronized (zzge) {
            if (zzgd.isPresent()) {
                return zzgd.get().booleanValue();
            }
            if (("com.google.android.gms".equals(context.getPackageName()) || ((providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", 0)) != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName))) && zzh(context)) {
                z11 = true;
            }
            zzgd = zzcs.zzc(Boolean.valueOf(z11));
            return zzgd.get().booleanValue();
        }
    }

    private static boolean zzh(Context context) {
        return (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & BR.location) != 0;
    }
}
