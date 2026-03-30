package com.tplink.libtapocameranetwork.model;

import com.tplinkra.smartactions.AbstractSmartActions;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Shutdown;", "", AbstractSmartActions.delay, "", "(Ljava/lang/Integer;)V", "getDelay", "()Ljava/lang/Integer;", "setDelay", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/Shutdown;", "equals", "", "other", "hashCode", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Shutdown {
    private Integer delay;

    public Shutdown(Integer num) {
        this.delay = num;
    }

    public static /* synthetic */ Shutdown copy$default(Shutdown shutdown, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = shutdown.delay;
        }
        return shutdown.copy(num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getDelay() {
        return this.delay;
    }

    public final Shutdown copy(Integer delay) {
        return new Shutdown(delay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Shutdown) && j.c(this.delay, ((Shutdown) other).delay);
    }

    public final Integer getDelay() {
        return this.delay;
    }

    public int hashCode() {
        Integer num = this.delay;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final void setDelay(Integer num) {
        this.delay = num;
    }

    public String toString() {
        return "Shutdown(delay=" + this.delay + ')';
    }
}
