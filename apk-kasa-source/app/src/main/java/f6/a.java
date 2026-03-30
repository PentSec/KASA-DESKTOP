package f6;

import java.util.Map;

/* JADX INFO: compiled from: AbstractEncounterCounter.java */
/* JADX INFO: loaded from: classes3.dex */
class a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Long f75694b = new Long(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map f75695a;

    a(Map map) {
        this.f75695a = map;
    }

    @Override // f6.b
    public long a(Object obj) {
        long jLongValue;
        Long l11;
        Long l12 = (Long) this.f75695a.get(obj);
        if (l12 == null) {
            l11 = f75694b;
            jLongValue = 0;
        } else {
            jLongValue = l12.longValue();
            l11 = new Long(1 + jLongValue);
        }
        this.f75695a.put(obj, l11);
        return jLongValue;
    }
}
