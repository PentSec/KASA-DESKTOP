package com.tplink.hellotp.data.appsetting;

import androidx.annotation.Keep;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.tplink.hellotp.data.appsetting.AppSettingRegistry$Settings$PromotionLastViewed, reason: from toString */
/* JADX INFO: compiled from: AppSettingRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"com/tplink/hellotp/data/appsetting/AppSettingRegistry$Settings$PromotionLastViewed", "", "", "component1", "lastViewed", "Lcom/tplink/hellotp/data/appsetting/AppSettingRegistry$Settings$PromotionLastViewed;", "copy", "", "toString", "", "hashCode", "other", "", "equals", "J", "getLastViewed", "()J", "<init>", "(J)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class PromotionLastViewed {
    private final long lastViewed;

    public PromotionLastViewed(long j11) {
        this.lastViewed = j11;
    }

    public static /* synthetic */ PromotionLastViewed copy$default(PromotionLastViewed promotionLastViewed, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = promotionLastViewed.lastViewed;
        }
        return promotionLastViewed.copy(j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getLastViewed() {
        return this.lastViewed;
    }

    public final PromotionLastViewed copy(long lastViewed) {
        return new PromotionLastViewed(lastViewed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PromotionLastViewed) && this.lastViewed == ((PromotionLastViewed) other).lastViewed;
    }

    public final long getLastViewed() {
        return this.lastViewed;
    }

    public int hashCode() {
        return Long.hashCode(this.lastViewed);
    }

    public String toString() {
        return "PromotionLastViewed(lastViewed=" + this.lastViewed + ')';
    }
}
