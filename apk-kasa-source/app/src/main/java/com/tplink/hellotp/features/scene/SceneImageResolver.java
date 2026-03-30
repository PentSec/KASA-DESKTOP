package com.tplink.hellotp.features.scene;

import android.text.TextUtils;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartShortcutAvatarNames;
import java.net.URI;
import java.util.LinkedHashMap;
import java.util.Map;
import u7.h;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SceneImageResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Integer> f20513a = new LinkedHashMap<String, Integer>() { // from class: com.tplink.hellotp.features.scene.SceneImageResolver.1
        {
            put("arriving_scene", Integer.valueOf(h.arriving_scene));
            put("leaving_scene", Integer.valueOf(h.leaving_scene));
            put(SmartShortcutAvatarNames.SCENE_ROMANTIC_DINNER, Integer.valueOf(h.romantic_dinner_scene));
            put(SmartShortcutAvatarNames.SCENE_SUNRISE, Integer.valueOf(h.sunrise_scene));
            put(SmartShortcutAvatarNames.SCENE_SUNSET, Integer.valueOf(h.sunset_scene));
            put(SmartShortcutAvatarNames.SCENE_GOOD_MORNING, Integer.valueOf(h.good_morning_scene));
            put(SmartShortcutAvatarNames.SCENE_BEDROOM, Integer.valueOf(h.bedroom_scene));
            put("good_night_scene", Integer.valueOf(h.good_night_scene));
            put(SmartShortcutAvatarNames.SCENE_EVENING, Integer.valueOf(h.evening_scene));
            put(SmartShortcutAvatarNames.SCENE_MOVIE_NIGHT, Integer.valueOf(h.movie_night_scene));
            put("music_scene", Integer.valueOf(h.music_scene));
            put(SmartShortcutAvatarNames.SCENE_TV_TIME, Integer.valueOf(h.tv_time_scene));
            put("game_night_scene", Integer.valueOf(h.game_night_scene));
            put(SmartShortcutAvatarNames.SCENE_SPORT, Integer.valueOf(h.sport_scene));
            put(SmartShortcutAvatarNames.SCENE_WORKOUT, Integer.valueOf(h.workout_scene));
            put("reading_scene", Integer.valueOf(h.reading_scene));
            put(SmartShortcutAvatarNames.SCENE_STUDY_TIME, Integer.valueOf(h.study_time_scene));
            put(SmartShortcutAvatarNames.SCENE_COLD, Integer.valueOf(h.cold_scene));
            put(SmartShortcutAvatarNames.SCENE_ROMANCE, Integer.valueOf(h.romance_scene));
            put(SmartShortcutAvatarNames.SCENE_BABY, Integer.valueOf(h.baby_scene));
            put(SmartShortcutAvatarNames.SCENE_KITCHEN, Integer.valueOf(h.kitchen_scene));
            put(SmartShortcutAvatarNames.SCENE_LIVING_ROOM, Integer.valueOf(h.living_room_scene));
            put(SmartShortcutAvatarNames.SCENE_BATHROOM, Integer.valueOf(h.bathroom_scene));
            put(SmartShortcutAvatarNames.SCENE_GARAGE, Integer.valueOf(h.garage_scene));
            put(SmartShortcutAvatarNames.SCENE_COCKTAIL_PARTY, Integer.valueOf(h.cocktail_party_scene));
            put(SmartShortcutAvatarNames.SCENE_EATING, Integer.valueOf(h.eating_scene));
            put(SmartShortcutAvatarNames.SCENE_DINNER, Integer.valueOf(h.dinner_scene));
            put(SmartShortcutAvatarNames.SCENE_BBQ, Integer.valueOf(h.bbq_scene));
            put(SmartShortcutAvatarNames.SCENE_COOKING, Integer.valueOf(h.cooking_scene));
            put(SmartShortcutAvatarNames.SCENE_COFFEE_TEA, Integer.valueOf(h.coffee_tea_scene));
            put(SmartShortcutAvatarNames.SCENE_HOT, Integer.valueOf(h.hot_scene));
            put(SmartShortcutAvatarNames.SCENE_LOW_TEMP, Integer.valueOf(h.low_temp_scene));
            put(SmartShortcutAvatarNames.SCENE_TOO_HOT, Integer.valueOf(h.too_hot_scene));
            put(SmartShortcutAvatarNames.SCENE_PARENTS, Integer.valueOf(h.parents_scene));
            put(SmartShortcutAvatarNames.SCENE_KIDS, Integer.valueOf(h.kids_scene));
            put(SmartShortcutAvatarNames.SCENE_FAMILY, Integer.valueOf(h.family_scene));
            put(SmartShortcutAvatarNames.SCENE_ALL_ON, Integer.valueOf(h.all_on_scene));
            put(SmartShortcutAvatarNames.SCENE_ALL_OFF, Integer.valueOf(h.all_off_scene));
            put(SmartShortcutAvatarNames.SCENE_DEFAULT, Integer.valueOf(h.default_scene));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, Integer> f20514b = new LinkedHashMap<String, Integer>() { // from class: com.tplink.hellotp.features.scene.SceneImageResolver.2
        {
            put("arriving_scene", Integer.valueOf(p.scene_name_arriving_home));
            put("leaving_scene", Integer.valueOf(p.scene_name_leaving_home));
            int i11 = p.scene_name_romantic_dinner;
            put(SmartShortcutAvatarNames.SCENE_ROMANTIC_DINNER, Integer.valueOf(i11));
            put(SmartShortcutAvatarNames.SCENE_SUNRISE, Integer.valueOf(p.scene_name_sunrise));
            put(SmartShortcutAvatarNames.SCENE_SUNSET, Integer.valueOf(p.scene_name_sunset));
            put(SmartShortcutAvatarNames.SCENE_GOOD_MORNING, Integer.valueOf(p.scene_name_good_morning));
            put(SmartShortcutAvatarNames.SCENE_BEDROOM, Integer.valueOf(p.scene_name_bedroom));
            put("good_night_scene", Integer.valueOf(p.scene_name_good_night));
            put(SmartShortcutAvatarNames.SCENE_EVENING, Integer.valueOf(p.scene_name_evening));
            put(SmartShortcutAvatarNames.SCENE_MOVIE_NIGHT, Integer.valueOf(p.scene_name_generic_movie));
            put("music_scene", Integer.valueOf(p.scene_name_music));
            put(SmartShortcutAvatarNames.SCENE_TV_TIME, Integer.valueOf(p.scene_name_tv_time));
            put("game_night_scene", Integer.valueOf(p.scene_name_game_night));
            put(SmartShortcutAvatarNames.SCENE_SPORT, Integer.valueOf(p.scene_name_sport));
            put(SmartShortcutAvatarNames.SCENE_WORKOUT, Integer.valueOf(p.scene_name_exercise));
            put("reading_scene", Integer.valueOf(p.scene_name_reading));
            put(SmartShortcutAvatarNames.SCENE_STUDY_TIME, Integer.valueOf(p.scene_name_studying_homework));
            put(SmartShortcutAvatarNames.SCENE_COLD, Integer.valueOf(p.scene_name_cold));
            put(SmartShortcutAvatarNames.SCENE_ROMANCE, Integer.valueOf(i11));
            put(SmartShortcutAvatarNames.SCENE_BABY, Integer.valueOf(p.scene_name_baby));
            put(SmartShortcutAvatarNames.SCENE_KITCHEN, Integer.valueOf(p.scene_name_kitchen));
            put(SmartShortcutAvatarNames.SCENE_LIVING_ROOM, Integer.valueOf(p.scene_name_living_room));
            put(SmartShortcutAvatarNames.SCENE_BATHROOM, Integer.valueOf(p.scene_name_bathroom));
            put(SmartShortcutAvatarNames.SCENE_GARAGE, Integer.valueOf(p.scene_name_garage));
            put(SmartShortcutAvatarNames.SCENE_COCKTAIL_PARTY, Integer.valueOf(p.scene_name_party_cocktail));
            put(SmartShortcutAvatarNames.SCENE_EATING, Integer.valueOf(p.scene_name_eating));
            put(SmartShortcutAvatarNames.SCENE_DINNER, Integer.valueOf(p.scene_name_regular_dinner));
            put(SmartShortcutAvatarNames.SCENE_BBQ, Integer.valueOf(p.scene_name_bbq));
            put(SmartShortcutAvatarNames.SCENE_COOKING, Integer.valueOf(p.scene_name_cooking));
            put(SmartShortcutAvatarNames.SCENE_COFFEE_TEA, Integer.valueOf(p.scene_name_afternoon_coffee_tea));
            put(SmartShortcutAvatarNames.SCENE_HOT, Integer.valueOf(p.scene_name_hot));
            put(SmartShortcutAvatarNames.SCENE_LOW_TEMP, Integer.valueOf(p.scene_name_low_temp));
            put(SmartShortcutAvatarNames.SCENE_TOO_HOT, Integer.valueOf(p.scene_name_too_hot));
            put(SmartShortcutAvatarNames.SCENE_PARENTS, Integer.valueOf(p.scene_name_parents_home));
            put(SmartShortcutAvatarNames.SCENE_KIDS, Integer.valueOf(p.scene_name_kids_home));
            put(SmartShortcutAvatarNames.SCENE_FAMILY, Integer.valueOf(p.scene_name_family_home));
            put(SmartShortcutAvatarNames.SCENE_ALL_ON, Integer.valueOf(p.scene_name_all_on));
            put(SmartShortcutAvatarNames.SCENE_ALL_OFF, Integer.valueOf(p.scene_name_all_off));
            put(SmartShortcutAvatarNames.SCENE_DEFAULT, Integer.valueOf(p.scene_name_default));
        }
    };

    public static int a(String str) {
        int i11 = h.default_scene;
        if (TextUtils.isEmpty(str)) {
            return i11;
        }
        Integer num = f20513a.get(b(str));
        return num == null ? i11 : num.intValue();
    }

    private static String b(String str) {
        String authority = URI.create(org.apache.commons.io.a.f(str.trim().toLowerCase())).getAuthority();
        return TextUtils.isEmpty(authority) ? str : authority;
    }
}
