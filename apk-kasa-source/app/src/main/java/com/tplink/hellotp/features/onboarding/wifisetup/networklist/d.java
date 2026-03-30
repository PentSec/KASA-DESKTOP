package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.security.crypto.AndroidCryptoProvider;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.crypto.Crypto;
import com.tplinkra.common.json.JsonUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: UserNetworkInfoPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f19936c = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f19937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Crypto f19938b;

    public d(Context context) {
        this.f19937a = context.getSharedPreferences("user_network_info_pref_file", 0);
        this.f19938b = AndroidCryptoProvider.getInstance(context).getCrypto();
    }

    private String a(String str) {
        try {
            return this.f19938b.a(str);
        } catch (Exception e11) {
            r.c(f19936c, "Can not decrypt string ", e11);
            return "";
        }
    }

    private String b(String str) {
        try {
            return this.f19938b.b(str);
        } catch (Exception e11) {
            r.c(f19936c, "Can not encrypt string ", e11);
            return "";
        }
    }

    List<String> c() {
        return Arrays.asList(d());
    }

    public String d() {
        return this.f19937a.getString("key_current_connected_network", "");
    }

    List<String> e() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f().keySet());
        return arrayList;
    }

    @NonNull
    Map<String, String> f() {
        Map<String, String> map = (Map) JsonUtils.c(this.f19937a.getString("key_previous_user_network", null), HashMap.class);
        return map == null ? new HashMap() : map;
    }

    @NonNull
    String g(String str) {
        Map<String, String> mapF = f();
        if (mapF == null || !mapF.containsKey(str)) {
            return "";
        }
        String str2 = mapF.get(str);
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            return a(str2);
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public void h(String str) {
        SharedPreferences.Editor editorEdit = this.f19937a.edit();
        editorEdit.putString("key_current_connected_network", str);
        editorEdit.apply();
    }

    public void i(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f19937a.edit();
        Map<String, String> mapF = f();
        if (mapF == null) {
            try {
                mapF = new HashMap<>();
            } catch (Exception e11) {
                r.b(f19936c, Log.getStackTraceString(e11));
                return;
            }
        }
        mapF.put(str, b(str2));
        editorEdit.putString("key_previous_user_network", JsonUtils.p(mapF));
        editorEdit.apply();
    }
}
