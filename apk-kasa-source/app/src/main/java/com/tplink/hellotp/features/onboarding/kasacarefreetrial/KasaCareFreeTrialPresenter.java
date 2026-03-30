package com.tplink.hellotp.features.onboarding.kasacarefreetrial;

import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.ui.mvp.e;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.kasacare.v3.model.KCPlanType;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import kotlinx.coroutines.l;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: KasaCareFreeTrialPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001bB!\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/KasaCareFreeTrialPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/d;", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/c;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/IOTResponse;", "G8", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lpf0/j;", "d2", "h0", "Lcom/tplink/hellotp/data/kasacare/d;", "c", "Lcom/tplink/hellotp/data/kasacare/d;", "kasaCareRepository", "Lcom/tplinkra/iotclient/CloudClient;", "d", "Lcom/tplinkra/iotclient/CloudClient;", "cloudClient", "Lzd0/a;", "e", "Lzd0/a;", "appConfig", "<init>", "(Lcom/tplink/hellotp/data/kasacare/d;Lcom/tplinkra/iotclient/CloudClient;Lzd0/a;)V", "f", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareFreeTrialPresenter extends e<d> implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.kasacare.d kasaCareRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final CloudClient cloudClient;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    public KasaCareFreeTrialPresenter(com.tplink.hellotp.data.kasacare.d kasaCareRepository, CloudClient cloudClient, zd0.a appConfig) {
        j.h(kasaCareRepository, "kasaCareRepository");
        j.h(cloudClient, "cloudClient");
        j.h(appConfig, "appConfig");
        this.kasaCareRepository = kasaCareRepository;
        this.cloudClient = cloudClient;
        this.appConfig = appConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object G8(DeviceContext deviceContext, kotlin.coroutines.c<? super IOTResponse<?>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new KasaCareFreeTrialPresenter$addDeviceToFreeTrial$2(deviceContext, this, null), cVar);
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.c
    public void d2(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        KasaCarePlan kasaCarePlanC = this.kasaCareRepository.C();
        if (kasaCarePlanC == null) {
            d dVar = (d) B8();
            if (dVar != null) {
                dVar.R6();
                return;
            }
            return;
        }
        if (!t.p(KCPlanType.account.name(), kasaCarePlanC.getType(), true)) {
            d dVar2 = (d) B8();
            if (dVar2 != null) {
                dVar2.O2(kasaCarePlanC);
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet(kasaCarePlanC.getIncludedDevices());
        if (hashSet.size() >= 10 || hashSet.contains(deviceContext.getDeviceId()) || hashSet.size() <= 0) {
            d dVar3 = (d) B8();
            if (dVar3 != null) {
                dVar3.J1();
                return;
            }
            return;
        }
        d dVar4 = (d) B8();
        if (dVar4 != null) {
            dVar4.O2(kasaCarePlanC);
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.c
    public void h0(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new KasaCareFreeTrialPresenter$addDeviceToExistingPlan$1(this, deviceContext, null), 3, null);
    }
}
