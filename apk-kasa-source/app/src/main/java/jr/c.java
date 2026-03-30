package jr;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.LightStripLightingEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.ColorHSBAttributeValue;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.LongAttributeValue;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.BackgroundSetting;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.ColorSequence;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.ExpansionStrategy;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectMeta;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectSettings;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Segment;
import cr.d;
import cr.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: LightingEffectUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e f80268a = new e();

    public static LightingEffectData a(@NonNull LightStripLightingEffect lightStripLightingEffect) {
        LightingEffectData lightingEffectData = new LightingEffectData();
        List<ColorHSBAttributeValue> colorRegistry = lightStripLightingEffect.getColorRegistry();
        List<Segment> segments = lightStripLightingEffect.getSegments();
        LightingEffectSettings settings = lightStripLightingEffect.getSettings();
        if (settings == null) {
            settings = LightingEffectSettings.builder().build();
        }
        e eVar = f80268a;
        Integer[] numArrK = eVar.K(segments);
        if (numArrK != null) {
            lightingEffectData.segments = numArrK;
        }
        if (numArrK == null) {
            lightingEffectData.segment_length = eVar.I(segments);
        }
        Integer[][] numArrW = eVar.w(eVar.W(segments), colorRegistry);
        if (numArrW != null) {
            lightingEffectData.init_states = numArrW;
        }
        Integer[][] numArrN = eVar.N(settings.getColorSequence(), colorRegistry);
        if (numArrN != null) {
            lightingEffectData.sequence = numArrN;
        }
        if (lightStripLightingEffect.getId() != null) {
            lightingEffectData.f67957id = lightStripLightingEffect.getId();
        }
        if (!TextUtils.isEmpty(lightStripLightingEffect.getSourceType())) {
            lightingEffectData.custom = eVar.l(lightStripLightingEffect.getSourceType());
        }
        lightingEffectData.name = eVar.D(lightStripLightingEffect.getMeta());
        if (lightStripLightingEffect.getType() != null) {
            lightingEffectData.type = lightStripLightingEffect.getType().name().toLowerCase();
        }
        if (lightStripLightingEffect.getOnOff() != null) {
            lightingEffectData.enable = lightStripLightingEffect.getOnOff();
        }
        if (settings.getDirection() != null) {
            lightingEffectData.direction = eVar.p(settings.getDirection());
        }
        if (settings.getDelay() != null) {
            lightingEffectData.duration = eVar.n(settings.getDelay());
        }
        if (settings.getSpread() != null) {
            lightingEffectData.spread = settings.getSpread();
        }
        if (settings.getRepeat() != null) {
            lightingEffectData.repeat_times = eVar.F(settings.getRepeat());
        }
        if (settings.getRandomSeed() != null) {
            lightingEffectData.random_seed = eVar.E(settings.getRandomSeed());
        }
        lightingEffectData.expansion_strategy = eVar.r(lightStripLightingEffect.getExpansionStrategy());
        BackgroundSetting background = settings.getBackground();
        Integer numS = null;
        lightingEffectData.backgrounds = background != null ? eVar.c(background.getColors(), colorRegistry) : null;
        if (background != null && background.getFadeOff() != null) {
            numS = eVar.s(background.getFadeOff());
        }
        lightingEffectData.fadeoff = numS;
        LongAttributeValue transition = settings.getTransition();
        lightingEffectData.transition = eVar.S(transition);
        lightingEffectData.transition_range = eVar.T(transition);
        ColorHSBAttributeValue color = settings.getColor();
        lightingEffectData.hue_range = eVar.u(color, colorRegistry);
        lightingEffectData.saturation_range = eVar.H(color, colorRegistry);
        lightingEffectData.brightness_range = eVar.f(color, colorRegistry);
        return lightingEffectData;
    }

    public static LightStripLightingEffect b(@NonNull LightingEffectData lightingEffectData) {
        BackgroundSetting backgroundSettingBuild;
        ArrayList arrayList = new ArrayList();
        Integer num = 1;
        e eVar = f80268a;
        ColorHSBAttributeValue colorHSBAttributeValueH = eVar.h(lightingEffectData.hue_range, lightingEffectData.saturation_range, lightingEffectData.brightness_range, lightingEffectData.brightness);
        Integer numC = c(colorHSBAttributeValueH, arrayList, num);
        Integer[][] numArr = lightingEffectData.backgrounds;
        if (numArr == null && lightingEffectData.fadeoff == null) {
            backgroundSettingBuild = null;
        } else {
            ColorSequence colorSequenceB = eVar.b(numArr);
            if (colorSequenceB != null) {
                numC = d(colorSequenceB.getSeq(), arrayList, numC);
            }
            backgroundSettingBuild = BackgroundSetting.builder().colors(colorSequenceB).build();
            if (lightingEffectData.fadeoff != null) {
                backgroundSettingBuild.setFadeOff(LongAttributeValue.builder().absolute(Long.valueOf(lightingEffectData.fadeoff.intValue())).build());
            }
        }
        List<Segment> listJ = eVar.J(lightingEffectData.segments, lightingEffectData.init_states, lightingEffectData.segment_length);
        if (listJ != null) {
            for (Segment segment : listJ) {
                if (segment.getInitialState() != null) {
                    numC = c(segment.getInitialState().getColor(), arrayList, numC);
                }
            }
        }
        e eVar2 = f80268a;
        ColorSequence colorSequenceL = eVar2.L(lightingEffectData.sequence);
        if (colorSequenceL != null) {
            if (d.r(lightingEffectData)) {
                arrayList.clear();
            } else {
                num = numC;
            }
            d(colorSequenceL.getSeq(), arrayList, num);
        }
        LongAttributeValue longAttributeValueR = eVar2.R(lightingEffectData.transition, lightingEffectData.transition_range);
        LightingEffectMeta lightingEffectMetaBuild = LightingEffectMeta.builder().alias(lightingEffectData.name).build();
        LightingEffectSettings lightingEffectSettingsBuild = LightingEffectSettings.builder().direction(eVar2.o(lightingEffectData.direction)).colorSequence(colorSequenceL).repeat(eVar2.G(lightingEffectData.repeat_times)).transition(longAttributeValueR).color(colorHSBAttributeValueH).background(backgroundSettingBuild).spread(lightingEffectData.spread).build();
        if (lightingEffectData.duration != null) {
            lightingEffectSettingsBuild.setDelay(LongAttributeValue.builder().absolute(Long.valueOf(lightingEffectData.duration.intValue())).build());
        }
        if (lightingEffectData.random_seed != null) {
            lightingEffectSettingsBuild.setRandomSeed(IntegerAttributeValue.builder().absolute(lightingEffectData.random_seed).build());
        }
        ExpansionStrategy expansionStrategyQ = ExpansionStrategy.REPEAT;
        Integer num2 = lightingEffectData.expansion_strategy;
        if (num2 != null) {
            expansionStrategyQ = eVar2.q(num2);
        }
        return LightStripLightingEffect.builder().onOff(lightingEffectData.enable).id(lightingEffectData.f67957id).colorRegistry(arrayList).expansionStrategy(expansionStrategyQ).sourceType(eVar2.m(lightingEffectData.custom)).type(eVar2.U(lightingEffectData.type)).settings(lightingEffectSettingsBuild).segments(listJ).meta(lightingEffectMetaBuild).build();
    }

    private static Integer c(ColorHSBAttributeValue colorHSBAttributeValue, List<ColorHSBAttributeValue> list, Integer num) {
        return f80268a.X(colorHSBAttributeValue, list, num);
    }

    private static Integer d(List<ColorHSBAttributeValue> list, List<ColorHSBAttributeValue> list2, Integer num) {
        return f80268a.Y(list, list2, num);
    }
}
