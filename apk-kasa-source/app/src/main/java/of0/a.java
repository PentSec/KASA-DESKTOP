package of0;

import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: FastBlur.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static Bitmap a(Bitmap bitmap, int i11, boolean z11) {
        int[] iArr;
        int i12 = i11;
        Bitmap bitmapCopy = z11 ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        if (i12 < 1) {
            return null;
        }
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i13 = width * height;
        int[] iArr2 = new int[i13];
        bitmapCopy.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i14 = width - 1;
        int i15 = height - 1;
        int i16 = i12 + i12 + 1;
        int[] iArr3 = new int[i13];
        int[] iArr4 = new int[i13];
        int[] iArr5 = new int[i13];
        int[] iArr6 = new int[Math.max(width, height)];
        int i17 = (i16 + 1) >> 1;
        int i18 = i17 * i17;
        int i19 = i18 * 256;
        int[] iArr7 = new int[i19];
        for (int i21 = 0; i21 < i19; i21++) {
            iArr7[i21] = i21 / i18;
        }
        int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i16, 3);
        int i22 = i12 + 1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        while (i23 < height) {
            Bitmap bitmap2 = bitmapCopy;
            int i26 = height;
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            int i31 = 0;
            int i32 = 0;
            int i33 = 0;
            int i34 = 0;
            int i35 = 0;
            int i36 = -i12;
            int i37 = 0;
            while (i36 <= i12) {
                int i38 = i15;
                int[] iArr9 = iArr6;
                int i39 = iArr2[i24 + Math.min(i14, Math.max(i36, 0))];
                int[] iArr10 = iArr8[i36 + i12];
                iArr10[0] = (i39 & 16711680) >> 16;
                iArr10[1] = (i39 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr10[2] = i39 & 255;
                int iAbs = i22 - Math.abs(i36);
                int i41 = iArr10[0];
                i37 += i41 * iAbs;
                int i42 = iArr10[1];
                i27 += i42 * iAbs;
                int i43 = iArr10[2];
                i28 += iAbs * i43;
                if (i36 > 0) {
                    i33 += i41;
                    i34 += i42;
                    i35 += i43;
                } else {
                    i29 += i41;
                    i31 += i42;
                    i32 += i43;
                }
                i36++;
                i15 = i38;
                iArr6 = iArr9;
            }
            int i44 = i15;
            int[] iArr11 = iArr6;
            int i45 = i12;
            int i46 = i37;
            int i47 = 0;
            while (i47 < width) {
                iArr3[i24] = iArr7[i46];
                iArr4[i24] = iArr7[i27];
                iArr5[i24] = iArr7[i28];
                int i48 = i46 - i29;
                int i49 = i27 - i31;
                int i51 = i28 - i32;
                int[] iArr12 = iArr8[((i45 - i12) + i16) % i16];
                int i52 = i29 - iArr12[0];
                int i53 = i31 - iArr12[1];
                int i54 = i32 - iArr12[2];
                if (i23 == 0) {
                    iArr = iArr7;
                    iArr11[i47] = Math.min(i47 + i12 + 1, i14);
                } else {
                    iArr = iArr7;
                }
                int i55 = iArr2[i25 + iArr11[i47]];
                int i56 = (i55 & 16711680) >> 16;
                iArr12[0] = i56;
                int i57 = (i55 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr12[1] = i57;
                int i58 = i55 & 255;
                iArr12[2] = i58;
                int i59 = i33 + i56;
                int i61 = i34 + i57;
                int i62 = i35 + i58;
                i46 = i48 + i59;
                i27 = i49 + i61;
                i28 = i51 + i62;
                i45 = (i45 + 1) % i16;
                int[] iArr13 = iArr8[i45 % i16];
                int i63 = iArr13[0];
                i29 = i52 + i63;
                int i64 = iArr13[1];
                i31 = i53 + i64;
                int i65 = iArr13[2];
                i32 = i54 + i65;
                i33 = i59 - i63;
                i34 = i61 - i64;
                i35 = i62 - i65;
                i24++;
                i47++;
                iArr7 = iArr;
            }
            i25 += width;
            i23++;
            bitmapCopy = bitmap2;
            height = i26;
            i15 = i44;
            iArr6 = iArr11;
        }
        Bitmap bitmap3 = bitmapCopy;
        int i66 = i15;
        int[] iArr14 = iArr6;
        int i67 = height;
        int[] iArr15 = iArr7;
        int i68 = 0;
        while (i68 < width) {
            int i69 = -i12;
            int i71 = i16;
            int[] iArr16 = iArr2;
            int i72 = 0;
            int i73 = 0;
            int i74 = 0;
            int i75 = 0;
            int i76 = 0;
            int i77 = 0;
            int i78 = 0;
            int i79 = i69;
            int i81 = i69 * width;
            int i82 = 0;
            int i83 = 0;
            while (i79 <= i12) {
                int i84 = width;
                int iMax = Math.max(0, i81) + i68;
                int[] iArr17 = iArr8[i79 + i12];
                iArr17[0] = iArr3[iMax];
                iArr17[1] = iArr4[iMax];
                iArr17[2] = iArr5[iMax];
                int iAbs2 = i22 - Math.abs(i79);
                i82 += iArr3[iMax] * iAbs2;
                i83 += iArr4[iMax] * iAbs2;
                i72 += iArr5[iMax] * iAbs2;
                if (i79 > 0) {
                    i76 += iArr17[0];
                    i77 += iArr17[1];
                    i78 += iArr17[2];
                } else {
                    i73 += iArr17[0];
                    i74 += iArr17[1];
                    i75 += iArr17[2];
                }
                int i85 = i66;
                if (i79 < i85) {
                    i81 += i84;
                }
                i79++;
                i66 = i85;
                width = i84;
            }
            int i86 = width;
            int i87 = i66;
            int i88 = i12;
            int i89 = i68;
            int i91 = i67;
            int i92 = 0;
            while (i92 < i91) {
                iArr16[i89] = (iArr16[i89] & ViewCompat.MEASURED_STATE_MASK) | (iArr15[i82] << 16) | (iArr15[i83] << 8) | iArr15[i72];
                int i93 = i82 - i73;
                int i94 = i83 - i74;
                int i95 = i72 - i75;
                int[] iArr18 = iArr8[((i88 - i12) + i71) % i71];
                int i96 = i73 - iArr18[0];
                int i97 = i74 - iArr18[1];
                int i98 = i75 - iArr18[2];
                if (i68 == 0) {
                    iArr14[i92] = Math.min(i92 + i22, i87) * i86;
                }
                int i99 = iArr14[i92] + i68;
                int i100 = iArr3[i99];
                iArr18[0] = i100;
                int i101 = iArr4[i99];
                iArr18[1] = i101;
                int i102 = iArr5[i99];
                iArr18[2] = i102;
                int i103 = i76 + i100;
                int i104 = i77 + i101;
                int i105 = i78 + i102;
                i82 = i93 + i103;
                i83 = i94 + i104;
                i72 = i95 + i105;
                i88 = (i88 + 1) % i71;
                int[] iArr19 = iArr8[i88];
                int i106 = iArr19[0];
                i73 = i96 + i106;
                int i107 = iArr19[1];
                i74 = i97 + i107;
                int i108 = iArr19[2];
                i75 = i98 + i108;
                i76 = i103 - i106;
                i77 = i104 - i107;
                i78 = i105 - i108;
                i89 += i86;
                i92++;
                i12 = i11;
            }
            i68++;
            i12 = i11;
            i66 = i87;
            i67 = i91;
            i16 = i71;
            iArr2 = iArr16;
            width = i86;
        }
        int i109 = width;
        bitmap3.setPixels(iArr2, 0, i109, 0, 0, i109, i67);
        return bitmap3;
    }
}
