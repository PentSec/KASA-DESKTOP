package com.tplink.hellotp.data.appsetting;

import androidx.annotation.Keep;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.tplink.hellotp.data.appsetting.AppSettingRegistry$Settings$KasaCareFreeOfferingPopup, reason: from toString */
/* JADX INFO: compiled from: AppSettingRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0004\u0010\u000e¨\u0006\u0011"}, d2 = {"com/tplink/hellotp/data/appsetting/AppSettingRegistry$Settings$KasaCareFreeOfferingPopup", "", "", "component1", "isShown", "Lcom/tplink/hellotp/data/appsetting/AppSettingRegistry$Settings$KasaCareFreeOfferingPopup;", "copy", "", "toString", "", "hashCode", "other", "equals", "Z", "()Z", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class KasaCareFreeOfferingPopup {
    private final boolean isShown;

    public KasaCareFreeOfferingPopup(boolean z11) {
        this.isShown = z11;
    }

    public static /* synthetic */ KasaCareFreeOfferingPopup copy$default(KasaCareFreeOfferingPopup kasaCareFreeOfferingPopup, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = kasaCareFreeOfferingPopup.isShown;
        }
        return kasaCareFreeOfferingPopup.copy(z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsShown() {
        return this.isShown;
    }

    public final KasaCareFreeOfferingPopup copy(boolean isShown) {
        return new KasaCareFreeOfferingPopup(isShown);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof KasaCareFreeOfferingPopup) && this.isShown == ((KasaCareFreeOfferingPopup) other).isShown;
    }

    public int hashCode() {
        boolean z11 = this.isShown;
        if (z11) {
            return 1;
        }
        return z11 ? 1 : 0;
    }

    public final boolean isShown() {
        return this.isShown;
    }

    public String toString() {
        return "KasaCareFreeOfferingPopup(isShown=" + this.isShown + ')';
    }
}
