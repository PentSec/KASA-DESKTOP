package com.tplink.hellotp.features.kasacare;

import androidx.annotation.Nullable;
import com.google.gson.j;
import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.features.kasacare.model.KasaCareTerm;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplinkra.common.utils.Utils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: KasaCarePlanInfoParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {
    @Nullable
    private List<KasaCareFeature> a(com.google.gson.e eVar, Map<String, KasaCareFeature> map) {
        String[] strArr;
        if (eVar == null || (strArr = (String[]) Utils.C(eVar.toString(), String[].class)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (map.containsKey(str)) {
                arrayList.add(map.get(str));
            }
        }
        return arrayList;
    }

    @Nullable
    private Map<String, List<KasaCareFeature>> b(j jVar, Map<String, KasaCareFeature> map) {
        if (jVar == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, com.google.gson.h> entry : jVar.entrySet()) {
            List<KasaCareFeature> listA = a(jVar.t(entry.getKey()), map);
            if (listA != null && !listA.isEmpty()) {
                map2.put(entry.getKey(), listA);
            }
        }
        return map2;
    }

    @Nullable
    private List<KasaCareTerm> c(com.google.gson.e eVar, @Nullable Map<String, KasaCareTerm> map) {
        ArrayList arrayList = null;
        if (eVar != null && map != null) {
            KasaCareTerm[] kasaCareTermArr = (KasaCareTerm[]) Utils.C(eVar.toString(), KasaCareTerm[].class);
            if (kasaCareTermArr == null) {
                return null;
            }
            arrayList = new ArrayList();
            for (KasaCareTerm kasaCareTerm : kasaCareTermArr) {
                if (map.containsKey(kasaCareTerm.getKey())) {
                    arrayList.add(map.get(kasaCareTerm.getKey()));
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public String d(j jVar) {
        if (jVar != null && jVar.v("assetsPath")) {
            return jVar.s("assetsPath").j();
        }
        return null;
    }

    @Nullable
    public String e(j jVar) {
        if (jVar != null && jVar.v("freeTrialPlanId")) {
            return jVar.s("freeTrialPlanId").j();
        }
        return null;
    }

    @Nullable
    public List<KasaCareFeature> f(com.google.gson.e eVar) {
        KasaCareFeature[] kasaCareFeatureArr;
        if (eVar == null || (kasaCareFeatureArr = (KasaCareFeature[]) Utils.C(eVar.toString(), KasaCareFeature[].class)) == null) {
            return null;
        }
        return Arrays.asList(kasaCareFeatureArr);
    }

    @Nullable
    public Map<String, String> g(com.google.gson.e eVar) {
        String[] strArr;
        if (eVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < eVar.size(); i11++) {
            j jVarF = eVar.s(i11).f();
            if (jVarF.v("key")) {
                String strJ = jVarF.s("key").j();
                if (jVarF.v("ids") && (strArr = (String[]) Utils.C(jVarF.s("ids").toString(), String[].class)) != null) {
                    for (String str : strArr) {
                        map.put(str, strJ);
                    }
                }
            }
        }
        return map;
    }

    @Nullable
    public List<KasaCareSubscriptionPlan> h(com.google.gson.e eVar, Map<String, KasaCareFeature> map, @Nullable Map<String, KasaCareTerm> map2) {
        Map<String, List<KasaCareFeature>> mapB;
        List<KasaCareTerm> listC;
        if (eVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < eVar.size(); i11++) {
            j jVarF = eVar.s(i11).f();
            KasaCareSubscriptionPlan kasaCareSubscriptionPlan = new KasaCareSubscriptionPlan();
            if (jVarF.v("key")) {
                String strJ = jVarF.s("key").j();
                if (jVarF.v(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE)) {
                    String strJ2 = jVarF.s(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE).j();
                    if (jVarF.v("locKey")) {
                        String strJ3 = jVarF.s("locKey").j();
                        kasaCareSubscriptionPlan.setKasaCareKey(strJ);
                        kasaCareSubscriptionPlan.setDefaultTitle(strJ2);
                        kasaCareSubscriptionPlan.setLocKey(strJ3);
                        if (jVarF.v("features") && (mapB = b(jVarF.u("features"), map)) != null && !mapB.isEmpty()) {
                            if (jVarF.v("terms") && (listC = c(jVarF.t("terms"), map2)) != null && !listC.isEmpty()) {
                                kasaCareSubscriptionPlan.setTerms(listC);
                            }
                            kasaCareSubscriptionPlan.setFeatureSets(mapB);
                            arrayList.add(kasaCareSubscriptionPlan);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public List<KasaCareTerm> i(com.google.gson.e eVar) {
        KasaCareTerm[] kasaCareTermArr;
        if (eVar == null || (kasaCareTermArr = (KasaCareTerm[]) Utils.C(eVar.toString(), KasaCareTerm[].class)) == null) {
            return null;
        }
        return Arrays.asList(kasaCareTermArr);
    }
}
