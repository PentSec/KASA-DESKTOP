package com.tplinkra.kasacare.v3.comparators;

import com.tplinkra.featureregistry.model.Feature;
import java.util.Comparator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class PlanFeaturesComparator implements Comparator<Feature> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinkedHashMap<String, Integer> f73107a;

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Feature feature, Feature feature2) {
        return this.f73107a.get(feature.getId()).intValue() - this.f73107a.get(feature2.getId()).intValue();
    }
}
