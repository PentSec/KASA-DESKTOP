package u7;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: Installation.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f90664a;

    private static String a(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
            return "";
        }
    }

    private static String b(Context context) {
        String str = c() + a(context);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(), 0, str.length());
            byte[] bArrDigest = messageDigest.digest();
            String str2 = new String();
            for (byte b11 : bArrDigest) {
                int i11 = b11 & 255;
                if (i11 <= 15) {
                    str2 = str2 + "0";
                }
                str2 = str2 + Integer.toHexString(i11);
            }
            return str2.toUpperCase(Locale.ENGLISH);
        } catch (Exception e11) {
            e11.printStackTrace();
            return str.toUpperCase(Locale.ENGLISH);
        }
    }

    private static String c() {
        return "35" + (Build.BOARD.length() % 10) + (Build.BRAND.length() % 10) + (Build.CPU_ABI.length() % 10) + (Build.DEVICE.length() % 10) + (Build.DISPLAY.length() % 10) + (Build.HOST.length() % 10) + (Build.ID.length() % 10) + (Build.MANUFACTURER.length() % 10) + (Build.MODEL.length() % 10) + (Build.PRODUCT.length() % 10) + (Build.TAGS.length() % 10) + (Build.TYPE.length() % 10) + (Build.USER.length() % 10);
    }

    public static synchronized String d(Context context) {
        if (f90664a == null) {
            File file = new File(context.getFilesDir(), "NEW_INSTALLATION");
            try {
                if (!file.exists()) {
                    f(file, context);
                }
                f90664a = e(file);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (TextUtils.isEmpty(f90664a)) {
                if (file.exists()) {
                    file.delete();
                }
                throw new RuntimeException("terminalUUID is empty.");
            }
        }
        return f90664a;
    }

    private static String e(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        byte[] bArr = new byte[(int) randomAccessFile.length()];
        randomAccessFile.readFully(bArr);
        randomAccessFile.close();
        return new String(bArr);
    }

    private static void f(File file, Context context) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        String strB = b(context);
        if (TextUtils.isEmpty(strB)) {
            strB = UUID.randomUUID().toString();
        }
        fileOutputStream.write(strB.getBytes());
        fileOutputStream.close();
    }
}
