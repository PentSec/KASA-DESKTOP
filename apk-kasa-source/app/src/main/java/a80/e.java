package a80;

import android.content.ContentValues;
import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.io.File;
import java.io.FileDescriptor;

/* JADX INFO: compiled from: KasaFileUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f154a;

    /* JADX INFO: compiled from: KasaFileUtils.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ParcelFileDescriptor f156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f157c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f158d;

        public a(Uri uri, ParcelFileDescriptor parcelFileDescriptor, boolean z11, String str) {
            this.f155a = uri;
            this.f156b = parcelFileDescriptor;
            this.f157c = z11;
            this.f158d = str;
        }
    }

    public static boolean a(Uri uri) {
        return f(j(uri)) > 0;
    }

    private static void b(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static void c(Uri uri) {
        f154a.getContentResolver().delete(uri, null, null);
    }

    public static void d(a aVar) {
        if (!aVar.f157c && aVar.f155a != null) {
            f154a.getContentResolver().delete(aVar.f155a, null, null);
            return;
        }
        String str = aVar.f158d;
        if (str != null) {
            b(str);
        }
    }

    public static a e(String str) {
        if (!l()) {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES).getAbsolutePath() + File.separator + "Kasa");
            if (!file.exists()) {
                file.mkdirs();
            }
            return new a(null, null, true, new File(file, str).getAbsolutePath());
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("relative_path", Environment.DIRECTORY_MOVIES + File.separator + "Kasa");
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("mime_type", "video/*");
        contentValues.put(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, (Long) 0L);
        Uri uriInsert = f154a.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert != null) {
            return new a(uriInsert, k(uriInsert), false, null);
        }
        return null;
    }

    private static long f(FileDescriptor fileDescriptor) {
        String strExtractMetadata;
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(fileDescriptor);
            strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
        } catch (Exception unused) {
            strExtractMetadata = null;
        }
        if (strExtractMetadata == null || "0".equals(strExtractMetadata)) {
            return 0L;
        }
        return Math.round(Float.parseFloat(strExtractMetadata));
    }

    private static long g(String str) {
        String strExtractMetadata;
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
        } catch (Exception unused) {
            strExtractMetadata = null;
        }
        if (strExtractMetadata == null || "0".equals(strExtractMetadata)) {
            return 0L;
        }
        return Math.round(Float.parseFloat(strExtractMetadata));
    }

    public static long h(FileDescriptor fileDescriptor) {
        if (fileDescriptor != null) {
            return f(fileDescriptor);
        }
        return -1L;
    }

    public static long i(String str) {
        if (str.endsWith(".mp4")) {
            return g(str);
        }
        return -1L;
    }

    public static FileDescriptor j(Uri uri) {
        try {
            return f154a.getContentResolver().openFileDescriptor(uri, "r").getFileDescriptor();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static ParcelFileDescriptor k(Uri uri) {
        try {
            return f154a.getContentResolver().openFileDescriptor(uri, "w");
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static boolean l() {
        return z70.b.c() && !Environment.isExternalStorageLegacy();
    }

    public static boolean m() {
        return z70.b.a();
    }

    public static void n(Context context) {
        f154a = context;
    }

    public static Uri o(a aVar) {
        if (!aVar.f157c) {
            long jH = h(j(aVar.f155a));
            if (jH > 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Long.valueOf(jH));
                f154a.getContentResolver().update(aVar.f155a, contentValues, null, null);
                f154a.getContentResolver().notifyChange(aVar.f155a, null);
            }
            return aVar.f155a;
        }
        File file = new File(aVar.f158d);
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("_display_name", file.getName());
        contentValues2.put("_data", aVar.f158d);
        contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        contentValues2.put("mime_type", "video/*");
        long jI = i(aVar.f158d);
        if (jI > 0) {
            contentValues2.put(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Long.valueOf(jI));
        }
        return f154a.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues2);
    }
}
