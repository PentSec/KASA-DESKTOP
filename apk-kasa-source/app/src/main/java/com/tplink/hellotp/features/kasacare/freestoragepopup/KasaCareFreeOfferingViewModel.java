package com.tplink.hellotp.features.kasacare.freestoragepopup;

import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.hellotp.features.kasacare.freestoragepopup.d, reason: from toString */
/* JADX INFO: compiled from: KasaCareFreeOfferingViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\r\u001a\u00020\t\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/freestoragepopup/d;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplinkra/iot/devices/DeviceContext;", "a", "Lcom/tplinkra/iot/devices/DeviceContext;", "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "Lcom/tplink/hellotp/data/kasacare/model/KasaCareFeature;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "freeFeatures", "", "Ljava/lang/Long;", "()Ljava/lang/Long;", "expiresOn", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/util/List;Ljava/lang/Long;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class KasaCareFreeOfferingViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KasaCareFeature> freeFeatures;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Long expiresOn;

    /* JADX WARN: Multi-variable type inference failed */
    public KasaCareFreeOfferingViewModel(DeviceContext deviceContext, List<? extends KasaCareFeature> freeFeatures, Long l11) {
        j.h(deviceContext, "deviceContext");
        j.h(freeFeatures, "freeFeatures");
        this.deviceContext = deviceContext;
        this.freeFeatures = freeFeatures;
        this.expiresOn = l11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getExpiresOn() {
        return this.expiresOn;
    }

    public final List<KasaCareFeature> c() {
        return this.freeFeatures;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KasaCareFreeOfferingViewModel)) {
            return false;
        }
        KasaCareFreeOfferingViewModel kasaCareFreeOfferingViewModel = (KasaCareFreeOfferingViewModel) other;
        return j.c(this.deviceContext, kasaCareFreeOfferingViewModel.deviceContext) && j.c(this.freeFeatures, kasaCareFreeOfferingViewModel.freeFeatures) && j.c(this.expiresOn, kasaCareFreeOfferingViewModel.expiresOn);
    }

    public int hashCode() {
        int iHashCode = ((this.deviceContext.hashCode() * 31) + this.freeFeatures.hashCode()) * 31;
        Long l11 = this.expiresOn;
        return iHashCode + (l11 == null ? 0 : l11.hashCode());
    }

    public String toString() {
        return "KasaCareFreeOfferingViewModel(deviceContext=" + this.deviceContext + ", freeFeatures=" + this.freeFeatures + ", expiresOn=" + this.expiresOn + ')';
    }
}
