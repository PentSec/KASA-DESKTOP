package com.tplink.libtapocameranetwork.model;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.r;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/SdCardFormatProgress;", "", "percent", "", "result", "(Ljava/lang/String;Ljava/lang/String;)V", "getPercent", "()Ljava/lang/String;", NotificationCompat.CATEGORY_PROGRESS, "", "getProgress", "()F", "getResult", "status", "Lcom/tplink/libtapocameranetwork/model/FormatResult;", "getStatus", "()Lcom/tplink/libtapocameranetwork/model/FormatResult;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SdCardFormatProgress {
    private final String percent;
    private final float progress;
    private final String result;
    private final FormatResult status;

    public SdCardFormatProgress(String percent, String result) {
        j.h(percent, "percent");
        j.h(result, "result");
        this.percent = percent;
        this.result = result;
        this.status = FormatResult.INSTANCE.fromString(result);
        Float fJ = r.j(percent);
        this.progress = fJ != null ? fJ.floatValue() : 0.0f;
    }

    public static /* synthetic */ SdCardFormatProgress copy$default(SdCardFormatProgress sdCardFormatProgress, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = sdCardFormatProgress.percent;
        }
        if ((i11 & 2) != 0) {
            str2 = sdCardFormatProgress.result;
        }
        return sdCardFormatProgress.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPercent() {
        return this.percent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    public final SdCardFormatProgress copy(String percent, String result) {
        j.h(percent, "percent");
        j.h(result, "result");
        return new SdCardFormatProgress(percent, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SdCardFormatProgress)) {
            return false;
        }
        SdCardFormatProgress sdCardFormatProgress = (SdCardFormatProgress) other;
        return j.c(this.percent, sdCardFormatProgress.percent) && j.c(this.result, sdCardFormatProgress.result);
    }

    public final String getPercent() {
        return this.percent;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final String getResult() {
        return this.result;
    }

    public final FormatResult getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.percent.hashCode() * 31) + this.result.hashCode();
    }

    public String toString() {
        return "SdCardFormatProgress(percent=" + this.percent + ", result=" + this.result + ')';
    }
}
