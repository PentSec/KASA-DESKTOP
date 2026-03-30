package com.tplink.hellotp.features.device.deviceportrait;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: DevicePortraitPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f15275b = b.class.getSimpleName() + "_SHARE_PREF_NAME";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f15276a;

    public b(Context context) {
        this.f15276a = context.getApplicationContext().getSharedPreferences(f15275b, 0);
    }

    public String a(Context context) {
        if (context == null) {
            return "";
        }
        return context.getExternalFilesDir("").getAbsolutePath() + "/Pictures/kasa/";
    }

    @Nullable
    public a b(DeviceContext deviceContext) {
        if (deviceContext == null || TextUtils.isEmpty(deviceContext.getDeviceId()) || !this.f15276a.contains(deviceContext.getDeviceId())) {
            return null;
        }
        return (a) JsonUtils.c(this.f15276a.getString(deviceContext.getDeviceId(), ""), a.class);
    }

    public void c(DeviceContext deviceContext, a aVar) {
        if (deviceContext == null || TextUtils.isEmpty(deviceContext.getDeviceId())) {
            return;
        }
        String strP = JsonUtils.p(aVar);
        if (TextUtils.isEmpty(strP)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f15276a.edit();
        editorEdit.putString(deviceContext.getDeviceId(), strP);
        editorEdit.apply();
    }

    public void d(String str) {
        if (!TextUtils.isEmpty(str) && this.f15276a.contains(str)) {
            this.f15276a.edit().remove(str).apply();
        }
    }
}
