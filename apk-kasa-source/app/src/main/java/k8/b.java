package k8;

import com.tplink.hellotp.data.lightingeffects.versionconfig.model.LightingEffectsVersionConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightingEffectsVersionConfigRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\t"}, d2 = {"Lk8/b;", "", "Lcom/tplink/hellotp/data/lightingeffects/versionconfig/model/LightingEffectsVersionConfig;", "a", "Lk8/a;", "Lk8/a;", "lightingEffectVersionConfigPersistence", "<init>", "(Lk8/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a lightingEffectVersionConfigPersistence;

    public b(a lightingEffectVersionConfigPersistence) {
        j.h(lightingEffectVersionConfigPersistence, "lightingEffectVersionConfigPersistence");
        this.lightingEffectVersionConfigPersistence = lightingEffectVersionConfigPersistence;
    }

    public final LightingEffectsVersionConfig a() {
        return this.lightingEffectVersionConfigPersistence.a();
    }
}
