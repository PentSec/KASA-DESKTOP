package k4;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import i4.b;
import java.util.Map;

/* JADX INFO: compiled from: QRCodeWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static b b(m4.b bVar, int i11, int i12, int i13) {
        m4.a aVarA = bVar.a();
        if (aVarA == null) {
            throw new IllegalStateException();
        }
        int iE = aVarA.e();
        int iD = aVarA.d();
        int i14 = i13 * 2;
        int i15 = iE + i14;
        int i16 = i14 + iD;
        int iMax = Math.max(i11, i15);
        int iMax2 = Math.max(i12, i16);
        int iMin = Math.min(iMax / i15, iMax2 / i16);
        int i17 = (iMax - (iE * iMin)) / 2;
        int i18 = (iMax2 - (iD * iMin)) / 2;
        b bVar2 = new b(iMax, iMax2);
        int i19 = 0;
        while (i19 < iD) {
            int i21 = 0;
            int i22 = i17;
            while (i21 < iE) {
                if (aVarA.b(i21, i19) == 1) {
                    bVar2.n(i22, i18, iMin, iMin);
                }
                i21++;
                i22 += iMin;
            }
            i19++;
            i18 += iMin;
        }
        return bVar2;
    }

    public b a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EncodeHintType, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + barcodeFormat);
        }
        if (i11 < 0 || i12 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i11 + 'x' + i12);
        }
        ErrorCorrectionLevel errorCorrectionLevelValueOf = ErrorCorrectionLevel.L;
        int i13 = 4;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.ERROR_CORRECTION;
            if (map.containsKey(encodeHintType)) {
                errorCorrectionLevelValueOf = ErrorCorrectionLevel.valueOf(map.get(encodeHintType).toString());
            }
            EncodeHintType encodeHintType2 = EncodeHintType.MARGIN;
            if (map.containsKey(encodeHintType2)) {
                i13 = Integer.parseInt(map.get(encodeHintType2).toString());
            }
        }
        return b(com.google.zxing.qrcode.encoder.b.n(str, errorCorrectionLevelValueOf, map), i11, i12, i13);
    }
}
