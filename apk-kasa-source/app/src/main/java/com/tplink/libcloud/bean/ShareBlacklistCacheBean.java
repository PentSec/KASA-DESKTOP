package com.tplink.libcloud.bean;

import com.tplink.cloud.bean.share.result.ShareBlacklistItemResult;

/* JADX INFO: loaded from: classes6.dex */
public class ShareBlacklistCacheBean extends ShareBlacklistItemResult implements Comparable<ShareBlacklistCacheBean> {
    private long timeStamp;

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public void setTimeStamp(long j11) {
        this.timeStamp = j11;
    }

    @Override // java.lang.Comparable
    public int compareTo(ShareBlacklistCacheBean shareBlacklistCacheBean) {
        if (shareBlacklistCacheBean.getTimeStamp() > getTimeStamp()) {
            return 1;
        }
        return shareBlacklistCacheBean.getTimeStamp() == getTimeStamp() ? 0 : -1;
    }
}
