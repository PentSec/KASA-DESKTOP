package com.google.mlkit.vision.barcode;

import android.graphics.Matrix;
import android.graphics.Point;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.vision.Frame;
import com.google.android.libraries.barhopper.Barcode;
import com.google.android.libraries.barhopper.BarhopperV2;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.mlkit.vision.barcode.internal.BarcodeScannerOptionsParcel;
import com.google.mlkit.vision.common.internal.VisionImageMetadataParcel;
import f4.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@16.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class a extends a.AbstractBinderC0480a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RecognitionOptions f8374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private BarhopperV2 f8375b;

    a(BarcodeScannerOptionsParcel barcodeScannerOptionsParcel) {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        this.f8374a = recognitionOptions;
        recognitionOptions.a(barcodeScannerOptionsParcel.f8381a);
    }

    @Override // f4.a
    public final IObjectWrapper a(IObjectWrapper iObjectWrapper, @NonNull VisionImageMetadataParcel visionImageMetadataParcel) {
        Barcode[] barcodeArrC;
        if (this.f8375b == null) {
            Log.w("BarcodeScannerImpl", "Start method should be called first before scanning.");
            BarhopperV2 barhopperV2 = new BarhopperV2();
            this.f8375b = barhopperV2;
            barhopperV2.a();
        }
        Frame frame = (Frame) ObjectWrapper.unwrap(iObjectWrapper);
        ByteBuffer grayscaleImageData = frame.getGrayscaleImageData();
        if (frame.getBitmap() != null) {
            barcodeArrC = this.f8375b.d(frame.getBitmap(), this.f8374a);
        } else if (grayscaleImageData == null) {
            barcodeArrC = null;
        } else if (grayscaleImageData.isDirect()) {
            barcodeArrC = this.f8375b.b(visionImageMetadataParcel.f8389a, visionImageMetadataParcel.f8390b, grayscaleImageData, this.f8374a);
        } else if (grayscaleImageData.hasArray() && grayscaleImageData.arrayOffset() == 0) {
            barcodeArrC = this.f8375b.c(visionImageMetadataParcel.f8389a, visionImageMetadataParcel.f8390b, grayscaleImageData.array(), this.f8374a);
        } else {
            byte[] bArr = new byte[grayscaleImageData.remaining()];
            grayscaleImageData.get(bArr);
            barcodeArrC = this.f8375b.c(visionImageMetadataParcel.f8389a, visionImageMetadataParcel.f8390b, bArr, this.f8374a);
        }
        ArrayList arrayList = new ArrayList();
        Matrix matrixA = visionImageMetadataParcel.a();
        for (Barcode barcode : barcodeArrC) {
            if (barcode.cornerPoints != null && matrixA != null) {
                float[] fArr = new float[8];
                int i11 = 0;
                while (true) {
                    Point[] pointArr = barcode.cornerPoints;
                    if (i11 >= pointArr.length) {
                        break;
                    }
                    int i12 = i11 * 2;
                    Point point = pointArr[i11];
                    fArr[i12] = point.x;
                    fArr[i12 + 1] = point.y;
                    i11++;
                }
                matrixA.mapPoints(fArr);
                int i13 = visionImageMetadataParcel.f8393e;
                int i14 = 0;
                while (true) {
                    Point[] pointArr2 = barcode.cornerPoints;
                    if (i14 < pointArr2.length) {
                        Point point2 = pointArr2[(i14 + i13) % pointArr2.length];
                        int i15 = i14 * 2;
                        point2.x = (int) fArr[i15];
                        point2.y = (int) fArr[i15 + 1];
                        i14++;
                    }
                }
            }
            arrayList.add(new b(barcode));
        }
        return ObjectWrapper.wrap(arrayList);
    }

    @Override // f4.a
    public final void a_() {
        if (this.f8375b != null) {
            return;
        }
        BarhopperV2 barhopperV2 = new BarhopperV2();
        this.f8375b = barhopperV2;
        barhopperV2.a();
    }

    @Override // f4.a
    public final void zzb() {
        BarhopperV2 barhopperV2 = this.f8375b;
        if (barhopperV2 != null) {
            barhopperV2.close();
            this.f8375b = null;
        }
    }
}
