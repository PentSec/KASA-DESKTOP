package com.tplink.hellotp.util;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.smarthome.model.PortraitManager;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: CustomizeIconUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23001a = "i";

    /* JADX INFO: compiled from: CustomizeIconUtils.java */
    public interface c {
        void a(File file);
    }

    public static void c(ContentResolver contentResolver, Uri uri) {
        if (uri == null || contentResolver == null) {
            return;
        }
        contentResolver.delete(uri, null, null);
    }

    public static void d(String str, Context context, c cVar) {
        if (context == null || cVar == null || str == null) {
            return;
        }
        File file = new File(str);
        com.bumptech.glide.c.u(context).f().R0(str).p0(true).j(com.bumptech.glide.load.engine.h.f2865b).s0(new nf0.b(1, e(file))).F0(new b(file, cVar));
    }

    private static int e(File file) {
        double length = file.length() / 1024.0d;
        if (length > 1024.0d) {
            return 17;
        }
        if (length > 512.0d) {
            return 13;
        }
        if (length > 100.0d) {
            return 10;
        }
        return length > 20.0d ? 7 : 1;
    }

    private static File f(Context context) {
        String str = context.getExternalFilesDir("").getAbsolutePath() + "/TPLINK/Temp/";
        if (!Environment.getExternalStorageState().equals("mounted")) {
            r.a(f23001a, "sd card not mounted");
            return null;
        }
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            r.a(f23001a, "Create file: " + str + " failed!");
        }
        return new File(str + PortraitManager.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(Bitmap bitmap, c cVar, Context context) {
        File fileF = f(context);
        if (fileF != null && bitmap != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileF);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                cVar.a(fileF);
            } catch (Exception e11) {
                r.c(f23001a, "error saving bitmap ", e11);
            }
        }
        cVar.a(null);
    }

    public static void h(Context context, Uri uri, c cVar) {
        com.bumptech.glide.c.u(context).f().N0(uri).p0(true).F0(new a(cVar, context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(Bitmap bitmap, File file, c cVar) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStream2);
                        cVar.a(file);
                        fileOutputStream2.close();
                    } catch (FileNotFoundException e11) {
                        e = e11;
                        fileOutputStream = fileOutputStream2;
                        r.b(f23001a, r.d(e));
                        if (fileOutputStream == null) {
                        } else {
                            fileOutputStream.close();
                        }
                    } catch (IOException e12) {
                        e = e12;
                        fileOutputStream = fileOutputStream2;
                        r.b(f23001a, r.d(e));
                        if (fileOutputStream == null) {
                        } else {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e13) {
                                r.b(f23001a, r.d(e13));
                            }
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e14) {
                    e = e14;
                } catch (IOException e15) {
                    e = e15;
                }
            } catch (IOException e16) {
                r.b(f23001a, r.d(e16));
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: compiled from: CustomizeIconUtils.java */
    class a extends o0.c<Bitmap> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f23002d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f23003e;

        a(c cVar, Context context) {
            this.f23002d = cVar;
            this.f23003e = context;
        }

        @Override // o0.k
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void h(@NonNull Bitmap bitmap, @Nullable p0.d<? super Bitmap> dVar) {
            i.g(bitmap, this.f23002d, this.f23003e);
        }

        @Override // o0.k
        public void b(@Nullable Drawable drawable) {
        }
    }

    /* JADX INFO: compiled from: CustomizeIconUtils.java */
    class b extends o0.c<Bitmap> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ File f23004d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ c f23005e;

        b(File file, c cVar) {
            this.f23004d = file;
            this.f23005e = cVar;
        }

        @Override // o0.k
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void h(@NonNull Bitmap bitmap, @Nullable p0.d<? super Bitmap> dVar) throws Throwable {
            i.i(bitmap, this.f23004d, this.f23005e);
        }

        @Override // o0.k
        public void b(@Nullable Drawable drawable) {
        }
    }
}
