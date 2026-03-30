package com.tplink.libbaseui.base.utils;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.HashMap;

/* JADX INFO: compiled from: QRCodeUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class p {
    public static Bitmap a(String str, int i11, int i12) {
        if (str != null) {
            try {
                if (!"".equals(str)) {
                    HashMap map = new HashMap();
                    map.put(EncodeHintType.CHARACTER_SET, "utf-8");
                    map.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
                    i4.b bVarB = b(new k4.a().a(str, BarcodeFormat.QR_CODE, i11, i12, map));
                    int iK = bVarB.k();
                    int iJ = bVarB.j();
                    int[] iArr = new int[iK * iJ];
                    for (int i13 = 0; i13 < iJ; i13++) {
                        for (int i14 = 0; i14 < iK; i14++) {
                            if (bVarB.g(i14, i13)) {
                                iArr[(i13 * iK) + i14] = -16777216;
                            } else {
                                iArr[(i13 * iK) + i14] = -1;
                            }
                        }
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iK, iJ, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.setPixels(iArr, 0, iK, 0, 0, iK, iJ);
                    return bitmapCreateBitmap;
                }
            } catch (WriterException e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    private static i4.b b(i4.b bVar) {
        int[] iArrH = bVar.h();
        int i11 = iArrH[2] + 1;
        int i12 = iArrH[3] + 1;
        i4.b bVar2 = new i4.b(i11, i12);
        bVar2.e();
        for (int i13 = 0; i13 < i11; i13++) {
            for (int i14 = 0; i14 < i12; i14++) {
                if (bVar.g(iArrH[0] + i13, iArrH[1] + i14)) {
                    bVar2.m(i13, i14);
                }
            }
        }
        return bVar2;
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains(SSLClient.COLON) || str.length() != 12) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < 12; i11++) {
            sb2.append(str.charAt(i11));
            if (i11 % 2 == 1 && i11 <= 9) {
                sb2.append(SSLClient.COLON);
            }
        }
        return sb2.toString();
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("-") || str.length() != 11) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < 11; i11++) {
            sb2.append(str.charAt(i11));
            if (i11 == 3 || i11 == 6) {
                sb2.append("-");
            }
        }
        return sb2.toString();
    }

    public static String e(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll("-", "");
    }
}
