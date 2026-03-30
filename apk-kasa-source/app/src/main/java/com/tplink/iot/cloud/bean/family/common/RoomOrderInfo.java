package com.tplink.iot.cloud.bean.family.common;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RoomOrderInfo {
    private List<String> roomIds;

    public RoomOrderInfo() {
    }

    public List<String> getRoomIds() {
        return this.roomIds;
    }

    public void setRoomIds(List<String> list) {
        this.roomIds = list;
    }

    public RoomOrderInfo(List<String> list) {
        this.roomIds = list;
    }
}
