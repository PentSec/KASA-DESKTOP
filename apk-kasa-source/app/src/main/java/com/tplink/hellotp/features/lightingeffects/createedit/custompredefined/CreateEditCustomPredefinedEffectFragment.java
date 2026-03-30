package com.tplink.hellotp.features.lightingeffects.createedit.custompredefined;

import android.view.View;
import com.tplink.hellotp.domain.lightingeffects.createedit.c;
import com.tplink.hellotp.features.device.e;
import com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment;
import com.tplink.hellotp.features.lightingeffects.createedit.base.b;
import com.tplink.hellotp.features.lightingeffects.createedit.base.d;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CreateEditCustomPredefinedEffectFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/custompredefined/CreateEditCustomPredefinedEffectFragment;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/AbstractCreateEditCustomEffectFragment;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/d;", "Ad", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CreateEditCustomPredefinedEffectFragment extends AbstractCreateEditCustomEffectFragment<b, com.tplink.hellotp.features.lightingeffects.createedit.base.a<b>, d> {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f18080y = new LinkedHashMap();

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment
    public com.tplink.hellotp.features.lightingeffects.createedit.base.a<b> Ad() {
        e eVarA;
        com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository = (com.tplink.hellotp.data.lightingeffects.b) this.f21517a.h().get(com.tplink.hellotp.data.lightingeffects.b.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.b saveCustomPredefinedEffectInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.b) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.b.class);
        c sanitizeEffectNameInteractor = (c) this.f21517a.h().get(c.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.a previewCustomPredefinedEffectInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.a) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.a.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b syncDeviceEffectsInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a lightingEffectUsageInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a.class);
        DeviceContext deviceContextDd = Dd();
        e eVar = (deviceContextDd == null || (eVarA = e.INSTANCE.a(deviceContextDd)) == null) ? new e(0.0d, 0.0d, 0.0d, 0.0d, 15, null) : eVarA;
        zd0.a aVarT = zd0.a.t(this.f21517a);
        j.g(aVarT, "getAppConfig(app)");
        j.g(lightingEffectsRepository, "lightingEffectsRepository");
        j.g(saveCustomPredefinedEffectInteractor, "saveCustomPredefinedEffectInteractor");
        j.g(sanitizeEffectNameInteractor, "sanitizeEffectNameInteractor");
        j.g(previewCustomPredefinedEffectInteractor, "previewCustomPredefinedEffectInteractor");
        j.g(syncDeviceEffectsInteractor, "syncDeviceEffectsInteractor");
        j.g(lightingEffectUsageInteractor, "lightingEffectUsageInteractor");
        return new CreateEditCustomPredefinedEffectPresenter(aVarT, lightingEffectsRepository, saveCustomPredefinedEffectInteractor, sanitizeEffectNameInteractor, previewCustomPredefinedEffectInteractor, syncDeviceEffectsInteractor, lightingEffectUsageInteractor, eVar);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment
    public void _$_clearFindViewByIdCache() {
        this.f18080y.clear();
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
