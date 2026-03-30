package com.tplink.libtpstreamclientmanager;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import com.tplink.libtpappcommonmedia.cloud.a;
import com.tplink.libtpappcommonmedia.cloud.c;
import com.tplink.libtpappcommonmedia.cloud.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import t70.f;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class TPStreamConnectionManager extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, TPMediaDevice> f71360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, TPMediaDeviceContext> f71361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Object> f71362c;

    public TPStreamConnectionManager(c accountContext) {
        super(accountContext);
        this.f71360a = new ConcurrentHashMap();
        this.f71361b = new ConcurrentHashMap();
        this.f71362c = new ConcurrentHashMap();
    }

    public static TPMediaDevice a(@NonNull String deviceIdMD5) {
        return ((TPStreamConnectionManager) e.a(l40.a.b(), TPStreamConnectionManager.class)).c(deviceIdMD5);
    }

    public static TPMediaDeviceContext b(@NonNull String deviceIdMD5) {
        return ((TPStreamConnectionManager) e.a(l40.a.b(), TPStreamConnectionManager.class)).d(deviceIdMD5);
    }

    private TPMediaDeviceContext d(String deviceIdMd5) {
        TPMediaDeviceContext tPMediaDeviceContext = this.f71361b.get(deviceIdMd5);
        TPMediaDevice tPMediaDevice = this.f71360a.get(deviceIdMd5);
        if (tPMediaDeviceContext == null) {
            tPMediaDeviceContext = tPMediaDevice != null ? new TPMediaDeviceContext(tPMediaDevice, this.mAccountContext) : new TPMediaDeviceContext(deviceIdMd5, this.mAccountContext);
            this.f71361b.put(deviceIdMd5, tPMediaDeviceContext);
        } else if (tPMediaDevice != null) {
            tPMediaDeviceContext.setDevice(tPMediaDevice);
        }
        return tPMediaDeviceContext;
    }

    public TPMediaDevice c(@NonNull String deviceIdMD5) {
        return this.f71360a.get(deviceIdMD5);
    }

    public q<List<TPMediaDeviceContext>> refreshDeviceList(List<TPMediaDevice> newDeviceList) {
        f.n().t(newDeviceList);
        HashSet<String> hashSet = new HashSet(this.f71360a.keySet());
        if (newDeviceList != null && !newDeviceList.isEmpty()) {
            for (TPMediaDevice tPMediaDevice : newDeviceList) {
                String strC = v70.c.c(tPMediaDevice.getDeviceId());
                this.f71360a.put(strC, tPMediaDevice);
                hashSet.remove(strC);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str : hashSet) {
            this.f71360a.remove(str);
            TPMediaDeviceContext tPMediaDeviceContextRemove = this.f71361b.remove(str);
            this.f71362c.remove(str);
            arrayList.add(tPMediaDeviceContextRemove);
        }
        return q.h0(arrayList);
    }
}
