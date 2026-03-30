package f4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.mlkit.vision.barcode.internal.BarcodeScannerOptionsParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Parcelable.Creator<BarcodeScannerOptionsParcel> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ BarcodeScannerOptionsParcel createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        int i11 = 0;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            if (SafeParcelReader.getFieldId(header) != 1) {
                SafeParcelReader.skipUnknownField(parcel, header);
            } else {
                i11 = SafeParcelReader.readInt(parcel, header);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new BarcodeScannerOptionsParcel(i11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ BarcodeScannerOptionsParcel[] newArray(int i11) {
        return new BarcodeScannerOptionsParcel[i11];
    }
}
