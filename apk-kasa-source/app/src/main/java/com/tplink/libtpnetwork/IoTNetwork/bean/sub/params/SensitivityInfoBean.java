package com.tplink.libtpnetwork.IoTNetwork.bean.sub.params;

import com.tplinkra.iot.devices.sensor.AbstractSensor;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: SensitivityInfoBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/SensitivityInfoBean;", "", "sensitivity", "", "reportInterval", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getReportInterval", "()Ljava/lang/Integer;", "setReportInterval", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSensitivity", "()Ljava/lang/String;", AbstractSensor.setSensitivity, "(Ljava/lang/String;)V", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/SensitivityInfoBean;", "equals", "", "other", "hashCode", "toString", "SensorSensitivity", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SensitivityInfoBean {

    @c("report_interval")
    private Integer reportInterval;
    private String sensitivity;

    /* JADX INFO: compiled from: SensitivityInfoBean.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/SensitivityInfoBean$SensorSensitivity;", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    public @interface SensorSensitivity {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final String HIGH = "high";
        public static final String LOW = "low";
        public static final String NORMAL = "normal";

        /* JADX INFO: compiled from: SensitivityInfoBean.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/SensitivityInfoBean$SensorSensitivity$Companion;", "", "()V", "HIGH", "", "LOW", "NORMAL", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String HIGH = "high";
            public static final String LOW = "low";
            public static final String NORMAL = "normal";

            private Companion() {
            }
        }
    }

    public SensitivityInfoBean(String str, Integer num) {
        this.sensitivity = str;
        this.reportInterval = num;
    }

    public static /* synthetic */ SensitivityInfoBean copy$default(SensitivityInfoBean sensitivityInfoBean, String str, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = sensitivityInfoBean.sensitivity;
        }
        if ((i11 & 2) != 0) {
            num = sensitivityInfoBean.reportInterval;
        }
        return sensitivityInfoBean.copy(str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSensitivity() {
        return this.sensitivity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getReportInterval() {
        return this.reportInterval;
    }

    public final SensitivityInfoBean copy(String sensitivity, Integer reportInterval) {
        return new SensitivityInfoBean(sensitivity, reportInterval);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SensitivityInfoBean)) {
            return false;
        }
        SensitivityInfoBean sensitivityInfoBean = (SensitivityInfoBean) other;
        return j.c(this.sensitivity, sensitivityInfoBean.sensitivity) && j.c(this.reportInterval, sensitivityInfoBean.reportInterval);
    }

    public final Integer getReportInterval() {
        return this.reportInterval;
    }

    public final String getSensitivity() {
        return this.sensitivity;
    }

    public int hashCode() {
        String str = this.sensitivity;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.reportInterval;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final void setReportInterval(Integer num) {
        this.reportInterval = num;
    }

    public final void setSensitivity(String str) {
        this.sensitivity = str;
    }

    public String toString() {
        return "SensitivityInfoBean(sensitivity=" + this.sensitivity + ", reportInterval=" + this.reportInterval + ')';
    }
}
