package com.tplink.libtapocameranetwork.model;

import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DnSwitchModeConfig;", "", "dnSwitchMode", "", "(Ljava/lang/String;)V", "getDnSwitchMode", "()Ljava/lang/String;", "setDnSwitchMode", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DnSwitchModeConfig {

    @z3.c(RtspHeaders.Values.MODE)
    private String dnSwitchMode;

    public DnSwitchModeConfig(String str) {
        this.dnSwitchMode = str;
    }

    public static /* synthetic */ DnSwitchModeConfig copy$default(DnSwitchModeConfig dnSwitchModeConfig, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = dnSwitchModeConfig.dnSwitchMode;
        }
        return dnSwitchModeConfig.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDnSwitchMode() {
        return this.dnSwitchMode;
    }

    public final DnSwitchModeConfig copy(String dnSwitchMode) {
        return new DnSwitchModeConfig(dnSwitchMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DnSwitchModeConfig) && j.c(this.dnSwitchMode, ((DnSwitchModeConfig) other).dnSwitchMode);
    }

    public final String getDnSwitchMode() {
        return this.dnSwitchMode;
    }

    public int hashCode() {
        String str = this.dnSwitchMode;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setDnSwitchMode(String str) {
        this.dnSwitchMode = str;
    }

    public String toString() {
        return "DnSwitchModeConfig(dnSwitchMode=" + this.dnSwitchMode + ')';
    }
}
