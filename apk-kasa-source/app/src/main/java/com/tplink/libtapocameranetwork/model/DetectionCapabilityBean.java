package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DetectionCapabilityBean;", "", "capability", "", "(Ljava/lang/String;)V", "getCapability", "()Ljava/lang/String;", "setCapability", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DetectionCapabilityBean {

    @z3.c("sensitivity_range")
    private String capability;

    public DetectionCapabilityBean(String str) {
        this.capability = str;
    }

    public static /* synthetic */ DetectionCapabilityBean copy$default(DetectionCapabilityBean detectionCapabilityBean, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = detectionCapabilityBean.capability;
        }
        return detectionCapabilityBean.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCapability() {
        return this.capability;
    }

    public final DetectionCapabilityBean copy(String capability) {
        return new DetectionCapabilityBean(capability);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DetectionCapabilityBean) && j.c(this.capability, ((DetectionCapabilityBean) other).capability);
    }

    public final String getCapability() {
        return this.capability;
    }

    public int hashCode() {
        String str = this.capability;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setCapability(String str) {
        this.capability = str;
    }

    public String toString() {
        return "DetectionCapabilityBean(capability=" + this.capability + ')';
    }
}
