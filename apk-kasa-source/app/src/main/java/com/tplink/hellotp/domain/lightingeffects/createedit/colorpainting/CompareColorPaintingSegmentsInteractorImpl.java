package com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting;

import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;
import pf0.f;

/* JADX INFO: compiled from: CompareColorPaintingSegmentsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0002*+B\u000f\u0012\u0006\u0010 \u001a\u00020\u001b¢\u0006\u0004\b'\u0010(J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J,\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016JS\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u00060\u0017j\u0002`\u00180\u00162\u0006\u0010\t\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006,"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/CompareColorPaintingSegmentsInteractorImpl;", "Lv8/a;", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/a;", "", "targetLength", "Lcom/tplinkra/iot/devices/common/LightState;", "defaultPaintValue", "", "S0", "lengthToCompare", "updatedLightStates", "existingLightStates", "", "R0", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "updatedSelections", "", "effectId", "editMode", "Lko/b;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "y", "(ILjava/util/List;Ljava/lang/String;Lcom/tplinkra/iot/devices/common/LightState;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/hellotp/data/lightingeffects/b;", "l", "Lcom/tplink/hellotp/data/lightingeffects/b;", "U0", "()Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "m", "Lpf0/f;", "T0", "()Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "deviceLightingEffectsHelper", "<init>", "(Lcom/tplink/hellotp/data/lightingeffects/b;)V", "n", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CompareColorPaintingSegmentsInteractorImpl extends v8.a implements a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f11376o = CompareColorPaintingSegmentsInteractorImpl.class.getSimpleName();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final f deviceLightingEffectsHelper;

    /* JADX INFO: compiled from: CompareColorPaintingSegmentsInteractor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/CompareColorPaintingSegmentsInteractorImpl$b;", "Ljava/util/Comparator;", "Lcom/tplinkra/iot/devices/common/LightState;", "lhs", "rhs", "", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class b implements Comparator<LightState> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(LightState lhs, LightState rhs) {
            j.h(lhs, "lhs");
            j.h(rhs, "rhs");
            org.apache.commons.lang.builder.a aVar = new org.apache.commons.lang.builder.a();
            Integer hue = lhs.getHue();
            j.g(hue, "lhs.hue");
            int iIntValue = hue.intValue();
            Integer hue2 = rhs.getHue();
            j.g(hue2, "rhs.hue");
            org.apache.commons.lang.builder.a aVarE = aVar.e(iIntValue, hue2.intValue());
            Integer saturation = lhs.getSaturation();
            j.g(saturation, "lhs.saturation");
            int iIntValue2 = saturation.intValue();
            Integer saturation2 = rhs.getSaturation();
            j.g(saturation2, "rhs.saturation");
            aVarE.e(iIntValue2, saturation2.intValue());
            return aVar.t();
        }
    }

    public CompareColorPaintingSegmentsInteractorImpl(com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository) {
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.deviceLightingEffectsHelper = kotlin.b.b(new yf0.a<DeviceLightingEffectsHelper>() { // from class: com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.CompareColorPaintingSegmentsInteractorImpl$deviceLightingEffectsHelper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final DeviceLightingEffectsHelper invoke() {
                return new DeviceLightingEffectsHelper();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean R0(int lengthToCompare, List<? extends LightState> updatedLightStates, List<? extends LightState> existingLightStates) {
        org.apache.commons.lang.builder.a aVar = new org.apache.commons.lang.builder.a();
        b bVar = new b();
        for (int i11 = 0; i11 < lengthToCompare; i11++) {
            aVar.h(updatedLightStates.get(i11), existingLightStates.get(i11), bVar);
        }
        return aVar.t() != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<LightState> S0(int targetLength, LightState defaultPaintValue) {
        ArrayList arrayList = new ArrayList();
        if (targetLength >= 0) {
            int i11 = 0;
            while (true) {
                LightState ls2 = LightState.builder().hue(defaultPaintValue.getHue()).saturation(defaultPaintValue.getSaturation()).brightness(defaultPaintValue.getBrightness()).relayState(defaultPaintValue.getRelayState()).build();
                j.g(ls2, "ls");
                arrayList.add(ls2);
                if (i11 == targetLength) {
                    break;
                }
                i11++;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceLightingEffectsHelper T0() {
        return (DeviceLightingEffectsHelper) this.deviceLightingEffectsHelper.getValue();
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public final com.tplink.hellotp.data.lightingeffects.b getLightingEffectsRepository() {
        return this.lightingEffectsRepository;
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.lightingEffectsRepository.c(scope);
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.a
    public Object y(int i11, List<? extends LightState> list, String str, LightState lightState, boolean z11, kotlin.coroutines.c<? super ko.b<Boolean, Exception>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new CompareColorPaintingSegmentsInteractorImpl$execute$2(z11, str, i11, this, list, lightState, null), cVar);
    }
}
