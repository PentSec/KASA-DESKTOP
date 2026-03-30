package com.tplink.libtpmediamanager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kb0.l;

/* JADX INFO: compiled from: UsrAudioClientManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class h implements kb0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, l> f69941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<kb0.b>> f69942b;

    /* JADX INFO: compiled from: UsrAudioClientManager.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final h f69943a = new h();
    }

    public static h d() {
        return b.f69943a;
    }

    public void a(String deviceIdMD5, kb0.b callback) {
        if (deviceIdMD5 == null) {
            return;
        }
        List<kb0.b> arrayList = this.f69942b.containsKey(deviceIdMD5) ? this.f69942b.get(deviceIdMD5) : null;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.contains(callback)) {
            return;
        }
        arrayList.add(callback);
        this.f69942b.put(deviceIdMD5, arrayList);
    }

    public void b(String deviceIdMD5, String audioFilePath) {
        if (deviceIdMD5 == null || this.f69941a.containsKey(deviceIdMD5)) {
            return;
        }
        l lVar = new l(deviceIdMD5);
        this.f69941a.put(deviceIdMD5, lVar);
        lVar.U(audioFilePath);
        lVar.V(this);
    }

    public void c(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return;
        }
        l lVarRemove = this.f69941a.remove(deviceIdMD5);
        if (lVarRemove != null) {
            lVarRemove.B();
        }
        this.f69942b.remove(deviceIdMD5);
    }

    public l e(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return null;
        }
        return this.f69941a.get(deviceIdMD5);
    }

    public void f(String deviceIdMD5, String name, String type, String audioFilePath) {
        if (deviceIdMD5 == null) {
            return;
        }
        if (this.f69941a.containsKey(deviceIdMD5)) {
            l lVar = this.f69941a.get(deviceIdMD5);
            if (lVar != null) {
                lVar.M(name, type, audioFilePath);
                return;
            }
            return;
        }
        l lVar2 = new l(deviceIdMD5);
        this.f69941a.put(deviceIdMD5, lVar2);
        lVar2.V(this);
        lVar2.M(name, type, audioFilePath);
    }

    public void g(String deviceIdMD5, String name, String type, String audioID) {
        if (deviceIdMD5 == null) {
            return;
        }
        if (this.f69941a.containsKey(deviceIdMD5)) {
            l lVar = this.f69941a.get(deviceIdMD5);
            if (lVar != null) {
                lVar.N(name, type, audioID, null);
                return;
            }
            return;
        }
        l lVar2 = new l(deviceIdMD5);
        this.f69941a.put(deviceIdMD5, lVar2);
        lVar2.V(this);
        lVar2.N(name, type, audioID, null);
    }

    @Override // kb0.b
    public void onAudioSendFailure(String deviceIdMD5, int errCode, Exception e11) {
        List<kb0.b> list;
        if (deviceIdMD5 == null || (list = this.f69942b.get(deviceIdMD5)) == null || list.size() <= 0) {
            return;
        }
        Iterator<kb0.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().onAudioSendFailure(deviceIdMD5, errCode, e11);
        }
    }

    @Override // kb0.b
    public void onAudioSendFinish(String deviceIdMD5) {
        List<kb0.b> list;
        if (deviceIdMD5 == null || (list = this.f69942b.get(deviceIdMD5)) == null || list.size() <= 0) {
            return;
        }
        Iterator<kb0.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().onAudioSendFinish(deviceIdMD5);
        }
    }

    @Override // kb0.b
    public void onCreateFailure(String deviceIdMD5, int status) {
        if (deviceIdMD5 == null) {
            return;
        }
        List<kb0.b> list = this.f69942b.get(deviceIdMD5);
        if (list != null && list.size() > 0) {
            Iterator<kb0.b> it = list.iterator();
            while (it.hasNext()) {
                it.next().onCreateFailure(deviceIdMD5, status);
            }
        }
        l lVarRemove = this.f69941a.remove(deviceIdMD5);
        if (lVarRemove != null) {
            lVarRemove.B();
        }
        this.f69942b.remove(deviceIdMD5);
    }

    @Override // kb0.b
    public void onCreateSuccess(String deviceIdMD5, String audioFileId, String audioFileIndex) {
        List<kb0.b> list;
        if (deviceIdMD5 == null || (list = this.f69942b.get(deviceIdMD5)) == null || list.size() <= 0) {
            return;
        }
        Iterator<kb0.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().onCreateSuccess(deviceIdMD5, audioFileId, audioFileIndex);
        }
    }

    @Override // kb0.b
    public void onUsrAudioPlay(String deviceIdMD5, int playTimeMs) {
        List<kb0.b> list;
        if (deviceIdMD5 == null || (list = this.f69942b.get(deviceIdMD5)) == null || list.size() <= 0) {
            return;
        }
        Iterator<kb0.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().onUsrAudioPlay(deviceIdMD5, playTimeMs);
        }
    }

    @Override // kb0.b
    public void onUsrAudioRecordCreate(String deviceIdMD5, String audioPath) {
        List<kb0.b> list;
        if (deviceIdMD5 == null || (list = this.f69942b.get(deviceIdMD5)) == null || list.size() <= 0) {
            return;
        }
        Iterator<kb0.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().onUsrAudioRecordCreate(deviceIdMD5, audioPath);
        }
    }

    @Override // kb0.b
    public void onUsrAudioRecordProgress(String deviceIdMD5, int recordTimeMs) {
        List<kb0.b> list;
        if (deviceIdMD5 == null || (list = this.f69942b.get(deviceIdMD5)) == null || list.size() <= 0) {
            return;
        }
        Iterator<kb0.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().onUsrAudioRecordProgress(deviceIdMD5, recordTimeMs);
        }
    }

    private h() {
        this.f69941a = new ConcurrentHashMap();
        this.f69942b = new HashMap(1);
    }
}
