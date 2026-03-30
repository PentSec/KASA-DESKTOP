package com.tplink.hellotp.features.scene.builder.predefined;

import com.tplink.libtpcommonstream.stream.control.common.ClientType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartShortcutAvatarNames;
import java.util.HashMap;
import java.util.Map;
import u7.h;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class PredefinedSceneViewModel {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, Integer> f20522e = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.scene.builder.predefined.PredefinedSceneViewModel.1
        {
            put(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, Integer.valueOf(p.scenes_good_morning_title));
            put("text", Integer.valueOf(p.scenes_good_morning_message));
            put(ClientType.IMAGE, Integer.valueOf(h.good_morning_scene));
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<String, Integer> f20523f = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.scene.builder.predefined.PredefinedSceneViewModel.2
        {
            put(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, Integer.valueOf(p.scenes_good_night_title));
            put("text", Integer.valueOf(p.scenes_good_night_message));
            put(ClientType.IMAGE, Integer.valueOf(h.good_night_scene));
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<String, Integer> f20524g = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.scene.builder.predefined.PredefinedSceneViewModel.3
        {
            put(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, Integer.valueOf(p.scenes_movie_night_title));
            put("text", Integer.valueOf(p.scenes_movie_night_message));
            put(ClientType.IMAGE, Integer.valueOf(h.movie_night_scene));
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<String, Integer> f20525h = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.scene.builder.predefined.PredefinedSceneViewModel.4
        {
            put(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, Integer.valueOf(p.scenes_custom_title));
            put("text", Integer.valueOf(p.scenes_custom_message));
            put(ClientType.IMAGE, Integer.valueOf(h.default_scene));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f20529d;

    private PredefinedSceneViewModel(Map<String, Integer> map, String str) {
        this.f20526a = map.get(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE).intValue();
        this.f20527b = map.get("text").intValue();
        this.f20528c = map.get(ClientType.IMAGE).intValue();
        this.f20529d = str;
    }

    public static PredefinedSceneViewModel a(String str) {
        return str.equalsIgnoreCase(SmartShortcutAvatarNames.SCENE_GOOD_MORNING) ? new PredefinedSceneViewModel(f20522e, SmartShortcutAvatarNames.SCENE_GOOD_MORNING) : str.equalsIgnoreCase("good_night_scene") ? new PredefinedSceneViewModel(f20523f, "good_night_scene") : str.equalsIgnoreCase(SmartShortcutAvatarNames.SCENE_MOVIE_NIGHT) ? new PredefinedSceneViewModel(f20524g, SmartShortcutAvatarNames.SCENE_MOVIE_NIGHT) : new PredefinedSceneViewModel(f20525h, SmartShortcutAvatarNames.SCENE_DEFAULT);
    }

    public int b() {
        return this.f20527b;
    }

    public int c() {
        return this.f20526a;
    }

    public String d() {
        return this.f20529d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f20529d.equals(((PredefinedSceneViewModel) obj).f20529d);
    }

    public int hashCode() {
        return this.f20529d.hashCode();
    }
}
