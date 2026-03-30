package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J=\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR \u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006%"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PanoramaInfo;", "", "number", "", "waitTime", "start", "", "end", "(IILjava/lang/String;Ljava/lang/String;)V", "tiltCenter", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnd", "()Ljava/lang/String;", "setEnd", "(Ljava/lang/String;)V", "getNumber", "()I", "setNumber", "(I)V", "getStart", "setStart", "getTiltCenter", "setTiltCenter", "getWaitTime", "setWaitTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PanoramaInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("position_end")
    private String end;
    private int number;

    @z3.c("position_start")
    private String start;

    @z3.c("position_tilt_center")
    private String tiltCenter;

    @z3.c("wait_time")
    private int waitTime;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PanoramaInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/PanoramaInfo;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<PanoramaInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ PanoramaInfo fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public PanoramaInfo fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            if (j.c(response.getMethod(), Method.GET_PANORAMA_VIEW.getValue())) {
                Iterator<Wrapper<?>> it = response.getResult().getWrapperList().iterator();
                if (it.hasNext()) {
                    return (PanoramaInfo) TypeDispatcher.INSTANCE.fromJson(String.valueOf(it.next().getData()), PanoramaInfo.class);
                }
            }
            return null;
        }
    }

    public PanoramaInfo(int i11, int i12, String start, String end, String str) {
        j.h(start, "start");
        j.h(end, "end");
        this.number = i11;
        this.waitTime = i12;
        this.start = start;
        this.end = end;
        this.tiltCenter = str;
    }

    public static /* synthetic */ PanoramaInfo copy$default(PanoramaInfo panoramaInfo, int i11, int i12, String str, String str2, String str3, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = panoramaInfo.number;
        }
        if ((i13 & 2) != 0) {
            i12 = panoramaInfo.waitTime;
        }
        int i14 = i12;
        if ((i13 & 4) != 0) {
            str = panoramaInfo.start;
        }
        String str4 = str;
        if ((i13 & 8) != 0) {
            str2 = panoramaInfo.end;
        }
        String str5 = str2;
        if ((i13 & 16) != 0) {
            str3 = panoramaInfo.tiltCenter;
        }
        return panoramaInfo.copy(i11, i14, str4, str5, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWaitTime() {
        return this.waitTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTiltCenter() {
        return this.tiltCenter;
    }

    public final PanoramaInfo copy(int number, int waitTime, String start, String end, String tiltCenter) {
        j.h(start, "start");
        j.h(end, "end");
        return new PanoramaInfo(number, waitTime, start, end, tiltCenter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PanoramaInfo)) {
            return false;
        }
        PanoramaInfo panoramaInfo = (PanoramaInfo) other;
        return this.number == panoramaInfo.number && this.waitTime == panoramaInfo.waitTime && j.c(this.start, panoramaInfo.start) && j.c(this.end, panoramaInfo.end) && j.c(this.tiltCenter, panoramaInfo.tiltCenter);
    }

    public final String getEnd() {
        return this.end;
    }

    public final int getNumber() {
        return this.number;
    }

    public final String getStart() {
        return this.start;
    }

    public final String getTiltCenter() {
        return this.tiltCenter;
    }

    public final int getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.number) * 31) + Integer.hashCode(this.waitTime)) * 31) + this.start.hashCode()) * 31) + this.end.hashCode()) * 31;
        String str = this.tiltCenter;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setEnd(String str) {
        j.h(str, "<set-?>");
        this.end = str;
    }

    public final void setNumber(int i11) {
        this.number = i11;
    }

    public final void setStart(String str) {
        j.h(str, "<set-?>");
        this.start = str;
    }

    public final void setTiltCenter(String str) {
        this.tiltCenter = str;
    }

    public final void setWaitTime(int i11) {
        this.waitTime = i11;
    }

    public String toString() {
        return "PanoramaInfo(number=" + this.number + ", waitTime=" + this.waitTime + ", start=" + this.start + ", end=" + this.end + ", tiltCenter=" + this.tiltCenter + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanoramaInfo(int i11, int i12, String start, String end) {
        this(i11, i12, start, end, null);
        j.h(start, "start");
        j.h(end, "end");
    }
}
