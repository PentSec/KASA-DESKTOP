package com.tplink.libtpmediamanager;

import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import com.tplink.libtpstreamclientmanager.TPStreamConnectionManager;
import df0.l;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class TPMediaManager extends com.tplink.libtpappcommonmedia.cloud.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f69919a;

    public TPMediaManager(com.tplink.libtpappcommonmedia.cloud.c accountContext) {
        super(accountContext);
        this.f69919a = new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(List removedContextList) throws Exception {
        Iterator it = removedContextList.iterator();
        while (it.hasNext()) {
            TPMediaDeviceContext tPMediaDeviceContext = (TPMediaDeviceContext) it.next();
            com.tplink.libtpmediamanager.base.d.c(tPMediaDeviceContext);
            this.f69919a.remove(tPMediaDeviceContext.getDeviceIdMd5());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean d(List tpMediaDeviceContexts) throws Exception {
        return Boolean.TRUE;
    }

    public q<Boolean> refreshDeviceList(List<TPMediaDevice> deviceList) {
        return ((TPStreamConnectionManager) com.tplink.libtpappcommonmedia.cloud.e.a(l40.a.b(), TPStreamConnectionManager.class)).refreshDeviceList(deviceList).G(new df0.g() { // from class: com.tplink.libtpmediamanager.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f69940a.c((List) obj);
            }
        }).i0(new l() { // from class: com.tplink.libtpmediamanager.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return TPMediaManager.d((List) obj);
            }
        });
    }
}
