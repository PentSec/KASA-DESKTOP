package com.tplink.libtpnetwork.IoTNetwork.bean.hub.result;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ChildComponentListBean {

    @c("child_component_list")
    private List<ChildComponentBean> childComponentList;

    @c("start_index")
    private int startIndex;
    private int sum;

    public List<ChildComponentBean> getChildComponentList() {
        return this.childComponentList;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public int getSum() {
        return this.sum;
    }

    public void setChildComponentList(List<ChildComponentBean> list) {
        this.childComponentList = list;
    }

    public void setStartIndex(int i11) {
        this.startIndex = i11;
    }

    public void setSum(int i11) {
        this.sum = i11;
    }
}
