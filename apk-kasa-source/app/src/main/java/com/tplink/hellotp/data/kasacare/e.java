package com.tplink.hellotp.data.kasacare;

import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplinkra.kasacare.v3.model.KCCountryStatus;
import com.tplinkra.kasacare.v3.model.KCSubscriptionStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.t;

/* JADX INFO: compiled from: KasaCareRepositoryExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0003"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/d;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class e {
    public static final boolean a(d dVar) {
        j.h(dVar, "<this>");
        Boolean boolK0 = dVar.k0();
        KasaCarePlan kasaCarePlanC = dVar.C();
        if (dVar.a0() != KCCountryStatus.available) {
            return false;
        }
        if (j.c(boolK0, Boolean.FALSE)) {
            return true;
        }
        if (kasaCarePlanC == null || !t.r(KCSubscriptionStatus.active.name(), kasaCarePlanC.getStatus(), true)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (kasaCarePlanC.isFreeTrial()) {
            Long freeTrialStartTime = kasaCarePlanC.getFreeTrialStartTime();
            if (jCurrentTimeMillis > (freeTrialStartTime != null ? freeTrialStartTime.longValue() : jCurrentTimeMillis + 1)) {
                Long freeTrialEndTime = kasaCarePlanC.getFreeTrialEndTime();
                if (jCurrentTimeMillis < (freeTrialEndTime != null ? freeTrialEndTime.longValue() : jCurrentTimeMillis - 1)) {
                    return true;
                }
            }
        }
        return false;
    }
}
