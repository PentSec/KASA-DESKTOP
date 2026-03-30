package com.tplink.hellotp.domain.lightingeffects;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.domain.templating.input.Color;
import com.tplink.hellotp.domain.templating.input.PredefinedEffectsTemplateInput;
import com.tplink.hellotp.domain.templating.input.PredefinedEffectsTemplateInputKt;
import com.tplink.hellotp.domain.templating.input.Speed;
import com.tplink.hellotp.util.r;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.common.attributes.ColorHSBAttributeValue;
import com.tplinkra.common.attributes.IntegerAttributeValue;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import com.tplinkra.lightingeffects.model.ColorSequence;
import com.tplinkra.lightingeffects.model.CustomizationSettings;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import com.tplinkra.lightingeffects.model.ExpansionStrategy;
import com.tplinkra.lightingeffects.model.LightingEffectSettings;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import com.tplinkra.lightingeffects.model.Segment;
import com.tplinkra.lightingeffects.model.Type;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import kotlin.random.Random;
import org.simpleframework.xml.strategy.Name;
import pf0.h;

/* JADX INFO: compiled from: LightingEffectExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0003\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0005\u001a\n\u0010\u0007\u001a\u00020\u0005*\u00020\u0005\u001a\f\u0010\t\u001a\u00020\b*\u00020\bH\u0002\u001a\f\u0010\u000b\u001a\u00020\n*\u00020\nH\u0002\u001a\n\u0010\r\u001a\u00020\f*\u00020\u0001\u001a\n\u0010\u000e\u001a\u00020\f*\u00020\u0005\u001a\f\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u0005\u001a\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u001a\u0012\u0010\u0016\u001a\u00020\u0015*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0011\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0017*\u00020\u0003\u001a$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00172\u0006\u0010\u0019\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0002\u001a\u001d\u0010\u001f\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001c\u0010$\u001a\u00020\u0005*\u00020\u00052\u0006\u0010!\u001a\u00020\u00112\b\b\u0002\u0010#\u001a\u00020\"\u001a\u0018\u0010&\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0005H\u0002\u001a\n\u0010'\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010(\u001a\u00020\u0005*\u00020\u0005¨\u0006)"}, d2 = {"Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "Lcom/tplinkra/iot/devices/lightingeffects/model/DeviceLightingEffect;", "t", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "s", "Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;", "r", "b", "Lcom/tplinkra/lightingeffects/model/LightingEffectSettings;", "d", "Lcom/tplinkra/lightingeffects/model/ColorSequence;", "c", "", "l", "j", "Lcom/tplink/hellotp/domain/templating/input/PredefinedEffectsTemplateInput;", "o", "", "numColors", "g", DefaultStatesBean.KEY_BRIGHTNESS, "Lpf0/j;", "p", "", "i", "colorSequence", "Lcom/tplinkra/common/attributes/ColorHSBAttributeValue;", LocalDBAbstractLightingEffect.COLORREGISTRY, "h", "", "hsb", "k", "([Ljava/lang/Integer;)Z", Name.LENGTH, "Lcom/tplinkra/lightingeffects/model/ExpansionStrategy;", LocalDBAbstractLightingEffect.EXPANSIONSTRATEGY, "f", MigrationParams.Trait.LIGHTING_EFFECT, "e", "m", "q", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: compiled from: LightingEffectExt.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11366a;

        static {
            int[] iArr = new int[ExpansionStrategy.values().length];
            try {
                iArr[ExpansionStrategy.REPEAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f11366a = iArr;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(((Color) t11).getH(), ((Color) t12).getH());
        }
    }

    public static final AbstractLightingEffect b(AbstractLightingEffect abstractLightingEffect) {
        j.h(abstractLightingEffect, "<this>");
        if (abstractLightingEffect instanceof CustomizedEffect) {
            CustomizedEffect customizedEffect = (CustomizedEffect) abstractLightingEffect;
            CustomizedEffect.CustomizedEffectBuilder customizedEffectBuilderMeta = CustomizedEffect.builder().id(customizedEffect.getId()).accountId(customizedEffect.getAccountId()).predefinedEffectId(customizedEffect.getPredefinedEffectId()).templateInput(customizedEffect.getTemplateInput()).createdOn(customizedEffect.getCreatedOn()).updatedOn(customizedEffect.getUpdatedOn()).expansionStrategy(customizedEffect.getExpansionStrategy()).meta(customizedEffect.getMeta());
            LightingEffectSettings settings = customizedEffect.getSettings();
            j.g(settings, "settings");
            CustomizedEffect customizedEffectBuild = customizedEffectBuilderMeta.settings(d(settings)).type(customizedEffect.getType()).segments(customizedEffect.getSegments()).colorRegistry(customizedEffect.getColorRegistry()).customization(customizedEffect.getCustomization()).animationType(customizedEffect.getAnimationType()).version(customizedEffect.getVersion()).build();
            j.g(customizedEffectBuild, "builder()\n              …                 .build()");
            return customizedEffectBuild;
        }
        if (abstractLightingEffect instanceof PredefinedEffect) {
            PredefinedEffect predefinedEffect = (PredefinedEffect) abstractLightingEffect;
            PredefinedEffect.PredefinedEffectBuilder predefinedEffectBuilderMeta = PredefinedEffect.builder().id(predefinedEffect.getId()).createdOn(predefinedEffect.getCreatedOn()).updatedOn(predefinedEffect.getUpdatedOn()).expansionStrategy(predefinedEffect.getExpansionStrategy()).meta(predefinedEffect.getMeta());
            LightingEffectSettings settings2 = predefinedEffect.getSettings();
            j.g(settings2, "settings");
            PredefinedEffect predefinedEffectBuild = predefinedEffectBuilderMeta.settings(d(settings2)).type(predefinedEffect.getType()).segments(predefinedEffect.getSegments()).colorRegistry(predefinedEffect.getColorRegistry()).customization(predefinedEffect.getCustomization()).animationType(predefinedEffect.getAnimationType()).version(predefinedEffect.getVersion()).active(predefinedEffect.getActive()).build();
            j.g(predefinedEffectBuild, "builder()\n              …                 .build()");
            return predefinedEffectBuild;
        }
        DeviceLightingEffect deviceLightingEffectR = r(abstractLightingEffect);
        DeviceLightingEffect.Builder builderMeta = DeviceLightingEffect.builder().sourceType(deviceLightingEffectR.getSourceType()).onOff(deviceLightingEffectR.getOnOff()).id(deviceLightingEffectR.getId()).createdOn(deviceLightingEffectR.getCreatedOn()).updatedOn(deviceLightingEffectR.getUpdatedOn()).expansionStrategy(deviceLightingEffectR.getExpansionStrategy()).meta(deviceLightingEffectR.getMeta());
        LightingEffectSettings settings3 = deviceLightingEffectR.getSettings();
        j.g(settings3, "deviceEffect.settings");
        DeviceLightingEffect deviceLightingEffectBuild = builderMeta.settings(d(settings3)).type(deviceLightingEffectR.getType()).segments(deviceLightingEffectR.getSegments()).colorRegistry(deviceLightingEffectR.getColorRegistry()).customization(deviceLightingEffectR.getCustomization()).animationType(deviceLightingEffectR.getAnimationType()).version(deviceLightingEffectR.getVersion()).build();
        j.g(deviceLightingEffectBuild, "builder()\n              …                 .build()");
        return deviceLightingEffectBuild;
    }

    private static final ColorSequence c(ColorSequence colorSequence) {
        ColorSequence colorSequenceBuild = ColorSequence.builder().sortBy(colorSequence.getSortBy()).order(colorSequence.getOrder()).seq(colorSequence.getSeq()).build();
        j.g(colorSequenceBuild, "builder()\n            .s…seq)\n            .build()");
        return colorSequenceBuild;
    }

    private static final LightingEffectSettings d(LightingEffectSettings lightingEffectSettings) {
        LightingEffectSettings.LightingEffectSettingsBuilder lightingEffectSettingsBuilderBackground = LightingEffectSettings.builder().transition(lightingEffectSettings.getTransition()).delay(lightingEffectSettings.getDelay()).color(lightingEffectSettings.getColor()).randomSeed(lightingEffectSettings.getRandomSeed()).background(lightingEffectSettings.getBackground());
        ColorSequence colorSequence = lightingEffectSettings.getColorSequence();
        j.g(colorSequence, "this.colorSequence");
        LightingEffectSettings lightingEffectSettingsBuild = lightingEffectSettingsBuilderBackground.colorSequence(c(colorSequence)).spread(lightingEffectSettings.getSpread()).repeat(lightingEffectSettings.getRepeat()).direction(lightingEffectSettings.getDirection()).build();
        j.g(lightingEffectSettingsBuild, "builder()\n            .t…ion)\n            .build()");
        return lightingEffectSettingsBuild;
    }

    private static final AbstractLightingEffect e(int i11, AbstractLightingEffect abstractLightingEffect) {
        List<Segment> segments = abstractLightingEffect.getSegments();
        int size = segments.size();
        List<ColorHSBAttributeValue> seq = abstractLightingEffect.getSettings().getColorSequence().getSeq();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i12 = 0;
        ColorHSBAttributeValue colorHSBAttributeValue = seq.get(0);
        Segment segment = segments.get(0);
        Integer newStart = segment.getStart();
        Integer newEnd = segment.getEnd();
        while (true) {
            j.g(newStart, "newStart");
            if (newStart.intValue() >= i11) {
                break;
            }
            ColorHSBAttributeValue newColorSequence = ColorHSBAttributeValue.builder().id(colorHSBAttributeValue.getId()).h(colorHSBAttributeValue.getH()).s(colorHSBAttributeValue.getS()).b(colorHSBAttributeValue.getB()).build();
            j.g(newColorSequence, "newColorSequence");
            arrayList2.add(newColorSequence);
            Segment segment2 = new Segment();
            arrayList.add(segment2);
            segment2.setStart(newStart);
            j.g(newEnd, "newEnd");
            if (newEnd.intValue() >= i11) {
                segment2.setEnd(Integer.valueOf(i11 - 1));
                break;
            }
            segment2.setEnd(newEnd);
            i12 = (i12 + 1) % size;
            Segment segment3 = segments.get(i12);
            newStart = Integer.valueOf(newEnd.intValue() + 1);
            int iIntValue = newStart.intValue();
            Integer end = segment3.getEnd();
            j.g(end, "repeatSegment.end");
            int iIntValue2 = iIntValue + end.intValue();
            Integer start = segment3.getStart();
            j.g(start, "repeatSegment.start");
            newEnd = Integer.valueOf(iIntValue2 - start.intValue());
            colorHSBAttributeValue = seq.get(i12);
        }
        abstractLightingEffect.setSegments(arrayList);
        abstractLightingEffect.getSettings().getColorSequence().setSeq(arrayList2);
        return abstractLightingEffect;
    }

    public static final AbstractLightingEffect f(AbstractLightingEffect abstractLightingEffect, int i11, ExpansionStrategy expansionStrategy) {
        j.h(abstractLightingEffect, "<this>");
        j.h(expansionStrategy, "expansionStrategy");
        return a.f11366a[expansionStrategy.ordinal()] == 1 ? e(i11, abstractLightingEffect) : abstractLightingEffect;
    }

    private static final PredefinedEffectsTemplateInput g(int i11) {
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(Integer.valueOf(Random.INSTANCE.nextInt(0, 360)));
        }
        ArrayList arrayList2 = new ArrayList(i11);
        for (int i13 = 0; i13 < i11; i13++) {
            arrayList2.add(Integer.valueOf(Random.INSTANCE.nextInt(0, 100)));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i14 = 0; i14 < i11; i14++) {
            arrayList3.add(new Color(Integer.valueOf(((Number) arrayList.get(i14)).intValue()), Integer.valueOf(((Number) arrayList2.get(i14)).intValue()), null));
        }
        return new PredefinedEffectsTemplateInput(arrayList3, new Speed(Integer.valueOf(Random.INSTANCE.nextInt(0, 100))), 0, 4, null);
    }

    private static final List<Integer> h(ColorSequence colorSequence, List<? extends ColorHSBAttributeValue> list) {
        ArrayList arrayList = new ArrayList();
        Integer[][] colorList = new DeviceLightingEffectsHelper().convertSequences(colorSequence, list);
        ArrayList arrayList2 = new ArrayList();
        j.g(colorList, "colorList");
        for (Integer[] it : colorList) {
            j.g(it, "it");
            arrayList2.add(Integer.valueOf(PredefinedEffectsTemplateInputKt.toRGBColor(new Color(it[0], it[1], Integer.valueOf(k(it) ? 0 : 100)))));
        }
        if (arrayList2.size() >= 8) {
            arrayList.addAll(CollectionsKt___CollectionsKt.k0(arrayList2, 8));
        } else {
            int size = arrayList2.size();
            ArrayList arrayList3 = new ArrayList();
            for (int i11 = 0; i11 < 8; i11++) {
                arrayList3.add(Integer.valueOf(((Number) arrayList2.get(i11 % size)).intValue()));
            }
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    public static final List<Integer> i(CustomizedEffect customizedEffect) {
        j.h(customizedEffect, "<this>");
        ArrayList arrayList = new ArrayList();
        if (j(customizedEffect)) {
            AbstractLightingEffect abstractLightingEffectQ = q(customizedEffect);
            ColorSequence colorSequence = abstractLightingEffectQ.getSettings().getColorSequence();
            j.g(colorSequence, "splitSegmentEffect.settings.colorSequence");
            List<ColorHSBAttributeValue> colorRegistry = abstractLightingEffectQ.getColorRegistry();
            j.g(colorRegistry, "splitSegmentEffect.colorRegistry");
            arrayList.addAll(h(colorSequence, colorRegistry));
        } else {
            PredefinedEffectsTemplateInput predefinedEffectsTemplateInputO = o(customizedEffect);
            List<Color> colors = predefinedEffectsTemplateInputO != null ? predefinedEffectsTemplateInputO.getColors() : null;
            List<Color> listI0 = colors != null ? CollectionsKt___CollectionsKt.i0(colors, new b()) : null;
            if (listI0 != null) {
                for (Color color : listI0) {
                    arrayList.add(Integer.valueOf(PredefinedEffectsTemplateInputKt.toRGBColor(new Color(color.getH(), color.getS(), 100))));
                }
            }
        }
        return arrayList;
    }

    public static final boolean j(AbstractLightingEffect abstractLightingEffect) {
        j.h(abstractLightingEffect, "<this>");
        String string = Type.STATIC.toString();
        Type type = abstractLightingEffect.getType();
        return j.c(string, type != null ? type.toString() : null);
    }

    private static final boolean k(Integer[] numArr) {
        return numArr[0].intValue() == 0 && numArr[1].intValue() == 0 && numArr[2].intValue() == 0;
    }

    public static final boolean l(DeviceLightingEffect deviceLightingEffect) {
        j.h(deviceLightingEffect, "<this>");
        return j.c(deviceLightingEffect.getSourceType(), LightingEffectType.PREDEFINED.getValue());
    }

    public static final AbstractLightingEffect m(AbstractLightingEffect abstractLightingEffect) {
        ColorSequence colorSequence;
        j.h(abstractLightingEffect, "<this>");
        List<Segment> existingSegments = abstractLightingEffect.getSegments();
        LightingEffectSettings settings = abstractLightingEffect.getSettings();
        List<ColorHSBAttributeValue> seq = (settings == null || (colorSequence = settings.getColorSequence()) == null) ? null : colorSequence.getSeq();
        List<Segment> list = existingSegments;
        if (list == null || list.isEmpty()) {
            return abstractLightingEffect;
        }
        List<ColorHSBAttributeValue> list2 = seq;
        if (list2 == null || list2.isEmpty()) {
            return abstractLightingEffect;
        }
        List<ColorHSBAttributeValue> colorRegistry = abstractLightingEffect.getColorRegistry();
        j.g(colorRegistry, "colorRegistry");
        List<ColorHSBAttributeValue> list3 = colorRegistry;
        ArrayList arrayList = new ArrayList(s.s(list3, 10));
        for (ColorHSBAttributeValue colorHSBAttributeValue : list3) {
            arrayList.add(h.a(colorHSBAttributeValue.getId(), colorHSBAttributeValue));
        }
        Map mapN = i0.n(arrayList);
        Comparator comparator = new Comparator() { // from class: com.tplink.hellotp.domain.lightingeffects.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.n((ColorHSBAttributeValue) obj, (ColorHSBAttributeValue) obj2);
            }
        };
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        j.g(existingSegments, "existingSegments");
        Segment segment = (Segment) CollectionsKt___CollectionsKt.L(existingSegments);
        ColorHSBAttributeValue colorHSBAttributeValue2 = (ColorHSBAttributeValue) CollectionsKt___CollectionsKt.L(seq);
        Segment curSegment = Segment.builder().start(segment.getStart()).end(segment.getEnd()).build();
        ColorHSBAttributeValue curColor = ColorHSBAttributeValue.builder().id(colorHSBAttributeValue2.getId()).h(colorHSBAttributeValue2.getH()).s(colorHSBAttributeValue2.getS()).b(colorHSBAttributeValue2.getB()).build();
        j.g(curSegment, "curSegment");
        arrayList2.add(curSegment);
        j.g(curColor, "curColor");
        arrayList3.add(curColor);
        int size = existingSegments.size();
        for (int i11 = 1; i11 < size; i11++) {
            Segment segment2 = existingSegments.get(i11);
            ColorHSBAttributeValue colorHSBAttributeValue3 = seq.get(i11);
            if (comparator.compare(mapN.get(curColor.getId()), mapN.get(colorHSBAttributeValue3.getId())) == 0) {
                curSegment.setEnd(segment2.getEnd());
            } else {
                Segment curSegment2 = Segment.builder().start(segment2.getStart()).end(segment2.getEnd()).build();
                j.g(curSegment2, "curSegment");
                arrayList2.add(curSegment2);
                ColorHSBAttributeValue curColor2 = ColorHSBAttributeValue.builder().id(colorHSBAttributeValue3.getId()).h(colorHSBAttributeValue3.getH()).s(colorHSBAttributeValue3.getS()).b(colorHSBAttributeValue3.getB()).build();
                j.g(curColor2, "curColor");
                arrayList3.add(curColor2);
                curSegment = curSegment2;
                curColor = curColor2;
            }
        }
        AbstractLightingEffect abstractLightingEffectB = b(abstractLightingEffect);
        abstractLightingEffectB.setSegments(arrayList2);
        abstractLightingEffectB.getSettings().getColorSequence().setSeq(arrayList3);
        return abstractLightingEffectB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(ColorHSBAttributeValue colorHSBAttributeValue, ColorHSBAttributeValue colorHSBAttributeValue2) {
        org.apache.commons.lang.builder.a aVar = new org.apache.commons.lang.builder.a();
        Integer absolute = colorHSBAttributeValue.getH().getAbsolute();
        j.g(absolute, "lhs.h.absolute");
        int iIntValue = absolute.intValue();
        Integer absolute2 = colorHSBAttributeValue2.getH().getAbsolute();
        j.g(absolute2, "rhs.h.absolute");
        aVar.e(iIntValue, absolute2.intValue());
        Integer absolute3 = colorHSBAttributeValue.getS().getAbsolute();
        j.g(absolute3, "lhs.s.absolute");
        int iIntValue2 = absolute3.intValue();
        Integer absolute4 = colorHSBAttributeValue2.getS().getAbsolute();
        j.g(absolute4, "rhs.s.absolute");
        aVar.e(iIntValue2, absolute4.intValue());
        Integer absolute5 = colorHSBAttributeValue.getB().getAbsolute();
        j.g(absolute5, "lhs.b.absolute");
        int iIntValue3 = absolute5.intValue();
        Integer absolute6 = colorHSBAttributeValue2.getB().getAbsolute();
        j.g(absolute6, "rhs.b.absolute");
        aVar.e(iIntValue3, absolute6.intValue());
        return aVar.t();
    }

    public static final PredefinedEffectsTemplateInput o(AbstractLightingEffect abstractLightingEffect) {
        IntegerAttributeValue colors;
        com.google.gson.j initialValues;
        IntegerAttributeValue colors2;
        j.h(abstractLightingEffect, "<this>");
        Integer absolute = null;
        if (!(abstractLightingEffect instanceof PredefinedEffect)) {
            if (abstractLightingEffect instanceof CustomizedEffect) {
                return (PredefinedEffectsTemplateInput) JsonUtils.b(((CustomizedEffect) abstractLightingEffect).getTemplateInput(), PredefinedEffectsTemplateInput.class);
            }
            return null;
        }
        PredefinedEffect predefinedEffect = (PredefinedEffect) abstractLightingEffect;
        CustomizationSettings customization = predefinedEffect.getCustomization();
        int iIntValue = 1;
        if (customization == null || (initialValues = customization.getInitialValues()) == null) {
            CustomizationSettings customization2 = predefinedEffect.getCustomization();
            if (customization2 != null && (colors = customization2.getColors()) != null) {
                absolute = colors.getAbsolute();
            }
            if (absolute != null) {
                j.g(absolute, "customization?.colors?.absolute ?: 1");
                iIntValue = absolute.intValue();
            }
            return g(iIntValue);
        }
        try {
            return (PredefinedEffectsTemplateInput) JsonUtils.b(initialValues, PredefinedEffectsTemplateInput.class);
        } catch (Exception e11) {
            r.b("LightingEffectExt", r.d(e11));
            CustomizationSettings customization3 = predefinedEffect.getCustomization();
            if (customization3 != null && (colors2 = customization3.getColors()) != null) {
                absolute = colors2.getAbsolute();
            }
            if (absolute != null) {
                j.g(absolute, "customization?.colors?.absolute ?: 1");
                iIntValue = absolute.intValue();
            }
            return g(iIntValue);
        }
    }

    public static final void p(AbstractLightingEffect abstractLightingEffect, int i11) {
        j.h(abstractLightingEffect, "<this>");
        if (abstractLightingEffect.getSettings() == null) {
            abstractLightingEffect.setSettings(LightingEffectSettings.builder().build());
        }
        LightingEffectSettings settings = abstractLightingEffect.getSettings();
        if (settings != null) {
            if (settings.getColor() == null) {
                settings.setColor(ColorHSBAttributeValue.builder().build());
            }
            if (settings.getColor().getB() == null) {
                settings.getColor().setB(IntegerAttributeValue.builder().build());
            }
            ColorHSBAttributeValue color = settings.getColor();
            IntegerAttributeValue b11 = color != null ? color.getB() : null;
            if (b11 == null) {
                return;
            }
            b11.setAbsolute(Integer.valueOf(i11));
        }
    }

    public static final AbstractLightingEffect q(AbstractLightingEffect abstractLightingEffect) {
        ColorSequence colorSequence;
        j.h(abstractLightingEffect, "<this>");
        List<Segment> segments = abstractLightingEffect.getSegments();
        LightingEffectSettings settings = abstractLightingEffect.getSettings();
        List<ColorHSBAttributeValue> seq = (settings == null || (colorSequence = settings.getColorSequence()) == null) ? null : colorSequence.getSeq();
        List<Segment> list = segments;
        boolean z11 = true;
        if (list == null || list.isEmpty()) {
            return abstractLightingEffect;
        }
        List<ColorHSBAttributeValue> list2 = seq;
        if (list2 != null && !list2.isEmpty()) {
            z11 = false;
        }
        if (z11) {
            return abstractLightingEffect;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = segments.size();
        for (int i11 = 0; i11 < size; i11++) {
            Segment segment = segments.get(i11);
            ColorHSBAttributeValue colorHSBAttributeValue = seq.get(i11);
            Integer start = segment.getStart();
            j.g(start, "seg.start");
            int iIntValue = start.intValue();
            Integer end = segment.getEnd();
            j.g(end, "seg.end");
            int iIntValue2 = end.intValue();
            if (iIntValue <= iIntValue2) {
                while (true) {
                    Segment curSegment = Segment.builder().start(Integer.valueOf(iIntValue)).end(Integer.valueOf(iIntValue)).build();
                    j.g(curSegment, "curSegment");
                    arrayList.add(curSegment);
                    ColorHSBAttributeValue curColor = ColorHSBAttributeValue.builder().id(colorHSBAttributeValue.getId()).h(colorHSBAttributeValue.getH()).s(colorHSBAttributeValue.getS()).b(colorHSBAttributeValue.getB()).build();
                    j.g(curColor, "curColor");
                    arrayList2.add(curColor);
                    if (iIntValue != iIntValue2) {
                        iIntValue++;
                    }
                }
            }
        }
        AbstractLightingEffect abstractLightingEffectB = b(abstractLightingEffect);
        abstractLightingEffectB.setSegments(arrayList);
        abstractLightingEffectB.getSettings().getColorSequence().setSeq(arrayList2);
        return abstractLightingEffectB;
    }

    public static final DeviceLightingEffect r(AbstractLightingEffect abstractLightingEffect) {
        j.h(abstractLightingEffect, "<this>");
        DeviceLightingEffect deviceLightingEffectBuild = DeviceLightingEffect.builder().sourceType(abstractLightingEffect instanceof PredefinedEffect ? LightingEffectType.PREDEFINED.getValue() : abstractLightingEffect instanceof CustomizedEffect ? LightingEffectType.CUSTOM.getValue() : abstractLightingEffect instanceof DeviceLightingEffect ? ((DeviceLightingEffect) abstractLightingEffect).getSourceType() : LightingEffectType.UNKNOWN.getValue()).onOff(1).id(abstractLightingEffect.getId()).createdOn(abstractLightingEffect.getCreatedOn()).updatedOn(abstractLightingEffect.getUpdatedOn()).expansionStrategy(abstractLightingEffect.getExpansionStrategy()).meta(abstractLightingEffect.getMeta()).settings(abstractLightingEffect.getSettings()).type(abstractLightingEffect.getType()).segments(abstractLightingEffect.getSegments()).colorRegistry(abstractLightingEffect.getColorRegistry()).customization(abstractLightingEffect.getCustomization()).animationType(abstractLightingEffect.getAnimationType()).version(abstractLightingEffect.getVersion()).build();
        j.g(deviceLightingEffectBuild, "builder()\n            .s…ion)\n            .build()");
        return deviceLightingEffectBuild;
    }

    public static final DeviceLightingEffect s(CustomizedEffect customizedEffect) {
        j.h(customizedEffect, "<this>");
        DeviceLightingEffect deviceLightingEffectBuild = DeviceLightingEffect.builder().sourceType(LightingEffectType.CUSTOM.getValue()).onOff(1).id(customizedEffect.getId()).createdOn(customizedEffect.getCreatedOn()).updatedOn(customizedEffect.getUpdatedOn()).expansionStrategy(customizedEffect.getExpansionStrategy()).meta(customizedEffect.getMeta()).settings(customizedEffect.getSettings()).type(customizedEffect.getType()).segments(customizedEffect.getSegments()).colorRegistry(customizedEffect.getColorRegistry()).customization(customizedEffect.getCustomization()).animationType(customizedEffect.getAnimationType()).version(customizedEffect.getVersion()).build();
        j.g(deviceLightingEffectBuild, "builder()\n            .s…ion)\n            .build()");
        return deviceLightingEffectBuild;
    }

    public static final DeviceLightingEffect t(PredefinedEffect predefinedEffect) {
        j.h(predefinedEffect, "<this>");
        DeviceLightingEffect deviceLightingEffectBuild = DeviceLightingEffect.builder().sourceType(LightingEffectType.PREDEFINED.getValue()).onOff(1).id(predefinedEffect.getId()).createdOn(predefinedEffect.getCreatedOn()).updatedOn(predefinedEffect.getUpdatedOn()).expansionStrategy(predefinedEffect.getExpansionStrategy()).meta(predefinedEffect.getMeta()).settings(predefinedEffect.getSettings()).type(predefinedEffect.getType()).segments(predefinedEffect.getSegments()).colorRegistry(predefinedEffect.getColorRegistry()).customization(predefinedEffect.getCustomization()).animationType(predefinedEffect.getAnimationType()).version(predefinedEffect.getVersion()).build();
        j.g(deviceLightingEffectBuild, "builder()\n            .s…ion)\n            .build()");
        return deviceLightingEffectBuild;
    }
}
