package com.tplink.libtapocameraapi.repo;

import androidx.annotation.NonNull;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.TamperDetectConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: TamperDetectionRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\f\u001a\u00020\u000bR\u0016\u0010\u000f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/TamperDetectionRepository;", "Lcom/tplink/libtapocameraapi/repo/base/CameraRepository;", "Lcom/tplink/libtapocameranetwork/model/TamperDetectConfig;", "tamperDetectConfig", "Lpf0/j;", "F", "Lze0/q;", "D", "I", "", "G", "Ln20/x;", "C", "b", "Ln20/x;", "tamperSetting", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TamperDetectionRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private n20.x tamperSetting;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TamperDetectionRepository(@NonNull TPCameraDeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.tamperSetting = new n20.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(TamperDetectConfig tamperDetectConfig) {
        this.tamperSetting.e(kotlin.jvm.internal.j.c("on", tamperDetectConfig.getEnabled()));
        this.tamperSetting.d(tamperDetectConfig.getDigitalSensitivity());
        this.tamperSetting.f(tamperDetectConfig.getSensitivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean H(TamperDetectionRepository this$0, TamperDetectConfig tamperDetectConfig, Object it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(tamperDetectConfig, "$tamperDetectConfig");
        kotlin.jvm.internal.j.h(it, "it");
        this$0.F(tamperDetectConfig);
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final n20.x getTamperSetting() {
        return this.tamperSetting;
    }

    public final ze0.q<TamperDetectConfig> D() {
        ze0.q qVarR0 = t().g4().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<TamperDetectConfig, pf0.j> lVar = new yf0.l<TamperDetectConfig, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.TamperDetectionRepository$loadTamperDetectionConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TamperDetectConfig tamperDetectConfig) {
                invoke2(tamperDetectConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TamperDetectConfig it) {
                TamperDetectionRepository tamperDetectionRepository = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                tamperDetectionRepository.F(it);
            }
        };
        ze0.q<TamperDetectConfig> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ah
            @Override // df0.g
            public final void accept(Object obj) {
                TamperDetectionRepository.E(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun loadTamperDetectionC…)\n                }\n    }");
        return qVarG;
    }

    public final ze0.q<Boolean> G(final TamperDetectConfig tamperDetectConfig) {
        kotlin.jvm.internal.j.h(tamperDetectConfig, "tamperDetectConfig");
        ze0.q<Boolean> qVarI0 = t().U8(tamperDetectConfig).k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.bh
            @Override // df0.l
            public final Object apply(Object obj) {
                return TamperDetectionRepository.H(this.f66238a, tamperDetectConfig, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient.setTamperDe…   true\n                }");
        return qVarI0;
    }

    public final void I(TamperDetectConfig tamperDetectConfig) {
        kotlin.jvm.internal.j.h(tamperDetectConfig, "tamperDetectConfig");
        F(tamperDetectConfig);
    }
}
