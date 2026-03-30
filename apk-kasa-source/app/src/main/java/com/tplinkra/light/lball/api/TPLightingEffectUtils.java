package com.tplinkra.light.lball.api;

import com.tplinkra.common.attributes.ColorHSBAttributeValue;
import com.tplinkra.common.attributes.IntegerAttributeValue;
import com.tplinkra.common.attributes.LongAttributeValue;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.device.DeviceClient;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import com.tplinkra.light.lball.api.TPLightingEffectCommand;
import com.tplinkra.lightingeffects.model.BackgroundSetting;
import com.tplinkra.lightingeffects.model.ColorSequence;
import com.tplinkra.lightingeffects.model.ExpansionStrategy;
import com.tplinkra.lightingeffects.model.LightingEffectMeta;
import com.tplinkra.lightingeffects.model.LightingEffectSettings;
import com.tplinkra.lightingeffects.model.Segment;
import com.tplinkra.tpcommon.model.smartlife.iot.Method;
import com.tplinkra.tpcommon.model.smartlife.iot.Module;
import com.tplinkra.tpcommon.model.smartlife.iot.smartbulb.lightingservice.methods.LightingEffectData;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class TPLightingEffectUtils extends TPClientUtils {
    private static final SDKLogger logger = SDKLogger.v(TPLightStripUtils.class);
    private static DeviceLightingEffectsHelper helper = new DeviceLightingEffectsHelper();

    public static <T extends LightingEffectData> T convert(T t11, DeviceLightingEffect deviceLightingEffect) {
        List<ColorHSBAttributeValue> colorRegistry = deviceLightingEffect.getColorRegistry();
        List<Segment> segments = deviceLightingEffect.getSegments();
        LightingEffectSettings settings = deviceLightingEffect.getSettings();
        if (settings == null) {
            settings = LightingEffectSettings.builder().build();
        }
        Integer[] numArrConvertSegments = helper.convertSegments(segments);
        if (numArrConvertSegments != null) {
            t11.segments = numArrConvertSegments;
        }
        if (numArrConvertSegments == null) {
            t11.segment_length = helper.convertSegmentLength(segments);
        }
        Integer[][] numArrConvertInitStates = helper.convertInitStates(helper.getInitialColorsFrom(segments), colorRegistry);
        if (numArrConvertInitStates != null) {
            t11.init_states = numArrConvertInitStates;
        }
        Integer[][] numArrConvertSequences = helper.convertSequences(settings.getColorSequence(), colorRegistry);
        if (numArrConvertSequences != null) {
            t11.sequence = numArrConvertSequences;
        }
        if (deviceLightingEffect.getId() != null) {
            t11.f73662id = deviceLightingEffect.getId();
        }
        if (!TextUtils.a(deviceLightingEffect.getSourceType())) {
            t11.custom = helper.convertCustom(deviceLightingEffect.getSourceType());
        }
        t11.name = helper.convertName(deviceLightingEffect.getMeta());
        if (deviceLightingEffect.getType() != null) {
            t11.type = deviceLightingEffect.getType().name().toLowerCase();
        }
        if (deviceLightingEffect.getOnOff() != null) {
            t11.enable = deviceLightingEffect.getOnOff();
        }
        if (settings.getDirection() != null) {
            t11.direction = helper.convertDirection(settings.getDirection());
        }
        if (settings.getDelay() != null) {
            t11.duration = helper.convertDelay(settings.getDelay());
        }
        if (settings.getSpread() != null) {
            t11.spread = settings.getSpread();
        }
        if (settings.getRepeat() != null) {
            t11.repeat_times = helper.convertRepeat(settings.getRepeat());
        }
        if (settings.getRandomSeed() != null) {
            t11.random_seed = helper.convertRandomSeed(settings.getRandomSeed());
        }
        t11.expansion_strategy = helper.convertExpansionStrategy(deviceLightingEffect.getExpansionStrategy());
        BackgroundSetting background = settings.getBackground();
        Integer numConvertFadeOff = null;
        t11.backgrounds = background != null ? helper.convertBackgrounds(background.getColors(), colorRegistry) : null;
        if (background != null && background.getFadeOff() != null) {
            numConvertFadeOff = helper.convertFadeOff(background.getFadeOff());
        }
        t11.fadeoff = numConvertFadeOff;
        LongAttributeValue transition = settings.getTransition();
        t11.transition = helper.convertTransition(transition);
        t11.transition_range = helper.convertTransitionRange(transition);
        ColorHSBAttributeValue color = settings.getColor();
        t11.hue_range = helper.convertHueRange(color, colorRegistry);
        t11.saturation_range = helper.convertSaturationRange(color, colorRegistry);
        t11.brightness_range = helper.convertBrightnessRange(color, colorRegistry);
        t11.brightness = helper.convertOverallBrightness(color, colorRegistry);
        return t11;
    }

    public static DeviceClient<TPDeviceResponse> getClient(IOTRequest iOTRequest, TPLightingEffectCommand tPLightingEffectCommand) {
        return getClient(iOTRequest, tPLightingEffectCommand, true);
    }

    public static TPLightingEffectCommand getTPLightingEffectResponse(String str) {
        if (str != null) {
            return (TPLightingEffectCommand) Utils.C(str, TPLightingEffectCommand.class);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TPLightingEffectCommand newCommand(Class cls, Class cls2) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        return new TPLightingEffectCommand((Module) cls2.getConstructor(cls).newInstance((Method) cls.getConstructor(new Class[0]).newInstance(new Object[0])));
    }

    public static TPLightingEffectCommand newLightingEffect(Class cls) {
        try {
            return newCommand(cls, TPLightingEffectCommand.LightingEffect.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    private static Integer registerInColorRegistry(List<ColorHSBAttributeValue> list, List<ColorHSBAttributeValue> list2, Integer num) {
        return helper.registerInColorRegistry(list, list2, num);
    }

    public static DeviceClient<TPDeviceResponse> getClient(IOTRequest iOTRequest, TPLightingEffectCommand tPLightingEffectCommand, boolean z11) {
        return (Configuration.getConfig().getTest() == null || Configuration.getConfig().getTest().getStubType() == null) ? TPClientUtils.getClient(iOTRequest, tPLightingEffectCommand, z11) : new TPSmartBulbStubClient(iOTRequest, tPLightingEffectCommand);
    }

    private static Integer registerInColorRegistry(ColorHSBAttributeValue colorHSBAttributeValue, List<ColorHSBAttributeValue> list, Integer num) {
        return helper.registerInColorRegistry(colorHSBAttributeValue, list, num);
    }

    public static <T extends LightingEffectData> DeviceLightingEffect convert(T t11) {
        BackgroundSetting backgroundSettingBuild;
        ArrayList arrayList = new ArrayList();
        ColorHSBAttributeValue colorHSBAttributeValueConvertColorRange = helper.convertColorRange(t11.hue_range, t11.saturation_range, t11.brightness_range, t11.brightness);
        Integer numRegisterInColorRegistry = registerInColorRegistry(colorHSBAttributeValueConvertColorRange, (List<ColorHSBAttributeValue>) arrayList, (Integer) 1);
        Integer[][] numArr = t11.backgrounds;
        if (numArr == null && t11.fadeoff == null) {
            backgroundSettingBuild = null;
        } else {
            ColorSequence colorSequenceConvertBackgrounds = helper.convertBackgrounds(numArr);
            if (colorSequenceConvertBackgrounds != null) {
                numRegisterInColorRegistry = registerInColorRegistry(colorSequenceConvertBackgrounds.getSeq(), arrayList, numRegisterInColorRegistry);
            }
            backgroundSettingBuild = BackgroundSetting.builder().colors(colorSequenceConvertBackgrounds).build();
            if (t11.fadeoff != null) {
                backgroundSettingBuild.setFadeOff(LongAttributeValue.builder().absolute(Long.valueOf(t11.fadeoff.intValue())).build());
            }
        }
        List<Segment> listConvertSegments = helper.convertSegments(t11.segments, t11.init_states, t11.segment_length);
        if (listConvertSegments != null) {
            for (Segment segment : listConvertSegments) {
                if (segment.getInitialState() != null) {
                    numRegisterInColorRegistry = registerInColorRegistry(segment.getInitialState().getColor(), arrayList, numRegisterInColorRegistry);
                }
            }
        }
        ColorSequence colorSequenceConvertSequence = helper.convertSequence(t11.sequence);
        if (colorSequenceConvertSequence != null) {
            registerInColorRegistry(colorSequenceConvertSequence.getSeq(), arrayList, numRegisterInColorRegistry);
        }
        LongAttributeValue longAttributeValueConvertTransition = helper.convertTransition(t11.transition, t11.transition_range);
        LightingEffectMeta lightingEffectMetaBuild = LightingEffectMeta.builder().alias(t11.name).build();
        LightingEffectSettings lightingEffectSettingsBuild = LightingEffectSettings.builder().direction(helper.convertDirection(t11.direction)).colorSequence(colorSequenceConvertSequence).repeat(helper.convertRepeat(t11.repeat_times)).transition(longAttributeValueConvertTransition).color(colorHSBAttributeValueConvertColorRange).background(backgroundSettingBuild).spread(t11.spread).build();
        if (t11.duration != null) {
            lightingEffectSettingsBuild.setDelay(LongAttributeValue.builder().absolute(Long.valueOf(t11.duration.intValue())).build());
        }
        if (t11.random_seed != null) {
            lightingEffectSettingsBuild.setRandomSeed(IntegerAttributeValue.builder().absolute(t11.random_seed).build());
        }
        ExpansionStrategy expansionStrategyConvertExpansionStrategy = ExpansionStrategy.REPEAT;
        Integer num = t11.expansion_strategy;
        if (num != null) {
            expansionStrategyConvertExpansionStrategy = helper.convertExpansionStrategy(num);
        }
        return DeviceLightingEffect.builder().onOff(t11.enable).id(t11.f73662id).colorRegistry(arrayList).expansionStrategy(expansionStrategyConvertExpansionStrategy).sourceType(helper.convertCustom(t11.custom)).type(helper.convertType(t11.type)).settings(lightingEffectSettingsBuild).segments(listConvertSegments).meta(lightingEffectMetaBuild).build();
    }
}
