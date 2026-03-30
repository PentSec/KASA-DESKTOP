package com.tplink.libtpmediamanager;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: DoubleTalkClientManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements jb0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, hb0.e> f69921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<jb0.b>> f69922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q40.a f69923c;

    /* JADX INFO: renamed from: com.tplink.libtpmediamanager.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DoubleTalkClientManager.java */
    private static class C0415b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f69924a = new b();
    }

    public static b f() {
        return C0415b.f69924a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(String deviceIdMD5, ByteBuffer trackData) {
        hb0.e eVar;
        if (deviceIdMD5 == null || (eVar = this.f69921a.get(deviceIdMD5)) == null) {
            return;
        }
        eVar.m(System.currentTimeMillis(), trackData);
    }

    public void b(String deviceIdMD5, jb0.b callback) {
        if (deviceIdMD5 == null) {
            return;
        }
        List<jb0.b> arrayList = this.f69922b.containsKey(deviceIdMD5) ? this.f69922b.get(deviceIdMD5) : null;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.contains(callback)) {
            return;
        }
        arrayList.add(callback);
        this.f69922b.put(deviceIdMD5, arrayList);
    }

    public void c() {
        Iterator<Map.Entry<String, hb0.e>> it = this.f69921a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().g();
        }
        this.f69921a.clear();
        for (Map.Entry<String, List<jb0.b>> entry : this.f69922b.entrySet()) {
            Iterator<jb0.b> it2 = entry.getValue().iterator();
            while (it2.hasNext()) {
                it2.next().onDoubleTalkClose(entry.getKey());
            }
        }
        this.f69922b.clear();
    }

    public void d(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return;
        }
        hb0.e eVarRemove = this.f69921a.remove(deviceIdMD5);
        if (eVarRemove != null) {
            eVarRemove.g();
        }
        this.f69922b.remove(deviceIdMD5);
    }

    public hb0.e e(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return null;
        }
        return this.f69921a.get(deviceIdMD5);
    }

    public boolean g() {
        Iterator<Map.Entry<String, hb0.e>> it = this.f69921a.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().h()) {
                return true;
            }
        }
        return false;
    }

    public void i(String deviceIdMD5, String talkMode) {
        if (deviceIdMD5 == null || this.f69921a.containsKey(deviceIdMD5)) {
            return;
        }
        hb0.e eVar = new hb0.e(deviceIdMD5, talkMode);
        this.f69921a.put(deviceIdMD5, eVar);
        eVar.s(this);
        eVar.n();
    }

    @Override // jb0.b
    public void onDoubleTalkClose(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return;
        }
        v70.d.c("TTTT", "Manager onDoubleTalkClose");
        List<jb0.b> list = this.f69922b.get(deviceIdMD5);
        if (list != null && list.size() > 0) {
            Iterator<jb0.b> it = list.iterator();
            while (it.hasNext()) {
                it.next().onDoubleTalkClose(deviceIdMD5);
                v70.d.c("TTTT", "callback onDoubleTalkClose");
            }
        }
        hb0.e eVarRemove = this.f69921a.remove(deviceIdMD5);
        if (eVarRemove != null) {
            eVarRemove.g();
        }
        this.f69922b.remove(deviceIdMD5);
    }

    @Override // jb0.b
    public void onDoubleTalkCreateFailure(String deviceIdMD5, int status) {
        if (deviceIdMD5 == null) {
            return;
        }
        v70.d.c("TTTT", "Manager onDoubleTalkCreateFailure");
        List<jb0.b> list = this.f69922b.get(deviceIdMD5);
        if (list != null && list.size() > 0) {
            Iterator<jb0.b> it = list.iterator();
            while (it.hasNext()) {
                it.next().onDoubleTalkCreateFailure(deviceIdMD5, status);
                v70.d.c("TTTT", "callback onDoubleTalkCreateFailure");
            }
        }
        hb0.e eVarRemove = this.f69921a.remove(deviceIdMD5);
        if (eVarRemove != null) {
            eVarRemove.g();
        }
        this.f69922b.remove(deviceIdMD5);
    }

    @Override // jb0.b
    public void onDoubleTalkCreateSuccess(String deviceIdMD5) {
        List<jb0.b> list;
        if (deviceIdMD5 == null || (list = this.f69922b.get(deviceIdMD5)) == null || list.size() <= 0) {
            return;
        }
        Iterator<jb0.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().onDoubleTalkCreateSuccess(deviceIdMD5);
        }
    }

    @Override // jb0.b
    public void onDoubleTalkSendDataFailure(String deviceIdMD5, int errCode, Exception e11) {
        if (deviceIdMD5 == null) {
            return;
        }
        v70.d.c("TTTT", "Manager onDoubleTalkCreateFailure");
        List<jb0.b> list = this.f69922b.get(deviceIdMD5);
        if (list != null && list.size() > 0) {
            Iterator<jb0.b> it = list.iterator();
            while (it.hasNext()) {
                it.next().onDoubleTalkSendDataFailure(deviceIdMD5, errCode, e11);
                v70.d.c("TTTT", "callback onDoubleTalkCreateFailure");
            }
        }
        hb0.e eVarRemove = this.f69921a.remove(deviceIdMD5);
        if (eVarRemove != null) {
            eVarRemove.g();
        }
        this.f69922b.remove(deviceIdMD5);
    }

    private b() {
        q40.a aVar = new q40.a() { // from class: com.tplink.libtpmediamanager.a
            @Override // q40.a
            public final void a(String str, ByteBuffer byteBuffer) {
                this.f69920a.h(str, byteBuffer);
            }
        };
        this.f69923c = aVar;
        this.f69921a = new ConcurrentHashMap();
        this.f69922b = new HashMap(1);
        x40.b.a().c(aVar);
    }
}
