package com.tplink.hellotp.features.onboarding.kasacaresubsription;

import android.content.Context;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.kasacare.v3.impl.KCAddDeviceToSubscriptionRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: KasaCarePremiumSubscriptionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B#\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010 \u001a\u00020\u001b\u0012\u0006\u0010&\u001a\u00020!¢\u0006\u0004\b'\u0010(J!\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u001f\u0010\u0014\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/KasaCarePremiumSubscriptionPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/f;", "Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/e;", "Lcom/tplinkra/kasacare/v3/impl/KCAddDeviceToSubscriptionRequest;", StreamControlType.REQUEST, "Lcom/tplinkra/iot/IOTResponse;", "E8", "(Lcom/tplinkra/kasacare/v3/impl/KCAddDeviceToSubscriptionRequest;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lpf0/j;", "v5", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "C7", "", "kotlin.jvm.PlatformType", "c", "Ljava/lang/String;", "I8", "()Ljava/lang/String;", "TAG", "Landroid/content/Context;", "d", "Landroid/content/Context;", "G8", "()Landroid/content/Context;", "context", "Lzd0/a;", "e", "Lzd0/a;", "F8", "()Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/data/kasacare/d;", "f", "Lcom/tplink/hellotp/data/kasacare/d;", "H8", "()Lcom/tplink/hellotp/data/kasacare/d;", "kasaCareRepository", "<init>", "(Landroid/content/Context;Lzd0/a;Lcom/tplink/hellotp/data/kasacare/d;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCarePremiumSubscriptionPresenter extends com.tplink.hellotp.ui.mvp.e<f> implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String TAG;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.kasacare.d kasaCareRepository;

    public KasaCarePremiumSubscriptionPresenter(Context context, zd0.a appConfig, com.tplink.hellotp.data.kasacare.d kasaCareRepository) {
        j.h(appConfig, "appConfig");
        j.h(kasaCareRepository, "kasaCareRepository");
        this.TAG = KasaCarePremiumSubscriptionPresenter.class.getSimpleName();
        this.context = context;
        this.appConfig = appConfig;
        this.kasaCareRepository = kasaCareRepository;
        kasaCareRepository.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object E8(KCAddDeviceToSubscriptionRequest kCAddDeviceToSubscriptionRequest, kotlin.coroutines.c<? super IOTResponse<?>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new KasaCarePremiumSubscriptionPresenter$addDeviceToSubscription$2(this, kCAddDeviceToSubscriptionRequest, null), cVar);
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacaresubsription.e
    public void C7(DeviceContext deviceContext) {
        l.d(this, null, null, new KasaCarePremiumSubscriptionPresenter$addDeviceToSubscribedPlan$1(deviceContext, this, null), 3, null);
    }

    /* JADX INFO: renamed from: F8, reason: from getter */
    public final zd0.a getAppConfig() {
        return this.appConfig;
    }

    /* JADX INFO: renamed from: G8, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: H8, reason: from getter */
    public final com.tplink.hellotp.data.kasacare.d getKasaCareRepository() {
        return this.kasaCareRepository;
    }

    /* JADX INFO: renamed from: I8, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacaresubsription.e
    public void v5() {
        f fVar;
        KasaCarePlan kasaCarePlanC = this.kasaCareRepository.C();
        if (!C8() || (fVar = (f) B8()) == null) {
            return;
        }
        fVar.M5(kasaCarePlanC);
    }
}
