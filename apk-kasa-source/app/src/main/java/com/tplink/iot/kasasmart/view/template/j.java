package com.tplink.iot.kasasmart.view.template;

import android.content.Context;
import com.tplink.hellotp.features.scene.builder.predefined.PredefinedSceneViewModel;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartTemplate;
import com.tplink.iot.cloud.bean.smart.common.SmartTemplateMarketing;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartShortcutAvatarNames;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.collections.s;

/* JADX INFO: compiled from: SceneTemplateTransformer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013H\u0002¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/kasasmart/view/template/j;", "", "Landroid/content/Context;", "context", "Lcom/tplink/hellotp/features/scene/builder/predefined/PredefinedSceneViewModel;", "scene", "Lcom/tplink/iot/cloud/bean/smart/common/SmartTemplate;", "h", "b", "c", "d", "", "category", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "f", "g", "e", "type", "j", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartTemplateMarketing;", "a", "categories", "i", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f46180a = new j();

    private j() {
    }

    private final List<SmartTemplateMarketing> a() {
        return i(r.l(EnumIoTCategory.PLUG.value(), EnumIoTCategory.SWITCH.value(), EnumIoTCategory.LIGHT.value(), EnumIoTCategory.LIGHT_STRIP.value()));
    }

    private final SmartTemplate b(Context context, PredefinedSceneViewModel scene) {
        SmartTrigger smartTrigger = new SmartTrigger();
        smartTrigger.setManual(true);
        String strValue = EnumIoTCategory.LIGHT.value();
        kotlin.jvm.internal.j.g(strValue, "LIGHT.value()");
        String strValue2 = EnumIoTCategory.LIGHT_STRIP.value();
        kotlin.jvm.internal.j.g(strValue2, "LIGHT_STRIP.value()");
        String strValue3 = EnumIoTCategory.PLUG.value();
        kotlin.jvm.internal.j.g(strValue3, "PLUG.value()");
        String strValue4 = EnumIoTCategory.SWITCH.value();
        kotlin.jvm.internal.j.g(strValue4, "SWITCH.value()");
        List<SmartThingAction> listL = r.l(g(strValue), g(strValue2), f(strValue3), f(strValue4));
        SmartAction smartAction = new SmartAction();
        smartAction.setThings(listL);
        SmartTemplate smartTemplate = new SmartTemplate();
        j jVar = f46180a;
        String strD = scene.d();
        kotlin.jvm.internal.j.g(strD, "scene.type");
        smartTemplate.setTitleImgUrl(jVar.j(strD));
        String strD2 = scene.d();
        kotlin.jvm.internal.j.g(strD2, "scene.type");
        smartTemplate.setTitleDetailImgUrl(jVar.j(strD2));
        smartTemplate.setAvatarUrl(SmartShortcutAvatarNames.SCENE_GOOD_MORNING);
        smartTemplate.setTitle(context.getString(scene.c()));
        smartTemplate.setSubTitle(context.getString(scene.b()));
        smartTemplate.setName(context.getString(scene.c()));
        smartTemplate.setTriggerSetting(smartTrigger);
        smartTemplate.setActionSetting(smartAction);
        smartTemplate.setMarketingUrls(jVar.a());
        return smartTemplate;
    }

    private final SmartTemplate c(Context context, PredefinedSceneViewModel scene) {
        SmartTrigger smartTrigger = new SmartTrigger();
        smartTrigger.setManual(true);
        String strValue = EnumIoTCategory.LIGHT.value();
        kotlin.jvm.internal.j.g(strValue, "LIGHT.value()");
        String strValue2 = EnumIoTCategory.LIGHT_STRIP.value();
        kotlin.jvm.internal.j.g(strValue2, "LIGHT_STRIP.value()");
        String strValue3 = EnumIoTCategory.PLUG.value();
        kotlin.jvm.internal.j.g(strValue3, "PLUG.value()");
        String strValue4 = EnumIoTCategory.SWITCH.value();
        kotlin.jvm.internal.j.g(strValue4, "SWITCH.value()");
        List<SmartThingAction> listL = r.l(e(strValue), e(strValue2), e(strValue3), e(strValue4));
        SmartAction smartAction = new SmartAction();
        smartAction.setThings(listL);
        SmartTemplate smartTemplate = new SmartTemplate();
        j jVar = f46180a;
        String strD = scene.d();
        kotlin.jvm.internal.j.g(strD, "scene.type");
        smartTemplate.setTitleImgUrl(jVar.j(strD));
        String strD2 = scene.d();
        kotlin.jvm.internal.j.g(strD2, "scene.type");
        smartTemplate.setTitleDetailImgUrl(jVar.j(strD2));
        smartTemplate.setAvatarUrl(SmartShortcutAvatarNames.SMART_SLEEP_MODE);
        smartTemplate.setTitle(context.getString(scene.c()));
        smartTemplate.setSubTitle(context.getString(scene.b()));
        smartTemplate.setName(context.getString(scene.c()));
        smartTemplate.setTriggerSetting(smartTrigger);
        smartTemplate.setActionSetting(smartAction);
        smartTemplate.setMarketingUrls(jVar.a());
        return smartTemplate;
    }

    private final SmartTemplate d(Context context, PredefinedSceneViewModel scene) {
        SmartTrigger smartTrigger = new SmartTrigger();
        smartTrigger.setManual(true);
        String strValue = EnumIoTCategory.LIGHT.value();
        kotlin.jvm.internal.j.g(strValue, "LIGHT.value()");
        String strValue2 = EnumIoTCategory.LIGHT_STRIP.value();
        kotlin.jvm.internal.j.g(strValue2, "LIGHT_STRIP.value()");
        String strValue3 = EnumIoTCategory.PLUG.value();
        kotlin.jvm.internal.j.g(strValue3, "PLUG.value()");
        String strValue4 = EnumIoTCategory.SWITCH.value();
        kotlin.jvm.internal.j.g(strValue4, "SWITCH.value()");
        List<SmartThingAction> listL = r.l(g(strValue), g(strValue2), g(strValue3), g(strValue4));
        SmartAction smartAction = new SmartAction();
        smartAction.setThings(listL);
        SmartTemplate smartTemplate = new SmartTemplate();
        j jVar = f46180a;
        String strD = scene.d();
        kotlin.jvm.internal.j.g(strD, "scene.type");
        smartTemplate.setTitleImgUrl(jVar.j(strD));
        String strD2 = scene.d();
        kotlin.jvm.internal.j.g(strD2, "scene.type");
        smartTemplate.setTitleDetailImgUrl(jVar.j(strD2));
        smartTemplate.setAvatarUrl(SmartShortcutAvatarNames.SCENE_MOVIE_NIGHT);
        smartTemplate.setTitle(context.getString(scene.c()));
        smartTemplate.setSubTitle(context.getString(scene.b()));
        smartTemplate.setName(context.getString(scene.c()));
        smartTemplate.setTriggerSetting(smartTrigger);
        smartTemplate.setActionSetting(smartAction);
        smartTemplate.setMarketingUrls(jVar.a());
        return smartTemplate;
    }

    private final SmartThingAction e(String category) {
        SmartThingAction smartThingAction = new SmartThingAction();
        smartThingAction.setCategory(category);
        smartThingAction.setStateDesired(i0.j(pf0.h.a("on", Boolean.FALSE)));
        smartThingAction.setDelaySeconds(0);
        return smartThingAction;
    }

    private final SmartThingAction f(String category) {
        SmartThingAction smartThingAction = new SmartThingAction();
        smartThingAction.setCategory(category);
        smartThingAction.setStateDesired(i0.j(pf0.h.a("on", Boolean.TRUE)));
        smartThingAction.setDelaySeconds(0);
        return smartThingAction;
    }

    private final SmartThingAction g(String category) {
        SmartThingAction smartThingAction = new SmartThingAction();
        smartThingAction.setCategory(category);
        smartThingAction.setStateDesired(i0.j(pf0.h.a("on", Boolean.TRUE), pf0.h.a(DefaultStatesBean.KEY_BRIGHTNESS, 5)));
        smartThingAction.setDelaySeconds(0);
        return smartThingAction;
    }

    public static final SmartTemplate h(Context context, PredefinedSceneViewModel scene) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(scene, "scene");
        String strD = scene.d();
        if (strD != null) {
            int iHashCode = strD.hashCode();
            if (iHashCode != -760954090) {
                if (iHashCode != 1433540899) {
                    if (iHashCode == 1457951823 && strD.equals(SmartShortcutAvatarNames.SCENE_GOOD_MORNING)) {
                        return f46180a.b(context, scene);
                    }
                } else if (strD.equals("good_night_scene")) {
                    return f46180a.c(context, scene);
                }
            } else if (strD.equals(SmartShortcutAvatarNames.SCENE_MOVIE_NIGHT)) {
                return f46180a.d(context, scene);
            }
        }
        return null;
    }

    private final List<SmartTemplateMarketing> i(List<String> categories) {
        List<String> list = categories;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        for (String str : list) {
            SmartTemplateMarketing smartTemplateMarketing = new SmartTemplateMarketing();
            smartTemplateMarketing.setCategory(str);
            smartTemplateMarketing.setUrl("https://www.kasasmart.com");
            arrayList.add(smartTemplateMarketing);
        }
        return arrayList;
    }

    private final String j(String type) {
        int iHashCode = type.hashCode();
        if (iHashCode != -760954090) {
            if (iHashCode != 1433540899) {
                if (iHashCode == 1457951823 && type.equals(SmartShortcutAvatarNames.SCENE_GOOD_MORNING)) {
                    return SmartShortcutAvatarNames.SCENE_GOOD_MORNING;
                }
            } else if (type.equals("good_night_scene")) {
                return "good_night_scene";
            }
        } else if (type.equals(SmartShortcutAvatarNames.SCENE_MOVIE_NIGHT)) {
            return SmartShortcutAvatarNames.SCENE_MOVIE_NIGHT;
        }
        return "";
    }
}
