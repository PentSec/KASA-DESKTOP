package com.tplink.hellotp.features.onboarding.kasacarefreetrial;

import androidx.core.app.NotificationCompat;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaCareFreeTrialContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&J\b\u0010\u0007\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH&¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/d;", "Lcom/tplink/hellotp/ui/mvp/c;", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "freeTrialPlan", "Lpf0/j;", "O2", "R6", "J1", "", NotificationCompat.CATEGORY_MESSAGE, "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface d extends com.tplink.hellotp.ui.mvp.c {
    void J1();

    void O2(KasaCarePlan kasaCarePlan);

    void R6();

    void a(String str);
}
