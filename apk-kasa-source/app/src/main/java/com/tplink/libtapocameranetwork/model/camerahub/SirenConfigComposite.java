package com.tplink.libtapocameranetwork.model.camerahub;

import com.tplink.libtapocameranetwork.model.Method;
import com.tplink.libtapocameranetwork.model.Model;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse;
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraHubModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfigComposite;", "", "()V", "sirenConfig", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "sirenTypeList", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;", "(Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;)V", AbstractSiren.getSirenConfig, "()Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", AbstractSiren.setSirenConfig, "(Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;)V", "getSirenTypeList", "()Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;", "setSirenTypeList", "(Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SirenConfigComposite {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private SirenConfig sirenConfig;
    private SirenTypeList sirenTypeList;

    /* JADX INFO: compiled from: CameraHubModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfigComposite$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfigComposite;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<SirenConfigComposite> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public SirenConfigComposite fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            SirenConfigComposite sirenConfigComposite = new SirenConfigComposite();
            for (Response<Wrappers> response2 : response.getResponses()) {
                Wrappers result = response2.getResult();
                String method = response2.getMethod();
                if (j.c(method, Method.GET_SIREN_CONFIG.getValue())) {
                    sirenConfigComposite.setSirenConfig((SirenConfig) Model.typeCastJson(result, SirenConfig.class));
                } else if (j.c(method, Method.GET_SIREN_TYPE_LIST.getValue())) {
                    sirenConfigComposite.setSirenTypeList((SirenTypeList) Model.typeCastJson(result, SirenTypeList.class));
                }
            }
            return sirenConfigComposite;
        }
    }

    public SirenConfigComposite(SirenConfig sirenConfig, SirenTypeList sirenTypeList) {
        this.sirenConfig = sirenConfig;
        this.sirenTypeList = sirenTypeList;
    }

    public static /* synthetic */ SirenConfigComposite copy$default(SirenConfigComposite sirenConfigComposite, SirenConfig sirenConfig, SirenTypeList sirenTypeList, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            sirenConfig = sirenConfigComposite.sirenConfig;
        }
        if ((i11 & 2) != 0) {
            sirenTypeList = sirenConfigComposite.sirenTypeList;
        }
        return sirenConfigComposite.copy(sirenConfig, sirenTypeList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SirenConfig getSirenConfig() {
        return this.sirenConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SirenTypeList getSirenTypeList() {
        return this.sirenTypeList;
    }

    public final SirenConfigComposite copy(SirenConfig sirenConfig, SirenTypeList sirenTypeList) {
        return new SirenConfigComposite(sirenConfig, sirenTypeList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SirenConfigComposite)) {
            return false;
        }
        SirenConfigComposite sirenConfigComposite = (SirenConfigComposite) other;
        return j.c(this.sirenConfig, sirenConfigComposite.sirenConfig) && j.c(this.sirenTypeList, sirenConfigComposite.sirenTypeList);
    }

    public final SirenConfig getSirenConfig() {
        return this.sirenConfig;
    }

    public final SirenTypeList getSirenTypeList() {
        return this.sirenTypeList;
    }

    public int hashCode() {
        SirenConfig sirenConfig = this.sirenConfig;
        int iHashCode = (sirenConfig == null ? 0 : sirenConfig.hashCode()) * 31;
        SirenTypeList sirenTypeList = this.sirenTypeList;
        return iHashCode + (sirenTypeList != null ? sirenTypeList.hashCode() : 0);
    }

    public final void setSirenConfig(SirenConfig sirenConfig) {
        this.sirenConfig = sirenConfig;
    }

    public final void setSirenTypeList(SirenTypeList sirenTypeList) {
        this.sirenTypeList = sirenTypeList;
    }

    public String toString() {
        return "SirenConfigComposite(sirenConfig=" + this.sirenConfig + ", sirenTypeList=" + this.sirenTypeList + ')';
    }

    public SirenConfigComposite() {
        this(null, null);
    }
}
