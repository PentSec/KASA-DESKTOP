package com.tplink.libtapocameraapi.repo;

import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.BatCamOsdConfig;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.OsdConfig;
import com.tplink.libtapocameranetwork.model.OsdElement;
import com.tplink.libtapocameranetwork.model.OsdInfoCache;
import com.tplink.libtapocameranetwork.model.camerahub.EmptyMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: OsdRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J0\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0002J=\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002J6\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\u0002R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/OsdRepository;", "Lcom/tplink/libtapocameraapi/repo/base/CameraRepository;", "", "isSupportOsdLogo", "Lze0/q;", "M", "dateEnable", "textEnable", "", AppMeasurementSdk.ConditionalUserProperty.NAME, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "logoEnable", "Y", "I", "dateEnabled", "logoEnabled", "labelEnabled", "text", "Q", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Lze0/q;", "isBatCamOsd", "L", "U", "labelEnable", "isSupportLogo", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/libtapocameranetwork/model/OsdInfoCache;", "b", "Lcom/tplink/libtapocameranetwork/model/OsdInfoCache;", "P", "()Lcom/tplink/libtapocameranetwork/model/OsdInfoCache;", "osdInfoCache", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class OsdRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final OsdInfoCache osdInfoCache;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OsdRepository(@NonNull TPCameraDeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.osdInfoCache = new OsdInfoCache(null, null, null, null);
    }

    private final ze0.q<Boolean> I() {
        ze0.q qVarO0 = t().F2().C().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<BatCamOsdConfig, pf0.j> lVar = new yf0.l<BatCamOsdConfig, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.OsdRepository$getBatCamOsd$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BatCamOsdConfig batCamOsdConfig) {
                invoke2(batCamOsdConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BatCamOsdConfig batCamOsdConfig) {
                OsdElement label;
                String enabled;
                String enabled2;
                String enabled3;
                OsdInfoCache osdInfoCache = this.this$0.getOsdInfoCache();
                OsdElement date = batCamOsdConfig.getDate();
                String text = null;
                osdInfoCache.setEnable((date == null || (enabled3 = date.getEnabled()) == null) ? null : OptionSwitch.INSTANCE.fromString(enabled3));
                OsdInfoCache osdInfoCache2 = this.this$0.getOsdInfoCache();
                OsdElement logo = batCamOsdConfig.getLogo();
                osdInfoCache2.setLogoEnable((logo == null || (enabled2 = logo.getEnabled()) == null) ? null : OptionSwitch.INSTANCE.fromString(enabled2));
                OsdInfoCache osdInfoCache3 = this.this$0.getOsdInfoCache();
                OsdElement label2 = batCamOsdConfig.getLabel();
                osdInfoCache3.setTextEnable((label2 == null || (enabled = label2.getEnabled()) == null) ? null : OptionSwitch.INSTANCE.fromString(enabled));
                OsdInfoCache osdInfoCache4 = this.this$0.getOsdInfoCache();
                if (batCamOsdConfig.getLabel() != null && (label = batCamOsdConfig.getLabel()) != null) {
                    text = label.getText();
                }
                osdInfoCache4.setName(text);
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.wb
            @Override // df0.g
            public final void accept(Object obj) {
                OsdRepository.J(lVar, obj);
            }
        });
        final OsdRepository$getBatCamOsd$2 osdRepository$getBatCamOsd$2 = new yf0.l<BatCamOsdConfig, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.OsdRepository$getBatCamOsd$2
            @Override // yf0.l
            public final Boolean invoke(BatCamOsdConfig it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.xb
            @Override // df0.l
            public final Object apply(Object obj) {
                return OsdRepository.K(osdRepository$getBatCamOsd$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "private fun getBatCamOsd…      .map { true }\n    }");
        return qVarI0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean K(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    private final ze0.q<Boolean> M(boolean isSupportOsdLogo) {
        ze0.q qVarO0 = t().H3(isSupportOsdLogo).k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<OsdConfig, pf0.j> lVar = new yf0.l<OsdConfig, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.OsdRepository$getOsd$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(OsdConfig osdConfig) {
                invoke2(osdConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OsdConfig osdConfig) {
                String text;
                OsdElement logo = osdConfig.getLogo();
                OsdElement date = osdConfig.getDate();
                List<OsdElement> listComponent5 = osdConfig.component5();
                OptionSwitch optionSwitchFromString = OptionSwitch.OFF;
                OptionSwitch optionSwitchFromString2 = date != null ? OptionSwitch.INSTANCE.fromString(date.getEnabled()) : optionSwitchFromString;
                if (listComponent5 == null || !(!listComponent5.isEmpty())) {
                    text = "";
                } else {
                    text = listComponent5.get(0).getText();
                    optionSwitchFromString = OptionSwitch.INSTANCE.fromString(listComponent5.get(0).getEnabled());
                }
                OptionSwitch optionSwitchFromString3 = logo != null ? OptionSwitch.INSTANCE.fromString(logo.getEnabled()) : null;
                this.this$0.getOsdInfoCache().setEnable(optionSwitchFromString2);
                this.this$0.getOsdInfoCache().setLogoEnable(optionSwitchFromString3);
                this.this$0.getOsdInfoCache().setTextEnable(optionSwitchFromString);
                this.this$0.getOsdInfoCache().setName(text);
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.yb
            @Override // df0.g
            public final void accept(Object obj) {
                OsdRepository.N(lVar, obj);
            }
        });
        final OsdRepository$getOsd$2 osdRepository$getOsd$2 = new yf0.l<OsdConfig, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.OsdRepository$getOsd$2
            @Override // yf0.l
            public final Boolean invoke(OsdConfig it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.zb
            @Override // df0.l
            public final Object apply(Object obj) {
                return OsdRepository.O(osdRepository$getOsd$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "private fun getOsd(isSup…      .map { true }\n    }");
        return qVarI0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean O(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    private final ze0.q<Boolean> Q(final Boolean dateEnabled, final Boolean logoEnabled, final Boolean labelEnabled, final String text) {
        ze0.q qVarO0 = t().F2().z(dateEnabled, logoEnabled, labelEnabled, text).k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<EmptyMap, pf0.j> lVar = new yf0.l<EmptyMap, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.OsdRepository$setBatCamOsd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(EmptyMap emptyMap) {
                invoke2(emptyMap);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(EmptyMap emptyMap) {
                Boolean bool = dateEnabled;
                if (bool != null) {
                    OsdRepository osdRepository = this;
                    bool.booleanValue();
                    osdRepository.getOsdInfoCache().setEnable(OptionSwitch.INSTANCE.fromBoolean(bool.booleanValue()));
                }
                Boolean bool2 = logoEnabled;
                if (bool2 != null) {
                    OsdRepository osdRepository2 = this;
                    bool2.booleanValue();
                    osdRepository2.getOsdInfoCache().setLogoEnable(OptionSwitch.INSTANCE.fromBoolean(bool2.booleanValue()));
                }
                Boolean bool3 = labelEnabled;
                if (bool3 != null) {
                    OsdRepository osdRepository3 = this;
                    String str = text;
                    bool3.booleanValue();
                    osdRepository3.getOsdInfoCache().setTextEnable(OptionSwitch.INSTANCE.fromBoolean(bool3.booleanValue()));
                    osdRepository3.getOsdInfoCache().setName(str);
                }
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.tb
            @Override // df0.g
            public final void accept(Object obj) {
                OsdRepository.R(lVar, obj);
            }
        });
        final OsdRepository$setBatCamOsd$2 osdRepository$setBatCamOsd$2 = new yf0.l<EmptyMap, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.OsdRepository$setBatCamOsd$2
            @Override // yf0.l
            public final Boolean invoke(EmptyMap it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ub
            @Override // df0.l
            public final Object apply(Object obj) {
                return OsdRepository.S(osdRepository$setBatCamOsd$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "private fun setBatCamOsd…      .map { true }\n    }");
        return qVarI0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    private final ze0.q<Boolean> V(final boolean dateEnable, final boolean textEnable, final String name, boolean isSupportOsdLogo) {
        ze0.q qVarO0 = t().z8(dateEnable, textEnable, name, isSupportOsdLogo).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.OsdRepository$setOsd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                OsdInfoCache osdInfoCache = this.this$0.getOsdInfoCache();
                OptionSwitch.Companion companion = OptionSwitch.INSTANCE;
                osdInfoCache.setEnable(companion.fromBoolean(dateEnable));
                this.this$0.getOsdInfoCache().setTextEnable(companion.fromBoolean(textEnable));
                this.this$0.getOsdInfoCache().setName(name);
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.rb
            @Override // df0.g
            public final void accept(Object obj) {
                OsdRepository.W(lVar, obj);
            }
        });
        final OsdRepository$setOsd$2 osdRepository$setOsd$2 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.OsdRepository$setOsd$2
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.sb
            @Override // df0.l
            public final Object apply(Object obj) {
                return OsdRepository.X(osdRepository$setOsd$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "private fun setOsd(\n    …      .map { true }\n    }");
        return qVarI0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean X(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    private final ze0.q<Boolean> Y(boolean logoEnable) {
        ze0.q qVarO0 = t().A8(logoEnable).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
        final OsdRepository$setOsdLogo$1 osdRepository$setOsdLogo$1 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.OsdRepository$setOsdLogo$1
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarO0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.vb
            @Override // df0.l
            public final Object apply(Object obj) {
                return OsdRepository.Z(osdRepository$setOsdLogo$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "getCameraClient().setOsd…            .map { true }");
        return qVarI0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    public final ze0.q<Boolean> L(boolean isBatCamOsd, boolean isSupportOsdLogo) {
        return isBatCamOsd ? I() : M(isSupportOsdLogo);
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final OsdInfoCache getOsdInfoCache() {
        return this.osdInfoCache;
    }

    public final ze0.q<Boolean> T(boolean isBatCamOsd, boolean dateEnable, boolean labelEnable, String text, boolean isSupportLogo) {
        return isBatCamOsd ? Q(Boolean.valueOf(dateEnable), null, Boolean.valueOf(labelEnable), text) : V(dateEnable, labelEnable, text, isSupportLogo);
    }

    public final ze0.q<Boolean> U(boolean isBatCamOsd, boolean logoEnable) {
        return isBatCamOsd ? Q(null, Boolean.valueOf(logoEnable), null, null) : Y(logoEnable);
    }
}
