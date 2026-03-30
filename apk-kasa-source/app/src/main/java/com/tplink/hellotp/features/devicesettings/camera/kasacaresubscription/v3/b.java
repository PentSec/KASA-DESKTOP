package com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3;

import com.tplink.hellotp.data.kasacare.model.KasaCareFreeStorageInfo;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraKasaCareDetailContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH&J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/b;", "Lcom/tplink/hellotp/ui/mvp/c;", "", "show", "Lpf0/j;", "g", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "kasaCarePlan", "v6", "Lcom/tplink/hellotp/features/kasacare/model/KasaCareSubscriptionPlan;", "kasaCareSubscriptionPlan", "r3", "", "errorMsg", "R8", "Lcom/tplink/hellotp/data/kasacare/model/KasaCareFreeStorageInfo;", "freeOfferingInfo", "l1", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends com.tplink.hellotp.ui.mvp.c {
    void R8(String str);

    void g(boolean z11);

    void l1(KasaCareFreeStorageInfo kasaCareFreeStorageInfo);

    void r3(KasaCareSubscriptionPlan kasaCareSubscriptionPlan);

    void v6(KasaCarePlan kasaCarePlan);
}
