package com.tplink.libtapoiotnetwork.bean.wifiswitch.result;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: WiFiSwitchResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffGraduallyInfoResult;", "", "on_state", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffState;", "off_state", "(Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffState;Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffState;)V", "getOff_state", "()Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffState;", "setOff_state", "(Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffState;)V", "getOn_state", "setOn_state", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OnOffGraduallyInfoResult {
    private OnOffState off_state;
    private OnOffState on_state;

    public OnOffGraduallyInfoResult(OnOffState onOffState, OnOffState onOffState2) {
        this.on_state = onOffState;
        this.off_state = onOffState2;
    }

    public static /* synthetic */ OnOffGraduallyInfoResult copy$default(OnOffGraduallyInfoResult onOffGraduallyInfoResult, OnOffState onOffState, OnOffState onOffState2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            onOffState = onOffGraduallyInfoResult.on_state;
        }
        if ((i11 & 2) != 0) {
            onOffState2 = onOffGraduallyInfoResult.off_state;
        }
        return onOffGraduallyInfoResult.copy(onOffState, onOffState2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OnOffState getOn_state() {
        return this.on_state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OnOffState getOff_state() {
        return this.off_state;
    }

    public final OnOffGraduallyInfoResult copy(OnOffState on_state, OnOffState off_state) {
        return new OnOffGraduallyInfoResult(on_state, off_state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnOffGraduallyInfoResult)) {
            return false;
        }
        OnOffGraduallyInfoResult onOffGraduallyInfoResult = (OnOffGraduallyInfoResult) other;
        return j.c(this.on_state, onOffGraduallyInfoResult.on_state) && j.c(this.off_state, onOffGraduallyInfoResult.off_state);
    }

    public final OnOffState getOff_state() {
        return this.off_state;
    }

    public final OnOffState getOn_state() {
        return this.on_state;
    }

    public int hashCode() {
        OnOffState onOffState = this.on_state;
        int iHashCode = (onOffState == null ? 0 : onOffState.hashCode()) * 31;
        OnOffState onOffState2 = this.off_state;
        return iHashCode + (onOffState2 != null ? onOffState2.hashCode() : 0);
    }

    public final void setOff_state(OnOffState onOffState) {
        this.off_state = onOffState;
    }

    public final void setOn_state(OnOffState onOffState) {
        this.on_state = onOffState;
    }

    public String toString() {
        return "OnOffGraduallyInfoResult(on_state=" + this.on_state + ", off_state=" + this.off_state + ')';
    }
}
