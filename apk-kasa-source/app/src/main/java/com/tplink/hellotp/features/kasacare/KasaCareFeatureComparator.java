package com.tplink.hellotp.features.kasacare;

import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCareFeatureComparator implements Comparator<KasaCareFeature> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Integer> f17795a = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.kasacare.KasaCareFeatureComparator.1
        {
            put("30-day-video-history", 0);
            put("14-day-video-history", 1);
            put("2-day-video-history", 2);
            put("12-hour-video-history", 3);
            put("kasacare.v3.features.person-detection.v1", 4);
            put("kasacare.v3.features.video-summary.v1", 5);
            put("kasacare.v3.features.manual-recording.v1", 6);
            put("kasacare.v3.features.snapshots.v1", 7);
        }
    };

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(KasaCareFeature kasaCareFeature, KasaCareFeature kasaCareFeature2) {
        String key = kasaCareFeature.getKey();
        String key2 = kasaCareFeature2.getKey();
        Map<String, Integer> map = f17795a;
        int iIntValue = map.containsKey(key) ? map.get(key).intValue() : Integer.MAX_VALUE;
        int iIntValue2 = map.containsKey(key2) ? map.get(key2).intValue() : Integer.MAX_VALUE;
        if (iIntValue < iIntValue2) {
            return -1;
        }
        if (iIntValue > iIntValue2) {
            return 1;
        }
        return key.compareToIgnoreCase(key2);
    }
}
