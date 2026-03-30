package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import ae.f;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.device.e;
import com.tplink.hellotp.features.lightingeffects.createedit.CreateEditSharedViewModel;
import com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment;
import com.tplink.hellotp.features.lightingeffects.createedit.base.c;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import th.a;
import th.c;
import u7.p;
import uh.a;
import uh.c;

/* JADX INFO: compiled from: CreateEditColorPaintingEffectFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u0004:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\u0012\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0017H\u0016R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/CreateEditColorPaintingEffectFragment;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/AbstractCreateEditCustomEffectFragment;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/c;", "", "Ye", "", "Ze", "Luh/a;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "jf", "Lth/a;", "ff", "Sd", "Landroid/view/ViewGroup;", "container", "Ve", "Le", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Llo/b;", "onEvent", "Lcom/tplinkra/iot/devices/common/LightState;", "y", "Lcom/tplinkra/iot/devices/common/LightState;", "paintToolValue", "<init>", "()V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CreateEditColorPaintingEffectFragment extends AbstractCreateEditCustomEffectFragment<b, a, c> implements c {
    private static final LightState B = LightState.builder().hue(39).saturation(50).relayState(1).build();
    private static final LightState H = LightState.builder().hue(0).saturation(0).brightness(0).build();

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private LightState paintToolValue;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Map<Integer, View> f18047z = new LinkedHashMap();

    private final int Ye() {
        CustomEffectViewModelData value = je().o().getValue();
        Integer numValueOf = value != null ? Integer.valueOf(value.getOverallBrightness()) : null;
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        LightState lightStateS = f.s(getDeviceContext());
        Integer brightness = lightStateS != null ? lightStateS.getBrightness() : null;
        return Math.max(brightness == null ? 100 : brightness.intValue(), 1);
    }

    private final String Ze() {
        try {
            String string = getResources().getString(p.lighting_effects_color_painting_default_name, 1);
            j.g(string, "resources.getString(R.st…\n                    , 1)");
            String str = (String) CollectionsKt___CollectionsKt.N(StringsKt__StringsKt.m0(string, new String[]{SSLClient.WHITE_SPACE}, false, 0, 6, null));
            return str == null ? "Painting" : str;
        } catch (Exception e11) {
            r.b(AbstractCreateEditCustomEffectFragment.INSTANCE.a(), r.d(e11));
            return "Painting";
        }
    }

    private final void ff(th.a aVar) {
        LightState lightState = null;
        if (aVar instanceof a.d) {
            b bVarFe = fe();
            LightState lightState2 = this.paintToolValue;
            if (lightState2 == null) {
                j.y("paintToolValue");
            } else {
                lightState = lightState2;
            }
            bVarFe.bb(new c.RgbPaintToolSelectedState(lightState));
            return;
        }
        if (aVar instanceof a.RgbColorSelected) {
            a.RgbColorSelected rgbColorSelected = (a.RgbColorSelected) aVar;
            if (rgbColorSelected.getLastFromUser()) {
                LightState lightState3 = this.paintToolValue;
                if (lightState3 == null) {
                    j.y("paintToolValue");
                    lightState3 = null;
                }
                lightState3.merge(rgbColorSelected.getLightState());
                LightState lightState4 = this.paintToolValue;
                if (lightState4 == null) {
                    j.y("paintToolValue");
                } else {
                    lightState = lightState4;
                }
                lightState.setBrightness(Integer.valueOf(Ye()));
            }
            fe().bb(new c.OffPaintToolSelectedState(false));
            return;
        }
        if (aVar instanceof a.OffColorSelected) {
            a.OffColorSelected offColorSelected = (a.OffColorSelected) aVar;
            if (offColorSelected.getActive()) {
                LightState lightState5 = this.paintToolValue;
                if (lightState5 == null) {
                    j.y("paintToolValue");
                } else {
                    lightState = lightState5;
                }
                lightState.merge(H);
            } else {
                LightState lightState6 = this.paintToolValue;
                if (lightState6 == null) {
                    j.y("paintToolValue");
                    lightState6 = null;
                }
                lightState6.merge(offColorSelected.getPreviousPaintValue());
                LightState lightState7 = this.paintToolValue;
                if (lightState7 == null) {
                    j.y("paintToolValue");
                } else {
                    lightState = lightState7;
                }
                lightState.setBrightness(Integer.valueOf(Ye()));
            }
            fe().bb(new c.OffPaintToolSelectedState(offColorSelected.getActive()));
            fe().bb(new c.RgbPaintToolActiveState(!offColorSelected.getActive()));
        }
    }

    private final void jf(uh.a aVar) {
        if (aVar instanceof a.ApplyColor) {
            a.ApplyColor applyColor = (a.ApplyColor) aVar;
            ColorPaintingSegment colorPaintingSegmentB = ColorPaintingSegment.b(applyColor.getSegment(), null, 0, false, 7, null);
            LightState originalPaintValue = LightState.builder().build();
            LightState lightState = this.paintToolValue;
            if (lightState == null) {
                j.y("paintToolValue");
                lightState = null;
            }
            originalPaintValue.merge(lightState);
            DeviceContext deviceContext = getDeviceContext();
            if (deviceContext != null) {
                a aVarCe = ce();
                j.g(originalPaintValue, "originalPaintValue");
                aVarCe.s1(deviceContext, colorPaintingSegmentB, originalPaintValue, applyColor.getForce());
            }
        }
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment
    /* JADX INFO: renamed from: Le, reason: merged with bridge method [inline-methods] */
    public a Ad() {
        com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository = (com.tplink.hellotp.data.lightingeffects.b) this.f21517a.h().get(com.tplink.hellotp.data.lightingeffects.b.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.c saveColorPaintingEffectInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.c) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.c.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.b previewColorPaintingEffectInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.b) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.b.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.c sanitizeEffectNameInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.c) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.c.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b syncDeviceEffectsInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a lightingEffectUsageInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.a compareColorPaintingSegmentsInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.a) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.a.class);
        e eVar = new e(0.0d, 100.0d, 0.0d, 0.0d, 13, null);
        String strZe = Ze();
        zd0.a aVarT = zd0.a.t(this.f21517a);
        j.g(aVarT, "getAppConfig(app)");
        j.g(lightingEffectsRepository, "lightingEffectsRepository");
        j.g(previewColorPaintingEffectInteractor, "previewColorPaintingEffectInteractor");
        j.g(saveColorPaintingEffectInteractor, "saveColorPaintingEffectInteractor");
        j.g(sanitizeEffectNameInteractor, "sanitizeEffectNameInteractor");
        j.g(syncDeviceEffectsInteractor, "syncDeviceEffectsInteractor");
        j.g(lightingEffectUsageInteractor, "lightingEffectUsageInteractor");
        j.g(compareColorPaintingSegmentsInteractor, "compareColorPaintingSegmentsInteractor");
        CreateEditSharedViewModel createEditSharedViewModelJe = je();
        DeviceContext deviceContext = getDeviceContext();
        LightState lightState = this.paintToolValue;
        if (lightState == null) {
            j.y("paintToolValue");
            lightState = null;
        }
        return new CreateEditColorPaintingEffectPresenter(aVarT, lightingEffectsRepository, previewColorPaintingEffectInteractor, saveColorPaintingEffectInteractor, sanitizeEffectNameInteractor, syncDeviceEffectsInteractor, lightingEffectUsageInteractor, compareColorPaintingSegmentsInteractor, strZe, eVar, createEditSharedViewModelJe, deviceContext, lightState);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment
    public int Sd() {
        return u7.j.fragment_color_painting_effect_create_edit;
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment
    /* JADX INFO: renamed from: Ve, reason: merged with bridge method [inline-methods] */
    public b Cd(ViewGroup container) {
        j.h(container, "container");
        return new CreateEditColorPaintingEffectProxyView(container, Ed());
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment
    public void _$_clearFindViewByIdCache() {
        this.f18047z.clear();
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LightState.Builder builder = LightState.builder();
        LightState lightState = B;
        LightState lightStateBuild = builder.hue(lightState.getHue()).saturation(lightState.getSaturation()).brightness(Integer.valueOf(Ye())).relayState(lightState.getRelayState()).build();
        j.g(lightStateBuild, "builder()\n              …\n                .build()");
        this.paintToolValue = lightStateBuild;
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment, com.tplink.hellotp.features.lightingeffects.createedit.base.d, lo.d
    public void onEvent(lo.b event) {
        j.h(event, "event");
        if (event instanceof c.Loaded) {
            fe().B8(new c.DataState(((c.Loaded) event).getViewModelData().c()));
        } else if (event instanceof c.g) {
            DeviceContext deviceContext = getDeviceContext();
            CustomEffectViewModelData value = je().o().getValue();
            if (deviceContext != null && value != null) {
                a aVarCe = ce();
                String strGd = Gd();
                LightState DEFAULT_VALUE = B;
                j.g(DEFAULT_VALUE, "DEFAULT_VALUE");
                aVarCe.b3(deviceContext, strGd, value, DEFAULT_VALUE, Ed());
                return;
            }
        } else if (event instanceof uh.a) {
            jf((uh.a) event);
        } else if (event instanceof th.a) {
            ff((th.a) event);
        }
        super.onEvent(event);
    }
}
