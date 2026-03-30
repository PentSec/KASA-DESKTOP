package com.tplink.iot.view.quicksetup.common;

import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class CommonQuickSetupBean implements Serializable {
    private QuickSetupComponentResult componentResult;
    private String deviceIdMD5;
    private boolean isFromQuickDiscovery;
    private boolean isKeepInherit;

    public CommonQuickSetupBean() {
    }

    public QuickSetupComponentResult getComponentResult() {
        return this.componentResult;
    }

    public String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    public boolean isFromQuickDiscovery() {
        return this.isFromQuickDiscovery;
    }

    public boolean isKeepInherit() {
        return this.isKeepInherit;
    }

    public void setComponentResult(QuickSetupComponentResult quickSetupComponentResult) {
        this.componentResult = quickSetupComponentResult;
    }

    public void setDeviceIdMD5(String str) {
        this.deviceIdMD5 = str;
    }

    public void setFromQuickDiscovery(boolean z11) {
        this.isFromQuickDiscovery = z11;
    }

    public void setKeepInherit(boolean z11) {
        this.isKeepInherit = z11;
    }

    public CommonQuickSetupBean(String str, QuickSetupComponentResult quickSetupComponentResult) {
        this.deviceIdMD5 = str;
        this.componentResult = quickSetupComponentResult;
    }

    public CommonQuickSetupBean(String str, QuickSetupComponentResult quickSetupComponentResult, boolean z11) {
        this.deviceIdMD5 = str;
        this.componentResult = quickSetupComponentResult;
        this.isKeepInherit = z11;
    }
}
