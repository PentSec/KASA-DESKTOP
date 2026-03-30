package com.airbnb.lottie;

import androidx.collection.ArraySet;
import androidx.core.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: PerformanceTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2532a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<b> f2533b = new ArraySet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, n.h> f2534c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Comparator<Pair<String, Float>> f2535d = new a();

    /* JADX INFO: compiled from: PerformanceTracker.java */
    class a implements Comparator<Pair<String, Float>> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float fFloatValue = pair.second.floatValue();
            float fFloatValue2 = pair2.second.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* JADX INFO: compiled from: PerformanceTracker.java */
    public interface b {
        void a(float f11);
    }

    public void a(String str, float f11) {
        if (this.f2532a) {
            n.h hVar = this.f2534c.get(str);
            if (hVar == null) {
                hVar = new n.h();
                this.f2534c.put(str, hVar);
            }
            hVar.a(f11);
            if (str.equals("__container")) {
                Iterator<b> it = this.f2533b.iterator();
                while (it.hasNext()) {
                    it.next().a(f11);
                }
            }
        }
    }

    void b(boolean z11) {
        this.f2532a = z11;
    }
}
