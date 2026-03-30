package com.tplink.iot.devicefeature.matter.utils;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import yf0.l;

/* JADX INFO: compiled from: ImageFileUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\\\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0018\u00010\f\u001a,\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002\u001a\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0004H\u0002\u001a&\u0010\u001a\u001a\u00020\n*\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002\u001a\f\u0010\u001c\u001a\u00020\u001b*\u00020\u0004H\u0002\"\u001c\u0010\u001f\u001a\n \u001d*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001e\"\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001e\"\u0014\u0010!\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001e¨\u0006\""}, d2 = {"Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "bitmap", "", FFmpegMediaMetadataRetriever.METADATA_KEY_FILENAME, "dirname", "", "quality", "Lkotlin/Function0;", "Lpf0/j;", "onSuccess", "Lkotlin/Function1;", "", "onFailure", "e", "Landroid/content/ContentResolver;", "Lcom/tplink/iot/devicefeature/matter/utils/g;", "outputFileTaker", "Landroid/net/Uri;", "c", "imagePath", "d", "resolver", "Ljava/io/File;", "outputFile", "a", "Landroid/graphics/Bitmap$CompressFormat;", "b", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "DIRECTORY_DCIM", "DIRECTORY_TAPO", "DCIM_TAPO_DIR", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f39441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f39442b = "Tapo";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f39443c;

    static {
        String str = Environment.DIRECTORY_DCIM;
        f39441a = str;
        f39443c = str + File.separator + "Tapo";
    }

    private static final void a(Uri uri, Context context, ContentResolver contentResolver, File file) {
        ContentValues contentValues = new ContentValues();
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", (Integer) 0);
            contentResolver.update(uri, contentValues, null, null);
        } else {
            if (file != null) {
                contentValues.put("_size", Long.valueOf(file.length()));
            }
            contentResolver.update(uri, contentValues, null, null);
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri));
        }
    }

    private static final Bitmap.CompressFormat b(String str) {
        Locale locale = Locale.getDefault();
        j.g(locale, "getDefault()");
        String lowerCase = str.toLowerCase(locale);
        j.g(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return t.q(lowerCase, ".png", false, 2, null) ? Bitmap.CompressFormat.PNG : (t.q(lowerCase, ".jpg", false, 2, null) || t.q(lowerCase, ".jpeg", false, 2, null)) ? Bitmap.CompressFormat.JPEG : t.q(lowerCase, ".webp", false, 2, null) ? Build.VERSION.SDK_INT >= 30 ? Bitmap.CompressFormat.WEBP_LOSSLESS : Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.PNG;
    }

    private static final Uri c(ContentResolver contentResolver, String str, String str2, g gVar) throws IOException {
        String str3;
        Uri contentUri;
        String str4;
        ContentValues contentValues = new ContentValues();
        contentValues.put("mime_type", "image/*");
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
        int i11 = 1;
        if (Build.VERSION.SDK_INT >= 29) {
            if (str2 != null) {
                str4 = f39443c + File.separator + str2;
            } else {
                str4 = f39443c;
            }
            contentValues.put("_display_name", str);
            contentValues.put("relative_path", str4);
            contentValues.put("is_pending", (Integer) 1);
            qb0.a.d("ImageFileUtils", "insertMediaImage API >= 29 image file relative path: " + str4);
            contentUri = MediaStore.Images.Media.getContentUri("external_primary");
            j.g(contentUri, "{\n        val relativePa… 高版本不用查重直接插入，会自动重命名\n    }");
        } else {
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(f39441a);
            if (str2 != null) {
                str3 = f39442b + File.separator + str2;
            } else {
                str3 = f39442b;
            }
            File file = new File(externalStoragePublicDirectory, str3);
            if (!file.exists() && !file.mkdirs()) {
                qb0.a.f("ImageFileUtils", "insertMediaImage error: Cannot create directory: " + file);
                return null;
            }
            File file2 = new File(file, str);
            String strB = wf0.g.b(file2);
            String strA = wf0.g.a(file2);
            String absolutePath = file2.getAbsolutePath();
            j.g(absolutePath, "imageFile.absolutePath");
            Uri uriD = d(contentResolver, absolutePath);
            while (uriD != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strB);
                sb2.append('(');
                int i12 = i11 + 1;
                sb2.append(i11);
                sb2.append(").");
                sb2.append(strA);
                File file3 = new File(file, sb2.toString());
                String absolutePath2 = file3.getAbsolutePath();
                j.g(absolutePath2, "imageFile.absolutePath");
                uriD = d(contentResolver, absolutePath2);
                file2 = file3;
                i11 = i12;
            }
            contentValues.put("_display_name", file2.getName());
            contentValues.put("_data", file2.getAbsolutePath());
            if (gVar != null) {
                gVar.b(file2);
            }
            qb0.a.d("ImageFileUtils", "insertMediaImage API < 29 image file path: " + file2.getAbsolutePath());
            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            j.g(contentUri, "{\n        // 老版本\n       …XTERNAL_CONTENT_URI\n    }");
        }
        return contentResolver.insert(contentUri, contentValues);
    }

    private static final Uri d(ContentResolver contentResolver, String str) throws IOException {
        if (Build.VERSION.SDK_INT >= 29) {
            return null;
        }
        File file = new File(str);
        if (file.canRead() && file.exists()) {
            qb0.a.d("ImageFileUtils", "queryMediaImage28 : path: " + str + " exists");
            return Uri.fromFile(file);
        }
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id", "_data"}, "_data == ?", new String[]{str}, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToNext()) {
                    Uri uriWithAppendedId = ContentUris.withAppendedId(uri, cursor2.getLong(cursor2.getColumnIndexOrThrow("_id")));
                    j.g(uriWithAppendedId, "withAppendedId(collection, id)");
                    qb0.a.d("ImageFileUtils", "queryMediaImage28: moveToNext: " + str + " exists uri: " + uriWithAppendedId);
                    wf0.a.a(cursor, null);
                    return uriWithAppendedId;
                }
                pf0.j jVar = pf0.j.f86523a;
                wf0.a.a(cursor, null);
            } finally {
            }
        }
        return null;
    }

    public static final void e(Context context, Bitmap bitmap, String filename, String str, int i11, yf0.a<pf0.j> aVar, l<? super Throwable, pf0.j> lVar) throws IOException {
        Object objM139constructorimpl;
        pf0.j jVar;
        j.h(context, "context");
        j.h(bitmap, "bitmap");
        j.h(filename, "filename");
        ContentResolver resolver = context.getContentResolver();
        g gVar = new g(null, 1, null);
        j.g(resolver, "resolver");
        Uri uriC = c(resolver, filename, str, gVar);
        if (uriC == null) {
            qb0.a.f("ImageFileUtils", "saveImageToDCIM error: image uri == null");
            if (lVar != null) {
                lVar.invoke(new Throwable("saveImageToDCIM error: image uri == null"));
                return;
            }
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Bitmap.CompressFormat compressFormatB = b(filename);
            OutputStream outputStreamOpenOutputStream = resolver.openOutputStream(uriC);
            if (outputStreamOpenOutputStream != null) {
                try {
                    bitmap.compress(compressFormatB, i11, outputStreamOpenOutputStream);
                    a(uriC, context, resolver, gVar.getFile());
                    jVar = pf0.j.f86523a;
                } finally {
                }
            } else {
                jVar = null;
            }
            wf0.a.a(outputStreamOpenOutputStream, null);
            objM139constructorimpl = Result.m139constructorimpl(jVar);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM139constructorimpl = Result.m139constructorimpl(pf0.g.a(th2));
        }
        Throwable thM142exceptionOrNullimpl = Result.m142exceptionOrNullimpl(objM139constructorimpl);
        if (thM142exceptionOrNullimpl != null) {
            if (lVar != null) {
                lVar.invoke(thM142exceptionOrNullimpl);
            }
        } else {
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    public static /* synthetic */ void f(Context context, Bitmap bitmap, String str, String str2, int i11, yf0.a aVar, l lVar, int i12, Object obj) throws IOException {
        if ((i12 & 16) != 0) {
            i11 = 100;
        }
        e(context, bitmap, str, str2, i11, (i12 & 32) != 0 ? null : aVar, (i12 & 64) != 0 ? null : lVar);
    }
}
