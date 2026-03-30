package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003JK\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/OsdConfig;", "", "logo", "Lcom/tplink/libtapocameranetwork/model/OsdElement;", "date", "week", "font", "Lcom/tplink/libtapocameranetwork/model/OsdFont;", "labels", "", "(Lcom/tplink/libtapocameranetwork/model/OsdElement;Lcom/tplink/libtapocameranetwork/model/OsdElement;Lcom/tplink/libtapocameranetwork/model/OsdElement;Lcom/tplink/libtapocameranetwork/model/OsdFont;Ljava/util/List;)V", "getDate", "()Lcom/tplink/libtapocameranetwork/model/OsdElement;", "getFont", "()Lcom/tplink/libtapocameranetwork/model/OsdFont;", "getLabels", "()Ljava/util/List;", "getLogo", "getWeek", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OsdConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final OsdElement date;
    private final OsdFont font;
    private final List<OsdElement> labels;
    private final OsdElement logo;
    private final OsdElement week;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/OsdConfig$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/OsdConfig;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<OsdConfig> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ OsdConfig fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public OsdConfig fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            if (!j.c(response.getMethod(), Method.GET_OSD.getValue())) {
                return null;
            }
            Wrappers result = response.getResult();
            Module module = Module.OSD;
            return new OsdConfig((OsdElement) Model.typeCast(result, module, Section.OSD_LOGO), (OsdElement) Model.typeCast(result, module, Section.OSD_DATE), (OsdElement) Model.typeCast(result, module, Section.OSD_WEEK), (OsdFont) Model.typeCast(result, module, Section.OSD_FONT), Model.toOsdList(result));
        }
    }

    public OsdConfig(OsdElement osdElement, OsdElement osdElement2, OsdElement osdElement3, OsdFont osdFont, List<OsdElement> list) {
        this.logo = osdElement;
        this.date = osdElement2;
        this.week = osdElement3;
        this.font = osdFont;
        this.labels = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OsdConfig copy$default(OsdConfig osdConfig, OsdElement osdElement, OsdElement osdElement2, OsdElement osdElement3, OsdFont osdFont, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            osdElement = osdConfig.logo;
        }
        if ((i11 & 2) != 0) {
            osdElement2 = osdConfig.date;
        }
        OsdElement osdElement4 = osdElement2;
        if ((i11 & 4) != 0) {
            osdElement3 = osdConfig.week;
        }
        OsdElement osdElement5 = osdElement3;
        if ((i11 & 8) != 0) {
            osdFont = osdConfig.font;
        }
        OsdFont osdFont2 = osdFont;
        if ((i11 & 16) != 0) {
            list = osdConfig.labels;
        }
        return osdConfig.copy(osdElement, osdElement4, osdElement5, osdFont2, list);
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
    public final OsdElement getWeek() {
        return this.week;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OsdFont getFont() {
        return this.font;
    }

    public final List<OsdElement> component5() {
        return this.labels;
    }

    public final OsdConfig copy(OsdElement logo, OsdElement date, OsdElement week, OsdFont font, List<OsdElement> labels) {
        return new OsdConfig(logo, date, week, font, labels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OsdConfig)) {
            return false;
        }
        OsdConfig osdConfig = (OsdConfig) other;
        return j.c(this.logo, osdConfig.logo) && j.c(this.date, osdConfig.date) && j.c(this.week, osdConfig.week) && j.c(this.font, osdConfig.font) && j.c(this.labels, osdConfig.labels);
    }

    public final OsdElement getDate() {
        return this.date;
    }

    public final OsdFont getFont() {
        return this.font;
    }

    public final List<OsdElement> getLabels() {
        return this.labels;
    }

    public final OsdElement getLogo() {
        return this.logo;
    }

    public final OsdElement getWeek() {
        return this.week;
    }

    public int hashCode() {
        OsdElement osdElement = this.logo;
        int iHashCode = (osdElement == null ? 0 : osdElement.hashCode()) * 31;
        OsdElement osdElement2 = this.date;
        int iHashCode2 = (iHashCode + (osdElement2 == null ? 0 : osdElement2.hashCode())) * 31;
        OsdElement osdElement3 = this.week;
        int iHashCode3 = (iHashCode2 + (osdElement3 == null ? 0 : osdElement3.hashCode())) * 31;
        OsdFont osdFont = this.font;
        int iHashCode4 = (iHashCode3 + (osdFont == null ? 0 : osdFont.hashCode())) * 31;
        List<OsdElement> list = this.labels;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "OsdConfig(logo=" + this.logo + ", date=" + this.date + ", week=" + this.week + ", font=" + this.font + ", labels=" + this.labels + ')';
    }
}
