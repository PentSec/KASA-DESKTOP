package com.tplink.iot.view.home.message.filter;

import com.tplink.cloud.bean.push.NotificationMsgBean;
import java.io.Serializable;
import java.util.List;
import nv.a;

/* JADX INFO: loaded from: classes5.dex */
public class MsgFilterData implements Serializable {
    private Long endTime;
    private List<String> filterTypes;
    private Long startTime;

    public MsgFilterData() {
    }

    public Long getEndTime() {
        return this.endTime;
    }

    public List<String> getFilterTypes() {
        return this.filterTypes;
    }

    public Long getStartTime() {
        return this.startTime;
    }

    public boolean isMatchFilter(NotificationMsgBean notificationMsgBean) {
        if (notificationMsgBean == null || notificationMsgBean.getMsgType() == null) {
            return false;
        }
        if (this.startTime != null) {
            if (notificationMsgBean.getTime() < this.startTime.longValue()) {
                return false;
            }
            if (this.endTime != null && notificationMsgBean.getTime() > this.endTime.longValue()) {
                return false;
            }
        }
        return a.b(this.filterTypes, notificationMsgBean.getMsgType());
    }

    public boolean isValid() {
        Long l11;
        boolean z11 = this.startTime != null && ((l11 = this.endTime) == null || l11.longValue() > this.startTime.longValue());
        List<String> list = this.filterTypes;
        boolean z12 = (list == null || list.isEmpty()) ? false : true;
        return this.startTime == null ? z12 : z11 || z12;
    }

    public void setEndTime(Long l11) {
        this.endTime = l11;
    }

    public void setFilterTypes(List<String> list) {
        this.filterTypes = list;
    }

    public void setStartTime(Long l11) {
        this.startTime = l11;
    }

    public MsgFilterData(Long l11, Long l12, List<String> list) {
        this.startTime = l11;
        this.endTime = l12;
        this.filterTypes = list;
    }
}
