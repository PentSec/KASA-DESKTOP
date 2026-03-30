package i6;

import com.mchange.v2.cfg.DelayedLogItem;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: MLogConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.mchange.v2.cfg.g f77882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List f77883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f77884c;

    public static synchronized String a() {
        return f77882a.toString();
    }

    private static void b() {
        try {
            if (f77884c == null) {
                int i11 = com.mchange.v2.cfg.e.f10108d;
                f77884c = com.mchange.v2.cfg.e.class.getMethod("dumpToLogger", DelayedLogItem.class, g.class);
            }
        } catch (RuntimeException e11) {
            e11.printStackTrace();
            throw e11;
        } catch (Exception e12) {
            e12.printStackTrace();
            throw new RuntimeException(e12);
        }
    }

    private static void c() {
        if (f77882a == null) {
            f(null, null);
        }
    }

    public static synchronized String d(String str) {
        c();
        return f77882a.e(str);
    }

    public static synchronized void e(g gVar) {
        c();
        b();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f77883b);
        arrayList.addAll(f77882a.a());
        HashSet hashSet = new HashSet();
        hashSet.addAll(arrayList);
        for (Object obj : arrayList) {
            if (hashSet.contains(obj)) {
                hashSet.remove(obj);
                try {
                    f77884c.invoke(null, obj, gVar);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    throw new Error(e11);
                }
            }
        }
    }

    public static synchronized void f(com.mchange.v2.cfg.g[] gVarArr, String str) {
        String str2;
        String[] strArr = {"/mchange-log.properties", MqttTopic.TOPIC_LEVEL_SEPARATOR};
        ArrayList arrayList = new ArrayList();
        com.mchange.v2.cfg.g gVarA = com.mchange.v2.cfg.f.a(new String[]{"/com/mchange/v2/log/default-mchange-log.properties"}, strArr, arrayList);
        int i11 = 0;
        boolean z11 = f77882a == null;
        if (gVarArr != null) {
            int length = gVarArr.length;
            com.mchange.v2.cfg.g[] gVarArr2 = new com.mchange.v2.cfg.g[length + 1];
            gVarArr2[0] = gVarA;
            while (i11 < length) {
                int i12 = i11 + 1;
                gVarArr2[i12] = gVarArr[i11];
                i11 = i12;
            }
            DelayedLogItem.Level level = DelayedLogItem.Level.INFO;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(z11 ? "Loaded" : "Refreshed");
            sb2.append(" MLog library log configuration, with overrides");
            if (str == null) {
                str2 = ".";
            } else {
                str2 = ": " + str;
            }
            sb2.append(str2);
            arrayList.add(new DelayedLogItem(level, sb2.toString()));
            f77882a = com.mchange.v2.cfg.e.b(gVarArr2);
        } else {
            if (!z11) {
                arrayList.add(new DelayedLogItem(DelayedLogItem.Level.INFO, "Refreshed MLog library log configuration, without overrides."));
            }
            f77882a = gVarA;
        }
        f77883b = arrayList;
    }
}
