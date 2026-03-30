package com.tplink.iot.devices.lightstrip.view.effects;

import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightingEffectDebugActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0005R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/h0;", "", "", "", "b", "Ljava/util/List;", "EffectTypes", "c", "Directions", "d", "ExpansionStrategies", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "e", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "SunriseLightingEffectData", "f", "SunsetLightingEffectData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f40422a = new h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final List<String> EffectTypes = kotlin.collections.r.l("sequence", "random", "static", "music");

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final List<String> Directions = kotlin.collections.r.l("Forward", "Backward", "PingPong", "Random", "Blossom");

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final List<String> ExpansionStrategies = kotlin.collections.r.l("None", "Repeat", "Expansion");

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final LightingEffectData SunriseLightingEffectData = (LightingEffectData) xc0.b.d("\n        {\n            \"id\":\"01234567890123456789012345678901\",\n            \"custom\":1,\n            \"repeat_times\":1,\n            \"type\":\"pulse\",\n            \"enable\":1,\n            \"direction\":1,\n            \"segments\":[0],\n            \"expansion_strategy\":2,\n            \"name\":\"sunrise\",\n            \"transition\":60000,\n            \"duration\":600,\n            \"spread\":1,\n            \"sequence\":[\n                [0, 100, 5],[0, 100, 5],[10, 100, 6],[15, 100, 7],[20, 100, 8],[20, 100, 10],[30, 100, 12],[30, 95, 15],[30, 90, 20],[30, 80, 25],[30, 75, 30],\n                [30, 70, 40],[30, 60, 50],[30, 50, 60],[30, 20, 70],[30, 0, 100]\n            ],\n            \"display_colors\":[[30,0,100],[30,95,100],[0,100,100]]\n\t    }\n    ", LightingEffectData.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final LightingEffectData SunsetLightingEffectData = (LightingEffectData) xc0.b.d("\n        {\n            \"id\":\"01234567890123456789012345678901\",\n            \"custom\":1,\n            \"repeat_times\":1,\n            \"type\":\"pulse\",\n            \"enable\":1,\n            \"direction\":1,\n            \"segments\":[0],\n            \"expansion_strategy\":2,\n            \"name\":\"sunset\",\n            \"transition\":60000,\n            \"duration\":600,\n            \"spread\":1,\n            \"sequence\":[\n            \t[30, 0, 100],[30, 20, 100],[30, 50, 99],[30, 60, 98],[30, 70, 97],[30, 75, 95],[30, 80, 93],[30, 90, 90],[30, 95, 85],[30, 100, 80],[20, 100, 70],\n\t\t\t    [20, 100, 60],[15, 100, 50],[10, 100, 40],[0, 100, 30],[0, 100, 0]\n            ],\n            \"display_colors\":[[0,100,100],[30,95,100],[30,0,100]]\n\t    }\n    ", LightingEffectData.class);

    private h0() {
    }
}
