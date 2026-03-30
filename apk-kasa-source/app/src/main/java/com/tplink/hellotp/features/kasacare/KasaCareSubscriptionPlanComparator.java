package com.tplink.hellotp.features.kasacare;

import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCareSubscriptionPlanComparator implements Comparator<KasaCareSubscriptionPlan> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Integer> f17796a = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.kasacare.KasaCareSubscriptionPlanComparator.1
        {
            put("spot", 0);
            put("free", 1);
            put("plus", 2);
            put("premium", 3);
        }
    };

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(KasaCareSubscriptionPlan kasaCareSubscriptionPlan, KasaCareSubscriptionPlan kasaCareSubscriptionPlan2) {
        String kasaCareKey = kasaCareSubscriptionPlan.getKasaCareKey();
        String kasaCareKey2 = kasaCareSubscriptionPlan2.getKasaCareKey();
        Map<String, Integer> map = f17796a;
        int iIntValue = map.containsKey(kasaCareKey) ? map.get(kasaCareKey).intValue() : Integer.MAX_VALUE;
        int iIntValue2 = map.containsKey(kasaCareKey2) ? map.get(kasaCareKey2).intValue() : Integer.MAX_VALUE;
        if (iIntValue < iIntValue2) {
            return -1;
        }
        if (iIntValue > iIntValue2) {
            return 1;
        }
        return kasaCareKey.compareToIgnoreCase(kasaCareKey2);
    }
}
