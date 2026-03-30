package com.tplink.hellotp.data.kasacare.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplinkra.common.money.Currency;
import com.tplinkra.common.money.SubscriptionAmount;
import com.tplinkra.kasacare.v3.model.KCBillingCycle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaCarePlan.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001bJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\u0010\u00106\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0014HÆ\u0003J\t\u00109\u001a\u00020\u0016HÆ\u0003J\t\u0010:\u001a\u00020\u0018HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010B\u001a\u00020\rHÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$JÄ\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÆ\u0001¢\u0006\u0002\u0010EJ\u0013\u0010F\u001a\u00020\r2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b&\u0010$R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010+R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b,\u0010$R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006K"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "", "subscriptionId", "", "id", "type", "defaultTitle", "defaultDescription", "includedFeatures", "", "Lcom/tplink/hellotp/data/kasacare/model/KasaCareFeature;", "includedDevices", "isFreeTrial", "", "freeTrialStartTime", "", "freeTrialEndTime", "planRenewsOn", "status", FirebaseAnalytics.Param.CURRENCY, "Lcom/tplinkra/common/money/Currency;", "billingCycle", "Lcom/tplinkra/kasacare/v3/model/KCBillingCycle;", "unitAmount", "", "priceMonthly", "Lcom/tplinkra/common/money/SubscriptionAmount;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/tplinkra/common/money/Currency;Lcom/tplinkra/kasacare/v3/model/KCBillingCycle;DLcom/tplinkra/common/money/SubscriptionAmount;)V", "getBillingCycle", "()Lcom/tplinkra/kasacare/v3/model/KCBillingCycle;", "getCurrency", "()Lcom/tplinkra/common/money/Currency;", "getDefaultDescription", "()Ljava/lang/String;", "getDefaultTitle", "getFreeTrialEndTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFreeTrialStartTime", "getId", "getIncludedDevices", "()Ljava/util/List;", "getIncludedFeatures", "()Z", "getPlanRenewsOn", "getPriceMonthly", "()Lcom/tplinkra/common/money/SubscriptionAmount;", "getStatus", "getSubscriptionId", "getType", "getUnitAmount", "()D", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/tplinkra/common/money/Currency;Lcom/tplinkra/kasacare/v3/model/KCBillingCycle;DLcom/tplinkra/common/money/SubscriptionAmount;)Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "equals", "other", "hashCode", "", "toString", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class KasaCarePlan {
    private final KCBillingCycle billingCycle;
    private final Currency currency;
    private final String defaultDescription;
    private final String defaultTitle;
    private final Long freeTrialEndTime;
    private final Long freeTrialStartTime;
    private final String id;
    private final List<String> includedDevices;
    private final List<KasaCareFeature> includedFeatures;
    private final boolean isFreeTrial;
    private final Long planRenewsOn;
    private final SubscriptionAmount priceMonthly;
    private final String status;
    private final String subscriptionId;
    private final String type;
    private final double unitAmount;

    /* JADX WARN: Multi-variable type inference failed */
    public KasaCarePlan(String subscriptionId, String id2, String type, String defaultTitle, String defaultDescription, List<? extends KasaCareFeature> includedFeatures, List<String> includedDevices, boolean z11, Long l11, Long l12, Long l13, String str, Currency currency, KCBillingCycle billingCycle, double d11, SubscriptionAmount subscriptionAmount) {
        j.h(subscriptionId, "subscriptionId");
        j.h(id2, "id");
        j.h(type, "type");
        j.h(defaultTitle, "defaultTitle");
        j.h(defaultDescription, "defaultDescription");
        j.h(includedFeatures, "includedFeatures");
        j.h(includedDevices, "includedDevices");
        j.h(currency, "currency");
        j.h(billingCycle, "billingCycle");
        this.subscriptionId = subscriptionId;
        this.id = id2;
        this.type = type;
        this.defaultTitle = defaultTitle;
        this.defaultDescription = defaultDescription;
        this.includedFeatures = includedFeatures;
        this.includedDevices = includedDevices;
        this.isFreeTrial = z11;
        this.freeTrialStartTime = l11;
        this.freeTrialEndTime = l12;
        this.planRenewsOn = l13;
        this.status = str;
        this.currency = currency;
        this.billingCycle = billingCycle;
        this.unitAmount = d11;
        this.priceMonthly = subscriptionAmount;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getFreeTrialEndTime() {
        return this.freeTrialEndTime;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getPlanRenewsOn() {
        return this.planRenewsOn;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Currency getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final KCBillingCycle getBillingCycle() {
        return this.billingCycle;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final double getUnitAmount() {
        return this.unitAmount;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final SubscriptionAmount getPriceMonthly() {
        return this.priceMonthly;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDefaultTitle() {
        return this.defaultTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDefaultDescription() {
        return this.defaultDescription;
    }

    public final List<KasaCareFeature> component6() {
        return this.includedFeatures;
    }

    public final List<String> component7() {
        return this.includedDevices;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsFreeTrial() {
        return this.isFreeTrial;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getFreeTrialStartTime() {
        return this.freeTrialStartTime;
    }

    public final KasaCarePlan copy(String subscriptionId, String id2, String type, String defaultTitle, String defaultDescription, List<? extends KasaCareFeature> includedFeatures, List<String> includedDevices, boolean isFreeTrial, Long freeTrialStartTime, Long freeTrialEndTime, Long planRenewsOn, String status, Currency currency, KCBillingCycle billingCycle, double unitAmount, SubscriptionAmount priceMonthly) {
        j.h(subscriptionId, "subscriptionId");
        j.h(id2, "id");
        j.h(type, "type");
        j.h(defaultTitle, "defaultTitle");
        j.h(defaultDescription, "defaultDescription");
        j.h(includedFeatures, "includedFeatures");
        j.h(includedDevices, "includedDevices");
        j.h(currency, "currency");
        j.h(billingCycle, "billingCycle");
        return new KasaCarePlan(subscriptionId, id2, type, defaultTitle, defaultDescription, includedFeatures, includedDevices, isFreeTrial, freeTrialStartTime, freeTrialEndTime, planRenewsOn, status, currency, billingCycle, unitAmount, priceMonthly);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KasaCarePlan)) {
            return false;
        }
        KasaCarePlan kasaCarePlan = (KasaCarePlan) other;
        return j.c(this.subscriptionId, kasaCarePlan.subscriptionId) && j.c(this.id, kasaCarePlan.id) && j.c(this.type, kasaCarePlan.type) && j.c(this.defaultTitle, kasaCarePlan.defaultTitle) && j.c(this.defaultDescription, kasaCarePlan.defaultDescription) && j.c(this.includedFeatures, kasaCarePlan.includedFeatures) && j.c(this.includedDevices, kasaCarePlan.includedDevices) && this.isFreeTrial == kasaCarePlan.isFreeTrial && j.c(this.freeTrialStartTime, kasaCarePlan.freeTrialStartTime) && j.c(this.freeTrialEndTime, kasaCarePlan.freeTrialEndTime) && j.c(this.planRenewsOn, kasaCarePlan.planRenewsOn) && j.c(this.status, kasaCarePlan.status) && this.currency == kasaCarePlan.currency && this.billingCycle == kasaCarePlan.billingCycle && Double.compare(this.unitAmount, kasaCarePlan.unitAmount) == 0 && j.c(this.priceMonthly, kasaCarePlan.priceMonthly);
    }

    public final KCBillingCycle getBillingCycle() {
        return this.billingCycle;
    }

    public final Currency getCurrency() {
        return this.currency;
    }

    public final String getDefaultDescription() {
        return this.defaultDescription;
    }

    public final String getDefaultTitle() {
        return this.defaultTitle;
    }

    public final Long getFreeTrialEndTime() {
        return this.freeTrialEndTime;
    }

    public final Long getFreeTrialStartTime() {
        return this.freeTrialStartTime;
    }

    public final String getId() {
        return this.id;
    }

    public final List<String> getIncludedDevices() {
        return this.includedDevices;
    }

    public final List<KasaCareFeature> getIncludedFeatures() {
        return this.includedFeatures;
    }

    public final Long getPlanRenewsOn() {
        return this.planRenewsOn;
    }

    public final SubscriptionAmount getPriceMonthly() {
        return this.priceMonthly;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public final String getType() {
        return this.type;
    }

    public final double getUnitAmount() {
        return this.unitAmount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    public int hashCode() {
        int iHashCode = ((((((((((((this.subscriptionId.hashCode() * 31) + this.id.hashCode()) * 31) + this.type.hashCode()) * 31) + this.defaultTitle.hashCode()) * 31) + this.defaultDescription.hashCode()) * 31) + this.includedFeatures.hashCode()) * 31) + this.includedDevices.hashCode()) * 31;
        boolean z11 = this.isFreeTrial;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int i11 = (iHashCode + r12) * 31;
        Long l11 = this.freeTrialStartTime;
        int iHashCode2 = (i11 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.freeTrialEndTime;
        int iHashCode3 = (iHashCode2 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.planRenewsOn;
        int iHashCode4 = (iHashCode3 + (l13 == null ? 0 : l13.hashCode())) * 31;
        String str = this.status;
        int iHashCode5 = (((((((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + this.currency.hashCode()) * 31) + this.billingCycle.hashCode()) * 31) + Double.hashCode(this.unitAmount)) * 31;
        SubscriptionAmount subscriptionAmount = this.priceMonthly;
        return iHashCode5 + (subscriptionAmount != null ? subscriptionAmount.hashCode() : 0);
    }

    public final boolean isFreeTrial() {
        return this.isFreeTrial;
    }

    public String toString() {
        return "KasaCarePlan(subscriptionId=" + this.subscriptionId + ", id=" + this.id + ", type=" + this.type + ", defaultTitle=" + this.defaultTitle + ", defaultDescription=" + this.defaultDescription + ", includedFeatures=" + this.includedFeatures + ", includedDevices=" + this.includedDevices + ", isFreeTrial=" + this.isFreeTrial + ", freeTrialStartTime=" + this.freeTrialStartTime + ", freeTrialEndTime=" + this.freeTrialEndTime + ", planRenewsOn=" + this.planRenewsOn + ", status=" + this.status + ", currency=" + this.currency + ", billingCycle=" + this.billingCycle + ", unitAmount=" + this.unitAmount + ", priceMonthly=" + this.priceMonthly + ')';
    }

    public /* synthetic */ KasaCarePlan(String str, String str2, String str3, String str4, String str5, List list, List list2, boolean z11, Long l11, Long l12, Long l13, String str6, Currency currency, KCBillingCycle kCBillingCycle, double d11, SubscriptionAmount subscriptionAmount, int i11, f fVar) {
        this(str, str2, str3, str4, str5, list, list2, (i11 & 128) != 0 ? false : z11, (i11 & 256) != 0 ? null : l11, (i11 & 512) != 0 ? null : l12, (i11 & 1024) != 0 ? null : l13, (i11 & 2048) != 0 ? null : str6, currency, kCBillingCycle, d11, (i11 & 32768) != 0 ? null : subscriptionAmount);
    }
}
