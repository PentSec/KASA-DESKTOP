package com.tplink.hellotp.features.kasacare;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.tplink.hellotp.util.r;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.network.common.URLBuilder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: KasaCareUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {
    public static List<DeviceContext> a(m8.c cVar) {
        ArrayList arrayList = new ArrayList();
        for (Device device : cVar.c()) {
            if (DeviceRegistry.IOT_CAMERA.equalsIgnoreCase(device.getDeviceType())) {
                arrayList.add(cVar.f(device));
            }
        }
        return arrayList;
    }

    private static String b(String str) {
        try {
            return new URLBuilder("https://www.kasasmart.com/us/kasacare").a("utm_source", qd0.a.a().a()).a("utm_campaign", "KasaAppReferrals").a("utm_content", str).b().toString();
        } catch (Exception e11) {
            r.c(i.class.getSimpleName(), "Get KasaSmart url fail", e11);
            return "https://www.kasasmart.com/us/kasacare";
        }
    }

    public static void c(Activity activity, String str) {
        activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(b(str))));
    }
}
