package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: ScreenSettingBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ScreenSettingBean;", "", "ledRotation", "", "(Ljava/lang/Boolean;)V", "getLedRotation", "()Ljava/lang/Boolean;", "setLedRotation", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ScreenSettingBean;", "equals", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ScreenSettingBean {

    @c("led_rotation")
    private Boolean ledRotation;

    public ScreenSettingBean(Boolean bool) {
        this.ledRotation = bool;
    }

    public static /* synthetic */ ScreenSettingBean copy$default(ScreenSettingBean screenSettingBean, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = screenSettingBean.ledRotation;
        }
        return screenSettingBean.copy(bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getLedRotation() {
        return this.ledRotation;
    }

    public final ScreenSettingBean copy(Boolean ledRotation) {
        return new ScreenSettingBean(ledRotation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ScreenSettingBean) && j.c(this.ledRotation, ((ScreenSettingBean) other).ledRotation);
    }

    public final Boolean getLedRotation() {
        return this.ledRotation;
    }

    public int hashCode() {
        Boolean bool = this.ledRotation;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final void setLedRotation(Boolean bool) {
        this.ledRotation = bool;
    }

    public String toString() {
        return "ScreenSettingBean(ledRotation=" + this.ledRotation + ')';
    }
}
