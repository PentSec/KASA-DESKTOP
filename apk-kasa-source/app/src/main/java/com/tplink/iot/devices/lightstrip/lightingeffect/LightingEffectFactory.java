package com.tplink.iot.devices.lightstrip.lightingeffect;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.devices.lightstrip.adapter.PredefinedEffectsAdapter;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.LightStripLightingEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.AbstractLightingEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectMeta;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectSettings;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import cr.d;
import cr.e;
import hr.ColorPaintingItem;
import hr.CustomizedEffectsItem;
import hr.NormalColorItem;
import hr.PredefinedEffectsItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import s7.a;
import s7.b;
import yf0.l;

/* JADX INFO: compiled from: LightingEffectFactory.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b%\u0010&J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001a\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002J\u001c\u0010\u0010\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ$\u0010\u0013\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ,\u0010\u0017\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\r0\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\rJ\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\rJ\u0016\u0010\u001d\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u001cJ\u0016\u0010\u001e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002J,\u0010!\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001fR\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/lightingeffect/LightingEffectFactory;", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "effect", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lpf0/j;", "h", "", "isSupportSegment", "predefinedEffectName", "e", "effectName", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/ColorPaintingSegment;", LocalDBAbstractLightingEffect.SEGMENTS, "d", "originEffect", "newColorSegments", "i", "", "colorList", "Lkotlin/Pair;", "g", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "presets", "Lir/a;", "f", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "c", "a", "Lkotlin/Function1;", "predefinedEffectGetter", "b", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/attributes/IntegerAttributeValue;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/attributes/IntegerAttributeValue;", "LIGHTNING_EFFECT_RANDOM_SEED", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LightingEffectFactory f40185a = new LightingEffectFactory();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final IntegerAttributeValue LIGHTNING_EFFECT_RANDOM_SEED;

    static {
        IntegerAttributeValue integerAttributeValue = new IntegerAttributeValue();
        integerAttributeValue.setAbsolute((Integer) 50);
        LIGHTNING_EFFECT_RANDOM_SEED = integerAttributeValue;
    }

    private LightingEffectFactory() {
    }

    private final boolean e(boolean isSupportSegment, String predefinedEffectName) {
        return !isSupportSegment && j.c("Lightning", predefinedEffectName);
    }

    private final void h(CustomizedEffect customizedEffect, String str) {
        customizedEffect.setMeta(LightingEffectMeta.builder().alias(str).build());
    }

    public final void a(boolean z11, CustomizedEffect effect) {
        j.h(effect, "effect");
        a aVarA = b.a(u10.a.g(), LightingEffectRepository.class);
        j.g(aVarA, "create(TPAppCloudContext…ctRepository::class.java)");
        b(z11, effect, new LightingEffectFactory$adjustLightningEffectIfNeeded$1((LightingEffectRepository) aVarA));
    }

    public final void b(boolean z11, CustomizedEffect effect, l<? super String, ? extends PredefinedEffect> predefinedEffectGetter) {
        LightingEffectSettings settings;
        LightingEffectMeta meta;
        j.h(effect, "effect");
        j.h(predefinedEffectGetter, "predefinedEffectGetter");
        String predefinedEffectId = effect.getPredefinedEffectId();
        String alias = null;
        PredefinedEffect predefinedEffectInvoke = predefinedEffectId != null ? predefinedEffectGetter.invoke(predefinedEffectId) : null;
        if (predefinedEffectInvoke != null && (meta = predefinedEffectInvoke.getMeta()) != null) {
            alias = meta.getAlias();
        }
        if (!e(z11, alias) || (settings = effect.getSettings()) == null) {
            return;
        }
        settings.setRandomSeed(LIGHTNING_EFFECT_RANDOM_SEED);
    }

    public final void c(boolean z11, PredefinedEffect effect) {
        LightingEffectSettings settings;
        j.h(effect, "effect");
        LightingEffectMeta meta = effect.getMeta();
        if (!e(z11, meta != null ? meta.getAlias() : null) || (settings = effect.getSettings()) == null) {
            return;
        }
        settings.setRandomSeed(LIGHTNING_EFFECT_RANDOM_SEED);
    }

    public final CustomizedEffect d(String effectName, List<ColorPaintingSegment> segments) {
        j.h(effectName, "effectName");
        j.h(segments, "segments");
        List<ColorPaintingSegment> list = segments;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ColorPaintingSegment) it.next()).getLightState());
        }
        LightStripLightingEffect lightStripLightingEffectQ = new e().Q(com.tplink.iot.devices.lightstrip.lightingeffect.common.a.a().h(1).g(arrayList).f());
        CustomizedEffect customEffect = CustomizedEffect.builder().colorRegistry(lightStripLightingEffectQ.getColorRegistry()).customization(lightStripLightingEffectQ.getCustomization()).expansionStrategy(lightStripLightingEffectQ.getExpansionStrategy()).segments(lightStripLightingEffectQ.getSegments()).type(lightStripLightingEffectQ.getType()).settings(lightStripLightingEffectQ.getSettings()).build();
        j.g(customEffect, "customEffect");
        h(customEffect, effectName);
        d.K(customEffect, true);
        AbstractLightingEffect abstractLightingEffectT = d.t(customEffect);
        j.f(abstractLightingEffectT, "null cannot be cast to non-null type com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect");
        return (CustomizedEffect) abstractLightingEffectT;
    }

    public final List<ir.a> f(List<? extends LightStateBean> presets) {
        String title;
        j.h(presets, "presets");
        ArrayList arrayList = new ArrayList();
        for (LightStateBean lightStateBean : presets) {
            LightingEffectData lightingEffectData = lightStateBean.getLightingEffectData();
            if (lightingEffectData != null) {
                List<Integer> listV = d.v(lightingEffectData);
                String str = "";
                if (d.r(lightingEffectData)) {
                    Pair<List<Integer>, List<Integer>> pairG = g(listV);
                    ColorPaintingItem colorPaintingItem = new ColorPaintingItem("", CollectionsKt___CollectionsKt.q0(pairG.component1()), CollectionsKt___CollectionsKt.q0(pairG.component2()), CustomizedEffect.builder().id(lightingEffectData.f67957id).build());
                    colorPaintingItem.i(lightingEffectData);
                    arrayList.add(colorPaintingItem);
                } else {
                    PredefinedEffectsItem predefinedEffectsItemB = PredefinedEffectsAdapter.INSTANCE.b(lightingEffectData.name);
                    Integer num = lightingEffectData.custom;
                    if (num != null && num.intValue() == 0) {
                        PredefinedEffect predefinedEffectBuild = PredefinedEffect.builder().id(lightingEffectData.f67957id).build();
                        if (predefinedEffectsItemB != null && (title = predefinedEffectsItemB.getTitle()) != null) {
                            str = title;
                        }
                        PredefinedEffectsItem predefinedEffectsItem = new PredefinedEffectsItem(str, predefinedEffectsItemB != null ? predefinedEffectsItemB.getImgId() : 0, predefinedEffectBuild);
                        predefinedEffectsItem.m(lightingEffectData);
                        arrayList.add(predefinedEffectsItem);
                    } else {
                        CustomizedEffectsItem customizedEffectsItem = new CustomizedEffectsItem("", CollectionsKt___CollectionsKt.q0(listV), CustomizedEffect.builder().id(lightingEffectData.f67957id).build());
                        customizedEffectsItem.h(lightingEffectData);
                        arrayList.add(customizedEffectsItem);
                    }
                }
            } else {
                LightStateBean lightStateBean2 = new LightStateBean(lightStateBean.getHue(), lightStateBean.getSaturation(), lightStateBean.getColorTemp(), lightStateBean.getBrightness());
                arrayList.add(new NormalColorItem(d.y(lightStateBean2, null, 1, null), lightStateBean2));
            }
        }
        return arrayList;
    }

    public final Pair<List<Integer>, List<Integer>> g(List<Integer> colorList) {
        j.h(colorList, "colorList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Integer> it = colorList.iterator();
        Integer numValueOf = null;
        int i11 = 0;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (numValueOf != null && iIntValue == numValueOf.intValue()) {
                i11++;
            } else {
                arrayList.add(Integer.valueOf(iIntValue));
                if (numValueOf != null) {
                    arrayList2.add(Integer.valueOf(i11));
                }
                numValueOf = Integer.valueOf(iIntValue);
                i11 = 1;
            }
        }
        arrayList2.add(Integer.valueOf(i11));
        return new Pair<>(arrayList, arrayList2);
    }

    public final CustomizedEffect i(String effectName, CustomizedEffect originEffect, List<ColorPaintingSegment> newColorSegments) {
        j.h(effectName, "effectName");
        j.h(originEffect, "originEffect");
        j.h(newColorSegments, "newColorSegments");
        List<ColorPaintingSegment> list = newColorSegments;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ColorPaintingSegment) it.next()).getLightState());
        }
        LightStripLightingEffect lightStripLightingEffectQ = new e().Q(com.tplink.iot.devices.lightstrip.lightingeffect.common.a.a().h(1).g(arrayList).f());
        originEffect.setColorRegistry(lightStripLightingEffectQ.getColorRegistry());
        LightingEffectSettings settings = originEffect.getSettings();
        if (settings != null) {
            LightingEffectSettings settings2 = lightStripLightingEffectQ.getSettings();
            settings.setColorSequence(settings2 != null ? settings2.getColorSequence() : null);
        }
        originEffect.setSegments(lightStripLightingEffectQ.getSegments());
        d.K(originEffect, false);
        f40185a.h(originEffect, effectName);
        AbstractLightingEffect abstractLightingEffectT = d.t(originEffect);
        j.f(abstractLightingEffectT, "null cannot be cast to non-null type com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect");
        return (CustomizedEffect) abstractLightingEffectT;
    }
}
