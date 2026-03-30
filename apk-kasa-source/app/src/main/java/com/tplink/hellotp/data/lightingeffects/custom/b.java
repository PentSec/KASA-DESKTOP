package com.tplink.hellotp.data.lightingeffects.custom;

import android.text.TextUtils;
import com.google.gson.JsonParseException;
import com.google.gson.e;
import com.google.gson.stream.MalformedJsonException;
import com.tplinkra.common.attributes.ColorHSBAttributeValue;
import com.tplinkra.common.attributes.IntegerAttributeLimits;
import com.tplinkra.common.attributes.IntegerAttributeValue;
import com.tplinkra.common.attributes.IntegerRange;
import com.tplinkra.common.attributes.IntegerRangeLimit;
import com.tplinkra.common.attributes.LongAttributeLimits;
import com.tplinkra.common.attributes.LongAttributeValue;
import com.tplinkra.common.attributes.LongRange;
import com.tplinkra.common.attributes.LongRangeLimit;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import com.tplinkra.db.android.model.lightingeffects.LocalDBBackgroundSetting;
import com.tplinkra.db.android.model.lightingeffects.LocalDBColorHSBAttributeValue;
import com.tplinkra.db.android.model.lightingeffects.LocalDBColorSequence;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizationSettings;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizedLightingEffect;
import com.tplinkra.db.android.model.lightingeffects.LocalDBLightingEffectMeta;
import com.tplinkra.db.android.model.lightingeffects.LocalDBLightingEffectSettings;
import com.tplinkra.db.android.model.lightingeffects.LocalDBSegment;
import com.tplinkra.db.android.model.lightingeffects.attributes.LocalDBIntegerAttributeLimits;
import com.tplinkra.db.android.model.lightingeffects.attributes.LocalDBIntegerAttributeValue;
import com.tplinkra.db.android.model.lightingeffects.attributes.LocalDBIntegerRange;
import com.tplinkra.db.android.model.lightingeffects.attributes.LocalDBIntegerRangeLimit;
import com.tplinkra.db.android.model.lightingeffects.attributes.LocalDBLongAttributeLimits;
import com.tplinkra.db.android.model.lightingeffects.attributes.LocalDBLongAttributeValue;
import com.tplinkra.db.android.model.lightingeffects.attributes.LocalDBLongRange;
import com.tplinkra.db.android.model.lightingeffects.attributes.LocalDBLongRangeLimit;
import com.tplinkra.lightingeffects.model.BackgroundSetting;
import com.tplinkra.lightingeffects.model.ColorSequence;
import com.tplinkra.lightingeffects.model.CustomizationSettings;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import com.tplinkra.lightingeffects.model.Direction;
import com.tplinkra.lightingeffects.model.ExpansionStrategy;
import com.tplinkra.lightingeffects.model.LightingEffectMeta;
import com.tplinkra.lightingeffects.model.LightingEffectSettings;
import com.tplinkra.lightingeffects.model.Segment;
import com.tplinkra.lightingeffects.model.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CustomizedEffectExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0003\u001a\u00020\u0000*\u00020\u0001\u001a\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002\u001a\n\u0010\n\u001a\u00020\t*\u00020\b\u001a\u001a\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002\u001a\u001a\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0002\u001a\n\u0010\u0013\u001a\u00020\u0010*\u00020\u0012\u001a\n\u0010\u0016\u001a\u00020\u0015*\u00020\u0014\u001a\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0002\u001a\n\u0010\u001c\u001a\u00020\u001b*\u00020\u001a\u001a\n\u0010\u001f\u001a\u00020\u001e*\u00020\u001d\u001a\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\fH\u0002\u001a\n\u0010%\u001a\u00020$*\u00020#\u001a\n\u0010&\u001a\u00020\r*\u00020 \u001a\n\u0010)\u001a\u00020(*\u00020'\u001a\n\u0010,\u001a\u00020+*\u00020*\u001a\n\u0010/\u001a\u00020.*\u00020-\u001a\n\u00102\u001a\u000201*\u000200\u001a\n\u00105\u001a\u000204*\u000203\u001a\n\u00108\u001a\u000207*\u000206\u001a\n\u0010;\u001a\u00020:*\u000209\u001a\n\u0010>\u001a\u00020=*\u00020<¨\u0006?"}, d2 = {"Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "Lcom/tplinkra/db/android/model/lightingeffects/LocalDBCustomizedLightingEffect;", "q", "j", "", "expansionStrategyString", "Lcom/tplinkra/lightingeffects/model/ExpansionStrategy;", "e", "Lcom/tplinkra/db/android/model/lightingeffects/LocalDBCustomizationSettings;", "Lcom/tplinkra/lightingeffects/model/CustomizationSettings;", "i", LocalDBAbstractLightingEffect.COLORREGISTRY, "", "Lcom/tplinkra/common/attributes/ColorHSBAttributeValue;", "a", "segmentsString", "Lcom/tplinkra/lightingeffects/model/Segment;", "b", "Lcom/tplinkra/db/android/model/lightingeffects/LocalDBSegment;", "v", "Lcom/tplinkra/db/android/model/lightingeffects/LocalDBLightingEffectSettings;", "Lcom/tplinkra/lightingeffects/model/LightingEffectSettings;", "p", "directionString", "Lcom/tplinkra/lightingeffects/model/Direction;", "d", "Lcom/tplinkra/db/android/model/lightingeffects/LocalDBBackgroundSetting;", "Lcom/tplinkra/lightingeffects/model/BackgroundSetting;", "f", "Lcom/tplinkra/db/android/model/lightingeffects/LocalDBColorSequence;", "Lcom/tplinkra/lightingeffects/model/ColorSequence;", "h", "Lcom/tplinkra/db/android/model/lightingeffects/LocalDBColorHSBAttributeValue;", "localDBColorHSBAttributeValueList", "c", "Lcom/tplinkra/db/android/model/lightingeffects/LocalDBLightingEffectMeta;", "Lcom/tplinkra/lightingeffects/model/LightingEffectMeta;", "o", "g", "Lcom/tplinkra/db/android/model/lightingeffects/attributes/LocalDBIntegerAttributeValue;", "Lcom/tplinkra/common/attributes/IntegerAttributeValue;", "l", "Lcom/tplinkra/db/android/model/lightingeffects/attributes/LocalDBIntegerAttributeLimits;", "Lcom/tplinkra/common/attributes/IntegerAttributeLimits;", "k", "Lcom/tplinkra/db/android/model/lightingeffects/attributes/LocalDBIntegerRange;", "Lcom/tplinkra/common/attributes/IntegerRange;", "m", "Lcom/tplinkra/db/android/model/lightingeffects/attributes/LocalDBIntegerRangeLimit;", "Lcom/tplinkra/common/attributes/IntegerRangeLimit;", "n", "Lcom/tplinkra/db/android/model/lightingeffects/attributes/LocalDBLongAttributeValue;", "Lcom/tplinkra/common/attributes/LongAttributeValue;", "s", "Lcom/tplinkra/db/android/model/lightingeffects/attributes/LocalDBLongAttributeLimits;", "Lcom/tplinkra/common/attributes/LongAttributeLimits;", "r", "Lcom/tplinkra/db/android/model/lightingeffects/attributes/LocalDBLongRange;", "Lcom/tplinkra/common/attributes/LongRange;", "t", "Lcom/tplinkra/db/android/model/lightingeffects/attributes/LocalDBLongRangeLimit;", "Lcom/tplinkra/common/attributes/LongRangeLimit;", "u", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    private static final List<ColorHSBAttributeValue> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<LocalDBColorHSBAttributeValue> listF = JsonUtils.f((e) JsonUtils.c(str, e.class), LocalDBColorHSBAttributeValue.class);
        ArrayList arrayList = new ArrayList();
        for (LocalDBColorHSBAttributeValue localDBColorHSBAttribute : listF) {
            j.g(localDBColorHSBAttribute, "localDBColorHSBAttribute");
            arrayList.add(g(localDBColorHSBAttribute));
        }
        return arrayList;
    }

    private static final List<Segment> b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        e eVarH = JsonUtils.h(str);
        ArrayList arrayList = new ArrayList();
        for (LocalDBSegment localDBSegment : JsonUtils.f(eVarH, LocalDBSegment.class)) {
            j.g(localDBSegment, "localDBSegment");
            arrayList.add(v(localDBSegment));
        }
        return arrayList;
    }

    private static final List<ColorHSBAttributeValue> c(List<? extends LocalDBColorHSBAttributeValue> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(g((LocalDBColorHSBAttributeValue) it.next()));
        }
        return arrayList;
    }

    private static final Direction d(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.toUpperCase();
        j.g(upperCase, "this as java.lang.String).toUpperCase()");
        return Direction.valueOf(upperCase);
    }

    private static final ExpansionStrategy e(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.toUpperCase();
        j.g(upperCase, "this as java.lang.String).toUpperCase()");
        return ExpansionStrategy.valueOf(upperCase);
    }

    public static final BackgroundSetting f(LocalDBBackgroundSetting localDBBackgroundSetting) {
        j.h(localDBBackgroundSetting, "<this>");
        BackgroundSetting.BackgroundSettingBuilder backgroundSettingBuilderBuilder = BackgroundSetting.builder();
        LocalDBColorSequence colors = localDBBackgroundSetting.getColors();
        BackgroundSetting.BackgroundSettingBuilder backgroundSettingBuilderColors = backgroundSettingBuilderBuilder.colors(colors != null ? h(colors) : null);
        LocalDBLongAttributeValue fadeOff = localDBBackgroundSetting.getFadeOff();
        BackgroundSetting backgroundSettingBuild = backgroundSettingBuilderColors.fadeOff(fadeOff != null ? s(fadeOff) : null).build();
        j.g(backgroundSettingBuild, "builder()\n            .c…e())\n            .build()");
        return backgroundSettingBuild;
    }

    public static final ColorHSBAttributeValue g(LocalDBColorHSBAttributeValue localDBColorHSBAttributeValue) {
        j.h(localDBColorHSBAttributeValue, "<this>");
        ColorHSBAttributeValue.ColorHSBAttributeValueBuilder colorHSBAttributeValueBuilderId = ColorHSBAttributeValue.builder().id(localDBColorHSBAttributeValue.getId());
        LocalDBIntegerAttributeValue h11 = localDBColorHSBAttributeValue.getH();
        ColorHSBAttributeValue.ColorHSBAttributeValueBuilder colorHSBAttributeValueBuilderH = colorHSBAttributeValueBuilderId.h(h11 != null ? l(h11) : null);
        LocalDBIntegerAttributeValue s11 = localDBColorHSBAttributeValue.getS();
        ColorHSBAttributeValue.ColorHSBAttributeValueBuilder colorHSBAttributeValueBuilderS = colorHSBAttributeValueBuilderH.s(s11 != null ? l(s11) : null);
        LocalDBIntegerAttributeValue b11 = localDBColorHSBAttributeValue.getB();
        ColorHSBAttributeValue colorHSBAttributeValueBuild = colorHSBAttributeValueBuilderS.b(b11 != null ? l(b11) : null).build();
        j.g(colorHSBAttributeValueBuild, "builder()\n            .i…e())\n            .build()");
        return colorHSBAttributeValueBuild;
    }

    public static final ColorSequence h(LocalDBColorSequence localDBColorSequence) {
        j.h(localDBColorSequence, "<this>");
        ColorSequence.Builder builderOrder = ColorSequence.builder().order(localDBColorSequence.getOrderBy());
        List<LocalDBColorHSBAttributeValue> seq = localDBColorSequence.getSeq();
        j.g(seq, "seq");
        ColorSequence colorSequenceBuild = builderOrder.seq(c(seq)).sortBy(localDBColorSequence.getSortBy()).build();
        j.g(colorSequenceBuild, "builder()\n            .o…tBy)\n            .build()");
        return colorSequenceBuild;
    }

    public static final CustomizationSettings i(LocalDBCustomizationSettings localDBCustomizationSettings) {
        j.h(localDBCustomizationSettings, "<this>");
        CustomizationSettings.Builder builder = CustomizationSettings.builder();
        LocalDBIntegerAttributeValue colors = localDBCustomizationSettings.getColors();
        j.g(colors, "colors");
        CustomizationSettings customizationSettingsBuild = builder.colors(l(colors)).build();
        j.g(customizationSettingsBuild, "builder()\n            .c…e())\n            .build()");
        return customizationSettingsBuild;
    }

    public static final CustomizedEffect j(LocalDBCustomizedLightingEffect localDBCustomizedLightingEffect) throws JsonParseException, MalformedJsonException {
        j.h(localDBCustomizedLightingEffect, "<this>");
        CustomizedEffect customizedEffect = new CustomizedEffect();
        customizedEffect.setAccountId(localDBCustomizedLightingEffect.getAccountId());
        customizedEffect.setId(localDBCustomizedLightingEffect.getId());
        customizedEffect.setPredefinedEffectId(localDBCustomizedLightingEffect.getPredefinedEffectId());
        customizedEffect.setTemplateInput((com.google.gson.j) JsonUtils.c(localDBCustomizedLightingEffect.getTemplateInput(), com.google.gson.j.class));
        customizedEffect.setAnimationType(localDBCustomizedLightingEffect.getAnimationType());
        customizedEffect.setColorRegistry(a(localDBCustomizedLightingEffect.getColorRegistry()));
        LocalDBCustomizationSettings localDBCustomizationSettings = (LocalDBCustomizationSettings) JsonUtils.c(localDBCustomizedLightingEffect.getCustomization(), LocalDBCustomizationSettings.class);
        customizedEffect.setCustomization(localDBCustomizationSettings != null ? i(localDBCustomizationSettings) : null);
        customizedEffect.setExpansionStrategy(e(localDBCustomizedLightingEffect.getExpansionStrategy()));
        customizedEffect.setSegments(b(localDBCustomizedLightingEffect.getSegments()));
        LocalDBLightingEffectSettings localDBLightingEffectSettings = (LocalDBLightingEffectSettings) JsonUtils.c(localDBCustomizedLightingEffect.getSettings(), LocalDBLightingEffectSettings.class);
        customizedEffect.setSettings(localDBLightingEffectSettings != null ? p(localDBLightingEffectSettings) : null);
        String type = localDBCustomizedLightingEffect.getType();
        j.g(type, "type");
        customizedEffect.setType(Type.valueOf(type));
        customizedEffect.setVersion(Integer.valueOf(localDBCustomizedLightingEffect.getVersion().intValue()));
        LocalDBLightingEffectMeta localDBLightingEffectMeta = (LocalDBLightingEffectMeta) JsonUtils.c(localDBCustomizedLightingEffect.getLightingEffectMeta(), LocalDBLightingEffectMeta.class);
        customizedEffect.setMeta(localDBLightingEffectMeta != null ? o(localDBLightingEffectMeta) : null);
        customizedEffect.setCreatedOn(localDBCustomizedLightingEffect.getCreatedOn());
        customizedEffect.setUpdatedOn(localDBCustomizedLightingEffect.getUpdatedOn());
        return customizedEffect;
    }

    public static final IntegerAttributeLimits k(LocalDBIntegerAttributeLimits localDBIntegerAttributeLimits) {
        j.h(localDBIntegerAttributeLimits, "<this>");
        IntegerAttributeLimits.Builder builder = IntegerAttributeLimits.builder();
        LocalDBIntegerRangeLimit range = localDBIntegerAttributeLimits.getRange();
        IntegerAttributeLimits.Builder builderRange = builder.range(range != null ? n(range) : null);
        LocalDBIntegerRange absolute = localDBIntegerAttributeLimits.getAbsolute();
        IntegerAttributeLimits integerAttributeLimitsBuild = builderRange.absolute(absolute != null ? m(absolute) : null).build();
        j.g(integerAttributeLimitsBuild, "builder()\n            .r…e())\n            .build()");
        return integerAttributeLimitsBuild;
    }

    public static final IntegerAttributeValue l(LocalDBIntegerAttributeValue localDBIntegerAttributeValue) {
        j.h(localDBIntegerAttributeValue, "<this>");
        IntegerAttributeValue.Builder builderAbsolute = IntegerAttributeValue.builder().absolute(localDBIntegerAttributeValue.getAbsolute());
        LocalDBIntegerAttributeLimits limits = localDBIntegerAttributeValue.getLimits();
        IntegerAttributeValue.Builder builderLimits = builderAbsolute.limits(limits != null ? k(limits) : null);
        LocalDBIntegerRange range = localDBIntegerAttributeValue.getRange();
        IntegerAttributeValue integerAttributeValueBuild = builderLimits.range(range != null ? m(range) : null).build();
        j.g(integerAttributeValueBuild, "builder()\n            .a…e())\n            .build()");
        return integerAttributeValueBuild;
    }

    public static final IntegerRange m(LocalDBIntegerRange localDBIntegerRange) {
        j.h(localDBIntegerRange, "<this>");
        IntegerRange integerRangeBuild = IntegerRange.builder().from(localDBIntegerRange.getFrom()).to(localDBIntegerRange.getTo()).build();
        j.g(integerRangeBuild, "builder()\n            .f…(to)\n            .build()");
        return integerRangeBuild;
    }

    public static final IntegerRangeLimit n(LocalDBIntegerRangeLimit localDBIntegerRangeLimit) {
        j.h(localDBIntegerRangeLimit, "<this>");
        IntegerRangeLimit.Builder builder = IntegerRangeLimit.builder();
        LocalDBIntegerRange max = localDBIntegerRangeLimit.getMax();
        IntegerRangeLimit.Builder builderMax = builder.max(max != null ? m(max) : null);
        LocalDBIntegerRange min = localDBIntegerRangeLimit.getMin();
        IntegerRangeLimit integerRangeLimitBuild = builderMax.min(min != null ? m(min) : null).build();
        j.g(integerRangeLimitBuild, "builder()\n            .m…e())\n            .build()");
        return integerRangeLimitBuild;
    }

    public static final LightingEffectMeta o(LocalDBLightingEffectMeta localDBLightingEffectMeta) {
        j.h(localDBLightingEffectMeta, "<this>");
        LightingEffectMeta lightingEffectMetaBuild = LightingEffectMeta.builder().alias(localDBLightingEffectMeta.getAlias()).tags(localDBLightingEffectMeta.getTags()).imageUrl(localDBLightingEffectMeta.getImageUrl()).build();
        j.g(lightingEffectMetaBuild, "builder()\n            .a…Url)\n            .build()");
        return lightingEffectMetaBuild;
    }

    public static final LightingEffectSettings p(LocalDBLightingEffectSettings localDBLightingEffectSettings) {
        j.h(localDBLightingEffectSettings, "<this>");
        LightingEffectSettings.LightingEffectSettingsBuilder lightingEffectSettingsBuilderBuilder = LightingEffectSettings.builder();
        LocalDBBackgroundSetting background = localDBLightingEffectSettings.getBackground();
        LightingEffectSettings.LightingEffectSettingsBuilder lightingEffectSettingsBuilderBackground = lightingEffectSettingsBuilderBuilder.background(background != null ? f(background) : null);
        LocalDBColorHSBAttributeValue color = localDBLightingEffectSettings.getColor();
        LightingEffectSettings.LightingEffectSettingsBuilder lightingEffectSettingsBuilderColor = lightingEffectSettingsBuilderBackground.color(color != null ? g(color) : null);
        LocalDBColorSequence colorSequence = localDBLightingEffectSettings.getColorSequence();
        LightingEffectSettings.LightingEffectSettingsBuilder lightingEffectSettingsBuilderColorSequence = lightingEffectSettingsBuilderColor.colorSequence(colorSequence != null ? h(colorSequence) : null);
        LocalDBLongAttributeValue delay = localDBLightingEffectSettings.getDelay();
        LightingEffectSettings.LightingEffectSettingsBuilder lightingEffectSettingsBuilderDirection = lightingEffectSettingsBuilderColorSequence.delay(delay != null ? s(delay) : null).direction(d(localDBLightingEffectSettings.getDirection()));
        LocalDBIntegerAttributeValue randomSeed = localDBLightingEffectSettings.getRandomSeed();
        LightingEffectSettings.LightingEffectSettingsBuilder lightingEffectSettingsBuilderSpread = lightingEffectSettingsBuilderDirection.randomSeed(randomSeed != null ? l(randomSeed) : null).repeat(localDBLightingEffectSettings.getRepeat()).spread(localDBLightingEffectSettings.getSpread());
        LocalDBLongAttributeValue transition = localDBLightingEffectSettings.getTransition();
        LightingEffectSettings lightingEffectSettingsBuild = lightingEffectSettingsBuilderSpread.transition(transition != null ? s(transition) : null).build();
        j.g(lightingEffectSettingsBuild, "builder()\n            .b…e())\n            .build()");
        return lightingEffectSettingsBuild;
    }

    public static final LocalDBCustomizedLightingEffect q(CustomizedEffect customizedEffect) {
        j.h(customizedEffect, "<this>");
        LocalDBCustomizedLightingEffect localDBCustomizedLightingEffect = new LocalDBCustomizedLightingEffect();
        localDBCustomizedLightingEffect.setAccountId(customizedEffect.getAccountId());
        localDBCustomizedLightingEffect.setId(customizedEffect.getId());
        localDBCustomizedLightingEffect.setPredefinedEffectId(customizedEffect.getPredefinedEffectId());
        com.google.gson.j templateInput = customizedEffect.getTemplateInput();
        localDBCustomizedLightingEffect.setTemplateInput(templateInput != null ? templateInput.toString() : null);
        localDBCustomizedLightingEffect.setAnimationType(customizedEffect.getAnimationType());
        localDBCustomizedLightingEffect.setColorRegistry(JsonUtils.p(customizedEffect.getColorRegistry()));
        localDBCustomizedLightingEffect.setCustomization(JsonUtils.p(customizedEffect.getCustomization()));
        localDBCustomizedLightingEffect.setExpansionStrategy(customizedEffect.getExpansionStrategy().toString());
        localDBCustomizedLightingEffect.setSegments(JsonUtils.p(customizedEffect.getSegments()));
        localDBCustomizedLightingEffect.setSettings(JsonUtils.p(customizedEffect.getSettings()));
        localDBCustomizedLightingEffect.setType(customizedEffect.getType().toString());
        localDBCustomizedLightingEffect.setVersion(customizedEffect.getVersion());
        localDBCustomizedLightingEffect.setLightingEffectMeta(Utils.A0(customizedEffect.getMeta()));
        localDBCustomizedLightingEffect.setCreatedOn(customizedEffect.getCreatedOn());
        localDBCustomizedLightingEffect.setUpdatedOn(customizedEffect.getUpdatedOn());
        return localDBCustomizedLightingEffect;
    }

    public static final LongAttributeLimits r(LocalDBLongAttributeLimits localDBLongAttributeLimits) {
        j.h(localDBLongAttributeLimits, "<this>");
        LongAttributeLimits.Builder builder = LongAttributeLimits.builder();
        LocalDBLongRangeLimit range = localDBLongAttributeLimits.getRange();
        LongAttributeLimits.Builder builderRange = builder.range(range != null ? u(range) : null);
        LocalDBLongRange absolute = localDBLongAttributeLimits.getAbsolute();
        LongAttributeLimits longAttributeLimitsBuild = builderRange.absolute(absolute != null ? t(absolute) : null).build();
        j.g(longAttributeLimitsBuild, "builder()\n            .r…e())\n            .build()");
        return longAttributeLimitsBuild;
    }

    public static final LongAttributeValue s(LocalDBLongAttributeValue localDBLongAttributeValue) {
        j.h(localDBLongAttributeValue, "<this>");
        LongAttributeValue.Builder builderAbsolute = LongAttributeValue.builder().absolute(localDBLongAttributeValue.getAbsolute());
        LocalDBLongAttributeLimits limits = localDBLongAttributeValue.getLimits();
        LongAttributeValue.Builder builderLimits = builderAbsolute.limits(limits != null ? r(limits) : null);
        LocalDBLongRange range = localDBLongAttributeValue.getRange();
        LongAttributeValue longAttributeValueBuild = builderLimits.range(range != null ? t(range) : null).build();
        j.g(longAttributeValueBuild, "builder()\n            .a…e())\n            .build()");
        return longAttributeValueBuild;
    }

    public static final LongRange t(LocalDBLongRange localDBLongRange) {
        j.h(localDBLongRange, "<this>");
        LongRange longRangeBuild = LongRange.builder().from(localDBLongRange.getFrom()).to(localDBLongRange.getTo()).build();
        j.g(longRangeBuild, "builder()\n            .f…(to)\n            .build()");
        return longRangeBuild;
    }

    public static final LongRangeLimit u(LocalDBLongRangeLimit localDBLongRangeLimit) {
        j.h(localDBLongRangeLimit, "<this>");
        LongRangeLimit.Builder builder = LongRangeLimit.builder();
        LocalDBLongRange max = localDBLongRangeLimit.getMax();
        LongRangeLimit.Builder builderMax = builder.max(max != null ? t(max) : null);
        LocalDBLongRange min = localDBLongRangeLimit.getMin();
        LongRangeLimit longRangeLimitBuild = builderMax.min(min != null ? t(min) : null).build();
        j.g(longRangeLimitBuild, "builder()\n            .m…e())\n            .build()");
        return longRangeLimitBuild;
    }

    public static final Segment v(LocalDBSegment localDBSegment) {
        j.h(localDBSegment, "<this>");
        Segment.SegmentBuilder segmentBuilderEnd = Segment.builder().start(localDBSegment.getStart()).end(localDBSegment.getEnd());
        LocalDBLightingEffectSettings initialState = localDBSegment.getInitialState();
        Segment segmentBuild = segmentBuilderEnd.initialState(initialState != null ? p(initialState) : null).build();
        j.g(segmentBuild, "builder()\n            .s…s())\n            .build()");
        return segmentBuild;
    }
}
