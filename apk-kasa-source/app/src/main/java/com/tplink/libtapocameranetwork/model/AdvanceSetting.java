package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 <2\u00020\u0001:\u0001<BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000fHÆ\u0003J]\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020;HÖ\u0001R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006="}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AdvanceSetting;", "", "light", "Lcom/tplink/libtapocameranetwork/model/Light;", "lightFrequencyCapability", "Lcom/tplink/libtapocameranetwork/model/LightFrequencyCapability;", "recordAudioInfo", "Lcom/tplink/libtapocameranetwork/model/RecordAudioInfo;", "upnpInfo", "Lcom/tplink/libtapocameranetwork/model/UpnpInfo;", "accountInfo", "Lcom/tplink/libtapocameranetwork/model/AccountInfo;", "mainVideoCapability", "Lcom/tplink/libtapocameranetwork/model/VideoCapability;", "mainVideoQuality", "Lcom/tplink/libtapocameranetwork/model/VideoQuality;", "(Lcom/tplink/libtapocameranetwork/model/Light;Lcom/tplink/libtapocameranetwork/model/LightFrequencyCapability;Lcom/tplink/libtapocameranetwork/model/RecordAudioInfo;Lcom/tplink/libtapocameranetwork/model/UpnpInfo;Lcom/tplink/libtapocameranetwork/model/AccountInfo;Lcom/tplink/libtapocameranetwork/model/VideoCapability;Lcom/tplink/libtapocameranetwork/model/VideoQuality;)V", "getAccountInfo", "()Lcom/tplink/libtapocameranetwork/model/AccountInfo;", "setAccountInfo", "(Lcom/tplink/libtapocameranetwork/model/AccountInfo;)V", "getLight", "()Lcom/tplink/libtapocameranetwork/model/Light;", "setLight", "(Lcom/tplink/libtapocameranetwork/model/Light;)V", "getLightFrequencyCapability", "()Lcom/tplink/libtapocameranetwork/model/LightFrequencyCapability;", "setLightFrequencyCapability", "(Lcom/tplink/libtapocameranetwork/model/LightFrequencyCapability;)V", "getMainVideoCapability", "()Lcom/tplink/libtapocameranetwork/model/VideoCapability;", "setMainVideoCapability", "(Lcom/tplink/libtapocameranetwork/model/VideoCapability;)V", "getMainVideoQuality", "()Lcom/tplink/libtapocameranetwork/model/VideoQuality;", "setMainVideoQuality", "(Lcom/tplink/libtapocameranetwork/model/VideoQuality;)V", "getRecordAudioInfo", "()Lcom/tplink/libtapocameranetwork/model/RecordAudioInfo;", "setRecordAudioInfo", "(Lcom/tplink/libtapocameranetwork/model/RecordAudioInfo;)V", AbstractCamera.getUpnpInfo, "()Lcom/tplink/libtapocameranetwork/model/UpnpInfo;", AbstractCamera.setUpnpInfo, "(Lcom/tplink/libtapocameranetwork/model/UpnpInfo;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AdvanceSetting {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AccountInfo accountInfo;
    private Light light;
    private LightFrequencyCapability lightFrequencyCapability;
    private VideoCapability mainVideoCapability;
    private VideoQuality mainVideoQuality;
    private RecordAudioInfo recordAudioInfo;
    private UpnpInfo upnpInfo;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AdvanceSetting$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/AdvanceSetting;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<AdvanceSetting> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public AdvanceSetting fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            AdvanceSetting advanceSetting = new AdvanceSetting(null, null, null, null, null, null, null);
            for (Response<Wrappers> response2 : response.getResponses()) {
                Wrappers result = response2.getResult();
                String method = response2.getMethod();
                if (j.c(method, Method.GET_LIGHT_FREQUENCY_INFO.getValue())) {
                    advanceSetting.setLight((Light) Model.typeCast(result, Module.IMAGE, Section.COMMON));
                } else if (j.c(method, Method.GET_LIGHT_FREQUENCY_CAPABILITY.getValue())) {
                    advanceSetting.setLightFrequencyCapability((LightFrequencyCapability) Model.typeCast(result, Module.IMAGE, Section.LIGHT_FREQUENCY_CAPABILITY));
                } else if (j.c(method, Method.GET_AUDIO_CONFIG.getValue())) {
                    advanceSetting.setRecordAudioInfo((RecordAudioInfo) Model.typeCast(result, Module.AUDIO_CONFIG, Section.RECORD_AUDIO));
                } else if (j.c(method, Method.GET_UPNP_INFO.getValue())) {
                    advanceSetting.setUpnpInfo((UpnpInfo) Model.typeCast(result, Module.UPNPC, Section.UPNPC_INFO));
                } else if (j.c(method, Method.GET_THIRD_ACCOUNT.getValue())) {
                    advanceSetting.setAccountInfo((AccountInfo) Model.typeCast(result, Module.USER_MANAGEMENT, Section.THIRD_ACCOUNT));
                } else if (j.c(method, Method.GET_VIDEO_CAPABILITY.getValue())) {
                    advanceSetting.setMainVideoCapability((VideoCapability) Model.typeCast(result, Module.VIDEO_CAPABILITY, Section.VIDEO_MAIN));
                } else if (j.c(method, Method.GET_VIDEO_QUALITIES.getValue())) {
                    advanceSetting.setMainVideoQuality((VideoQuality) Model.typeCastJson(result, Module.VIDEO, Section.VIDEO_MAIN, VideoQuality.class));
                }
            }
            return advanceSetting;
        }
    }

    public AdvanceSetting(Light light, LightFrequencyCapability lightFrequencyCapability, RecordAudioInfo recordAudioInfo, UpnpInfo upnpInfo, AccountInfo accountInfo, VideoCapability videoCapability, VideoQuality videoQuality) {
        this.light = light;
        this.lightFrequencyCapability = lightFrequencyCapability;
        this.recordAudioInfo = recordAudioInfo;
        this.upnpInfo = upnpInfo;
        this.accountInfo = accountInfo;
        this.mainVideoCapability = videoCapability;
        this.mainVideoQuality = videoQuality;
    }

    public static /* synthetic */ AdvanceSetting copy$default(AdvanceSetting advanceSetting, Light light, LightFrequencyCapability lightFrequencyCapability, RecordAudioInfo recordAudioInfo, UpnpInfo upnpInfo, AccountInfo accountInfo, VideoCapability videoCapability, VideoQuality videoQuality, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            light = advanceSetting.light;
        }
        if ((i11 & 2) != 0) {
            lightFrequencyCapability = advanceSetting.lightFrequencyCapability;
        }
        LightFrequencyCapability lightFrequencyCapability2 = lightFrequencyCapability;
        if ((i11 & 4) != 0) {
            recordAudioInfo = advanceSetting.recordAudioInfo;
        }
        RecordAudioInfo recordAudioInfo2 = recordAudioInfo;
        if ((i11 & 8) != 0) {
            upnpInfo = advanceSetting.upnpInfo;
        }
        UpnpInfo upnpInfo2 = upnpInfo;
        if ((i11 & 16) != 0) {
            accountInfo = advanceSetting.accountInfo;
        }
        AccountInfo accountInfo2 = accountInfo;
        if ((i11 & 32) != 0) {
            videoCapability = advanceSetting.mainVideoCapability;
        }
        VideoCapability videoCapability2 = videoCapability;
        if ((i11 & 64) != 0) {
            videoQuality = advanceSetting.mainVideoQuality;
        }
        return advanceSetting.copy(light, lightFrequencyCapability2, recordAudioInfo2, upnpInfo2, accountInfo2, videoCapability2, videoQuality);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Light getLight() {
        return this.light;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LightFrequencyCapability getLightFrequencyCapability() {
        return this.lightFrequencyCapability;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RecordAudioInfo getRecordAudioInfo() {
        return this.recordAudioInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UpnpInfo getUpnpInfo() {
        return this.upnpInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AccountInfo getAccountInfo() {
        return this.accountInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final VideoCapability getMainVideoCapability() {
        return this.mainVideoCapability;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final VideoQuality getMainVideoQuality() {
        return this.mainVideoQuality;
    }

    public final AdvanceSetting copy(Light light, LightFrequencyCapability lightFrequencyCapability, RecordAudioInfo recordAudioInfo, UpnpInfo upnpInfo, AccountInfo accountInfo, VideoCapability mainVideoCapability, VideoQuality mainVideoQuality) {
        return new AdvanceSetting(light, lightFrequencyCapability, recordAudioInfo, upnpInfo, accountInfo, mainVideoCapability, mainVideoQuality);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvanceSetting)) {
            return false;
        }
        AdvanceSetting advanceSetting = (AdvanceSetting) other;
        return j.c(this.light, advanceSetting.light) && j.c(this.lightFrequencyCapability, advanceSetting.lightFrequencyCapability) && j.c(this.recordAudioInfo, advanceSetting.recordAudioInfo) && j.c(this.upnpInfo, advanceSetting.upnpInfo) && j.c(this.accountInfo, advanceSetting.accountInfo) && j.c(this.mainVideoCapability, advanceSetting.mainVideoCapability) && j.c(this.mainVideoQuality, advanceSetting.mainVideoQuality);
    }

    public final AccountInfo getAccountInfo() {
        return this.accountInfo;
    }

    public final Light getLight() {
        return this.light;
    }

    public final LightFrequencyCapability getLightFrequencyCapability() {
        return this.lightFrequencyCapability;
    }

    public final VideoCapability getMainVideoCapability() {
        return this.mainVideoCapability;
    }

    public final VideoQuality getMainVideoQuality() {
        return this.mainVideoQuality;
    }

    public final RecordAudioInfo getRecordAudioInfo() {
        return this.recordAudioInfo;
    }

    public final UpnpInfo getUpnpInfo() {
        return this.upnpInfo;
    }

    public int hashCode() {
        Light light = this.light;
        int iHashCode = (light == null ? 0 : light.hashCode()) * 31;
        LightFrequencyCapability lightFrequencyCapability = this.lightFrequencyCapability;
        int iHashCode2 = (iHashCode + (lightFrequencyCapability == null ? 0 : lightFrequencyCapability.hashCode())) * 31;
        RecordAudioInfo recordAudioInfo = this.recordAudioInfo;
        int iHashCode3 = (iHashCode2 + (recordAudioInfo == null ? 0 : recordAudioInfo.hashCode())) * 31;
        UpnpInfo upnpInfo = this.upnpInfo;
        int iHashCode4 = (iHashCode3 + (upnpInfo == null ? 0 : upnpInfo.hashCode())) * 31;
        AccountInfo accountInfo = this.accountInfo;
        int iHashCode5 = (iHashCode4 + (accountInfo == null ? 0 : accountInfo.hashCode())) * 31;
        VideoCapability videoCapability = this.mainVideoCapability;
        int iHashCode6 = (iHashCode5 + (videoCapability == null ? 0 : videoCapability.hashCode())) * 31;
        VideoQuality videoQuality = this.mainVideoQuality;
        return iHashCode6 + (videoQuality != null ? videoQuality.hashCode() : 0);
    }

    public final void setAccountInfo(AccountInfo accountInfo) {
        this.accountInfo = accountInfo;
    }

    public final void setLight(Light light) {
        this.light = light;
    }

    public final void setLightFrequencyCapability(LightFrequencyCapability lightFrequencyCapability) {
        this.lightFrequencyCapability = lightFrequencyCapability;
    }

    public final void setMainVideoCapability(VideoCapability videoCapability) {
        this.mainVideoCapability = videoCapability;
    }

    public final void setMainVideoQuality(VideoQuality videoQuality) {
        this.mainVideoQuality = videoQuality;
    }

    public final void setRecordAudioInfo(RecordAudioInfo recordAudioInfo) {
        this.recordAudioInfo = recordAudioInfo;
    }

    public final void setUpnpInfo(UpnpInfo upnpInfo) {
        this.upnpInfo = upnpInfo;
    }

    public String toString() {
        return "AdvanceSetting(light=" + this.light + ", lightFrequencyCapability=" + this.lightFrequencyCapability + ", recordAudioInfo=" + this.recordAudioInfo + ", upnpInfo=" + this.upnpInfo + ", accountInfo=" + this.accountInfo + ", mainVideoCapability=" + this.mainVideoCapability + ", mainVideoQuality=" + this.mainVideoQuality + ')';
    }
}
