package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface zzeb extends IInterface {
    @Nullable
    String zzd(zzp zzpVar) throws RemoteException;

    @Nullable
    List<zzkv> zze(zzp zzpVar, boolean z11) throws RemoteException;

    List<zzab> zzf(@Nullable String str, @Nullable String str2, zzp zzpVar) throws RemoteException;

    List<zzab> zzg(String str, @Nullable String str2, @Nullable String str3) throws RemoteException;

    List<zzkv> zzh(@Nullable String str, @Nullable String str2, boolean z11, zzp zzpVar) throws RemoteException;

    List<zzkv> zzi(String str, @Nullable String str2, @Nullable String str3, boolean z11) throws RemoteException;

    void zzj(zzp zzpVar) throws RemoteException;

    void zzk(zzat zzatVar, zzp zzpVar) throws RemoteException;

    void zzl(zzat zzatVar, String str, @Nullable String str2) throws RemoteException;

    void zzm(zzp zzpVar) throws RemoteException;

    void zzn(zzab zzabVar, zzp zzpVar) throws RemoteException;

    void zzo(zzab zzabVar) throws RemoteException;

    void zzp(zzp zzpVar) throws RemoteException;

    void zzq(long j11, @Nullable String str, @Nullable String str2, String str3) throws RemoteException;

    void zzr(Bundle bundle, zzp zzpVar) throws RemoteException;

    void zzs(zzp zzpVar) throws RemoteException;

    void zzt(zzkv zzkvVar, zzp zzpVar) throws RemoteException;

    @Nullable
    byte[] zzu(zzat zzatVar, String str) throws RemoteException;
}
