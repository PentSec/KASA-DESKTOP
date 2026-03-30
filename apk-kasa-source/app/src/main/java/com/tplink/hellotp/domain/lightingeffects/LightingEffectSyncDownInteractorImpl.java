package com.tplink.hellotp.domain.lightingeffects;

import com.tplink.hellotp.util.r;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: LightingEffectSyncDownInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001b\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0016R\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/LightingEffectSyncDownInteractorImpl;", "Lv8/a;", "Lcom/tplink/hellotp/domain/lightingeffects/d;", "", "Q0", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "excludeCustomized", "H0", "(ZLkotlin/coroutines/c;)Ljava/lang/Object;", "u", "Lcom/tplink/hellotp/data/lightingeffects/b;", "l", "Lcom/tplink/hellotp/data/lightingeffects/b;", "P0", "()Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lm8/c;", "m", "Lm8/c;", "getDeviceDAOAdapter", "()Lm8/c;", "deviceDAOAdapter", "<init>", "(Lcom/tplink/hellotp/data/lightingeffects/b;Lm8/c;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectSyncDownInteractorImpl extends v8.a implements d {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final m8.c deviceDAOAdapter;

    public LightingEffectSyncDownInteractorImpl(com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, m8.c deviceDAOAdapter) {
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(deviceDAOAdapter, "deviceDAOAdapter");
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.deviceDAOAdapter = deviceDAOAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Q0() {
        for (Device userDevices : this.deviceDAOAdapter.c()) {
            j.g(userDevices, "userDevices");
            try {
            } catch (Exception e11) {
                r.b(d.INSTANCE.a(), r.d(e11));
            }
            if (td0.b.X(this.deviceDAOAdapter.f(userDevices))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.d
    public Object H0(boolean z11, kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objG = kotlinx.coroutines.j.g(v0.b(), new LightingEffectSyncDownInteractorImpl$execute$2(this, z11, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public final com.tplink.hellotp.data.lightingeffects.b getLightingEffectsRepository() {
        return this.lightingEffectsRepository;
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.lightingEffectsRepository.c(scope);
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.d
    public void u(boolean z11) {
        l.b(M0(), null, null, new LightingEffectSyncDownInteractorImpl$executeCompat$1(this, z11, null), 3, null);
    }
}
