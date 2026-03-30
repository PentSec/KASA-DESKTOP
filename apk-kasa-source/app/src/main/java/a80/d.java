package a80;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraAvatarInfo;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpmediaother.database.model.FileMemoryInfo;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import z70.o;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f141a = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f142b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f143c = "https://n-wap-dcipc.tplinkcloud.com";

    /* JADX INFO: compiled from: FileUtils.java */
    class a implements InterfaceC0004d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC0004d f147d;

        a(Context context, String str, String str2, InterfaceC0004d interfaceC0004d) {
            this.f144a = context;
            this.f145b = str;
            this.f146c = str2;
            this.f147d = interfaceC0004d;
        }

        @Override // a80.d.InterfaceC0004d
        public void a() {
            d.B(this.f144a, Uri.fromFile(new File(this.f145b, this.f146c)));
            InterfaceC0004d interfaceC0004d = this.f147d;
            if (interfaceC0004d != null) {
                interfaceC0004d.a();
            }
        }

        @Override // a80.d.InterfaceC0004d
        public void b(String str) {
            InterfaceC0004d interfaceC0004d = this.f147d;
            if (interfaceC0004d != null) {
                interfaceC0004d.b(str);
            }
        }
    }

    /* JADX INFO: compiled from: FileUtils.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ File f149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC0004d f150c;

        b(File file, File file2, InterfaceC0004d interfaceC0004d) {
            this.f148a = file;
            this.f149b = file2;
            this.f150c = interfaceC0004d;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                FileInputStream fileInputStream = new FileInputStream(this.f148a);
                FileOutputStream fileOutputStream = new FileOutputStream(this.f149b);
                FileChannel channel = fileInputStream.getChannel();
                FileChannel channel2 = fileOutputStream.getChannel();
                channel.transferTo(0L, channel.size(), channel2);
                fileInputStream.close();
                channel2.close();
                InterfaceC0004d interfaceC0004d = this.f150c;
                if (interfaceC0004d != null) {
                    interfaceC0004d.a();
                }
            } catch (IOException e11) {
                e11.printStackTrace();
                InterfaceC0004d interfaceC0004d2 = this.f150c;
                if (interfaceC0004d2 != null) {
                    interfaceC0004d2.b(e11.getMessage());
                }
            }
        }
    }

    /* JADX INFO: compiled from: FileUtils.java */
    public static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f153c;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NonNull c cVar) {
            return ((d() - cVar.d()) > 0L ? 1 : ((d() - cVar.d()) == 0L ? 0 : -1)) > 0 ? 1 : -1;
        }

        public String b() {
            return this.f151a;
        }

        public String c() {
            return this.f152b;
        }

        public long d() {
            return this.f153c;
        }
    }

    /* JADX INFO: renamed from: a80.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FileUtils.java */
    public interface InterfaceC0004d {
        void a();

        void b(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A(String str, String str2, String str3, String str4, String str5, int i11, CameraAvatarInfo cameraAvatarInfo, FileMemoryInfo fileMemoryInfo) {
        fileMemoryInfo.C(str);
        fileMemoryInfo.t(str2);
        fileMemoryInfo.r(str3);
        fileMemoryInfo.p(u10.a.g().e().getEmail());
        fileMemoryInfo.q(str4);
        fileMemoryInfo.s(str5);
        if (i11 > 0) {
            fileMemoryInfo.D(i11);
        }
        if (cameraAvatarInfo != null) {
            if (org.apache.commons.lang.b.c(cameraAvatarInfo.getAvatarDefault())) {
                fileMemoryInfo.A(cameraAvatarInfo.getAvatarRemoteUrl());
            }
            fileMemoryInfo.z(cameraAvatarInfo.getAvatarName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void B(Context context, Uri uri) {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(uri);
        context.sendBroadcast(intent);
    }

    public static String C(String str, String str2) {
        try {
            File file = new File(str);
            File file2 = new File(str2, file.getName());
            return file.renameTo(file2) ? file2.getAbsolutePath() : "";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static void D(ALCameraDevice aLCameraDevice, String str, String str2, int i11) {
        F(aLCameraDevice, str, str2, i11, i11 > 0 ? FileMemoryInfo.FileCategory.CATEGORY_CLOUD_VIDEO : FileMemoryInfo.FileCategory.CATEGORY_PHOTO, -1);
    }

    public static void E(ALCameraDevice aLCameraDevice, String str, String str2, int i11, FileMemoryInfo.FileCategory fileCategory) {
        F(aLCameraDevice, str, str2, i11, fileCategory, -1);
    }

    public static void F(final ALCameraDevice aLCameraDevice, final String str, final String str2, final int i11, final FileMemoryInfo.FileCategory fileCategory, final int i12) {
        if (o.k(str2)) {
            return;
        }
        o.t(new h80.b() { // from class: a80.b
            @Override // h80.b
            public final void a(Object obj) {
                d.z(str, str2, aLCameraDevice, i12, i11, fileCategory, (FileMemoryInfo) obj);
            }
        });
    }

    private static void G(final String str, final String str2, final int i11, final String str3, final String str4, final String str5, final CameraAvatarInfo cameraAvatarInfo) {
        o.t(new h80.b() { // from class: a80.c
            @Override // h80.b
            public final void a(Object obj) {
                d.A(str, str2, str3, str4, str5, i11, cameraAvatarInfo, (FileMemoryInfo) obj);
            }
        });
    }

    public static void H(String str, String str2, String str3, String str4, String str5, int i11) {
        G(str4, str5, i11, str, str2, str3, null);
    }

    public static void I(ALCameraDevice aLCameraDevice, String str, String str2, int i11) {
        F(aLCameraDevice, str, str2, -1, FileMemoryInfo.FileCategory.CATEGORY_PHOTO, i11);
    }

    public static void J(Context context) {
        f142b = context;
    }

    public static void K(String str) {
        f143c = str;
    }

    public static void L(String str, String str2) {
        int i11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath());
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append("Tapo");
        sb2.append(str3);
        sb2.append(str2);
        if (new File(sb2.toString()).exists()) {
            return;
        }
        if (!x()) {
            q(str, str2);
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str2);
        contentValues.put("relative_path", Environment.DIRECTORY_DCIM + str3 + "Tapo");
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("mime_type", "video/*");
        int iW = w(str);
        if (iW > 0) {
            contentValues.put(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(iW));
        }
        try {
            FileDescriptor fileDescriptor = f142b.getContentResolver().openFileDescriptor(f142b.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues), "w").getFileDescriptor();
            File file = new File(str);
            qb0.a.d(f141a, "srcFileSize:" + file.length());
            long j11 = 0;
            if (file.length() <= 0) {
                return;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            FileOutputStream fileOutputStream = new FileOutputStream(fileDescriptor);
            byte[] bArr = new byte[524288];
            while (j11 < file.length() && (i11 = fileInputStream.read(bArr)) != -1) {
                fileOutputStream.write(bArr, 0, i11);
                j11 += (long) i11;
            }
            fileInputStream.close();
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public static void M(String str, String str2) {
        int i11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath());
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append("Tapo");
        sb2.append(str3);
        sb2.append(str2);
        if (new File(sb2.toString()).exists()) {
            return;
        }
        if (!x()) {
            q(str, str2);
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str2);
        contentValues.put("relative_path", Environment.DIRECTORY_DCIM + str3 + "Tapo");
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("mime_type", "image/*");
        try {
            FileDescriptor fileDescriptor = f142b.getContentResolver().openFileDescriptor(f142b.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues), "w").getFileDescriptor();
            File file = new File(str);
            qb0.a.d(f141a, "srcFileSize:" + file.length());
            long j11 = 0;
            if (file.length() <= 0) {
                return;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            FileOutputStream fileOutputStream = new FileOutputStream(fileDescriptor);
            byte[] bArr = new byte[524288];
            while (j11 < file.length() && (i11 = fileInputStream.read(bArr)) != -1) {
                fileOutputStream.write(bArr, 0, i11);
                j11 += (long) i11;
            }
            fileInputStream.close();
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    private static String d() {
        String strJ = j();
        if (org.apache.commons.lang.e.d(strJ)) {
            return "";
        }
        File file = new File(strJ, "avatar");
        return !file.exists() ? file.mkdir() : true ? file.getAbsolutePath() : "";
    }

    public static String e(String str) {
        String strD = d();
        if (org.apache.commons.lang.e.d(strD)) {
            return "";
        }
        File file = new File(strD, "device_avatar");
        boolean zMkdir = !file.exists() ? file.mkdir() : true;
        File file2 = new File(file.getPath(), str);
        if (!file2.exists()) {
            zMkdir = file2.mkdir();
        }
        return zMkdir ? file2.getAbsolutePath() : "";
    }

    public static String f() {
        String strD = d();
        if (org.apache.commons.lang.e.d(strD)) {
            return "";
        }
        File file = new File(strD, "device_crop_avatar");
        return !file.exists() ? file.mkdir() : true ? file.getAbsolutePath() : "";
    }

    public static boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static String h() {
        String strJ = j();
        if (TextUtils.isEmpty(strJ)) {
            return "";
        }
        File file = new File(strJ, "panorama");
        return !file.exists() ? file.mkdir() : true ? file.getAbsolutePath() : "";
    }

    public static String i() {
        String strJ = j();
        if (org.apache.commons.lang.e.d(strJ)) {
            return "";
        }
        File file = new File(strJ, EnumAutoLightControlType.TYPE_PRESET);
        return !file.exists() ? file.mkdir() : true ? file.getAbsolutePath() : "";
    }

    private static String j() {
        File externalFilesDir = f142b.getExternalFilesDir("");
        return externalFilesDir != null ? externalFilesDir.getPath() : "";
    }

    public static String k() {
        String strJ = j();
        if (org.apache.commons.lang.e.d(strJ)) {
            return "";
        }
        File file = new File(strJ, "memory");
        return !file.exists() ? file.mkdir() : true ? file.getAbsolutePath() : "";
    }

    public static String l() {
        String strK = k();
        if (TextUtils.isEmpty(strK)) {
            return "";
        }
        File file = new File(strK, "tmp");
        return !file.exists() ? file.mkdir() : true ? file.getAbsolutePath() : "";
    }

    public static void m(Context context, String str, String str2, String str3, InterfaceC0004d interfaceC0004d) {
        String strE = e(str);
        if (org.apache.commons.lang.e.d(strE)) {
            if (interfaceC0004d != null) {
                interfaceC0004d.b("failed to create directory.");
                return;
            }
            return;
        }
        File file = new File(f().concat(File.separator).concat(str2).concat(".png"));
        if (!file.exists()) {
            if (interfaceC0004d != null) {
                interfaceC0004d.b("failed to create directory.");
                return;
            }
            return;
        }
        File file2 = new File(strE);
        if (file2.listFiles() != null && file2.listFiles().length > 0) {
            Iterator it = new ArrayList(Arrays.asList(file2.listFiles())).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
        p(file.getPath(), strE, str3 + str2 + ".png", new a(context, strE, str2, interfaceC0004d));
    }

    private static void n(File file, File file2, InterfaceC0004d interfaceC0004d) {
        if (file.exists()) {
            new Thread(new b(file, file2, interfaceC0004d)).start();
        } else if (interfaceC0004d != null) {
            interfaceC0004d.b("file not exists");
        }
    }

    public static void o(String str, File file) throws IOException {
        int i11;
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        File file2 = new File(str);
        FileInputStream fileInputStream = new FileInputStream(file2);
        long length = file2.length();
        byte[] bArr = new byte[524288];
        long j11 = 0;
        while (j11 < length && (i11 = fileInputStream.read(bArr)) != -1) {
            fileOutputStream.write(bArr, 0, i11);
            j11 += (long) i11;
        }
        fileInputStream.close();
        fileOutputStream.flush();
        fileOutputStream.close();
    }

    private static void p(String str, String str2, String str3, InterfaceC0004d interfaceC0004d) {
        if (org.apache.commons.lang.e.d(str2)) {
            if (interfaceC0004d != null) {
                interfaceC0004d.b("failed to create destination directory.");
            }
        } else {
            File file = new File(str2, str3);
            if (file.exists()) {
                file.delete();
            }
            n(new File(str), new File(str2, str3), interfaceC0004d);
        }
    }

    private static void q(String str, String str2) {
        try {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + File.separator + "Tapo");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, str2);
            o(str, file2);
            if (!str2.endsWith(".mp4")) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("mime_type", "image/*");
                contentValues.put("_display_name", str2);
                contentValues.put("_data", file2.getAbsolutePath());
                f142b.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                return;
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("mime_type", "video/*");
            contentValues2.put("_display_name", str2);
            contentValues2.put("_data", file2.getAbsolutePath());
            int iW = w(file2.getAbsolutePath());
            if (iW > 0) {
                contentValues2.put(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(iW));
            }
            f142b.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues2);
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        } catch (IOException e12) {
            e12.printStackTrace();
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    public static void r(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    public static void s(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static String t() {
        String packageName;
        try {
            packageName = f142b.getPackageName();
        } catch (Exception e11) {
            e11.printStackTrace();
            packageName = null;
        }
        return org.apache.commons.lang.e.d(packageName) ? "com.tplink.decosmart" : packageName;
    }

    public static final long u() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        } catch (IllegalArgumentException e11) {
            qb0.a.f(f141a, Log.getStackTraceString(e11));
            return 0L;
        }
    }

    public static int[] v(String str) throws Throwable {
        String strExtractMetadata;
        String strExtractMetadata2;
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(str);
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
            } catch (Throwable th2) {
                th = th2;
                strExtractMetadata = null;
            }
            try {
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                try {
                    mediaMetadataRetriever.close();
                } catch (Exception unused) {
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    try {
                        mediaMetadataRetriever.close();
                    } catch (Exception unused2) {
                        strExtractMetadata2 = null;
                    }
                } catch (Throwable th4) {
                    th.addSuppressed(th4);
                }
                throw th;
            }
        } catch (Exception unused3) {
            strExtractMetadata = null;
            strExtractMetadata2 = null;
        }
        if (TextUtils.isEmpty(strExtractMetadata) || TextUtils.isEmpty(strExtractMetadata2)) {
            return null;
        }
        return new int[]{Integer.parseInt(strExtractMetadata), Integer.parseInt(strExtractMetadata2)};
    }

    public static int w(String str) {
        String strExtractMetadata = null;
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(str);
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                mediaMetadataRetriever.close();
            } finally {
            }
        } catch (Exception unused) {
        }
        if (strExtractMetadata == null) {
            return -1;
        }
        if ("0".equals(strExtractMetadata)) {
            return 0;
        }
        return Math.round(Float.parseFloat(strExtractMetadata));
    }

    public static boolean x() {
        return z70.b.c() && !Environment.isExternalStorageLegacy();
    }

    public static final boolean y() {
        return u() - 419430400 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z(String str, String str2, ALCameraDevice aLCameraDevice, int i11, int i12, FileMemoryInfo.FileCategory fileCategory, FileMemoryInfo fileMemoryInfo) {
        fileMemoryInfo.C(str);
        fileMemoryInfo.t(str2);
        fileMemoryInfo.r(aLCameraDevice.getDeviceIdMD5());
        fileMemoryInfo.p(u10.a.g().e().getEmail());
        fileMemoryInfo.q(aLCameraDevice.getDeviceAlias());
        fileMemoryInfo.s(aLCameraDevice.getModel());
        fileMemoryInfo.E(aLCameraDevice.getViewRatio());
        fileMemoryInfo.w(i11);
        if (i12 > 0) {
            fileMemoryInfo.v(fileCategory);
            fileMemoryInfo.D(i12);
        } else {
            fileMemoryInfo.v(FileMemoryInfo.FileCategory.CATEGORY_PHOTO);
        }
        CameraAvatarInfo cameraAvatarInfo = aLCameraDevice.getCameraAvatarInfo();
        if (cameraAvatarInfo != null) {
            if (org.apache.commons.lang.b.c(cameraAvatarInfo.getAvatarDefault())) {
                fileMemoryInfo.A(cameraAvatarInfo.getAvatarRemoteUrl());
            }
            fileMemoryInfo.z(cameraAvatarInfo.getAvatarName());
        }
    }
}
