package com.tplink.libtpnetwork.IoTNetwork.repository.base;

import androidx.annotation.NonNull;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.c;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;

/* JADX INFO: compiled from: IoTDeviceRepositoryProviders.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static <T extends b> T a(@NonNull KasaDeviceContext kasaDeviceContext, @NonNull Class<T> cls) {
        return (T) j(kasaDeviceContext).a(kasaDeviceContext, cls);
    }

    public static <T extends b> T b(@NonNull TPCameraDeviceContext tPCameraDeviceContext, @NonNull Class<T> cls) {
        return (T) j(tPCameraDeviceContext).a(tPCameraDeviceContext, cls);
    }

    public static <T extends b> T c(@NonNull ThingContext thingContext, @NonNull Class<T> cls) {
        return (T) j(thingContext).a(thingContext, cls);
    }

    public static <T extends b> T d(@NonNull TPRobotDeviceContext tPRobotDeviceContext, @NonNull Class<T> cls) {
        return (T) j(tPRobotDeviceContext).a(tPRobotDeviceContext, cls);
    }

    public static <T extends b> T e(@NonNull String str, @NonNull Class<T> cls) {
        return (T) b(TPIoTClientManager.Y0(str), cls);
    }

    public static <T extends b> T f(@NonNull String str, @NonNull Class<T> cls) {
        return (T) a(TPIoTClientManager.C1(str), cls);
    }

    public static <T extends b> T g(@NonNull String str, @NonNull Class<T> cls) {
        return (T) d(TPIoTClientManager.I1(str), cls);
    }

    public static <T extends b> T h(@NonNull String str, @NonNull Class<T> cls) {
        return (T) c(TPIoTClientManager.M1(str), cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void i(TPBaseDeviceContext tPBaseDeviceContext) {
        if (tPBaseDeviceContext instanceof f) {
            ((f) tPBaseDeviceContext).a().a();
        }
        a.c(tPBaseDeviceContext);
    }

    public static c j(@NonNull TPBaseDeviceContext tPBaseDeviceContext) {
        return new c(new c.b(), g.a(tPBaseDeviceContext));
    }
}
