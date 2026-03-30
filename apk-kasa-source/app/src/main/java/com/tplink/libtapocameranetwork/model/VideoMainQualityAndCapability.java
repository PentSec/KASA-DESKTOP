package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/VideoMainQualityAndCapability;", "", "mainQuality", "Lcom/tplink/libtapocameranetwork/model/VideoQuality;", "mainCapability", "Lcom/tplink/libtapocameranetwork/model/VideoCapability;", "(Lcom/tplink/libtapocameranetwork/model/VideoQuality;Lcom/tplink/libtapocameranetwork/model/VideoCapability;)V", "getMainCapability", "()Lcom/tplink/libtapocameranetwork/model/VideoCapability;", "setMainCapability", "(Lcom/tplink/libtapocameranetwork/model/VideoCapability;)V", "getMainQuality", "()Lcom/tplink/libtapocameranetwork/model/VideoQuality;", "setMainQuality", "(Lcom/tplink/libtapocameranetwork/model/VideoQuality;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VideoMainQualityAndCapability {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private VideoCapability mainCapability;
    private VideoQuality mainQuality;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/VideoMainQualityAndCapability$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/VideoMainQualityAndCapability;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<VideoMainQualityAndCapability> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public VideoMainQualityAndCapability fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            VideoMainQualityAndCapability videoMainQualityAndCapability = new VideoMainQualityAndCapability(null, null);
            List<Response<Wrappers>> responses = response.getResponses();
            if (responses != null) {
                for (Response<Wrappers> response2 : responses) {
                    Wrappers result = response2.getResult();
                    String method = response2.getMethod();
                    if (j.c(method, Method.GET_VIDEO_QUALITIES.getValue())) {
                        videoMainQualityAndCapability.setMainQuality((VideoQuality) Model.typeCastJson(result, Module.VIDEO, Section.VIDEO_MAIN, VideoQuality.class));
                    } else if (j.c(method, Method.GET_VIDEO_CAPABILITY.getValue())) {
                        videoMainQualityAndCapability.setMainCapability((VideoCapability) Model.typeCast(result, Module.VIDEO, Section.VIDEO_MAIN));
                    }
                }
            }
            return videoMainQualityAndCapability;
        }
    }

    public VideoMainQualityAndCapability(VideoQuality videoQuality, VideoCapability videoCapability) {
        this.mainQuality = videoQuality;
        this.mainCapability = videoCapability;
    }

    public static /* synthetic */ VideoMainQualityAndCapability copy$default(VideoMainQualityAndCapability videoMainQualityAndCapability, VideoQuality videoQuality, VideoCapability videoCapability, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            videoQuality = videoMainQualityAndCapability.mainQuality;
        }
        if ((i11 & 2) != 0) {
            videoCapability = videoMainQualityAndCapability.mainCapability;
        }
        return videoMainQualityAndCapability.copy(videoQuality, videoCapability);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VideoQuality getMainQuality() {
        return this.mainQuality;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VideoCapability getMainCapability() {
        return this.mainCapability;
    }

    public final VideoMainQualityAndCapability copy(VideoQuality mainQuality, VideoCapability mainCapability) {
        return new VideoMainQualityAndCapability(mainQuality, mainCapability);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoMainQualityAndCapability)) {
            return false;
        }
        VideoMainQualityAndCapability videoMainQualityAndCapability = (VideoMainQualityAndCapability) other;
        return j.c(this.mainQuality, videoMainQualityAndCapability.mainQuality) && j.c(this.mainCapability, videoMainQualityAndCapability.mainCapability);
    }

    public final VideoCapability getMainCapability() {
        return this.mainCapability;
    }

    public final VideoQuality getMainQuality() {
        return this.mainQuality;
    }

    public int hashCode() {
        VideoQuality videoQuality = this.mainQuality;
        int iHashCode = (videoQuality == null ? 0 : videoQuality.hashCode()) * 31;
        VideoCapability videoCapability = this.mainCapability;
        return iHashCode + (videoCapability != null ? videoCapability.hashCode() : 0);
    }

    public final void setMainCapability(VideoCapability videoCapability) {
        this.mainCapability = videoCapability;
    }

    public final void setMainQuality(VideoQuality videoQuality) {
        this.mainQuality = videoQuality;
    }

    public String toString() {
        return "VideoMainQualityAndCapability(mainQuality=" + this.mainQuality + ", mainCapability=" + this.mainCapability + ')';
    }
}
