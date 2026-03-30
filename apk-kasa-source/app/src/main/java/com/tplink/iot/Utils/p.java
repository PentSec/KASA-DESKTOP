package com.tplink.iot.Utils;

import com.tplink.iot.cloud.bean.cloudvideo.common.CloudVideoDevice;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MemoryCacheUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f23550a = new ArrayList();

    /* JADX INFO: compiled from: MemoryCacheUtil.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final p f23551a = new p();
    }

    public static p b() {
        return a.f23551a;
    }

    public List<CloudVideoDevice> a() {
        return this.f23550a;
    }

    public void c(ArrayList<CloudVideoDevice> arrayList) {
        this.f23550a.clear();
        this.f23550a.addAll(arrayList);
    }
}
