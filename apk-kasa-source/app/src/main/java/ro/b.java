package ro;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.v;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CloudVideoCacheImp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u0004B\u0011\b\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b)\u0010*J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0019\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bH\u0016JI\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bH\u0016J\u0018\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bH\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010 \u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR0\u0010%\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\"0!j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\"`#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$R\u0016\u0010(\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010'¨\u0006+"}, d2 = {"Lro/b;", "Lro/a;", "Lpf0/j;", "l", "a", "", "deviceId", "", "", "b", "e", "(Ljava/lang/String;)Ljava/lang/Long;", "timestamp", "c", "searchTimeStamp", "timeZone", "dates", "utcTime", "deviceLocalTime", "h", "(Ljava/lang/String;JLjava/lang/String;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;)V", "d", "f", "g", "Landroid/app/Application;", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "context", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "cacheSP", "Ljava/util/HashMap;", "Lro/c;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "cacheMap", "", "Z", "isDataLoaded", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static b f88421f;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Application context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SharedPreferences cacheSP;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, c> cacheMap;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isDataLoaded;

    /* JADX INFO: renamed from: ro.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CloudVideoCacheImp.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lro/b$a;", "", "Landroid/app/Application;", "context", "Lro/b;", "a", "", "CACHE_KEY", "Ljava/lang/String;", "instance", "Lro/b;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final b a(Application context) {
            j.h(context, "context");
            if (b.f88421f == null) {
                synchronized (b.class) {
                    if (b.f88421f == null) {
                        b.f88421f = new b(context, null);
                    }
                    pf0.j jVar = pf0.j.f86523a;
                }
            }
            b bVar = b.f88421f;
            j.e(bVar);
            return bVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: ro.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CloudVideoCacheImp.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00050\u0001¨\u0006\u0006"}, d2 = {"ro/b$b", "Lcom/google/gson/reflect/a;", "Ljava/util/HashMap;", "", "Lro/c;", "Lkotlin/collections/HashMap;", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0714b extends com.google.gson.reflect.a<HashMap<String, c>> {
        C0714b() {
        }
    }

    public /* synthetic */ b(Application application, f fVar) {
        this(application);
    }

    public static final b k(Application application) {
        return INSTANCE.a(application);
    }

    private final void l() {
        String strG = xc0.b.g(this.cacheMap);
        SharedPreferences.Editor editorEdit = this.cacheSP.edit();
        editorEdit.putString("cacheKey", strG);
        editorEdit.apply();
    }

    @Override // ro.a
    public void a() {
        if (this.isDataLoaded) {
            return;
        }
        String string = this.cacheSP.getString("cacheKey", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.isDataLoaded = true;
        qb0.a.d("CloudVideoListFragment", "CloudVideoCache:" + string);
        HashMap map = (HashMap) xc0.b.b(string, new C0714b().getType());
        j.g(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (((c) entry.getValue()).getUpdateTimeStamp() > System.currentTimeMillis() - 2592000000L) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            ArrayList<Long> arrayListA = ((c) entry2.getValue()).a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListA) {
                if (System.currentTimeMillis() - ((Number) obj).longValue() < 2764800000L) {
                    arrayList.add(obj);
                }
            }
            ((c) entry2.getValue()).a().clear();
            ((c) entry2.getValue()).a().addAll(arrayList);
        }
        this.cacheMap.clear();
        this.cacheMap.putAll(linkedHashMap);
        l();
    }

    @Override // ro.a
    public List<Long> b(String deviceId) {
        j.h(deviceId, "deviceId");
        c cVar = this.cacheMap.get(deviceId);
        if (cVar != null) {
            cVar.h(System.currentTimeMillis());
            l();
        }
        c cVar2 = this.cacheMap.get(deviceId);
        if (cVar2 != null) {
            return cVar2.a();
        }
        return null;
    }

    @Override // ro.a
    public void c(String deviceId, long j11) {
        j.h(deviceId, "deviceId");
        c cVar = this.cacheMap.get(deviceId);
        if (cVar != null) {
            cVar.g(j11);
            cVar.h(System.currentTimeMillis());
            l();
        }
    }

    @Override // ro.a
    public void d(String deviceId, long j11) {
        ArrayList<Long> arrayListA;
        ArrayList<Long> arrayListA2;
        j.h(deviceId, "deviceId");
        c cVar = this.cacheMap.get(deviceId);
        if (cVar == null || (arrayListA2 = cVar.a()) == null || arrayListA2.contains(Long.valueOf(j11))) {
            c cVar2 = this.cacheMap.get(deviceId);
            if (cVar2 != null && (arrayListA = cVar2.a()) != null) {
                arrayListA.remove(Long.valueOf(j11));
            }
            c cVar3 = this.cacheMap.get(deviceId);
            if (cVar3 != null) {
                cVar3.h(System.currentTimeMillis());
                l();
            }
        }
    }

    @Override // ro.a
    public Long e(String deviceId) {
        j.h(deviceId, "deviceId");
        c cVar = this.cacheMap.get(deviceId);
        if (cVar != null) {
            cVar.h(System.currentTimeMillis());
            l();
        }
        c cVar2 = this.cacheMap.get(deviceId);
        if (cVar2 != null) {
            return Long.valueOf(cVar2.getSearchTimeStamp());
        }
        return null;
    }

    @Override // ro.a
    public void f(String deviceId, long j11) {
        ArrayList<Long> arrayListA;
        ArrayList<Long> arrayListA2;
        j.h(deviceId, "deviceId");
        c cVar = this.cacheMap.get(deviceId);
        if (cVar == null || (arrayListA2 = cVar.a()) == null || !arrayListA2.contains(Long.valueOf(j11))) {
            c cVar2 = this.cacheMap.get(deviceId);
            if (cVar2 != null && (arrayListA = cVar2.a()) != null) {
                arrayListA.add(Long.valueOf(j11));
            }
            c cVar3 = this.cacheMap.get(deviceId);
            if (cVar3 != null) {
                cVar3.h(System.currentTimeMillis());
                l();
            }
        }
    }

    @Override // ro.a
    public String g(String deviceId) {
        j.h(deviceId, "deviceId");
        c cVar = this.cacheMap.get(deviceId);
        if (cVar != null) {
            return cVar.getDeviceTimeZone();
        }
        return null;
    }

    @Override // ro.a
    public void h(String deviceId, long searchTimeStamp, String timeZone, List<Long> dates, Long utcTime, String deviceLocalTime) {
        j.h(deviceId, "deviceId");
        j.h(timeZone, "timeZone");
        j.h(dates, "dates");
        if (this.cacheMap.get(deviceId) == null) {
            c cVar = new c();
            cVar.f(timeZone);
            this.cacheMap.put(deviceId, cVar);
        }
        c cVar2 = this.cacheMap.get(deviceId);
        if (cVar2 != null) {
            cVar2.h(System.currentTimeMillis());
            cVar2.g(searchTimeStamp);
            cVar2.f(timeZone);
            if (utcTime != null) {
                cVar2.i(utcTime.longValue());
            }
            if (deviceLocalTime != null) {
                cVar2.e(deviceLocalTime);
            }
            cVar2.a().clear();
            cVar2.a().addAll(dates);
            ArrayList<Long> arrayListA = cVar2.a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListA) {
                if (System.currentTimeMillis() - ((Number) obj).longValue() < 2764800000L) {
                    arrayList.add(obj);
                }
            }
            cVar2.a().clear();
            cVar2.a().addAll(arrayList);
            v.v(cVar2.a());
            l();
        }
    }

    private b(Application application) {
        this.context = application;
        this.cacheSP = application.getSharedPreferences("cloudVideoCacheVersionTwo", 0);
        this.cacheMap = new HashMap<>();
    }
}
