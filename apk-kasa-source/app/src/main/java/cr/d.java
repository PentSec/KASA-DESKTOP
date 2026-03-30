package cr;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.devices.lightstrip.lightingeffect.LightingEffectFactory;
import com.tplink.iot.devices.lightstrip.lightingeffect.fromkasa.LightingEffectType;
import com.tplink.iot.devices.lightstrip.lightingeffect.template.LEColor;
import com.tplink.iot.devices.lightstrip.lightingeffect.template.PredefinedEffectsTemplateInput;
import com.tplink.iot.devices.lightstrip.lightingeffect.template.PredefinedEffectsTemplateInputKt;
import com.tplink.iot.devices.lightstrip.lightingeffect.template.Speed;
import com.tplink.iot.devices.lightstrip.view.effects.e0;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.LightStripLightingEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.ColorHSBAttributeValue;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.AbstractLightingEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.ColorSequence;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizationSettings;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.ExpansionStrategy;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectSettings;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Segment;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Type;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import com.tplinkra.common.attributes.IntegerAttributeValue;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import g80.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.i0;
import kotlin.collections.m;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import kotlin.random.Random;
import kotlin.text.t;
import org.simpleframework.xml.strategy.Name;
import pf0.h;
import v00.HSB;

/* JADX INFO: compiled from: LightingEffectExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0003\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0005\u001a\n\u0010\b\u001a\u00020\u0007*\u00020\u0003\u001a\n\u0010\t\u001a\u00020\u0007*\u00020\u0000\u001a\n\u0010\n\u001a\u00020\u0001*\u00020\u0007\u001a\u0010\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\u0007\u001a\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\u0007\u001a\u0019\u0010\u0011\u001a\u00020\u0010*\b\u0012\u0004\u0012\u00020\f0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\n\u0010\u0013\u001a\u00020\u0005*\u00020\u0005\u001a\f\u0010\u0015\u001a\u00020\u0014*\u00020\u0014H\u0002\u001a\f\u0010\u0017\u001a\u00020\u0016*\u00020\u0016H\u0002\u001a\n\u0010\u0018\u001a\u00020\f*\u00020\u0003\u001a\n\u0010\u0019\u001a\u00020\f*\u00020\u0000\u001a\u000e\u0010\u001b\u001a\u00020\f*\u0004\u0018\u00010\u001aH\u0002\u001a\n\u0010\u001d\u001a\u00020\u001c*\u00020\u0005\u001a\u001f\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u000f*\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\f\u0010 \u001a\u0004\u0018\u00010\u001a*\u00020\u0005\u001a\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\fH\u0002\u001a\u0010\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\u0003\u001a$\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010$\u001a\u00020\u00162\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u000bH\u0002\u001a\u001c\u0010+\u001a\u00020\u0005*\u00020\u00052\u0006\u0010(\u001a\u00020\f2\b\b\u0002\u0010*\u001a\u00020)\u001a\u0018\u0010-\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u0005H\u0002\u001a\n\u0010.\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010/\u001a\u00020\u0005*\u00020\u0005\u001a\u0012\u00102\u001a\u000201*\u00020\u00032\u0006\u00100\u001a\u00020\u001c\u001a\u0018\u00106\u001a\u00020\f*\u0002032\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0007\u001a\n\u00107\u001a\u00020\f*\u00020\u0007\u001a\n\u00108\u001a\u00020\u001c*\u00020\u0007\u001a\u0012\u0010:\u001a\u00020\u0000*\u00020\u00002\u0006\u00109\u001a\u00020\u001c\u001a\u0012\u0010;\u001a\u00020\u0003*\u00020\u00032\u0006\u00109\u001a\u00020\u001c\u001a(\u0010>\u001a\u00020\u0003*\u00020\u00032\u0006\u00109\u001a\u00020\u001c2\u0014\u0010=\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0006\u0012\u0004\u0018\u00010\u00000<\u001a\n\u0010@\u001a\u00020?*\u00020\u0000\u001a\n\u0010A\u001a\u00020?*\u00020\u0003¨\u0006B"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/LightStripLightingEffect;", ExifInterface.LONGITUDE_EAST, "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "D", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/AbstractLightingEffect;", "C", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "F", "G", "H", "", "", "w", "v", "", "Lv00/a;", "B", "([Ljava/lang/Integer;)Lv00/a;", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/LightingEffectSettings;", "g", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/ColorSequence;", "f", "k", "l", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/PredefinedEffectsTemplateInput;", "j", "", "s", "n", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/AbstractLightingEffect;)[[Ljava/lang/Integer;", "z", "numColors", "m", "p", "colorSequence", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/attributes/ColorHSBAttributeValue;", LocalDBAbstractLightingEffect.COLORREGISTRY, "o", Name.LENGTH, "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/ExpansionStrategy;", LocalDBAbstractLightingEffect.EXPANSIONSTRATEGY, "i", MigrationParams.Trait.LIGHTING_EFFECT, "h", "t", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "create", "Lpf0/j;", "K", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "", "deviceIdMD5", "x", "q", "r", "isSupportSegment", "d", "b", "Lkotlin/Function1;", "predefinedEffectGetter", "c", "Lcom/tplinkra/iot/devices/lightingeffects/model/DeviceLightingEffect;", "J", "I", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class d {

    /* JADX INFO: compiled from: LightingEffectExt.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f74029a;

        static {
            int[] iArr = new int[ExpansionStrategy.values().length];
            try {
                iArr[ExpansionStrategy.REPEAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f74029a = iArr;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(((LEColor) t11).getH(), ((LEColor) t12).getH());
        }
    }

    public static final AbstractLightingEffect A(AbstractLightingEffect abstractLightingEffect) {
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
        if (z11 || segments.size() != seq.size()) {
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
        AbstractLightingEffect abstractLightingEffectE = e(abstractLightingEffect);
        abstractLightingEffectE.setSegments(arrayList);
        abstractLightingEffectE.getSettings().getColorSequence().setSeq(arrayList2);
        return abstractLightingEffectE;
    }

    private static final HSB B(Integer[] numArr) {
        Integer num = (Integer) m.v(numArr, 0);
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = (Integer) m.v(numArr, 1);
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        Integer num3 = (Integer) m.v(numArr, 2);
        return new HSB(iIntValue, iIntValue2, num3 != null ? num3.intValue() : 100);
    }

    public static final LightStripLightingEffect C(AbstractLightingEffect abstractLightingEffect) {
        j.h(abstractLightingEffect, "<this>");
        LightStripLightingEffect lightStripLightingEffectBuild = LightStripLightingEffect.builder().sourceType(abstractLightingEffect instanceof PredefinedEffect ? LightingEffectType.PREDEFINED.getValue() : abstractLightingEffect instanceof CustomizedEffect ? LightingEffectType.CUSTOM.getValue() : abstractLightingEffect instanceof LightStripLightingEffect ? ((LightStripLightingEffect) abstractLightingEffect).getSourceType() : LightingEffectType.UNKNOWN.getValue()).onOff(1).id(abstractLightingEffect.getId()).createdOn(abstractLightingEffect.getCreatedOn()).updatedOn(abstractLightingEffect.getUpdatedOn()).expansionStrategy(abstractLightingEffect.getExpansionStrategy()).meta(abstractLightingEffect.getMeta()).settings(abstractLightingEffect.getSettings()).type(abstractLightingEffect.getType()).segments(abstractLightingEffect.getSegments()).colorRegistry(abstractLightingEffect.getColorRegistry()).customization(abstractLightingEffect.getCustomization()).animationType(abstractLightingEffect.getAnimationType()).version(abstractLightingEffect.getVersion()).build();
        j.g(lightStripLightingEffectBuild, "builder()\n            .s…ion)\n            .build()");
        return lightStripLightingEffectBuild;
    }

    public static final LightStripLightingEffect D(CustomizedEffect customizedEffect) {
        j.h(customizedEffect, "<this>");
        LightStripLightingEffect lightStripLightingEffectBuild = LightStripLightingEffect.builder().sourceType(LightingEffectType.CUSTOM.getValue()).onOff(1).id(customizedEffect.getId()).createdOn(customizedEffect.getCreatedOn()).updatedOn(customizedEffect.getUpdatedOn()).expansionStrategy(customizedEffect.getExpansionStrategy()).meta(customizedEffect.getMeta()).settings(customizedEffect.getSettings()).type(customizedEffect.getType()).segments(customizedEffect.getSegments()).colorRegistry(customizedEffect.getColorRegistry()).customization(customizedEffect.getCustomization()).animationType(customizedEffect.getAnimationType()).version(customizedEffect.getVersion()).build();
        j.g(lightStripLightingEffectBuild, "builder()\n            .s…ion)\n            .build()");
        return lightStripLightingEffectBuild;
    }

    public static final LightStripLightingEffect E(PredefinedEffect predefinedEffect) {
        j.h(predefinedEffect, "<this>");
        LightStripLightingEffect lightStripLightingEffectBuild = LightStripLightingEffect.builder().sourceType(LightingEffectType.PREDEFINED.getValue()).onOff(1).id(predefinedEffect.getId()).createdOn(predefinedEffect.getCreatedOn()).updatedOn(predefinedEffect.getUpdatedOn()).expansionStrategy(predefinedEffect.getExpansionStrategy()).meta(predefinedEffect.getMeta()).settings(predefinedEffect.getSettings()).type(predefinedEffect.getType()).segments(predefinedEffect.getSegments()).colorRegistry(predefinedEffect.getColorRegistry()).customization(predefinedEffect.getCustomization()).animationType(predefinedEffect.getAnimationType()).version(predefinedEffect.getVersion()).build();
        j.g(lightStripLightingEffectBuild, "builder()\n            .s…ion)\n            .build()");
        return lightStripLightingEffectBuild;
    }

    public static final LightingEffectData F(CustomizedEffect customizedEffect) {
        j.h(customizedEffect, "<this>");
        int iK = k(customizedEffect);
        LightingEffectData lightingEffectDataA = jr.c.a(D(customizedEffect));
        String name = lightingEffectDataA.name;
        String strB = null;
        if (name != null) {
            j.g(name, "name");
            strB = LightingEffectRepository.Companion.b(LightingEffectRepository.INSTANCE, name, 0, 2, null);
        }
        lightingEffectDataA.name = strB;
        lightingEffectDataA.display_colors = n(customizedEffect);
        lightingEffectDataA.brightness = Integer.valueOf(iK);
        j.g(lightingEffectDataA, "convert(this.transform()…= overallBrightness\n    }");
        return lightingEffectDataA;
    }

    public static final LightingEffectData G(PredefinedEffect predefinedEffect) {
        j.h(predefinedEffect, "<this>");
        int iL = l(predefinedEffect);
        LightingEffectData lightingEffectDataA = jr.c.a(E(predefinedEffect));
        String name = lightingEffectDataA.name;
        String strB = null;
        if (name != null) {
            j.g(name, "name");
            strB = LightingEffectRepository.Companion.b(LightingEffectRepository.INSTANCE, name, 0, 2, null);
        }
        lightingEffectDataA.name = strB;
        lightingEffectDataA.display_colors = n(predefinedEffect);
        lightingEffectDataA.brightness = Integer.valueOf(iL);
        j.g(lightingEffectDataA, "convert(this.transform()…= overallBrightness\n    }");
        return lightingEffectDataA;
    }

    public static final LightStripLightingEffect H(LightingEffectData lightingEffectData) {
        j.h(lightingEffectData, "<this>");
        LightStripLightingEffect lightStripLightingEffectB = jr.c.b(lightingEffectData);
        j.g(lightStripLightingEffectB, "convert(this)");
        return lightStripLightingEffectB;
    }

    public static final DeviceLightingEffect I(CustomizedEffect customizedEffect) {
        j.h(customizedEffect, "<this>");
        qb0.a.q("LightStrip", "transformIntoKasaDeviceLightingEffect CustomizedEffect: " + l.k(customizedEffect));
        DeviceLightingEffect deviceLightingEffect = (DeviceLightingEffect) xc0.b.d(xc0.b.g(customizedEffect), DeviceLightingEffect.class);
        if (deviceLightingEffect == null) {
            deviceLightingEffect = new DeviceLightingEffect();
        }
        deviceLightingEffect.setSourceType(LightingEffectType.CUSTOM.getValue());
        deviceLightingEffect.setOnOff(1);
        qb0.a.q("LightStrip", "transformIntoKasaDeviceLightingEffect: " + l.k(deviceLightingEffect));
        return deviceLightingEffect;
    }

    public static final DeviceLightingEffect J(PredefinedEffect predefinedEffect) {
        j.h(predefinedEffect, "<this>");
        qb0.a.q("LightStrip", "transformIntoKasaDeviceLightingEffect PredefinedEffect: " + l.k(predefinedEffect));
        int iL = l(predefinedEffect);
        DeviceLightingEffect deviceLightingEffect = (DeviceLightingEffect) xc0.b.d(xc0.b.g(predefinedEffect), DeviceLightingEffect.class);
        if (deviceLightingEffect == null) {
            deviceLightingEffect = new DeviceLightingEffect();
        }
        deviceLightingEffect.setSourceType(LightingEffectType.PREDEFINED.getValue());
        deviceLightingEffect.setOnOff(1);
        List<com.tplinkra.common.attributes.ColorHSBAttributeValue> colorRegistry = deviceLightingEffect.getColorRegistry();
        if (colorRegistry != null) {
            j.g(colorRegistry, "colorRegistry");
            Iterator<T> it = colorRegistry.iterator();
            while (it.hasNext()) {
                IntegerAttributeValue b11 = ((com.tplinkra.common.attributes.ColorHSBAttributeValue) it.next()).getB();
                if (b11 != null) {
                    b11.setAbsolute(Integer.valueOf(iL));
                }
            }
        }
        qb0.a.q("LightStrip", "transformIntoKasaDeviceLightingEffect: " + l.k(deviceLightingEffect));
        return deviceLightingEffect;
    }

    public static final void K(CustomizedEffect customizedEffect, boolean z11) {
        j.h(customizedEffect, "<this>");
        if (!z11) {
            customizedEffect.setUpdatedOn(Long.valueOf(System.currentTimeMillis()));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        customizedEffect.setCreatedOn(Long.valueOf(jCurrentTimeMillis));
        customizedEffect.setUpdatedOn(Long.valueOf(jCurrentTimeMillis));
    }

    public static final CustomizedEffect b(CustomizedEffect customizedEffect, boolean z11) {
        j.h(customizedEffect, "<this>");
        LightingEffectFactory.f40185a.a(z11, customizedEffect);
        return customizedEffect;
    }

    public static final CustomizedEffect c(CustomizedEffect customizedEffect, boolean z11, yf0.l<? super String, ? extends PredefinedEffect> predefinedEffectGetter) {
        j.h(customizedEffect, "<this>");
        j.h(predefinedEffectGetter, "predefinedEffectGetter");
        LightingEffectFactory.f40185a.b(z11, customizedEffect, predefinedEffectGetter);
        return customizedEffect;
    }

    public static final PredefinedEffect d(PredefinedEffect predefinedEffect, boolean z11) {
        j.h(predefinedEffect, "<this>");
        LightingEffectFactory.f40185a.c(z11, predefinedEffect);
        return predefinedEffect;
    }

    public static final AbstractLightingEffect e(AbstractLightingEffect abstractLightingEffect) {
        j.h(abstractLightingEffect, "<this>");
        if (abstractLightingEffect instanceof CustomizedEffect) {
            CustomizedEffect customizedEffect = (CustomizedEffect) abstractLightingEffect;
            CustomizedEffect.CustomizedEffectBuilder customizedEffectBuilderMeta = CustomizedEffect.builder().id(customizedEffect.getId()).accountId(customizedEffect.getAccountId()).predefinedEffectId(customizedEffect.getPredefinedEffectId()).templateInput(customizedEffect.getTemplateInput()).createdOn(customizedEffect.getCreatedOn()).updatedOn(customizedEffect.getUpdatedOn()).expansionStrategy(customizedEffect.getExpansionStrategy()).meta(customizedEffect.getMeta());
            LightingEffectSettings settings = customizedEffect.getSettings();
            j.g(settings, "settings");
            CustomizedEffect customizedEffectBuild = customizedEffectBuilderMeta.settings(g(settings)).type(customizedEffect.getType()).segments(customizedEffect.getSegments()).colorRegistry(customizedEffect.getColorRegistry()).customization(customizedEffect.getCustomization()).animationType(customizedEffect.getAnimationType()).version(customizedEffect.getVersion()).build();
            j.g(customizedEffectBuild, "builder()\n              …                 .build()");
            return customizedEffectBuild;
        }
        if (abstractLightingEffect instanceof PredefinedEffect) {
            PredefinedEffect predefinedEffect = (PredefinedEffect) abstractLightingEffect;
            PredefinedEffect.PredefinedEffectBuilder predefinedEffectBuilderMeta = PredefinedEffect.builder().id(predefinedEffect.getId()).createdOn(predefinedEffect.getCreatedOn()).updatedOn(predefinedEffect.getUpdatedOn()).expansionStrategy(predefinedEffect.getExpansionStrategy()).meta(predefinedEffect.getMeta());
            LightingEffectSettings settings2 = predefinedEffect.getSettings();
            j.g(settings2, "settings");
            PredefinedEffect predefinedEffectBuild = predefinedEffectBuilderMeta.settings(g(settings2)).type(predefinedEffect.getType()).segments(predefinedEffect.getSegments()).colorRegistry(predefinedEffect.getColorRegistry()).customization(predefinedEffect.getCustomization()).animationType(predefinedEffect.getAnimationType()).version(predefinedEffect.getVersion()).active(predefinedEffect.getActive()).build();
            j.g(predefinedEffectBuild, "builder()\n              …                 .build()");
            return predefinedEffectBuild;
        }
        LightStripLightingEffect lightStripLightingEffectC = C(abstractLightingEffect);
        LightStripLightingEffect.Builder builderMeta = LightStripLightingEffect.builder().sourceType(lightStripLightingEffectC.getSourceType()).onOff(lightStripLightingEffectC.getOnOff()).id(lightStripLightingEffectC.getId()).createdOn(lightStripLightingEffectC.getCreatedOn()).updatedOn(lightStripLightingEffectC.getUpdatedOn()).expansionStrategy(lightStripLightingEffectC.getExpansionStrategy()).meta(lightStripLightingEffectC.getMeta());
        LightingEffectSettings settings3 = lightStripLightingEffectC.getSettings();
        j.g(settings3, "deviceEffect.settings");
        LightStripLightingEffect lightStripLightingEffectBuild = builderMeta.settings(g(settings3)).type(lightStripLightingEffectC.getType()).segments(lightStripLightingEffectC.getSegments()).colorRegistry(lightStripLightingEffectC.getColorRegistry()).customization(lightStripLightingEffectC.getCustomization()).animationType(lightStripLightingEffectC.getAnimationType()).version(lightStripLightingEffectC.getVersion()).build();
        j.g(lightStripLightingEffectBuild, "builder()\n              …                 .build()");
        return lightStripLightingEffectBuild;
    }

    private static final ColorSequence f(ColorSequence colorSequence) {
        ColorSequence colorSequenceBuild = ColorSequence.builder().sortBy(colorSequence.getSortBy()).order(colorSequence.getOrder()).seq(colorSequence.getSeq()).build();
        j.g(colorSequenceBuild, "builder()\n            .s…seq)\n            .build()");
        return colorSequenceBuild;
    }

    private static final LightingEffectSettings g(LightingEffectSettings lightingEffectSettings) {
        LightingEffectSettings.LightingEffectSettingsBuilder lightingEffectSettingsBuilderBackground = LightingEffectSettings.builder().transition(lightingEffectSettings.getTransition()).delay(lightingEffectSettings.getDelay()).color(lightingEffectSettings.getColor()).randomSeed(lightingEffectSettings.getRandomSeed()).background(lightingEffectSettings.getBackground());
        ColorSequence colorSequence = lightingEffectSettings.getColorSequence();
        j.g(colorSequence, "this.colorSequence");
        LightingEffectSettings lightingEffectSettingsBuild = lightingEffectSettingsBuilderBackground.colorSequence(f(colorSequence)).spread(lightingEffectSettings.getSpread()).repeat(lightingEffectSettings.getRepeat()).direction(lightingEffectSettings.getDirection()).build();
        j.g(lightingEffectSettingsBuild, "builder()\n            .t…ion)\n            .build()");
        return lightingEffectSettingsBuild;
    }

    private static final AbstractLightingEffect h(int i11, AbstractLightingEffect abstractLightingEffect) {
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

    public static final AbstractLightingEffect i(AbstractLightingEffect abstractLightingEffect, int i11, ExpansionStrategy expansionStrategy) {
        j.h(abstractLightingEffect, "<this>");
        j.h(expansionStrategy, "expansionStrategy");
        return a.f74029a[expansionStrategy.ordinal()] == 1 ? h(i11, abstractLightingEffect) : abstractLightingEffect;
    }

    private static final int j(PredefinedEffectsTemplateInput predefinedEffectsTemplateInput) {
        List<LEColor> colors;
        Object next;
        Integer b11;
        if (predefinedEffectsTemplateInput != null && (colors = predefinedEffectsTemplateInput.getColors()) != null) {
            Iterator<T> it = colors.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((LEColor) next).getB() != null) {
                    break;
                }
            }
            LEColor lEColor = (LEColor) next;
            if (lEColor != null && (b11 = lEColor.getB()) != null) {
                return b11.intValue();
            }
        }
        return 100;
    }

    public static final int k(CustomizedEffect customizedEffect) {
        Object next;
        com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue b11;
        j.h(customizedEffect, "<this>");
        if (!s(customizedEffect)) {
            return j(z(customizedEffect));
        }
        List<ColorHSBAttributeValue> colorRegistry = customizedEffect.getColorRegistry();
        Integer absolute = null;
        if (colorRegistry != null) {
            Iterator<T> it = colorRegistry.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue b12 = ((ColorHSBAttributeValue) next).getB();
                if ((b12 != null ? b12.getAbsolute() : null) != null) {
                    break;
                }
            }
            ColorHSBAttributeValue colorHSBAttributeValue = (ColorHSBAttributeValue) next;
            if (colorHSBAttributeValue != null && (b11 = colorHSBAttributeValue.getB()) != null) {
                absolute = b11.getAbsolute();
            }
        }
        if (absolute == null) {
            return 100;
        }
        return absolute.intValue();
    }

    public static final int l(PredefinedEffect predefinedEffect) {
        j.h(predefinedEffect, "<this>");
        return j(z(predefinedEffect));
    }

    private static final PredefinedEffectsTemplateInput m(int i11) {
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
            arrayList3.add(new LEColor(Integer.valueOf(((Number) arrayList.get(i14)).intValue()), Integer.valueOf(((Number) arrayList2.get(i14)).intValue()), null));
        }
        return new PredefinedEffectsTemplateInput(arrayList3, new Speed(Integer.valueOf(Random.INSTANCE.nextInt(0, 100))), 0, 4, null);
    }

    private static final Integer[][] n(AbstractLightingEffect abstractLightingEffect) {
        List<LEColor> colors;
        com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue b11;
        com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue s11;
        com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue h11;
        if (s(abstractLightingEffect)) {
            ArrayList arrayList = new ArrayList();
            List<ColorHSBAttributeValue> colorRegistry = abstractLightingEffect.getColorRegistry();
            if (colorRegistry != null) {
                for (ColorHSBAttributeValue colorHSBAttributeValue : colorRegistry) {
                    Integer absolute = null;
                    Integer absolute2 = (colorHSBAttributeValue == null || (h11 = colorHSBAttributeValue.getH()) == null) ? null : h11.getAbsolute();
                    Integer absolute3 = (colorHSBAttributeValue == null || (s11 = colorHSBAttributeValue.getS()) == null) ? null : s11.getAbsolute();
                    if (colorHSBAttributeValue != null && (b11 = colorHSBAttributeValue.getB()) != null) {
                        absolute = b11.getAbsolute();
                    }
                    if (absolute2 != null && absolute3 != null && absolute != null) {
                        arrayList.add(new Integer[]{absolute2, absolute3, absolute});
                    }
                }
            }
            return (Integer[][]) CollectionsKt___CollectionsKt.k0(arrayList, 4).toArray(new Integer[0][]);
        }
        PredefinedEffectsTemplateInput predefinedEffectsTemplateInputZ = z(abstractLightingEffect);
        if (predefinedEffectsTemplateInputZ != null && (colors = predefinedEffectsTemplateInputZ.getColors()) != null) {
            List<LEColor> list = colors;
            ArrayList arrayList2 = new ArrayList(s.s(list, 10));
            for (LEColor lEColor : list) {
                Integer[] numArr = new Integer[3];
                Integer h12 = lEColor.getH();
                numArr[0] = Integer.valueOf(h12 != null ? h12.intValue() : 0);
                Integer s12 = lEColor.getS();
                numArr[1] = Integer.valueOf(s12 != null ? s12.intValue() : 0);
                Integer b12 = lEColor.getB();
                numArr[2] = Integer.valueOf(b12 != null ? b12.intValue() : 100);
                arrayList2.add(numArr);
            }
            Integer[][] numArr2 = (Integer[][]) arrayList2.toArray(new Integer[0][]);
            if (numArr2 != null) {
                return numArr2;
            }
        }
        return new Integer[0][];
    }

    private static final List<Integer> o(ColorSequence colorSequence, List<? extends ColorHSBAttributeValue> list) {
        new ArrayList();
        Integer[][] numArrN = new e().N(colorSequence, list);
        ArrayList arrayList = new ArrayList();
        if (numArrN != null) {
            for (Integer[] numArr : numArrN) {
                if (e0.b(numArr[0], numArr[1], numArr[2])) {
                    arrayList.add(Integer.valueOf(Color.parseColor("#ff9b9b9b")));
                } else {
                    arrayList.add(Integer.valueOf(PredefinedEffectsTemplateInputKt.toColorInt(new LEColor(numArr[0], numArr[1], 100))));
                }
            }
        }
        return arrayList;
    }

    public static final List<Integer> p(CustomizedEffect customizedEffect) {
        j.h(customizedEffect, "<this>");
        ArrayList arrayList = new ArrayList();
        if (s(customizedEffect)) {
            AbstractLightingEffect abstractLightingEffectA = A(customizedEffect);
            ColorSequence colorSequence = abstractLightingEffectA.getSettings().getColorSequence();
            j.g(colorSequence, "splitSegmentEffect.settings.colorSequence");
            List<ColorHSBAttributeValue> colorRegistry = abstractLightingEffectA.getColorRegistry();
            j.g(colorRegistry, "splitSegmentEffect.colorRegistry");
            arrayList.addAll(o(colorSequence, colorRegistry));
        } else {
            PredefinedEffectsTemplateInput predefinedEffectsTemplateInputZ = z(customizedEffect);
            List<LEColor> colors = predefinedEffectsTemplateInputZ != null ? predefinedEffectsTemplateInputZ.getColors() : null;
            List listI0 = colors != null ? CollectionsKt___CollectionsKt.i0(colors, new b()) : null;
            if (listI0 != null) {
                Iterator it = listI0.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(PredefinedEffectsTemplateInputKt.toColorInt(LEColor.copy$default((LEColor) it.next(), null, null, 100, 3, null))));
                }
            }
        }
        return arrayList;
    }

    public static final int q(LightingEffectData lightingEffectData) {
        j.h(lightingEffectData, "<this>");
        Integer num = lightingEffectData.brightness;
        if (num == null) {
            return 100;
        }
        return num.intValue();
    }

    public static final boolean r(LightingEffectData lightingEffectData) {
        j.h(lightingEffectData, "<this>");
        return t.r(lightingEffectData.type, Type.STATIC.toString(), true);
    }

    public static final boolean s(AbstractLightingEffect abstractLightingEffect) {
        j.h(abstractLightingEffect, "<this>");
        String string = Type.STATIC.toString();
        Type type = abstractLightingEffect.getType();
        return j.c(string, type != null ? type.toString() : null);
    }

    public static final AbstractLightingEffect t(AbstractLightingEffect abstractLightingEffect) {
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
        Comparator comparator = new Comparator() { // from class: cr.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return d.u((ColorHSBAttributeValue) obj, (ColorHSBAttributeValue) obj2);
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
        AbstractLightingEffect abstractLightingEffectE = e(abstractLightingEffect);
        abstractLightingEffectE.setSegments(arrayList2);
        abstractLightingEffectE.getSettings().getColorSequence().setSeq(arrayList3);
        return abstractLightingEffectE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u(ColorHSBAttributeValue colorHSBAttributeValue, ColorHSBAttributeValue colorHSBAttributeValue2) {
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

    public static final List<Integer> v(LightingEffectData lightingEffectData) {
        Collection collectionI;
        j.h(lightingEffectData, "<this>");
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (r(lightingEffectData)) {
            Integer[] numArr = lightingEffectData.segments;
            if (numArr == null) {
                numArr = new Integer[0];
            }
            Integer[][] numArr2 = lightingEffectData.sequence;
            if (numArr2 == null) {
                numArr2 = new Integer[0][];
            }
            if (numArr.length == 0) {
                ArrayList arrayList2 = new ArrayList(numArr2.length);
                int length = numArr2.length;
                while (i11 < length) {
                    Integer[] it = numArr2[i11];
                    j.g(it, "it");
                    arrayList2.add(Integer.valueOf(B(it).g()));
                    i11++;
                }
                arrayList.addAll(arrayList2);
            } else if (!(numArr2.length == 0)) {
                int length2 = numArr.length;
                int i12 = 0;
                int iIntValue = 0;
                while (i12 < length2) {
                    if (!(i12 >= 0 && i12 < numArr2.length)) {
                        break;
                    }
                    Integer num = numArr[i12];
                    Integer[] it2 = numArr2[i12];
                    j.g(it2, "it");
                    int iG = B(it2).g();
                    int iIntValue2 = (num.intValue() - iIntValue) + 1;
                    for (int i13 = 0; i13 < iIntValue2; i13++) {
                        arrayList.add(Integer.valueOf(iG));
                    }
                    iIntValue = num.intValue() + 1;
                    i12++;
                }
            }
        } else {
            Integer[][] numArr3 = lightingEffectData.display_colors;
            if (numArr3 != null) {
                collectionI = new ArrayList(numArr3.length);
                int length3 = numArr3.length;
                while (i11 < length3) {
                    Integer[] it3 = numArr3[i11];
                    j.g(it3, "it");
                    collectionI.add(Integer.valueOf(B(it3).g()));
                    i11++;
                }
            } else {
                collectionI = r.i();
            }
            arrayList.addAll(collectionI);
        }
        return arrayList;
    }

    public static final List<Integer> w(LightingEffectData lightingEffectData) {
        Collection collectionI;
        com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue b11;
        com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue s11;
        com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue h11;
        j.h(lightingEffectData, "<this>");
        LightStripLightingEffect lightStripLightingEffectH = H(lightingEffectData);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (s(lightStripLightingEffectH)) {
            Integer[][] display_colors = lightingEffectData.display_colors;
            boolean z11 = true;
            if (display_colors != null) {
                if (!(display_colors.length == 0)) {
                    z11 = false;
                }
            }
            if (z11) {
                ArrayList arrayList2 = new ArrayList();
                List<ColorHSBAttributeValue> colorRegistry = lightStripLightingEffectH.getColorRegistry();
                if (colorRegistry != null) {
                    for (ColorHSBAttributeValue colorHSBAttributeValue : colorRegistry) {
                        Integer absolute = null;
                        Integer absolute2 = (colorHSBAttributeValue == null || (h11 = colorHSBAttributeValue.getH()) == null) ? null : h11.getAbsolute();
                        Integer absolute3 = (colorHSBAttributeValue == null || (s11 = colorHSBAttributeValue.getS()) == null) ? null : s11.getAbsolute();
                        if (colorHSBAttributeValue != null && (b11 = colorHSBAttributeValue.getB()) != null) {
                            absolute = b11.getAbsolute();
                        }
                        if (absolute2 != null && absolute3 != null && absolute != null) {
                            arrayList2.add(Integer.valueOf(new HSB(absolute2.intValue(), absolute3.intValue(), absolute.intValue()).g()));
                        }
                    }
                }
                arrayList.addAll(CollectionsKt___CollectionsKt.k0(arrayList2, 4));
            } else {
                j.g(display_colors, "display_colors");
                ArrayList arrayList3 = new ArrayList(display_colors.length);
                int length = display_colors.length;
                while (i11 < length) {
                    Integer[] it = display_colors[i11];
                    j.g(it, "it");
                    arrayList3.add(Integer.valueOf(B(it).g()));
                    i11++;
                }
                arrayList.addAll(arrayList3);
            }
        } else {
            Integer[][] numArr = lightingEffectData.display_colors;
            if (numArr != null) {
                collectionI = new ArrayList(numArr.length);
                int length2 = numArr.length;
                while (i11 < length2) {
                    Integer[] it2 = numArr[i11];
                    j.g(it2, "it");
                    collectionI.add(Integer.valueOf(B(it2).g()));
                    i11++;
                }
            } else {
                collectionI = r.i();
            }
            arrayList.addAll(collectionI);
        }
        return arrayList;
    }

    @ColorInt
    public static final int x(LightStateBean lightStateBean, String str) {
        j.h(lightStateBean, "<this>");
        if (lightStateBean.getColorTemp() == 0) {
            return new HSB(lightStateBean.getHue(), lightStateBean.getSaturation(), lightStateBean.getBrightness()).g();
        }
        if (str == null) {
            return -1;
        }
        return com.tplink.libbaseui.base.utils.b.j(str, lightStateBean.getColorTemp());
    }

    public static /* synthetic */ int y(LightStateBean lightStateBean, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return x(lightStateBean, str);
    }

    public static final PredefinedEffectsTemplateInput z(AbstractLightingEffect abstractLightingEffect) {
        com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue colors;
        com.google.gson.j initialValues;
        com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue colors2;
        j.h(abstractLightingEffect, "<this>");
        Integer absolute = null;
        if (!(abstractLightingEffect instanceof PredefinedEffect)) {
            if (abstractLightingEffect instanceof CustomizedEffect) {
                return (PredefinedEffectsTemplateInput) xc0.b.c(((CustomizedEffect) abstractLightingEffect).getTemplateInput(), PredefinedEffectsTemplateInput.class);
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
            return m(iIntValue);
        }
        try {
            return (PredefinedEffectsTemplateInput) xc0.b.a(initialValues, PredefinedEffectsTemplateInput.class);
        } catch (Exception e11) {
            qb0.a.f("LightingEffectExt", e11.toString());
            CustomizationSettings customization3 = predefinedEffect.getCustomization();
            if (customization3 != null && (colors2 = customization3.getColors()) != null) {
                absolute = colors2.getAbsolute();
            }
            if (absolute != null) {
                j.g(absolute, "customization?.colors?.absolute ?: 1");
                iIntValue = absolute.intValue();
            }
            return m(iIntValue);
        }
    }
}
