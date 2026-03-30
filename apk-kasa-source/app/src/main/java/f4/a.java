package f4;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_barcode.zza;
import com.google.android.gms.internal.mlkit_vision_barcode.zzd;
import com.google.mlkit.vision.common.internal.VisionImageMetadataParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: f4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public static abstract class AbstractBinderC0480a extends zza implements a {
        public AbstractBinderC0480a() {
            super("com.google.mlkit.vision.barcode.internal.IBarcodeScanner");
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zza
        protected final boolean zza(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 == 1) {
                a_();
                parcel2.writeNoException();
            } else if (i11 == 2) {
                IObjectWrapper iObjectWrapperA = a(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (VisionImageMetadataParcel) zzd.zza(parcel, VisionImageMetadataParcel.CREATOR));
                parcel2.writeNoException();
                zzd.zza(parcel2, iObjectWrapperA);
            } else {
                if (i11 != 3) {
                    return false;
                }
                zzb();
                parcel2.writeNoException();
            }
            return true;
        }
    }

    IObjectWrapper a(IObjectWrapper iObjectWrapper, VisionImageMetadataParcel visionImageMetadataParcel) throws RemoteException;

    void a_() throws RemoteException;

    void zzb() throws RemoteException;
}
