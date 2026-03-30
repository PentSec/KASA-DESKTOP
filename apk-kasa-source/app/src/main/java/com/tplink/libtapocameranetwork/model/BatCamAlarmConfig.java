package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.events.EventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0017JZ\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\nHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u000fR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000f¨\u0006,"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "modes", "", "sirenType", "lightType", "sirenVolume", "sirenDuration", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getEnabled", "()Ljava/lang/String;", "setEnabled", "(Ljava/lang/String;)V", "getLightType", "setLightType", "getModes", "()Ljava/util/List;", "setModes", "(Ljava/util/List;)V", "getSirenDuration", "()Ljava/lang/Integer;", "setSirenDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSirenType", "setSirenType", "getSirenVolume", "setSirenVolume", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BatCamAlarmConfig {
    private String enabled;

    @z3.c("light_type")
    private String lightType;

    @z3.c("alarm_mode")
    private List<String> modes;

    @z3.c("siren_duration")
    private Integer sirenDuration;

    @z3.c("siren_type")
    private String sirenType;

    @z3.c("siren_volume")
    private String sirenVolume;

    public BatCamAlarmConfig(String enabled, List<String> list, String str, String str2, String str3, Integer num) {
        j.h(enabled, "enabled");
        this.enabled = enabled;
        this.modes = list;
        this.sirenType = str;
        this.lightType = str2;
        this.sirenVolume = str3;
        this.sirenDuration = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BatCamAlarmConfig copy$default(BatCamAlarmConfig batCamAlarmConfig, String str, List list, String str2, String str3, String str4, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = batCamAlarmConfig.enabled;
        }
        if ((i11 & 2) != 0) {
            list = batCamAlarmConfig.modes;
        }
        List list2 = list;
        if ((i11 & 4) != 0) {
            str2 = batCamAlarmConfig.sirenType;
        }
        String str5 = str2;
        if ((i11 & 8) != 0) {
            str3 = batCamAlarmConfig.lightType;
        }
        String str6 = str3;
        if ((i11 & 16) != 0) {
            str4 = batCamAlarmConfig.sirenVolume;
        }
        String str7 = str4;
        if ((i11 & 32) != 0) {
            num = batCamAlarmConfig.sirenDuration;
        }
        return batCamAlarmConfig.copy(str, list2, str5, str6, str7, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    public final List<String> component2() {
        return this.modes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSirenType() {
        return this.sirenType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLightType() {
        return this.lightType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSirenVolume() {
        return this.sirenVolume;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getSirenDuration() {
        return this.sirenDuration;
    }

    public final BatCamAlarmConfig copy(String enabled, List<String> modes, String sirenType, String lightType, String sirenVolume, Integer sirenDuration) {
        j.h(enabled, "enabled");
        return new BatCamAlarmConfig(enabled, modes, sirenType, lightType, sirenVolume, sirenDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatCamAlarmConfig)) {
            return false;
        }
        BatCamAlarmConfig batCamAlarmConfig = (BatCamAlarmConfig) other;
        return j.c(this.enabled, batCamAlarmConfig.enabled) && j.c(this.modes, batCamAlarmConfig.modes) && j.c(this.sirenType, batCamAlarmConfig.sirenType) && j.c(this.lightType, batCamAlarmConfig.lightType) && j.c(this.sirenVolume, batCamAlarmConfig.sirenVolume) && j.c(this.sirenDuration, batCamAlarmConfig.sirenDuration);
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getLightType() {
        return this.lightType;
    }

    public final List<String> getModes() {
        return this.modes;
    }

    public final Integer getSirenDuration() {
        return this.sirenDuration;
    }

    public final String getSirenType() {
        return this.sirenType;
    }

    public final String getSirenVolume() {
        return this.sirenVolume;
    }

    public int hashCode() {
        int iHashCode = this.enabled.hashCode() * 31;
        List<String> list = this.modes;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.sirenType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lightType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sirenVolume;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.sirenDuration;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final void setEnabled(String str) {
        j.h(str, "<set-?>");
        this.enabled = str;
    }

    public final void setLightType(String str) {
        this.lightType = str;
    }

    public final void setModes(List<String> list) {
        this.modes = list;
    }

    public final void setSirenDuration(Integer num) {
        this.sirenDuration = num;
    }

    public final void setSirenType(String str) {
        this.sirenType = str;
    }

    public final void setSirenVolume(String str) {
        this.sirenVolume = str;
    }

    public String toString() {
        return "BatCamAlarmConfig(enabled=" + this.enabled + ", modes=" + this.modes + ", sirenType=" + this.sirenType + ", lightType=" + this.lightType + ", sirenVolume=" + this.sirenVolume + ", sirenDuration=" + this.sirenDuration + ')';
    }
}
