package com.tplink.cloud.bean.share.result;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ShareBlacklistResult {
    private List<ShareBlacklistItemResult> blackList;
    private int currentIndex;
    private int total;

    public List<ShareBlacklistItemResult> getBlackList() {
        return this.blackList;
    }

    public int getCurrentIndex() {
        return this.currentIndex;
    }

    public int getTotal() {
        return this.total;
    }

    public void setBlackList(List<ShareBlacklistItemResult> list) {
        this.blackList = list;
    }

    public void setCurrentIndex(int i11) {
        this.currentIndex = i11;
    }

    public void setTotal(int i11) {
        this.total = i11;
    }
}
