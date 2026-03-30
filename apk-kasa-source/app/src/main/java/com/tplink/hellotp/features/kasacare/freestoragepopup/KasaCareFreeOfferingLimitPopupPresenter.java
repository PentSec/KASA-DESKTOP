package com.tplink.hellotp.features.kasacare.freestoragepopup;

import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: KasaCareFreeOfferingLimitPopupPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001fB'\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\u0006\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/kasacare/freestoragepopup/b;", "Lcom/tplink/hellotp/features/kasacare/freestoragepopup/a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "devices", "Lpf0/j;", "N0", "", "isShown", "x3", "Lcom/tplink/hellotp/data/kasacare/b;", "c", "Lcom/tplink/hellotp/data/kasacare/b;", "freeOfferInfoRepository", "Lcom/tplink/hellotp/domain/kasacare/a;", "d", "Lcom/tplink/hellotp/domain/kasacare/a;", "eligibilityInteractorCamera", "Lcom/tplink/hellotp/features/kasacare/h;", "e", "Lcom/tplink/hellotp/features/kasacare/h;", "kasaCareRepository", "Lcom/tplink/hellotp/data/kasacare/a;", "f", "Lcom/tplink/hellotp/data/kasacare/a;", "kasaCareFreeOfferingPopupSettingRepository", "<init>", "(Lcom/tplink/hellotp/data/kasacare/b;Lcom/tplink/hellotp/domain/kasacare/a;Lcom/tplink/hellotp/features/kasacare/h;Lcom/tplink/hellotp/data/kasacare/a;)V", "g", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareFreeOfferingLimitPopupPresenter extends e<com.tplink.hellotp.features.kasacare.freestoragepopup.b> implements a {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f17864i = KasaCareFreeOfferingLimitPopupPresenter.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.kasacare.b freeOfferInfoRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.kasacare.a eligibilityInteractorCamera;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final h kasaCareRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.kasacare.a kasaCareFreeOfferingPopupSettingRepository;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.kasacare.freestoragepopup.KasaCareFreeOfferingLimitPopupPresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCareFreeOfferingLimitPopupPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupPresenter$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return KasaCareFreeOfferingLimitPopupPresenter.f17864i;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KasaCareFreeOfferingLimitPopupPresenter.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupPresenter$b", "Ldo/c;", "Lcom/tplinkra/iot/IOTResponse;", "result", "Lpf0/j;", "b", "", "t", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements p000do.c<IOTResponse<?>> {
        b() {
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            r.g(KasaCareFreeOfferingLimitPopupPresenter.INSTANCE.a(), "Failed to update the App Setting");
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(IOTResponse<?> iOTResponse) {
            r.a(KasaCareFreeOfferingLimitPopupPresenter.INSTANCE.a(), "Successfully update the App Setting");
        }
    }

    public KasaCareFreeOfferingLimitPopupPresenter(com.tplink.hellotp.data.kasacare.b freeOfferInfoRepository, com.tplink.hellotp.domain.kasacare.a eligibilityInteractorCamera, h kasaCareRepository, com.tplink.hellotp.data.kasacare.a kasaCareFreeOfferingPopupSettingRepository) {
        j.h(freeOfferInfoRepository, "freeOfferInfoRepository");
        j.h(eligibilityInteractorCamera, "eligibilityInteractorCamera");
        j.h(kasaCareRepository, "kasaCareRepository");
        j.h(kasaCareFreeOfferingPopupSettingRepository, "kasaCareFreeOfferingPopupSettingRepository");
        this.freeOfferInfoRepository = freeOfferInfoRepository;
        this.eligibilityInteractorCamera = eligibilityInteractorCamera;
        this.kasaCareRepository = kasaCareRepository;
        this.kasaCareFreeOfferingPopupSettingRepository = kasaCareFreeOfferingPopupSettingRepository;
        freeOfferInfoRepository.c(this);
        eligibilityInteractorCamera.c(this);
        kasaCareFreeOfferingPopupSettingRepository.c(this);
    }

    @Override // com.tplink.hellotp.features.kasacare.freestoragepopup.a
    public void N0(List<? extends DeviceContext> devices) {
        j.h(devices, "devices");
        com.tplink.hellotp.features.kasacare.freestoragepopup.b bVar = (com.tplink.hellotp.features.kasacare.freestoragepopup.b) B8();
        if (bVar != null) {
            bVar.e(true);
        }
        l.d(this, null, null, new KasaCareFreeOfferingLimitPopupPresenter$loadFreeOfferingInfo$1(this, devices, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.kasacare.freestoragepopup.a
    public void x3(boolean z11) {
        this.kasaCareFreeOfferingPopupSettingRepository.O0(z11).c(new b());
    }
}
