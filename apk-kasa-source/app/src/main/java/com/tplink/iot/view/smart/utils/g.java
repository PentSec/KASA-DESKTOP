package com.tplink.iot.view.smart.utils;

import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.widget.ItemSmartSettingLayout;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartAutomationAvatarNames;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartShortcutAvatarNames;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartUiUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0003\u001a\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007\u001a\u0012\u0010\t\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007\u001a\u001c\u0010\f\u001a\u00020\u0001*\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n\u001a\u001a\u0010\u0010\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/widget/ItemSmartSettingLayout;", "Lpf0/j;", "d", "Landroid/widget/ImageView;", "e", "", "avatar", "", "b", "a", "", "isShortcut", "f", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", "groupInfo", "iconImageView", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class g {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @DrawableRes
    public static final int a(String str) {
        String[] AUTOMATION_AVATARS = SmartRepository.F;
        j.g(AUTOMATION_AVATARS, "AUTOMATION_AVATARS");
        if (str == null || !m.o(AUTOMATION_AVATARS, str)) {
            str = AUTOMATION_AVATARS[0];
        }
        switch (str.hashCode()) {
            case -1948728653:
                if (!str.equals(SmartAutomationAvatarNames.SMART_TERMINAL_TRIGGER)) {
                }
                break;
            case -1780422823:
                if (!str.equals(SmartAutomationAvatarNames.SMART_DEVICE_TRIGGER)) {
                }
                break;
            case -87533374:
                str.equals(SmartAutomationAvatarNames.SMART_TIME_TRIGGER);
                break;
            case 1087257224:
                if (!str.equals(SmartAutomationAvatarNames.SMART_MULTI_TRIGGER)) {
                }
                break;
        }
        return R.drawable.ic_kasa_smart_timer_trigger;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @DrawableRes
    public static final int b(String str) {
        String[] SHORTCUT_AVATARS = SmartRepository.G;
        j.g(SHORTCUT_AVATARS, "SHORTCUT_AVATARS");
        if (str == null || !m.o(SHORTCUT_AVATARS, str)) {
            str = SHORTCUT_AVATARS[0];
        }
        switch (str.hashCode()) {
            case -2146256738:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_ALL_OFF)) {
                }
                break;
            case -2056946966:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_COFFEE_TEA)) {
                }
                break;
            case -2026765073:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_TOO_HOT)) {
                }
                break;
            case -2002432258:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_BBQ)) {
                }
                break;
            case -1994826345:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_EATING)) {
                }
                break;
            case -1936569203:
                if (!str.equals(SmartShortcutAvatarNames.SMART_LEAVE_HOME)) {
                }
                break;
            case -1732875190:
                if (!str.equals(SmartShortcutAvatarNames.SMART_BACK_TO_HOME)) {
                }
                break;
            case -1727938352:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_STUDY_TIME)) {
                }
                break;
            case -1599986777:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_COOKING)) {
                }
                break;
            case -1598471539:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_ROMANTIC_DINNER)) {
                }
                break;
            case -1335329373:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_SUNSET)) {
                }
                break;
            case -1125733506:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_LIVING_ROOM)) {
                }
                break;
            case -1083109867:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_EVENING)) {
                }
                break;
            case -1051482580:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_LOW_TEMP)) {
                }
                break;
            case -885605391:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_FAMILY)) {
                }
                break;
            case -868336791:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_BEDROOM)) {
                }
                break;
            case -867227270:
                if (!str.equals(SmartShortcutAvatarNames.SMART_SCANNING)) {
                }
                break;
            case -858677900:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_GARAGE)) {
                }
                break;
            case -760954090:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_MOVIE_NIGHT)) {
                }
                break;
            case -413015526:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_HOT)) {
                }
                break;
            case -408916111:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_COLD)) {
                }
                break;
            case -360416404:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_ROMANCE)) {
                }
                break;
            case -356159430:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_KIDS)) {
                }
                break;
            case -272483327:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_SPORT)) {
                }
                break;
            case -215692673:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_DINNER)) {
                }
                break;
            case 33592426:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_WORKOUT)) {
                }
                break;
            case 171014652:
                if (!str.equals(SmartShortcutAvatarNames.SMART_MUSIC)) {
                }
                break;
            case 178835282:
                if (!str.equals(SmartShortcutAvatarNames.SMART_VIDEO)) {
                }
                break;
            case 463331163:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_BATHROOM)) {
                }
                break;
            case 531630051:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_BABY)) {
                }
                break;
            case 559348472:
                if (!str.equals(SmartShortcutAvatarNames.SMART_AUTO)) {
                }
                break;
            case 559507771:
                if (!str.equals(SmartShortcutAvatarNames.SMART_GAME)) {
                }
                break;
            case 559838943:
                if (!str.equals(SmartShortcutAvatarNames.SMART_READ)) {
                }
                break;
            case 559984365:
                if (!str.equals(SmartShortcutAvatarNames.SMART_WAKE)) {
                }
                break;
            case 600654455:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_TV_TIME)) {
                }
                break;
            case 636476886:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_PARENTS)) {
                }
                break;
            case 684548465:
                if (!str.equals(SmartShortcutAvatarNames.SMART_SLEEP_MODE)) {
                }
                break;
            case 793080739:
                if (!str.equals(SmartShortcutAvatarNames.SMART_MISSION)) {
                }
                break;
            case 1029399306:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_ALL_ON)) {
                }
                break;
            case 1315953934:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_DEFAULT)) {
                }
                break;
            case 1377595992:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_COCKTAIL_PARTY)) {
                }
                break;
            case 1457951823:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_GOOD_MORNING)) {
                }
                break;
            case 1675167793:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_KITCHEN)) {
                }
                break;
            case 1840462562:
                if (!str.equals(SmartShortcutAvatarNames.SCENE_SUNRISE)) {
                }
                break;
            case 1998817163:
                str.equals(SmartShortcutAvatarNames.SMART_ONE_CLICK);
                break;
        }
        return R.drawable.ic_kasa_shortcut_one_click;
    }

    public static final void c(GroupInfo groupInfo, ImageView imageView) {
        if (imageView == null) {
            return;
        }
        if (com.tplink.libbaseui.base.core.m.i()) {
            imageView.setImageResource(R.drawable.ic_groups_icon);
        } else {
            t.i(groupInfo, imageView);
        }
    }

    public static final void d(ItemSmartSettingLayout itemSmartSettingLayout) {
        j.h(itemSmartSettingLayout, "<this>");
        itemSmartSettingLayout.setItemIcon(com.tplink.libbaseui.base.core.m.i() ? R.drawable.ic_green_add_32 : R.mipmap.ic_blue_add);
    }

    public static final void e(ImageView imageView) {
        j.h(imageView, "<this>");
        imageView.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.mipmap.ic_warn_kasa : 2131234342);
    }

    public static final void f(ImageView imageView, String str, boolean z11) {
        j.h(imageView, "<this>");
        if (z11) {
            imageView.setImageResource(com.tplink.libbaseui.base.core.m.i() ? b(str) : h.p(str));
        } else {
            imageView.setImageResource(com.tplink.libbaseui.base.core.m.i() ? a(str) : h.k(str));
        }
    }
}
