package com.tplink.hellotp.features.device.deviceportrait;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.h;
import com.tplink.common.e;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import o0.i;
import p0.d;
import u7.f;
import yd0.a;

/* JADX INFO: compiled from: DevicePortraitUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f15277b = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DevicePortraitRepository f15278a;

    /* JADX INFO: compiled from: DevicePortraitUtils.java */
    class a extends i<Bitmap> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f15279d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContext f15280e;

        a(Context context, DeviceContext deviceContext) {
            this.f15279d = context;
            this.f15280e = deviceContext;
        }

        @Override // o0.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void h(@NonNull Bitmap bitmap, @Nullable d<? super Bitmap> dVar) throws Throwable {
            c.this.m(e.a(this.f15279d, bitmap, f.white_50), this.f15280e, this.f15279d);
        }
    }

    public c(DevicePortraitRepository devicePortraitRepository) {
        this.f15278a = devicePortraitRepository;
    }

    private void b(Uri uri, Context context, DeviceContext deviceContext) {
        if (context == null) {
            return;
        }
        com.bumptech.glide.c.u(context).f().N0(uri).p0(true).j(h.f2865b).s0(new nf0.b(5, 7)).F0(new a(context, deviceContext));
    }

    public static String c(DeviceContext deviceContext) {
        String str = "Kasa_background_";
        if (!TextUtils.isEmpty(deviceContext.getDeviceId())) {
            str = "Kasa_background_" + deviceContext.getDeviceId();
        }
        return str + ".jpg";
    }

    public static String d(DeviceContext deviceContext) {
        String str = "Kasa_camera_";
        if (!TextUtils.isEmpty(deviceContext.getDeviceId())) {
            str = "Kasa_camera_" + deviceContext.getDeviceId();
        }
        return str + ".jpg";
    }

    public static String e(DeviceContext deviceContext) {
        String str;
        if (TextUtils.isEmpty(deviceContext.getDeviceId())) {
            str = "Kasa_crop_" + String.valueOf(System.currentTimeMillis());
        } else {
            str = "Kasa_crop_" + String.valueOf(System.currentTimeMillis()) + "_" + deviceContext.getDeviceId();
        }
        return str + ".jpg";
    }

    public static boolean l(String str) {
        return new File(str).exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(Bitmap bitmap, DeviceContext deviceContext, Context context) throws Throwable {
        File file = new File(this.f15278a.b(context));
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    if (!file.exists()) {
                        file.mkdir();
                    }
                    File file2 = new File(this.f15278a.b(context) + c(deviceContext));
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream2);
                        fileOutputStream2.close();
                    } catch (FileNotFoundException e11) {
                        e = e11;
                        fileOutputStream = fileOutputStream2;
                        r.b(f15277b, r.d(e));
                        if (fileOutputStream == null) {
                        } else {
                            fileOutputStream.close();
                        }
                    } catch (IOException e12) {
                        e = e12;
                        fileOutputStream = fileOutputStream2;
                        r.b(f15277b, r.d(e));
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
                                r.b(f15277b, r.d(e13));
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
                r.b(f15277b, r.d(e16));
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public com.tplink.hellotp.features.device.deviceportrait.a f(a.b bVar) {
        com.tplink.hellotp.features.device.deviceportrait.a aVar = new com.tplink.hellotp.features.device.deviceportrait.a();
        if (bVar.f93273b) {
            aVar.g(bVar.f93272a);
        } else {
            aVar.f(bVar.f93272a);
        }
        return aVar;
    }

    public a.b g(com.tplink.hellotp.features.device.deviceportrait.a aVar) {
        a.b bVar = new a.b();
        boolean z11 = !aVar.e();
        bVar.f93273b = z11;
        bVar.f93272a = z11 ? aVar.d() : aVar.c();
        return bVar;
    }

    public String h(DeviceContext deviceContext, Context context) {
        return this.f15278a.b(context) + c(deviceContext);
    }

    public String i(Context context) {
        return this.f15278a.b(context);
    }

    @Nullable
    public List<com.tplink.hellotp.features.device.deviceportrait.a> j(DeviceContext deviceContext) {
        return this.f15278a.c(deviceContext);
    }

    @Nullable
    public com.tplink.hellotp.features.device.deviceportrait.a k(DeviceContext deviceContext) {
        return this.f15278a.e(deviceContext);
    }

    public void n(Uri uri, DeviceContext deviceContext, Context context) {
        b(uri, context, deviceContext);
    }

    public void o(DeviceContext deviceContext, com.tplink.hellotp.features.device.deviceportrait.a aVar) {
        this.f15278a.h(deviceContext, aVar);
    }
}
