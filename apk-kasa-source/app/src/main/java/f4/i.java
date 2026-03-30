package f4;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_barcode.zzb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzd;
import com.google.mlkit.vision.common.internal.VisionImageMetadataParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends zzb implements a {
    i(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.internal.IBarcodeScanner");
    }

    @Override // f4.a
    public final IObjectWrapper a(IObjectWrapper iObjectWrapper, VisionImageMetadataParcel visionImageMetadataParcel) throws RemoteException {
        Parcel parcelZza = zza();
        zzd.zza(parcelZza, iObjectWrapper);
        zzd.zza(parcelZza, visionImageMetadataParcel);
        Parcel parcelZza2 = zza(2, parcelZza);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZza2.readStrongBinder());
        parcelZza2.recycle();
        return iObjectWrapperAsInterface;
    }

    @Override // f4.a
    public final void a_() throws RemoteException {
        zzb(1, zza());
    }

    @Override // f4.a
    public final void zzb() throws RemoteException {
        zzb(3, zza());
    }
}
