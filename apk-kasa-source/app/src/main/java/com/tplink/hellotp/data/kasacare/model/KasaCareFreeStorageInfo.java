package com.tplink.hellotp.data.kasacare.model;

import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaCareFreeStorageInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000bJ>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0002\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/model/KasaCareFreeStorageInfo;", "", "isSupported", "", "freeOfferingLengthInDays", "", "freeOfferingEnforcedOn", "", "freeOfferingEndsOn", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)V", "getFreeOfferingEndsOn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFreeOfferingEnforcedOn", "getFreeOfferingLengthInDays", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)Lcom/tplink/hellotp/data/kasacare/model/KasaCareFreeStorageInfo;", "equals", "other", "hashCode", "toString", "", "Companion", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class KasaCareFreeStorageInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long freeOfferingEndsOn;
    private final Long freeOfferingEnforcedOn;
    private final Integer freeOfferingLengthInDays;
    private final Boolean isSupported;

    /* JADX INFO: compiled from: KasaCareFreeStorageInfo.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/model/KasaCareFreeStorageInfo$Companion;", "", "()V", "convert", "Lcom/tplink/hellotp/data/kasacare/model/KasaCareFreeStorageInfo;", "isFreeCloudStorageSupportedResponse", "Lcom/tplinkra/camera/impl/IsFreeCloudStorageSupportedResponse;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final KasaCareFreeStorageInfo convert(IsFreeCloudStorageSupportedResponse isFreeCloudStorageSupportedResponse) {
            if (isFreeCloudStorageSupportedResponse == null) {
                return null;
            }
            Boolean supported = isFreeCloudStorageSupportedResponse.getSupported();
            Integer freeOfferingLengthInDays = isFreeCloudStorageSupportedResponse.getFreeOfferingLengthInDays();
            Date freeOfferingEnforcedOn = isFreeCloudStorageSupportedResponse.getFreeOfferingEnforcedOn();
            Long lValueOf = freeOfferingEnforcedOn != null ? Long.valueOf(freeOfferingEnforcedOn.getTime()) : null;
            Date freeOfferingEndsOn = isFreeCloudStorageSupportedResponse.getFreeOfferingEndsOn();
            return new KasaCareFreeStorageInfo(supported, freeOfferingLengthInDays, lValueOf, freeOfferingEndsOn != null ? Long.valueOf(freeOfferingEndsOn.getTime()) : null);
        }

        private Companion() {
        }
    }

    public KasaCareFreeStorageInfo(Boolean bool, Integer num, Long l11, Long l12) {
        this.isSupported = bool;
        this.freeOfferingLengthInDays = num;
        this.freeOfferingEnforcedOn = l11;
        this.freeOfferingEndsOn = l12;
    }

    public static /* synthetic */ KasaCareFreeStorageInfo copy$default(KasaCareFreeStorageInfo kasaCareFreeStorageInfo, Boolean bool, Integer num, Long l11, Long l12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = kasaCareFreeStorageInfo.isSupported;
        }
        if ((i11 & 2) != 0) {
            num = kasaCareFreeStorageInfo.freeOfferingLengthInDays;
        }
        if ((i11 & 4) != 0) {
            l11 = kasaCareFreeStorageInfo.freeOfferingEnforcedOn;
        }
        if ((i11 & 8) != 0) {
            l12 = kasaCareFreeStorageInfo.freeOfferingEndsOn;
        }
        return kasaCareFreeStorageInfo.copy(bool, num, l11, l12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsSupported() {
        return this.isSupported;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getFreeOfferingLengthInDays() {
        return this.freeOfferingLengthInDays;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getFreeOfferingEnforcedOn() {
        return this.freeOfferingEnforcedOn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getFreeOfferingEndsOn() {
        return this.freeOfferingEndsOn;
    }

    public final KasaCareFreeStorageInfo copy(Boolean isSupported, Integer freeOfferingLengthInDays, Long freeOfferingEnforcedOn, Long freeOfferingEndsOn) {
        return new KasaCareFreeStorageInfo(isSupported, freeOfferingLengthInDays, freeOfferingEnforcedOn, freeOfferingEndsOn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KasaCareFreeStorageInfo)) {
            return false;
        }
        KasaCareFreeStorageInfo kasaCareFreeStorageInfo = (KasaCareFreeStorageInfo) other;
        return j.c(this.isSupported, kasaCareFreeStorageInfo.isSupported) && j.c(this.freeOfferingLengthInDays, kasaCareFreeStorageInfo.freeOfferingLengthInDays) && j.c(this.freeOfferingEnforcedOn, kasaCareFreeStorageInfo.freeOfferingEnforcedOn) && j.c(this.freeOfferingEndsOn, kasaCareFreeStorageInfo.freeOfferingEndsOn);
    }

    public final Long getFreeOfferingEndsOn() {
        return this.freeOfferingEndsOn;
    }

    public final Long getFreeOfferingEnforcedOn() {
        return this.freeOfferingEnforcedOn;
    }

    public final Integer getFreeOfferingLengthInDays() {
        return this.freeOfferingLengthInDays;
    }

    public int hashCode() {
        Boolean bool = this.isSupported;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.freeOfferingLengthInDays;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l11 = this.freeOfferingEnforcedOn;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.freeOfferingEndsOn;
        return iHashCode3 + (l12 != null ? l12.hashCode() : 0);
    }

    public final Boolean isSupported() {
        return this.isSupported;
    }

    public String toString() {
        return "KasaCareFreeStorageInfo(isSupported=" + this.isSupported + ", freeOfferingLengthInDays=" + this.freeOfferingLengthInDays + ", freeOfferingEnforcedOn=" + this.freeOfferingEnforcedOn + ", freeOfferingEndsOn=" + this.freeOfferingEndsOn + ')';
    }
}
