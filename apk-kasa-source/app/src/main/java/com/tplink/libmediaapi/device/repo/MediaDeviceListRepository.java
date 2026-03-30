package com.tplink.libmediaapi.device.repo;

import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpappcommonmedia.cloud.a;
import com.tplink.libtpappcommonmedia.cloud.c;
import com.tplink.libtpappcommonmedia.cloud.e;
import com.tplink.libtpmediamanager.TPMediaManager;
import java.util.List;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class MediaDeviceListRepository extends a {
    public MediaDeviceListRepository(c accountContext) {
        super(accountContext);
    }

    public q<Boolean> refreshDeviceList(List<TPMediaDevice> deviceList) {
        return ((TPMediaManager) e.a(l40.a.b(), TPMediaManager.class)).refreshDeviceList(deviceList);
    }
}
