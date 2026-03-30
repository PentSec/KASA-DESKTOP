package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001R \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR \u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006&"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/QuickRespCapability;", "", "()V", "usrDefAudioSupport", "", "startFileID", "audioType", "usrDefAudioMaxNum", "readAudioOnlyNumber", "usrDefAudioDurationInSecond", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAudioType", "()Ljava/lang/String;", "setAudioType", "(Ljava/lang/String;)V", "getReadAudioOnlyNumber", "setReadAudioOnlyNumber", "getStartFileID", "setStartFileID", "getUsrDefAudioDurationInSecond", "setUsrDefAudioDurationInSecond", "getUsrDefAudioMaxNum", "setUsrDefAudioMaxNum", "getUsrDefAudioSupport", "setUsrDefAudioSupport", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class QuickRespCapability {

    @z3.c("audio_type")
    private String audioType;

    @z3.c("read_only_audio_max_num")
    private String readAudioOnlyNumber;

    @z3.c("start_file_id")
    private String startFileID;

    @z3.c("usr_def_audio_max_duration")
    private String usrDefAudioDurationInSecond;

    @z3.c("usr_def_audio_max_num")
    private String usrDefAudioMaxNum;

    @z3.c("usr_def_audio_support")
    private String usrDefAudioSupport;

    public QuickRespCapability(String str, String str2, String str3, String str4, String str5, String str6) {
        this.usrDefAudioSupport = str;
        this.startFileID = str2;
        this.audioType = str3;
        this.usrDefAudioMaxNum = str4;
        this.readAudioOnlyNumber = str5;
        this.usrDefAudioDurationInSecond = str6;
    }

    public static /* synthetic */ QuickRespCapability copy$default(QuickRespCapability quickRespCapability, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = quickRespCapability.usrDefAudioSupport;
        }
        if ((i11 & 2) != 0) {
            str2 = quickRespCapability.startFileID;
        }
        String str7 = str2;
        if ((i11 & 4) != 0) {
            str3 = quickRespCapability.audioType;
        }
        String str8 = str3;
        if ((i11 & 8) != 0) {
            str4 = quickRespCapability.usrDefAudioMaxNum;
        }
        String str9 = str4;
        if ((i11 & 16) != 0) {
            str5 = quickRespCapability.readAudioOnlyNumber;
        }
        String str10 = str5;
        if ((i11 & 32) != 0) {
            str6 = quickRespCapability.usrDefAudioDurationInSecond;
        }
        return quickRespCapability.copy(str, str7, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUsrDefAudioSupport() {
        return this.usrDefAudioSupport;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartFileID() {
        return this.startFileID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAudioType() {
        return this.audioType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUsrDefAudioMaxNum() {
        return this.usrDefAudioMaxNum;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReadAudioOnlyNumber() {
        return this.readAudioOnlyNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUsrDefAudioDurationInSecond() {
        return this.usrDefAudioDurationInSecond;
    }

    public final QuickRespCapability copy(String usrDefAudioSupport, String startFileID, String audioType, String usrDefAudioMaxNum, String readAudioOnlyNumber, String usrDefAudioDurationInSecond) {
        return new QuickRespCapability(usrDefAudioSupport, startFileID, audioType, usrDefAudioMaxNum, readAudioOnlyNumber, usrDefAudioDurationInSecond);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickRespCapability)) {
            return false;
        }
        QuickRespCapability quickRespCapability = (QuickRespCapability) other;
        return j.c(this.usrDefAudioSupport, quickRespCapability.usrDefAudioSupport) && j.c(this.startFileID, quickRespCapability.startFileID) && j.c(this.audioType, quickRespCapability.audioType) && j.c(this.usrDefAudioMaxNum, quickRespCapability.usrDefAudioMaxNum) && j.c(this.readAudioOnlyNumber, quickRespCapability.readAudioOnlyNumber) && j.c(this.usrDefAudioDurationInSecond, quickRespCapability.usrDefAudioDurationInSecond);
    }

    public final String getAudioType() {
        return this.audioType;
    }

    public final String getReadAudioOnlyNumber() {
        return this.readAudioOnlyNumber;
    }

    public final String getStartFileID() {
        return this.startFileID;
    }

    public final String getUsrDefAudioDurationInSecond() {
        return this.usrDefAudioDurationInSecond;
    }

    public final String getUsrDefAudioMaxNum() {
        return this.usrDefAudioMaxNum;
    }

    public final String getUsrDefAudioSupport() {
        return this.usrDefAudioSupport;
    }

    public int hashCode() {
        String str = this.usrDefAudioSupport;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.startFileID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.audioType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.usrDefAudioMaxNum;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.readAudioOnlyNumber;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.usrDefAudioDurationInSecond;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setAudioType(String str) {
        this.audioType = str;
    }

    public final void setReadAudioOnlyNumber(String str) {
        this.readAudioOnlyNumber = str;
    }

    public final void setStartFileID(String str) {
        this.startFileID = str;
    }

    public final void setUsrDefAudioDurationInSecond(String str) {
        this.usrDefAudioDurationInSecond = str;
    }

    public final void setUsrDefAudioMaxNum(String str) {
        this.usrDefAudioMaxNum = str;
    }

    public final void setUsrDefAudioSupport(String str) {
        this.usrDefAudioSupport = str;
    }

    public String toString() {
        return "QuickRespCapability(usrDefAudioSupport=" + this.usrDefAudioSupport + ", startFileID=" + this.startFileID + ", audioType=" + this.audioType + ", usrDefAudioMaxNum=" + this.usrDefAudioMaxNum + ", readAudioOnlyNumber=" + this.readAudioOnlyNumber + ", usrDefAudioDurationInSecond=" + this.usrDefAudioDurationInSecond + ')';
    }

    public QuickRespCapability() {
        this(null, null, null, null, null, null);
    }
}
