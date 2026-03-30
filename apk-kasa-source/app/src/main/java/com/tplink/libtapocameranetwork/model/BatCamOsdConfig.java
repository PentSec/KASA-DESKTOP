package com.tplink.libtapocameranetwork.model;

import com.google.firebase.messaging.Constants;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatCamOsdConfig;", "", "logo", "Lcom/tplink/libtapocameranetwork/model/OsdElement;", "date", Constants.ScionAnalytics.PARAM_LABEL, "(Lcom/tplink/libtapocameranetwork/model/OsdElement;Lcom/tplink/libtapocameranetwork/model/OsdElement;Lcom/tplink/libtapocameranetwork/model/OsdElement;)V", "getDate", "()Lcom/tplink/libtapocameranetwork/model/OsdElement;", "getLabel", "getLogo", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BatCamOsdConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final OsdElement date;
    private final OsdElement label;
    private final OsdElement logo;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatCamOsdConfig$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/BatCamOsdConfig;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<BatCamOsdConfig> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ BatCamOsdConfig fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public BatCamOsdConfig fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            if (!j.c(response.getMethod(), Method.GET_OSD.getValue())) {
                return null;
            }
            Wrappers result = response.getResult();
            Module module = Module.OSD;
            return new BatCamOsdConfig((OsdElement) Model.typeCast(result, module, Section.OSD_LOGO), (OsdElement) Model.typeCast(result, module, Section.OSD_DATE), (OsdElement) Model.typeCast(result, module, Section.OSD_LABEL));
        }
    }

    public BatCamOsdConfig(OsdElement osdElement, OsdElement osdElement2, OsdElement osdElement3) {
        this.logo = osdElement;
        this.date = osdElement2;
        this.label = osdElement3;
    }

    public static /* synthetic */ BatCamOsdConfig copy$default(BatCamOsdConfig batCamOsdConfig, OsdElement osdElement, OsdElement osdElement2, OsdElement osdElement3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            osdElement = batCamOsdConfig.logo;
        }
        if ((i11 & 2) != 0) {
            osdElement2 = batCamOsdConfig.date;
        }
        if ((i11 & 4) != 0) {
            osdElement3 = batCamOsdConfig.label;
        }
        return batCamOsdConfig.copy(osdElement, osdElement2, osdElement3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OsdElement getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OsdElement getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OsdElement getLabel() {
        return this.label;
    }

    public final BatCamOsdConfig copy(OsdElement logo, OsdElement date, OsdElement label) {
        return new BatCamOsdConfig(logo, date, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatCamOsdConfig)) {
            return false;
        }
        BatCamOsdConfig batCamOsdConfig = (BatCamOsdConfig) other;
        return j.c(this.logo, batCamOsdConfig.logo) && j.c(this.date, batCamOsdConfig.date) && j.c(this.label, batCamOsdConfig.label);
    }

    public final OsdElement getDate() {
        return this.date;
    }

    public final OsdElement getLabel() {
        return this.label;
    }

    public final OsdElement getLogo() {
        return this.logo;
    }

    public int hashCode() {
        OsdElement osdElement = this.logo;
        int iHashCode = (osdElement == null ? 0 : osdElement.hashCode()) * 31;
        OsdElement osdElement2 = this.date;
        int iHashCode2 = (iHashCode + (osdElement2 == null ? 0 : osdElement2.hashCode())) * 31;
        OsdElement osdElement3 = this.label;
        return iHashCode2 + (osdElement3 != null ? osdElement3.hashCode() : 0);
    }

    public String toString() {
        return "BatCamOsdConfig(logo=" + this.logo + ", date=" + this.date + ", label=" + this.label + ')';
    }
}
