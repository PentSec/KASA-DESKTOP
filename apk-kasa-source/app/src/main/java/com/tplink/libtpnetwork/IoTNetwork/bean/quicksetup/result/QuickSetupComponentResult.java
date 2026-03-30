package com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result;

import java.io.Serializable;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class QuickSetupComponentResult implements Serializable {

    @c("component_list")
    private List<QuickSetupComponentBean> componentList;

    @c("extra_info")
    private QuickSetupComponentExtraInfoBean extraInfo;

    public List<QuickSetupComponentBean> getComponentList() {
        return this.componentList;
    }

    public QuickSetupComponentExtraInfoBean getExtraInfo() {
        return this.extraInfo;
    }

    public void setComponentList(List<QuickSetupComponentBean> list) {
        this.componentList = list;
    }

    public void setExtraInfo(QuickSetupComponentExtraInfoBean quickSetupComponentExtraInfoBean) {
        this.extraInfo = quickSetupComponentExtraInfoBean;
    }
}
