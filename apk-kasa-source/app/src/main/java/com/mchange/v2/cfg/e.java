package com.mchange.v2.cfg;

import com.mchange.v1.cachedstore.CachedStoreException;
import com.mchange.v2.cfg.DelayedLogItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import v5.a;

/* JADX INFO: compiled from: MConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i6.g f10105a = i6.d.e(e.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<DelayedLogItem.Level, i6.c> f10106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final v5.a f10107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f10108d = 0;

    /* JADX INFO: compiled from: MConfig.java */
    private static class b implements a.InterfaceC0763a {
        private b() {
        }

        @Override // v5.a.InterfaceC0763a
        public Object a(Object obj) throws Exception {
            c cVar = (c) obj;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(cVar.f10110b);
            g gVarG = d.g(cVar.f10109a, arrayList);
            e.d(arrayList, e.f10105a);
            return gVarG;
        }

        @Override // v5.a.InterfaceC0763a
        public boolean b(Object obj, Object obj2) throws Exception {
            return false;
        }
    }

    /* JADX INFO: compiled from: MConfig.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String[] f10109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List f10110b;

        c(String[] strArr, String[] strArr2) {
            ArrayList arrayList = new ArrayList();
            this.f10110b = arrayList;
            List listL = d.l(strArr, strArr2, arrayList);
            this.f10109a = (String[]) listL.toArray(new String[listL.size()]);
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return Arrays.equals(this.f10109a, ((c) obj).f10109a);
            }
            return false;
        }

        public int hashCode() {
            return com.mchange.v1.util.b.b(this.f10109a);
        }
    }

    static {
        try {
            HashMap map = new HashMap();
            DelayedLogItem.Level[] levelArrValues = DelayedLogItem.Level.values();
            int length = levelArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    f10106b = Collections.unmodifiableMap(map);
                    f10107c = v5.c.a(v5.b.a(new b()));
                    return;
                } else {
                    DelayedLogItem.Level level = levelArrValues[i11];
                    map.put(level, (i6.c) i6.c.class.getField(level.toString()).get(null));
                    i11++;
                }
            }
        } catch (RuntimeException e11) {
            e11.printStackTrace();
            throw e11;
        } catch (Exception e12) {
            e12.printStackTrace();
            throw new RuntimeException(e12);
        }
    }

    private e() {
    }

    public static g b(g[] gVarArr) {
        return d.a(gVarArr);
    }

    public static void c(DelayedLogItem delayedLogItem, i6.g gVar) {
        gVar.i(f10106b.get(delayedLogItem.b()), delayedLogItem.c(), delayedLogItem.a());
    }

    public static void d(List<DelayedLogItem> list, i6.g gVar) {
        Iterator<DelayedLogItem> it = list.iterator();
        while (it.hasNext()) {
            c(it.next(), gVar);
        }
    }

    public static g e() {
        String[] strArr = d.f10103c;
        return f(strArr, strArr);
    }

    public static g f(String[] strArr, String[] strArr2) {
        try {
            return (g) f10107c.a(new c(strArr, strArr2));
        } catch (CachedStoreException e11) {
            throw new RuntimeException(e11);
        }
    }
}
