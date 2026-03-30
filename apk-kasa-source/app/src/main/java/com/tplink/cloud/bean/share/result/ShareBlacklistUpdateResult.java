package com.tplink.cloud.bean.share.result;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes3.dex */
public class ShareBlacklistUpdateResult {

    @c(alternate = {"removeList"}, value = "addList")
    private List<ShareBlacklistItemUpdateResult> updateList;

    public List<ShareBlacklistItemUpdateResult> getUpdateList() {
        return this.updateList;
    }

    public void setUpdateList(List<ShareBlacklistItemUpdateResult> list) {
        this.updateList = list;
    }
}
