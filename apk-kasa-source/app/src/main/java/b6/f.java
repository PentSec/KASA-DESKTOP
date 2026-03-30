package b6;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: NamedScope.java */
/* JADX INFO: loaded from: classes3.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    HashMap f1041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    HashMap f1042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    HashMap f1043c;

    f() {
        this.f1041a = new HashMap();
        this.f1042b = new HashMap();
        this.f1043c = new HashMap();
    }

    static HashMap a(HashMap map, HashMap map2) {
        HashMap map3 = (HashMap) map2.clone();
        map3.putAll(map);
        return map3;
    }

    static HashMap b(HashMap map, HashMap map2) {
        HashMap map3 = (HashMap) map2.clone();
        HashSet hashSet = new HashSet(map2.keySet());
        HashSet hashSet2 = new HashSet(map.keySet());
        HashSet<String> hashSet3 = (HashSet) hashSet2.clone();
        hashSet3.removeAll(hashSet);
        for (String str : hashSet3) {
            map3.put(str, ((HashMap) map.get(str)).clone());
        }
        HashSet<String> hashSet4 = (HashSet) hashSet2.clone();
        hashSet4.retainAll(hashSet);
        for (String str2 : hashSet4) {
            ((HashMap) map3.get(str2)).putAll((HashMap) map.get(str2));
        }
        return map3;
    }

    f c(f fVar) {
        HashMap map = (HashMap) fVar.f1041a.clone();
        map.putAll(this.f1041a);
        return new f(map, b(this.f1042b, fVar.f1042b), a(this.f1043c, fVar.f1043c));
    }

    f(HashMap map, HashMap map2, HashMap map3) {
        this.f1041a = map;
        this.f1042b = map2;
        this.f1043c = map3;
    }
}
