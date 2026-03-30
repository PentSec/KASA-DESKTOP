package i6;

import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MLevel.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f77859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f77860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f77861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f77862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f77863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f77864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f77865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f77866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f77867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f77868m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f77869n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f77870o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Map f77871p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f77872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f77873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f77874c;

    static {
        boolean z11;
        Class<?> cls;
        try {
            cls = Class.forName("java.util.logging.Level");
            z11 = true;
        } catch (ClassNotFoundException unused) {
            z11 = false;
            cls = null;
        }
        try {
            c cVar = new c(z11 ? cls.getField("ALL").get(null) : null, Integer.MIN_VALUE, "ALL");
            c cVar2 = new c(z11 ? cls.getField("CONFIG").get(null) : null, 700, "CONFIG");
            c cVar3 = new c(z11 ? cls.getField("FINE").get(null) : null, 500, "FINE");
            c cVar4 = new c(z11 ? cls.getField("FINER").get(null) : null, 400, "FINER");
            c cVar5 = new c(z11 ? cls.getField("FINEST").get(null) : null, 300, "FINEST");
            c cVar6 = new c(z11 ? cls.getField("INFO").get(null) : null, 800, "INFO");
            c cVar7 = new c(z11 ? cls.getField(EventConstants.Device.NAME_OFF).get(null) : null, Integer.MAX_VALUE, EventConstants.Device.NAME_OFF);
            c cVar8 = new c(z11 ? cls.getField("SEVERE").get(null) : null, 1000, "SEVERE");
            c cVar9 = new c(z11 ? cls.getField("WARNING").get(null) : null, TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS, "WARNING");
            f77859d = cVar;
            f77860e = cVar2;
            f77861f = cVar3;
            f77862g = cVar4;
            f77863h = cVar5;
            f77864i = cVar6;
            f77865j = cVar7;
            f77866k = cVar8;
            f77867l = cVar9;
            f77868m = cVar3;
            f77869n = cVar5;
            HashMap map = new HashMap();
            map.put(new Integer(cVar.d()), cVar);
            map.put(new Integer(cVar2.d()), cVar2);
            map.put(new Integer(cVar3.d()), cVar3);
            map.put(new Integer(cVar4.d()), cVar4);
            map.put(new Integer(cVar5.d()), cVar5);
            map.put(new Integer(cVar6.d()), cVar6);
            map.put(new Integer(cVar7.d()), cVar7);
            map.put(new Integer(cVar8.d()), cVar8);
            map.put(new Integer(cVar9.d()), cVar9);
            f77870o = Collections.unmodifiableMap(map);
            HashMap map2 = new HashMap();
            map2.put(cVar.c(), cVar);
            map2.put(cVar2.c(), cVar2);
            map2.put(cVar3.c(), cVar3);
            map2.put(cVar4.c(), cVar4);
            map2.put(cVar5.c(), cVar5);
            map2.put(cVar6.c(), cVar6);
            map2.put(cVar7.c(), cVar7);
            map2.put(cVar8.c(), cVar8);
            map2.put(cVar9.c(), cVar9);
            f77871p = Collections.unmodifiableMap(map2);
        } catch (Exception e11) {
            e11.printStackTrace();
            throw new InternalError("Huh? java.util.logging.Level is here, but not its expected public fields?");
        }
    }

    private c(Object obj, int i11, String str) {
        this.f77872a = obj;
        this.f77873b = i11;
        this.f77874c = str;
    }

    public static c a(String str) {
        return (c) f77871p.get(str);
    }

    public String b() {
        return "[" + this.f77874c + ']';
    }

    public String c() {
        return this.f77874c;
    }

    public int d() {
        return this.f77873b;
    }

    public String toString() {
        return c.class.getName() + b();
    }
}
