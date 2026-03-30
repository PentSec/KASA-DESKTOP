package com.tplink.hellotp.features.kasacare;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.features.kasacare.model.KasaCareTerm;
import com.tplink.hellotp.features.kasacare.model.legacy.DeviceKasaCareInfo;
import com.tplinkra.common.utils.Utils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: KasaCareInfoPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f17803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f17804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f17805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f17806i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f17807j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f17808k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f17809l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f17810m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f17811n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f17812o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f17813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f17814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SharedPreferences f17815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SharedPreferences f17816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SharedPreferences f17817e;

    /* JADX INFO: compiled from: KasaCareInfoPersistence.java */
    class a extends com.google.gson.reflect.a<HashMap<String, String>> {
        a() {
        }
    }

    static {
        String simpleName = c.class.getSimpleName();
        f17803f = simpleName + "_SHARE_PREF_NAME_KASA_CARE_FEATURES";
        f17804g = simpleName + "_SHARE_PREF_NAME_KASA_CARE_PLANS";
        f17805h = simpleName + "_SHARE_PREF_NAME_DEVICE_KASA_CARE_INFO";
        f17806i = simpleName + "_SHARE_PREF_NAME_KASA_CARE_EXTRA_INFO";
        f17807j = simpleName + "_SHARE_PREF_NAME_KASA_CARE_TERMS";
        f17808k = simpleName + "_KEY_FILE_MD5";
        f17809l = simpleName + "KEY_ASSETS_DOWNLOAD_URL";
        f17810m = simpleName + "KEY_KASA_CARE_PLAN_ID_MAP";
        f17811n = simpleName + "KEY_KASA_CARE_FREE_TRIAL_PLAN_ID";
        f17812o = simpleName + "_KEY_KASA_CARE_ACCOUNT_VERSION";
    }

    public c(Context context) {
        this.f17813a = context.getSharedPreferences(f17803f, 0);
        this.f17814b = context.getSharedPreferences(f17804g, 0);
        this.f17815c = context.getSharedPreferences(f17805h, 0);
        this.f17816d = context.getSharedPreferences(f17806i, 0);
        this.f17817e = context.getSharedPreferences(f17807j, 0);
    }

    private void a() {
        if (this.f17813a.getAll() == null || this.f17813a.getAll().isEmpty()) {
            return;
        }
        Iterator<String> it = this.f17813a.getAll().keySet().iterator();
        while (it.hasNext()) {
            this.f17813a.edit().remove(it.next()).apply();
        }
    }

    private void b() {
        if (this.f17814b.getAll() == null || this.f17814b.getAll().isEmpty()) {
            return;
        }
        Iterator<String> it = this.f17814b.getAll().keySet().iterator();
        while (it.hasNext()) {
            this.f17814b.edit().remove(it.next()).apply();
        }
    }

    private void c() {
        if (this.f17817e.getAll() == null || this.f17817e.getAll().isEmpty()) {
            return;
        }
        Iterator<String> it = this.f17817e.getAll().keySet().iterator();
        while (it.hasNext()) {
            this.f17817e.edit().remove(it.next()).apply();
        }
    }

    public String d() {
        return this.f17816d.getString(f17809l, "");
    }

    @Nullable
    public DeviceKasaCareInfo e(String str) {
        String string = this.f17815c.getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return (DeviceKasaCareInfo) Utils.C(string, DeviceKasaCareInfo.class);
    }

    @Nullable
    public KasaCareSubscriptionPlan f(String str) {
        String string = this.f17814b.getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return (KasaCareSubscriptionPlan) Utils.C(string, KasaCareSubscriptionPlan.class);
    }

    public Map<String, String> g() {
        String string = this.f17816d.getString(f17810m, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return (Map) Utils.D(string, new a().getType());
    }

    public List<KasaCareSubscriptionPlan> h() {
        ArrayList arrayList = new ArrayList();
        Map<String, ?> all = this.f17814b.getAll();
        if (all == null) {
            return arrayList;
        }
        Iterator<String> it = all.keySet().iterator();
        while (it.hasNext()) {
            String string = this.f17814b.getString(it.next(), "");
            if (!TextUtils.isEmpty(string)) {
                arrayList.add((KasaCareSubscriptionPlan) Utils.C(string, KasaCareSubscriptionPlan.class));
            }
        }
        return arrayList;
    }

    public String i() {
        return this.f17816d.getString(f17812o, "");
    }

    public String j() {
        return this.f17816d.getString(f17811n, "");
    }

    public void k(String str) {
        this.f17816d.edit().putString(f17811n, str).apply();
    }

    public void l(List<KasaCareSubscriptionPlan> list) {
        if (list == null) {
            return;
        }
        b();
        for (KasaCareSubscriptionPlan kasaCareSubscriptionPlan : list) {
            if (!TextUtils.isEmpty(kasaCareSubscriptionPlan.getKasaCareKey())) {
                this.f17814b.edit().putString(kasaCareSubscriptionPlan.getKasaCareKey(), Utils.A0(kasaCareSubscriptionPlan)).apply();
            }
        }
    }

    public void m(String str) {
        this.f17816d.edit().putString(f17809l, str).apply();
    }

    public void n(DeviceKasaCareInfo deviceKasaCareInfo) {
        if (TextUtils.isEmpty(deviceKasaCareInfo.getDeviceId())) {
            return;
        }
        this.f17815c.edit().putString(deviceKasaCareInfo.getDeviceId(), Utils.A0(deviceKasaCareInfo)).apply();
    }

    public void o(String str) {
        this.f17816d.edit().putString(f17808k, str).apply();
    }

    public void p(List<KasaCareFeature> list) {
        if (list == null) {
            return;
        }
        a();
        for (KasaCareFeature kasaCareFeature : list) {
            if (!TextUtils.isEmpty(kasaCareFeature.getKey())) {
                this.f17813a.edit().putString(kasaCareFeature.getKey(), Utils.A0(kasaCareFeature)).apply();
            }
        }
    }

    public void q(Map<String, String> map) {
        if (map == null) {
            return;
        }
        this.f17816d.edit().putString(f17810m, Utils.A0(map)).apply();
    }

    public void r(List<KasaCareTerm> list) {
        if (list == null) {
            return;
        }
        c();
        for (KasaCareTerm kasaCareTerm : list) {
            if (!TextUtils.isEmpty(kasaCareTerm.getKey())) {
                this.f17817e.edit().putString(kasaCareTerm.getKey(), Utils.A0(kasaCareTerm)).apply();
            }
        }
    }

    public void s(String str) {
        this.f17816d.edit().putString(f17812o, str).apply();
    }
}
