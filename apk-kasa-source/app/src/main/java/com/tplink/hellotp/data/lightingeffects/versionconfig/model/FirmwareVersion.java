package com.tplink.hellotp.data.lightingeffects.versionconfig.model;

import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightingEffectsVersionConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/versionconfig/model/FirmwareVersion;", "", LocalDBAbstractLightingEffect.VERSION, "", "effectVersion", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getEffectVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVersion", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/hellotp/data/lightingeffects/versionconfig/model/FirmwareVersion;", "equals", "", "other", "hashCode", "toString", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class FirmwareVersion {
    private final Integer effectVersion;
    private final String version;

    public FirmwareVersion(String str, Integer num) {
        this.version = str;
        this.effectVersion = num;
    }

    public static /* synthetic */ FirmwareVersion copy$default(FirmwareVersion firmwareVersion, String str, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = firmwareVersion.version;
        }
        if ((i11 & 2) != 0) {
            num = firmwareVersion.effectVersion;
        }
        return firmwareVersion.copy(str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getEffectVersion() {
        return this.effectVersion;
    }

    public final FirmwareVersion copy(String version, Integer effectVersion) {
        return new FirmwareVersion(version, effectVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirmwareVersion)) {
            return false;
        }
        FirmwareVersion firmwareVersion = (FirmwareVersion) other;
        return j.c(this.version, firmwareVersion.version) && j.c(this.effectVersion, firmwareVersion.effectVersion);
    }

    public final Integer getEffectVersion() {
        return this.effectVersion;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.version;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.effectVersion;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "FirmwareVersion(version=" + this.version + ", effectVersion=" + this.effectVersion + ')';
    }
}
