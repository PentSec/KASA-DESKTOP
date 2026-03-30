package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AudioInfo;", "", "microPhoneInfo", "Lcom/tplink/libtapocameranetwork/model/MicroPhoneInfo;", "speakerInfo", "Lcom/tplink/libtapocameranetwork/model/SpeakerInfo;", "(Lcom/tplink/libtapocameranetwork/model/MicroPhoneInfo;Lcom/tplink/libtapocameranetwork/model/SpeakerInfo;)V", "getMicroPhoneInfo", "()Lcom/tplink/libtapocameranetwork/model/MicroPhoneInfo;", "setMicroPhoneInfo", "(Lcom/tplink/libtapocameranetwork/model/MicroPhoneInfo;)V", "getSpeakerInfo", "()Lcom/tplink/libtapocameranetwork/model/SpeakerInfo;", "setSpeakerInfo", "(Lcom/tplink/libtapocameranetwork/model/SpeakerInfo;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AudioInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("microphone")
    private MicroPhoneInfo microPhoneInfo;

    @z3.c("speaker")
    private SpeakerInfo speakerInfo;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AudioInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/AudioInfo;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<AudioInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ AudioInfo fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public AudioInfo fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            if (!j.c(response.getMethod(), Method.GET_AUDIO_CONFIG.getValue())) {
                return null;
            }
            Wrappers result = response.getResult();
            Module module = Module.AUDIO_CONFIG;
            return new AudioInfo((MicroPhoneInfo) Model.typeCast(result, module, Section.MICROPHONE), (SpeakerInfo) Model.typeCast(result, module, Section.SPEAKER));
        }
    }

    public AudioInfo(MicroPhoneInfo microPhoneInfo, SpeakerInfo speakerInfo) {
        this.microPhoneInfo = microPhoneInfo;
        this.speakerInfo = speakerInfo;
    }

    public static /* synthetic */ AudioInfo copy$default(AudioInfo audioInfo, MicroPhoneInfo microPhoneInfo, SpeakerInfo speakerInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            microPhoneInfo = audioInfo.microPhoneInfo;
        }
        if ((i11 & 2) != 0) {
            speakerInfo = audioInfo.speakerInfo;
        }
        return audioInfo.copy(microPhoneInfo, speakerInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MicroPhoneInfo getMicroPhoneInfo() {
        return this.microPhoneInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SpeakerInfo getSpeakerInfo() {
        return this.speakerInfo;
    }

    public final AudioInfo copy(MicroPhoneInfo microPhoneInfo, SpeakerInfo speakerInfo) {
        return new AudioInfo(microPhoneInfo, speakerInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudioInfo)) {
            return false;
        }
        AudioInfo audioInfo = (AudioInfo) other;
        return j.c(this.microPhoneInfo, audioInfo.microPhoneInfo) && j.c(this.speakerInfo, audioInfo.speakerInfo);
    }

    public final MicroPhoneInfo getMicroPhoneInfo() {
        return this.microPhoneInfo;
    }

    public final SpeakerInfo getSpeakerInfo() {
        return this.speakerInfo;
    }

    public int hashCode() {
        MicroPhoneInfo microPhoneInfo = this.microPhoneInfo;
        int iHashCode = (microPhoneInfo == null ? 0 : microPhoneInfo.hashCode()) * 31;
        SpeakerInfo speakerInfo = this.speakerInfo;
        return iHashCode + (speakerInfo != null ? speakerInfo.hashCode() : 0);
    }

    public final void setMicroPhoneInfo(MicroPhoneInfo microPhoneInfo) {
        this.microPhoneInfo = microPhoneInfo;
    }

    public final void setSpeakerInfo(SpeakerInfo speakerInfo) {
        this.speakerInfo = speakerInfo;
    }

    public String toString() {
        return "AudioInfo(microPhoneInfo=" + this.microPhoneInfo + ", speakerInfo=" + this.speakerInfo + ')';
    }
}
