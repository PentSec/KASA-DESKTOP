package com.tplink.iot.viewmodel.ipcamera.setting;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: SDCardListManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class hf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, bg> f61161a;

    /* JADX INFO: compiled from: SDCardListManager.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static hf f61162a = new hf();
    }

    public static hf a() {
        return b.f61162a;
    }

    public bg b(String str) {
        bg bgVar = f61161a.get(str);
        if (bgVar != null) {
            return bgVar;
        }
        bg bgVar2 = new bg(str);
        f61161a.put(str, bgVar2);
        return bgVar2;
    }

    private hf() {
        f61161a = new HashMap();
    }
}
