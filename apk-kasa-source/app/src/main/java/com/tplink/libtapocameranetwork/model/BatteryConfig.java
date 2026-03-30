package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatteryConfig;", "", "()V", "showOnLiveView", "", "(Ljava/lang/String;)V", "getShowOnLiveView", "()Ljava/lang/String;", "setShowOnLiveView", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BatteryConfig {

    @z3.c("show_on_liveview")
    private String showOnLiveView;

    public BatteryConfig(String str) {
        this.showOnLiveView = str;
    }

    public static /* synthetic */ BatteryConfig copy$default(BatteryConfig batteryConfig, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = batteryConfig.showOnLiveView;
        }
        return batteryConfig.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getShowOnLiveView() {
        return this.showOnLiveView;
    }

    public final BatteryConfig copy(String showOnLiveView) {
        return new BatteryConfig(showOnLiveView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BatteryConfig) && j.c(this.showOnLiveView, ((BatteryConfig) other).showOnLiveView);
    }

    public final String getShowOnLiveView() {
        return this.showOnLiveView;
    }

    public int hashCode() {
        String str = this.showOnLiveView;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setShowOnLiveView(String str) {
        this.showOnLiveView = str;
    }

    public String toString() {
        return "BatteryConfig(showOnLiveView=" + this.showOnLiveView + ')';
    }

    public BatteryConfig() {
        this(null);
    }
}
