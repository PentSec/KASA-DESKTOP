package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzl extends zzb implements zzm {
    public zzl() {
        super("com.google.android.gms.location.internal.IGeofencerCallbacks");
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 1) {
            int i13 = parcel.readInt();
            String[] strArrCreateStringArray = parcel.createStringArray();
            zzc.zzb(parcel);
            zzb(i13, strArrCreateStringArray);
        } else if (i11 == 2) {
            int i14 = parcel.readInt();
            String[] strArrCreateStringArray2 = parcel.createStringArray();
            zzc.zzb(parcel);
            zzd(i14, strArrCreateStringArray2);
        } else {
            if (i11 != 3) {
                return false;
            }
            int i15 = parcel.readInt();
            PendingIntent pendingIntent = (PendingIntent) zzc.zza(parcel, PendingIntent.CREATOR);
            zzc.zzb(parcel);
            zzc(i15, pendingIntent);
        }
        return true;
    }
}
