package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MsgAlarmConfigV2;", "", "chn1MsgAlarmInfo", "Lcom/tplink/libtapocameranetwork/model/Chn1MsgAlarmInfo;", "capability", "Lcom/tplink/libtapocameranetwork/model/AlarmCapability;", "usrDefAudioFiles", "", "Lcom/tplink/libtapocameranetwork/model/UsrDefAudioFile;", "(Lcom/tplink/libtapocameranetwork/model/Chn1MsgAlarmInfo;Lcom/tplink/libtapocameranetwork/model/AlarmCapability;Ljava/util/List;)V", "getCapability", "()Lcom/tplink/libtapocameranetwork/model/AlarmCapability;", "getChn1MsgAlarmInfo", "()Lcom/tplink/libtapocameranetwork/model/Chn1MsgAlarmInfo;", "getUsrDefAudioFiles", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MsgAlarmConfigV2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("capability")
    private final AlarmCapability capability;

    @z3.c("chn1_msg_alarm_info")
    private final Chn1MsgAlarmInfo chn1MsgAlarmInfo;

    @z3.c(UriStreamType.USR_DEF_AUDIO)
    private final List<UsrDefAudioFile> usrDefAudioFiles;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MsgAlarmConfigV2$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/MsgAlarmConfigV2;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<MsgAlarmConfigV2> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ MsgAlarmConfigV2 fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public MsgAlarmConfigV2 fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            AlarmCapability alarmCapability = null;
            if (!j.c(response.getMethod(), Method.GET_ALERT_CONFIG.getValue())) {
                return null;
            }
            Chn1MsgAlarmInfo chn1MsgAlarmInfo = new Chn1MsgAlarmInfo("0", r.i(), "off", "0");
            List listExtractMapList = null;
            for (Wrapper<?> wrapper : response.getResult().getWrapperList()) {
                if (wrapper.getSection().contentEquals(Section.MSG_ALARM_INFO.getValue())) {
                    Object data = wrapper.getData();
                    j.f(data, "null cannot be cast to non-null type com.tplink.libtapocameranetwork.model.Chn1MsgAlarmInfo");
                    chn1MsgAlarmInfo = (Chn1MsgAlarmInfo) data;
                }
                if (wrapper.getSection().contentEquals(Section.ALARM_CAPABILITY.getValue())) {
                    alarmCapability = (AlarmCapability) wrapper.getData();
                }
                if (wrapper.getSection().contentEquals(Section.USR_DEF_AUDIO.getValue())) {
                    listExtractMapList = Model.extractMapList((List) wrapper.getData());
                }
            }
            return new MsgAlarmConfigV2(chn1MsgAlarmInfo, alarmCapability, listExtractMapList);
        }
    }

    public MsgAlarmConfigV2(Chn1MsgAlarmInfo chn1MsgAlarmInfo, AlarmCapability alarmCapability, List<UsrDefAudioFile> list) {
        this.chn1MsgAlarmInfo = chn1MsgAlarmInfo;
        this.capability = alarmCapability;
        this.usrDefAudioFiles = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MsgAlarmConfigV2 copy$default(MsgAlarmConfigV2 msgAlarmConfigV2, Chn1MsgAlarmInfo chn1MsgAlarmInfo, AlarmCapability alarmCapability, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            chn1MsgAlarmInfo = msgAlarmConfigV2.chn1MsgAlarmInfo;
        }
        if ((i11 & 2) != 0) {
            alarmCapability = msgAlarmConfigV2.capability;
        }
        if ((i11 & 4) != 0) {
            list = msgAlarmConfigV2.usrDefAudioFiles;
        }
        return msgAlarmConfigV2.copy(chn1MsgAlarmInfo, alarmCapability, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Chn1MsgAlarmInfo getChn1MsgAlarmInfo() {
        return this.chn1MsgAlarmInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AlarmCapability getCapability() {
        return this.capability;
    }

    public final List<UsrDefAudioFile> component3() {
        return this.usrDefAudioFiles;
    }

    public final MsgAlarmConfigV2 copy(Chn1MsgAlarmInfo chn1MsgAlarmInfo, AlarmCapability capability, List<UsrDefAudioFile> usrDefAudioFiles) {
        return new MsgAlarmConfigV2(chn1MsgAlarmInfo, capability, usrDefAudioFiles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MsgAlarmConfigV2)) {
            return false;
        }
        MsgAlarmConfigV2 msgAlarmConfigV2 = (MsgAlarmConfigV2) other;
        return j.c(this.chn1MsgAlarmInfo, msgAlarmConfigV2.chn1MsgAlarmInfo) && j.c(this.capability, msgAlarmConfigV2.capability) && j.c(this.usrDefAudioFiles, msgAlarmConfigV2.usrDefAudioFiles);
    }

    public final AlarmCapability getCapability() {
        return this.capability;
    }

    public final Chn1MsgAlarmInfo getChn1MsgAlarmInfo() {
        return this.chn1MsgAlarmInfo;
    }

    public final List<UsrDefAudioFile> getUsrDefAudioFiles() {
        return this.usrDefAudioFiles;
    }

    public int hashCode() {
        Chn1MsgAlarmInfo chn1MsgAlarmInfo = this.chn1MsgAlarmInfo;
        int iHashCode = (chn1MsgAlarmInfo == null ? 0 : chn1MsgAlarmInfo.hashCode()) * 31;
        AlarmCapability alarmCapability = this.capability;
        int iHashCode2 = (iHashCode + (alarmCapability == null ? 0 : alarmCapability.hashCode())) * 31;
        List<UsrDefAudioFile> list = this.usrDefAudioFiles;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "MsgAlarmConfigV2(chn1MsgAlarmInfo=" + this.chn1MsgAlarmInfo + ", capability=" + this.capability + ", usrDefAudioFiles=" + this.usrDefAudioFiles + ')';
    }
}
