package com.tplink.iot.cloud.bean.family.common;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RoomThingsOrder {
    private boolean favorite;
    private Long recordTimestamp;

    @Nullable
    private String roomId;
    private List<String> thingOrders;

    public Long getRecordTimestamp() {
        return this.recordTimestamp;
    }

    @Nullable
    public String getRoomId() {
        return this.roomId;
    }

    public List<String> getThingOrders() {
        return this.thingOrders;
    }

    public boolean isFavorite() {
        return this.favorite;
    }

    public void setFavorite(boolean z11) {
        this.favorite = z11;
    }

    public void setRecordTimestamp(Long l11) {
        this.recordTimestamp = l11;
    }

    public void setRoomId(@Nullable String str) {
        this.roomId = str;
    }

    public void setThingOrders(List<String> list) {
        this.thingOrders = list;
    }
}
