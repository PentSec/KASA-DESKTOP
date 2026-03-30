package org.libpag;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class ImageCodec {
    private static final int ALPHA_8 = 1;
    private static final int ARGB_8888_PREMULTIPLIED = 2;
    private static final int ARGB_8888_UNPREMULTIPLIED = 3;

    private static ExifInterface GetExifInterfaceFromBytes(byte[] bArr) {
        try {
            return new ExifInterface(new ByteArrayInputStream(bArr));
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private static ExifInterface GetExifInterfaceFromPath(String str) {
        try {
            return new ExifInterface(str);
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private static int[] GetSizeFromBytes(byte[] bArr) {
        int[] iArr = {0, 0};
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            return GetSizeFromOptions(GetExifInterfaceFromBytes(bArr), options);
        } catch (Exception e11) {
            e11.printStackTrace();
            return iArr;
        }
    }

    private static int[] GetSizeFromOptions(ExifInterface exifInterface, BitmapFactory.Options options) {
        int attributeInt;
        int i11 = options.outWidth;
        int i12 = options.outHeight;
        if (exifInterface != null && ((attributeInt = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1)) == 5 || attributeInt == 6 || attributeInt == 7 || attributeInt == 8)) {
            i11 = options.outHeight;
            i12 = options.outWidth;
        }
        return new int[]{i11, i12};
    }

    private static int[] GetSizeFromPath(String str) {
        int[] iArr = {0, 0};
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeFile(str, options);
            return GetSizeFromOptions(GetExifInterfaceFromPath(str), options);
        } catch (Exception e11) {
            e11.printStackTrace();
            return iArr;
        }
    }

    private static BitmapFactory.Options MakeOptions(int i11) {
        if (i11 == 1) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ALPHA_8;
            return options;
        }
        if (i11 == 2) {
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return options2;
        }
        if (i11 != 3) {
            return null;
        }
        BitmapFactory.Options options3 = new BitmapFactory.Options();
        options3.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options3.inPremultiplied = false;
        return options3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static void ReadPixels(Bitmap bitmap, ExifInterface exifInterface, ByteBuffer byteBuffer) {
        if (exifInterface != null) {
            int attributeInt = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            Matrix matrix = new Matrix();
            switch (attributeInt) {
                case 0:
                case 1:
                    bitmap.copyPixelsToBuffer(byteBuffer);
                    break;
                case 2:
                    matrix.setScale(-1.0f, 1.0f);
                    bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
                    break;
                case 3:
                    matrix.setRotate(180.0f);
                    bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
                    break;
                case 4:
                    matrix.setRotate(180.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
                    break;
                case 5:
                    matrix.setRotate(90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
                    break;
                case 6:
                    matrix.setRotate(90.0f);
                    bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
                    break;
                case 7:
                    matrix.setRotate(-90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
                    break;
                case 8:
                    matrix.setRotate(-90.0f);
                    bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
                    break;
                default:
                    bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
                    break;
            }
            return;
        }
        bitmap.copyPixelsToBuffer(byteBuffer);
    }

    private static boolean ReadPixelsFromBytes(byte[] bArr, int i11, ByteBuffer byteBuffer) {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, MakeOptions(i11));
        if (bitmapDecodeByteArray == null || bitmapDecodeByteArray.getConfig() != Bitmap.Config.ARGB_8888) {
            return false;
        }
        ReadPixels(bitmapDecodeByteArray, GetExifInterfaceFromBytes(bArr), byteBuffer);
        return true;
    }

    private static boolean ReadPixelsFromPath(String str, int i11, ByteBuffer byteBuffer) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, MakeOptions(i11));
        if (bitmapDecodeFile == null || bitmapDecodeFile.getConfig() != Bitmap.Config.ARGB_8888) {
            return false;
        }
        ReadPixels(bitmapDecodeFile, GetExifInterfaceFromPath(str), byteBuffer);
        return true;
    }
}
