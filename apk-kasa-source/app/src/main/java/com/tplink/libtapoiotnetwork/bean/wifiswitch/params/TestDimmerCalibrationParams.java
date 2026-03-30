package com.tplink.libtapoiotnetwork.bean.wifiswitch.params;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplinkra.smartactions.AbstractSmartActions;
import kotlin.Metadata;

/* JADX INFO: compiled from: WiFiSwitchInfoParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/params/TestDimmerCalibrationParams;", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "", AbstractSmartActions.delay, "(II)V", "getDelay", "()I", "getDuration", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TestDimmerCalibrationParams {
    private final int delay;
    private final int duration;

    public TestDimmerCalibrationParams(int i11, int i12) {
        this.duration = i11;
        this.delay = i12;
    }

    public static /* synthetic */ TestDimmerCalibrationParams copy$default(TestDimmerCalibrationParams testDimmerCalibrationParams, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = testDimmerCalibrationParams.duration;
        }
        if ((i13 & 2) != 0) {
            i12 = testDimmerCalibrationParams.delay;
        }
        return testDimmerCalibrationParams.copy(i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDelay() {
        return this.delay;
    }

    public final TestDimmerCalibrationParams copy(int duration, int delay) {
        return new TestDimmerCalibrationParams(duration, delay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestDimmerCalibrationParams)) {
            return false;
        }
        TestDimmerCalibrationParams testDimmerCalibrationParams = (TestDimmerCalibrationParams) other;
        return this.duration == testDimmerCalibrationParams.duration && this.delay == testDimmerCalibrationParams.delay;
    }

    public final int getDelay() {
        return this.delay;
    }

    public final int getDuration() {
        return this.duration;
    }

    public int hashCode() {
        return (Integer.hashCode(this.duration) * 31) + Integer.hashCode(this.delay);
    }

    public String toString() {
        return "TestDimmerCalibrationParams(duration=" + this.duration + ", delay=" + this.delay + ')';
    }
}
