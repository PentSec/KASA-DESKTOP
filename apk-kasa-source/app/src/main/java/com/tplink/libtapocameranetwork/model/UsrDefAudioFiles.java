package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/UsrDefAudioFiles;", "", "usrDefAudio", "", "Lcom/tplink/libtapocameranetwork/model/UsrDefAudioFile;", "(Ljava/util/List;)V", "getUsrDefAudio", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class UsrDefAudioFiles {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c(UriStreamType.USR_DEF_AUDIO)
    private final List<UsrDefAudioFile> usrDefAudio;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/UsrDefAudioFiles$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/UsrDefAudioFiles;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<UsrDefAudioFiles> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ UsrDefAudioFiles fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public UsrDefAudioFiles fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            List listExtractMapList = null;
            if (!j.c(response.getMethod(), Method.GET_ALERT_CONFIG.getValue())) {
                return null;
            }
            for (Wrapper<?> wrapper : response.getResult().getWrapperList()) {
                if (wrapper.getSection().contentEquals(Section.USR_DEF_AUDIO.getValue())) {
                    listExtractMapList = Model.extractMapList((List) wrapper.getData());
                }
            }
            return new UsrDefAudioFiles(listExtractMapList);
        }
    }

    public UsrDefAudioFiles(List<UsrDefAudioFile> list) {
        this.usrDefAudio = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UsrDefAudioFiles copy$default(UsrDefAudioFiles usrDefAudioFiles, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = usrDefAudioFiles.usrDefAudio;
        }
        return usrDefAudioFiles.copy(list);
    }

    public final List<UsrDefAudioFile> component1() {
        return this.usrDefAudio;
    }

    public final UsrDefAudioFiles copy(List<UsrDefAudioFile> usrDefAudio) {
        return new UsrDefAudioFiles(usrDefAudio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UsrDefAudioFiles) && j.c(this.usrDefAudio, ((UsrDefAudioFiles) other).usrDefAudio);
    }

    public final List<UsrDefAudioFile> getUsrDefAudio() {
        return this.usrDefAudio;
    }

    public int hashCode() {
        List<UsrDefAudioFile> list = this.usrDefAudio;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "UsrDefAudioFiles(usrDefAudio=" + this.usrDefAudio + ')';
    }
}
