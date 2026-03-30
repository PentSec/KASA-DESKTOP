package com.tplink.libtapocameranetwork.model;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u009f\u0001\u0010\"\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010&\u001a\u00020'J\t\u0010(\u001a\u00020)HÖ\u0001J\u0006\u0010*\u001a\u00020$J\u0006\u0010+\u001a\u00020$J\t\u0010,\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006-"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/VideoCapability;", "", "encodeTypes", "", "", "frameRates", "bitrates", "bitrateTypes", "resolutions", "qualitys", "changeFpsSupport", "minorStreamSupport", "hdrs", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getBitrateTypes", "()Ljava/util/List;", "getBitrates", "getChangeFpsSupport", "()Ljava/lang/String;", "getEncodeTypes", "getFrameRates", "getHdrs", "getMinorStreamSupport", "getQualitys", "getResolutions", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getVideoRatio", "Lcom/tplink/libtapocameranetwork/model/VideoRatio;", "hashCode", "", "isSupportChangeFrameRate", "isSupportMinorStreamSwitch", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VideoCapability {

    @z3.c("bitrate_types")
    private final List<String> bitrateTypes;
    private final List<String> bitrates;

    @z3.c("change_fps_support")
    private final String changeFpsSupport;

    @z3.c("encode_types")
    private final List<String> encodeTypes;

    @z3.c("frame_rates")
    private final List<String> frameRates;
    private final List<String> hdrs;

    @z3.c("minor_stream_support")
    private final String minorStreamSupport;
    private final List<String> qualitys;
    private final List<String> resolutions;

    public VideoCapability(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, String str, String str2, List<String> list7) {
        this.encodeTypes = list;
        this.frameRates = list2;
        this.bitrates = list3;
        this.bitrateTypes = list4;
        this.resolutions = list5;
        this.qualitys = list6;
        this.changeFpsSupport = str;
        this.minorStreamSupport = str2;
        this.hdrs = list7;
    }

    public final List<String> component1() {
        return this.encodeTypes;
    }

    public final List<String> component2() {
        return this.frameRates;
    }

    public final List<String> component3() {
        return this.bitrates;
    }

    public final List<String> component4() {
        return this.bitrateTypes;
    }

    public final List<String> component5() {
        return this.resolutions;
    }

    public final List<String> component6() {
        return this.qualitys;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getChangeFpsSupport() {
        return this.changeFpsSupport;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMinorStreamSupport() {
        return this.minorStreamSupport;
    }

    public final List<String> component9() {
        return this.hdrs;
    }

    public final VideoCapability copy(List<String> encodeTypes, List<String> frameRates, List<String> bitrates, List<String> bitrateTypes, List<String> resolutions, List<String> qualitys, String changeFpsSupport, String minorStreamSupport, List<String> hdrs) {
        return new VideoCapability(encodeTypes, frameRates, bitrates, bitrateTypes, resolutions, qualitys, changeFpsSupport, minorStreamSupport, hdrs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoCapability)) {
            return false;
        }
        VideoCapability videoCapability = (VideoCapability) other;
        return j.c(this.encodeTypes, videoCapability.encodeTypes) && j.c(this.frameRates, videoCapability.frameRates) && j.c(this.bitrates, videoCapability.bitrates) && j.c(this.bitrateTypes, videoCapability.bitrateTypes) && j.c(this.resolutions, videoCapability.resolutions) && j.c(this.qualitys, videoCapability.qualitys) && j.c(this.changeFpsSupport, videoCapability.changeFpsSupport) && j.c(this.minorStreamSupport, videoCapability.minorStreamSupport) && j.c(this.hdrs, videoCapability.hdrs);
    }

    public final List<String> getBitrateTypes() {
        return this.bitrateTypes;
    }

    public final List<String> getBitrates() {
        return this.bitrates;
    }

    public final String getChangeFpsSupport() {
        return this.changeFpsSupport;
    }

    public final List<String> getEncodeTypes() {
        return this.encodeTypes;
    }

    public final List<String> getFrameRates() {
        return this.frameRates;
    }

    public final List<String> getHdrs() {
        return this.hdrs;
    }

    public final String getMinorStreamSupport() {
        return this.minorStreamSupport;
    }

    public final List<String> getQualitys() {
        return this.qualitys;
    }

    public final List<String> getResolutions() {
        return this.resolutions;
    }

    public final VideoRatio getVideoRatio() {
        List<String> list = this.resolutions;
        if (list == null || list.isEmpty()) {
            return VideoRatio.WIDTH_HEIGHT_16_9;
        }
        Iterator<String> it = this.resolutions.iterator();
        if (!it.hasNext()) {
            return VideoRatio.WIDTH_HEIGHT_16_9;
        }
        List listM0 = StringsKt__StringsKt.m0(it.next(), new String[]{"*"}, false, 0, 6, null);
        return Integer.parseInt((String) listM0.get(0)) / 4 == Integer.parseInt((String) listM0.get(1)) / 3 ? VideoRatio.WIDTH_HEIGHT_4_3 : VideoRatio.WIDTH_HEIGHT_16_9;
    }

    public int hashCode() {
        List<String> list = this.encodeTypes;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.frameRates;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.bitrates;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.bitrateTypes;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.resolutions;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.qualitys;
        int iHashCode6 = (iHashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31;
        String str = this.changeFpsSupport;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.minorStreamSupport;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list7 = this.hdrs;
        return iHashCode8 + (list7 != null ? list7.hashCode() : 0);
    }

    public final boolean isSupportChangeFrameRate() {
        return j.c("1", this.changeFpsSupport);
    }

    public final boolean isSupportMinorStreamSwitch() {
        return j.c("1", this.minorStreamSupport);
    }

    public String toString() {
        return "VideoCapability(encodeTypes=" + this.encodeTypes + ", frameRates=" + this.frameRates + ", bitrates=" + this.bitrates + ", bitrateTypes=" + this.bitrateTypes + ", resolutions=" + this.resolutions + ", qualitys=" + this.qualitys + ", changeFpsSupport=" + this.changeFpsSupport + ", minorStreamSupport=" + this.minorStreamSupport + ", hdrs=" + this.hdrs + ')';
    }
}
