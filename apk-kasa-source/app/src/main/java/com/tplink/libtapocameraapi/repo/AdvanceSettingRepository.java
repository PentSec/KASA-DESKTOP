package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AccountInfo;
import com.tplink.libtapocameranetwork.model.AccountInfoCache;
import com.tplink.libtapocameranetwork.model.AdvanceSetting;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.Light;
import com.tplink.libtapocameranetwork.model.LightFrequencyConfigs;
import com.tplink.libtapocameranetwork.model.LightFrequencyMode;
import com.tplink.libtapocameranetwork.model.RecordAudioInfo;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.UpnpInfo;
import com.tplink.libtapocameranetwork.model.VideoCapability;
import com.tplink.libtapocameranetwork.model.VideoQuality;
import kotlin.Metadata;

/* JADX INFO: compiled from: AdvanceSettingRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/AdvanceSettingRepository;", "Lcom/tplink/libtapocameraapi/repo/base/CameraRepository;", "Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "component", "Lcom/tplink/libtapocameranetwork/model/AdvanceSetting;", "setting", "Lpf0/j;", "F", "Lze0/q;", "C", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "b", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "tpCameraDeviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AdvanceSettingRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TPCameraDeviceContext tpCameraDeviceContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvanceSettingRepository(TPCameraDeviceContext tpCameraDeviceContext) {
        super(tpCameraDeviceContext);
        kotlin.jvm.internal.j.h(tpCameraDeviceContext, "tpCameraDeviceContext");
        this.tpCameraDeviceContext = tpCameraDeviceContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdvanceSetting D(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (AdvanceSetting) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(CameraComponent cameraComponent, AdvanceSetting advanceSetting) {
        String username;
        if (cameraComponent.hasComponent(ComponentType.LIGHT_FREQUENCY)) {
            CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.tpCameraDeviceContext, CameraSettingRepository.class);
            if (advanceSetting.getLight() != null) {
                Light light = advanceSetting.getLight();
                String mode = light != null ? light.getMode() : null;
                cameraSettingRepository.u0().setLightFrequencyMode(mode == null ? LightFrequencyMode.AUTO : LightFrequencyMode.INSTANCE.fromString(mode));
            }
            if (advanceSetting.getLightFrequencyCapability() != null) {
                cameraSettingRepository.u0().setLightFrequencyConfigs(new LightFrequencyConfigs(advanceSetting.getLight(), advanceSetting.getLightFrequencyCapability()));
            }
        }
        RecordAudioInfo recordAudioInfo = advanceSetting.getRecordAudioInfo();
        if (recordAudioInfo != null) {
            ((RecordAudioRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.tpCameraDeviceContext, RecordAudioRepository.class)).a2(kotlin.jvm.internal.j.c("on", recordAudioInfo.getEnabled()));
        }
        AccountInfo accountInfo = advanceSetting.getAccountInfo();
        if (accountInfo != null && (username = accountInfo.getUsername()) != null) {
            ((CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.tpCameraDeviceContext, CameraSettingRepository.class)).u0().setAccountInfo(new AccountInfoCache(username));
        }
        UpnpInfo upnpInfo = advanceSetting.getUpnpInfo();
        if (upnpInfo != null) {
            ((UpnpSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.tpCameraDeviceContext, UpnpSettingRepository.class)).Z1(kotlin.jvm.internal.j.c("on", upnpInfo.getEnabled()));
        }
        VideoCapability mainVideoCapability = advanceSetting.getMainVideoCapability();
        if (mainVideoCapability != null) {
            ((LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.tpCameraDeviceContext, LiveVideoRepository.class)).p0(mainVideoCapability);
        }
        VideoQuality mainVideoQuality = advanceSetting.getMainVideoQuality();
        if (mainVideoQuality != null) {
            LiveVideoRepository liveVideoRepository = (LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.tpCameraDeviceContext, LiveVideoRepository.class);
            String frameRate = mainVideoQuality.getFrameRate();
            if (frameRate != null) {
                liveVideoRepository.m0(frameRate);
            }
        }
    }

    public final ze0.q<AdvanceSetting> C(final CameraComponent component) {
        kotlin.jvm.internal.j.h(component, "component");
        ze0.q<Response<AdvanceSetting>> qVarO0 = t().r2(component).R0(jf0.a.c()).o0(bf0.a.a());
        final AdvanceSettingRepository$getAdvanceSetting$1 advanceSettingRepository$getAdvanceSetting$1 = new yf0.l<Response<AdvanceSetting>, AdvanceSetting>() { // from class: com.tplink.libtapocameraapi.repo.AdvanceSettingRepository$getAdvanceSetting$1
            @Override // yf0.l
            public final AdvanceSetting invoke(Response<AdvanceSetting> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return it.getResult();
            }
        };
        ze0.q<R> qVarI0 = qVarO0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return AdvanceSettingRepository.D(advanceSettingRepository$getAdvanceSetting$1, obj);
            }
        });
        final yf0.l<AdvanceSetting, pf0.j> lVar = new yf0.l<AdvanceSetting, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.AdvanceSettingRepository$getAdvanceSetting$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AdvanceSetting advanceSetting) {
                invoke2(advanceSetting);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AdvanceSetting it) {
                AdvanceSettingRepository advanceSettingRepository = this.this$0;
                CameraComponent cameraComponent = component;
                kotlin.jvm.internal.j.g(it, "it");
                advanceSettingRepository.F(cameraComponent, it);
            }
        };
        ze0.q<AdvanceSetting> qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.h
            @Override // df0.g
            public final void accept(Object obj) {
                AdvanceSettingRepository.E(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getAdvanceSetting(co…, it)\n            }\n    }");
        return qVarG;
    }
}
