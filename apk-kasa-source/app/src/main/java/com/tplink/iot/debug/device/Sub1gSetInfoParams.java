package com.tplink.iot.debug.device;

import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceDebugModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/debug/device/Sub1gSetInfoParams;", "", "channelIndex", "", "(I)V", "getChannelIndex", "()I", "setChannelIndex", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Sub1gSetInfoParams {

    @z3.c("channel_index")
    private int channelIndex;

    public Sub1gSetInfoParams(int i11) {
        this.channelIndex = i11;
    }

    public static /* synthetic */ Sub1gSetInfoParams copy$default(Sub1gSetInfoParams sub1gSetInfoParams, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = sub1gSetInfoParams.channelIndex;
        }
        return sub1gSetInfoParams.copy(i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getChannelIndex() {
        return this.channelIndex;
    }

    public final Sub1gSetInfoParams copy(int channelIndex) {
        return new Sub1gSetInfoParams(channelIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Sub1gSetInfoParams) && this.channelIndex == ((Sub1gSetInfoParams) other).channelIndex;
    }

    public final int getChannelIndex() {
        return this.channelIndex;
    }

    public int hashCode() {
        return Integer.hashCode(this.channelIndex);
    }

    public final void setChannelIndex(int i11) {
        this.channelIndex = i11;
    }

    public String toString() {
        return "Sub1gSetInfoParams(channelIndex=" + this.channelIndex + ')';
    }
}
