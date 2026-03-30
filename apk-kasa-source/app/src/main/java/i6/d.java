package i6;

import com.mchange.v2.log.MLogInitializationException;
import java.util.ArrayList;

/* JADX INFO: compiled from: MLog.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static h f77875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f77876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f77877c;

    /* JADX INFO: compiled from: MLog.java */
    static class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f77878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f77879b;

        a(String str) {
            super(str);
            this.f77878a = d.f77877c;
            this.f77879b = d.f77876b.getClass().getName();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if ("com.mchange.v2.log.jdk14logging.Jdk14MLog".equals(this.f77879b)) {
                this.f77879b = "java 1.4+ standard";
            } else if ("com.mchange.v2.log.log4j2.Log4j2MLog".equals(this.f77879b)) {
                this.f77879b = "log4j2";
            } else if ("com.mchange.v2.log.log4j.Log4jMLog".equals(this.f77879b)) {
                this.f77879b = "log4j";
            } else if ("com.mchange.v2.log.slf4j.Slf4jMLog".equals(this.f77879b)) {
                this.f77879b = "slf4j";
            }
            g gVar = this.f77878a;
            c cVar = c.f77864i;
            if (gVar.f(cVar)) {
                this.f77878a.h(cVar, "MLog clients using " + this.f77879b + " logging.");
            }
            f.e(this.f77878a);
            g gVar2 = this.f77878a;
            c cVar2 = c.f77863h;
            if (gVar2.f(cVar2)) {
                this.f77878a.h(cVar2, "Config available to MLog library: " + f.a());
            }
        }
    }

    static {
        m(null, null);
    }

    public static d c(String[] strArr, boolean z11) {
        int length = strArr.length;
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < length; i11++) {
            try {
                return (d) Class.forName(e.a(strArr[i11])).newInstance();
            } catch (Exception e11) {
                if (e11 instanceof MLogInitializationException) {
                    System.err.println("MLog initialization issue: " + e11.getMessage());
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strArr[i11]);
                if (z11) {
                    System.err.println("com.mchange.v2.log.MLog '" + strArr[i11] + "' could not be loaded!");
                    e11.printStackTrace();
                }
            }
        }
        System.err.println("Tried without success to load the following MLog classes:");
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            System.err.println("\t" + arrayList.get(i12));
        }
        return null;
    }

    public static g d() {
        h hVarN;
        d dVarK;
        synchronized (d.class) {
            hVarN = n();
            dVarK = k();
        }
        if (hVarN == null) {
            return dVarK.g();
        }
        String strB = hVarN.b();
        return strB != null ? dVarK.i(strB) : dVarK.g();
    }

    public static g e(Class cls) {
        h hVarN;
        d dVarK;
        synchronized (d.class) {
            hVarN = n();
            dVarK = k();
        }
        if (hVarN == null) {
            return dVarK.h(cls);
        }
        String strA = hVarN.a(cls);
        return strA != null ? dVarK.i(strA) : dVarK.h(cls);
    }

    public static g f(String str) {
        h hVarN;
        d dVarK;
        synchronized (d.class) {
            hVarN = n();
            dVarK = k();
        }
        if (hVarN == null) {
            return k().i(str);
        }
        String strC = hVarN.c(str);
        return strC != null ? dVarK.i(strC) : dVarK.i(str);
    }

    public static void j(String str) {
        k();
        d().info(str);
    }

    public static d k() {
        return l();
    }

    private static synchronized d l() {
        return f77876b;
    }

    public static synchronized void m(com.mchange.v2.cfg.g[] gVarArr, String str) {
        f.f(gVarArr, str);
        String strD = f.d("com.mchange.v2.log.MLog");
        if (strD == null) {
            strD = f.d("com.mchange.v2.log.mlog");
        }
        h hVar = null;
        String[] strArrA = strD != null ? com.mchange.v1.util.e.a(strD, ", \t\r\n") : null;
        boolean z11 = true;
        d dVarC = strArrA != null ? c(strArrA, true) : null;
        if (dVarC == null) {
            dVarC = c(e.f77880a, false);
        }
        if (dVarC == null) {
            dVarC = new i6.a();
        } else {
            z11 = false;
        }
        f77876b = dVarC;
        if (z11) {
            j("Using " + f77876b.getClass().getName() + " -- Named logger's not supported, everything goes to System.err.");
        }
        String strD2 = f.d("com.mchange.v2.log.NameTransformer");
        if (strD2 == null) {
            strD2 = f.d("com.mchange.v2.log.nametransformer");
        }
        if (strD2 != null) {
            try {
                hVar = (h) Class.forName(strD2).newInstance();
            } catch (Exception e11) {
                System.err.println("Failed to instantiate com.mchange.v2.log.NameTransformer '" + strD2 + "'!");
                e11.printStackTrace();
            }
            f77875a = hVar;
            f77877c = e(d.class);
            new a("MLog-Init-Reporter").start();
        } else {
            f77875a = hVar;
            f77877c = e(d.class);
            new a("MLog-Init-Reporter").start();
        }
    }

    private static synchronized h n() {
        return f77875a;
    }

    public abstract g g();

    public g h(Class cls) {
        return i(cls.getName());
    }

    public abstract g i(String str);
}
