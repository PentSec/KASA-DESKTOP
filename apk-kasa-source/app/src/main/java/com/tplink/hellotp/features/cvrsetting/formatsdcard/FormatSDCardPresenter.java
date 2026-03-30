package com.tplink.hellotp.features.cvrsetting.formatsdcard;

import com.tplink.hellotp.data.cvr.cvrstatus.CVRStatus;
import com.tplink.hellotp.domain.sdcardsetting.SDCardDetectStatus;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlinx.coroutines.l;
import pf0.j;

/* JADX INFO: compiled from: FormatSDCardPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B!\b\u0016\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/FormatSDCardPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/b;", "Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "Q", "L5", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/domain/sdcardsetting/formatsdcard/a;", "d", "Lcom/tplink/hellotp/domain/sdcardsetting/formatsdcard/a;", "formatSDCardStatusInteractor", "Lcom/tplink/hellotp/data/cvr/cvrstatus/a;", "e", "Lcom/tplink/hellotp/data/cvr/cvrstatus/a;", "cameraCVRStatusRepository", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/domain/sdcardsetting/formatsdcard/a;Lcom/tplink/hellotp/data/cvr/cvrstatus/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FormatSDCardPresenter extends com.tplink.hellotp.ui.mvp.e<b> implements com.tplink.hellotp.features.cvrsetting.formatsdcard.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.sdcardsetting.formatsdcard.a formatSDCardStatusInteractor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.cvr.cvrstatus.a cameraCVRStatusRepository;

    /* JADX INFO: compiled from: FormatSDCardPresenter.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/cvrsetting/formatsdcard/FormatSDCardPresenter$a", "Ldo/c;", "Lcom/tplink/hellotp/data/cvr/cvrstatus/CVRStatus;", "result", "Lpf0/j;", "b", "", "t", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements p000do.c<CVRStatus> {
        a() {
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            b bVar = (b) FormatSDCardPresenter.this.B8();
            if (bVar != null) {
                bVar.m7(true);
            }
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(CVRStatus cVRStatus) {
            j jVar;
            if (cVRStatus != null) {
                b bVar = (b) FormatSDCardPresenter.this.B8();
                if (bVar != null) {
                    bVar.m7(cVRStatus.getSdCardDetectStatus() == SDCardDetectStatus.CID_ILLEAGAL);
                    jVar = j.f86523a;
                } else {
                    jVar = null;
                }
                if (jVar != null) {
                    return;
                }
            }
            b bVar2 = (b) FormatSDCardPresenter.this.B8();
            if (bVar2 != null) {
                bVar2.m7(false);
                j jVar2 = j.f86523a;
            }
        }
    }

    public FormatSDCardPresenter(zd0.a appConfig, com.tplink.hellotp.domain.sdcardsetting.formatsdcard.a formatSDCardStatusInteractor, com.tplink.hellotp.data.cvr.cvrstatus.a cameraCVRStatusRepository) {
        kotlin.jvm.internal.j.h(appConfig, "appConfig");
        kotlin.jvm.internal.j.h(formatSDCardStatusInteractor, "formatSDCardStatusInteractor");
        kotlin.jvm.internal.j.h(cameraCVRStatusRepository, "cameraCVRStatusRepository");
        this.appConfig = appConfig;
        this.formatSDCardStatusInteractor = formatSDCardStatusInteractor;
        formatSDCardStatusInteractor.c(this);
        this.cameraCVRStatusRepository = cameraCVRStatusRepository;
        cameraCVRStatusRepository.c(this);
    }

    @Override // com.tplink.hellotp.features.cvrsetting.formatsdcard.a
    public void L5(DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new FormatSDCardPresenter$formatSDCard$1(this, deviceContext, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.cvrsetting.formatsdcard.a
    public void Q(DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.cameraCVRStatusRepository.G(deviceContext, CachePolicy.Type.CACHE_FIRST).c(new a());
    }
}
