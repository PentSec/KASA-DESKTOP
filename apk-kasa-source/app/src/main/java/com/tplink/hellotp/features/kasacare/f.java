package com.tplink.hellotp.features.kasacare;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.j;
import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.features.kasacare.model.KasaCareTerm;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: KasaCarePlanInfoDownloader.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends jo.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17839d = "f";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f17840c;

    public f(jo.a aVar, h hVar) {
        super(aVar);
        this.f17840c = hVar;
    }

    private Map<String, KasaCareFeature> h(List<KasaCareFeature> list) {
        HashMap map = new HashMap();
        for (KasaCareFeature kasaCareFeature : list) {
            map.put(kasaCareFeature.getKey(), kasaCareFeature);
        }
        return map;
    }

    private Map<String, KasaCareTerm> i(@Nullable List<KasaCareTerm> list) {
        HashMap map = new HashMap();
        if (list != null) {
            for (KasaCareTerm kasaCareTerm : list) {
                map.put(kasaCareTerm.getKey(), kasaCareTerm);
            }
        }
        return map;
    }

    private boolean k(String str) {
        g gVar = new g();
        j jVarI = JsonUtils.i(str);
        List<KasaCareFeature> listF = gVar.f(jVarI.t("features"));
        if (listF == null) {
            return false;
        }
        List<KasaCareTerm> listI = gVar.i(jVarI.t("terms"));
        com.google.gson.e eVarT = jVarI.t("plans");
        Map<String, KasaCareFeature> mapH = h(listF);
        List<KasaCareSubscriptionPlan> listH = gVar.h(eVarT, mapH, i(listI));
        if (listH == null) {
            return false;
        }
        Map<String, String> mapG = gVar.g(eVarT);
        if (mapH == null) {
            return false;
        }
        j jVarU = jVarI.u(LocalDBAbstractLightingEffect.SETTINGS);
        String strD = gVar.d(jVarU);
        if (TextUtils.isEmpty(strD)) {
            return false;
        }
        this.f17840c.m(strD);
        this.f17840c.q(listF);
        this.f17840c.n(listH);
        this.f17840c.s(mapG);
        if (listI != null && !listI.isEmpty()) {
            this.f17840c.t(listI);
        }
        String strE = gVar.e(jVarU);
        if (TextUtils.isEmpty(strE)) {
            return true;
        }
        this.f17840c.p(strE);
        return true;
    }

    @Override // jo.b
    public String d() {
        return qd0.a.a().e();
    }

    @Override // jo.b
    public String e() {
        return qd0.a.a().d();
    }

    @Override // jo.b
    public void f(String str, String str2) {
        if (k(str)) {
            r.a(f17839d, "Download Kasa Care info succeed.");
            this.f17840c.r(str2);
        }
    }

    public void j() {
        a();
    }
}
