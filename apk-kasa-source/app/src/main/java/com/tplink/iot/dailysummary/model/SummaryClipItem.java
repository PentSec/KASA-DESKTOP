package com.tplink.iot.dailysummary.model;

import com.tplink.iot.dailysummary.network.bean.common.SummaryClipVideo;
import com.tplink.iot.dailysummary.network.bean.common.SummaryImage;
import com.tplink.libbaseui.base.utils.a0;
import com.tplink.libtpcommonstream.stream.control.common.ClientType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SummaryClipItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J]\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\u0006\u0010-\u001a\u00020\u0003J\t\u0010.\u001a\u00020\u000eHÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/tplink/iot/dailysummary/model/SummaryClipItem;", "Ljava/io/Serializable;", "uuid", "", "eventLocalTime", "splitPoint", "", "video", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryClipVideo;", ClientType.IMAGE, "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryImage;", "choosed", "", "type", "", "displayHour", "(Ljava/lang/String;Ljava/lang/String;JLcom/tplink/iot/dailysummary/network/bean/common/SummaryClipVideo;Lcom/tplink/iot/dailysummary/network/bean/common/SummaryImage;ZILjava/lang/String;)V", "getChoosed", "()Z", "setChoosed", "(Z)V", "getDisplayHour", "()Ljava/lang/String;", "getEventLocalTime", "getImage", "()Lcom/tplink/iot/dailysummary/network/bean/common/SummaryImage;", "getSplitPoint", "()J", "getType", "()I", "getUuid", "getVideo", "()Lcom/tplink/iot/dailysummary/network/bean/common/SummaryClipVideo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "getDurationString", "hashCode", "toString", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SummaryClipItem implements Serializable {
    private boolean choosed;
    private final String displayHour;
    private final String eventLocalTime;
    private final SummaryImage image;
    private final long splitPoint;
    private final int type;
    private final String uuid;
    private final SummaryClipVideo video;

    public SummaryClipItem() {
        this(null, null, 0L, null, null, false, 0, null, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEventLocalTime() {
        return this.eventLocalTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSplitPoint() {
        return this.splitPoint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SummaryClipVideo getVideo() {
        return this.video;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SummaryImage getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getChoosed() {
        return this.choosed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDisplayHour() {
        return this.displayHour;
    }

    public final SummaryClipItem copy(String uuid, String eventLocalTime, long splitPoint, SummaryClipVideo video, SummaryImage image, boolean choosed, int type, String displayHour) {
        j.h(uuid, "uuid");
        j.h(eventLocalTime, "eventLocalTime");
        j.h(displayHour, "displayHour");
        return new SummaryClipItem(uuid, eventLocalTime, splitPoint, video, image, choosed, type, displayHour);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SummaryClipItem)) {
            return false;
        }
        SummaryClipItem summaryClipItem = (SummaryClipItem) other;
        return j.c(this.uuid, summaryClipItem.uuid) && j.c(this.eventLocalTime, summaryClipItem.eventLocalTime) && this.splitPoint == summaryClipItem.splitPoint && j.c(this.video, summaryClipItem.video) && j.c(this.image, summaryClipItem.image) && this.choosed == summaryClipItem.choosed && this.type == summaryClipItem.type && j.c(this.displayHour, summaryClipItem.displayHour);
    }

    public final boolean getChoosed() {
        return this.choosed;
    }

    public final String getDisplayHour() {
        return this.displayHour;
    }

    public final String getDurationString() {
        String strC = a0.c(this.eventLocalTime);
        j.g(strC, "generateDisplayTime(eventLocalTime)");
        return strC;
    }

    public final String getEventLocalTime() {
        return this.eventLocalTime;
    }

    public final SummaryImage getImage() {
        return this.image;
    }

    public final long getSplitPoint() {
        return this.splitPoint;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final SummaryClipVideo getVideo() {
        return this.video;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    public int hashCode() {
        int iHashCode = ((((this.uuid.hashCode() * 31) + this.eventLocalTime.hashCode()) * 31) + Long.hashCode(this.splitPoint)) * 31;
        SummaryClipVideo summaryClipVideo = this.video;
        int iHashCode2 = (iHashCode + (summaryClipVideo == null ? 0 : summaryClipVideo.hashCode())) * 31;
        SummaryImage summaryImage = this.image;
        int iHashCode3 = (iHashCode2 + (summaryImage != null ? summaryImage.hashCode() : 0)) * 31;
        boolean z11 = this.choosed;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return ((((iHashCode3 + r12) * 31) + Integer.hashCode(this.type)) * 31) + this.displayHour.hashCode();
    }

    public final void setChoosed(boolean z11) {
        this.choosed = z11;
    }

    public String toString() {
        return "SummaryClipItem(uuid=" + this.uuid + ", eventLocalTime=" + this.eventLocalTime + ", splitPoint=" + this.splitPoint + ", video=" + this.video + ", image=" + this.image + ", choosed=" + this.choosed + ", type=" + this.type + ", displayHour=" + this.displayHour + ')';
    }

    public SummaryClipItem(String uuid, String eventLocalTime, long j11, SummaryClipVideo summaryClipVideo, SummaryImage summaryImage, boolean z11, int i11, String displayHour) {
        j.h(uuid, "uuid");
        j.h(eventLocalTime, "eventLocalTime");
        j.h(displayHour, "displayHour");
        this.uuid = uuid;
        this.eventLocalTime = eventLocalTime;
        this.splitPoint = j11;
        this.video = summaryClipVideo;
        this.image = summaryImage;
        this.choosed = z11;
        this.type = i11;
        this.displayHour = displayHour;
    }

    public /* synthetic */ SummaryClipItem(String str, String str2, long j11, SummaryClipVideo summaryClipVideo, SummaryImage summaryImage, boolean z11, int i11, String str3, int i12, f fVar) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? "" : str2, (i12 & 4) != 0 ? 0L : j11, (i12 & 8) != 0 ? null : summaryClipVideo, (i12 & 16) == 0 ? summaryImage : null, (i12 & 32) != 0 ? false : z11, (i12 & 64) != 0 ? 2 : i11, (i12 & 128) == 0 ? str3 : "");
    }
}
