package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.libutility.Base64TypeAdapter;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.b;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0018H\u0016J*\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00182\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001aH\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DeviceInfoParams;", "", "()V", "nickname", "", FirebaseAnalytics.Param.LOCATION, "avatar", "lang", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvatar", "()Ljava/lang/String;", "setAvatar", "(Ljava/lang/String;)V", "getLang", "setLang", "getLocation", "setLocation", "getNickname", "setNickname", "isMatchThingModel", "", "thingModel", "Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "toMap", "", "oldMap", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class DeviceInfoParams {
    private String avatar;
    private String lang;

    @b(Base64TypeAdapter.class)
    private String location;

    @b(Base64TypeAdapter.class)
    private String nickname;

    public DeviceInfoParams(String str, String str2, String str3, String str4) {
        this.nickname = str;
        this.location = str2;
        this.avatar = str3;
        this.lang = str4;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public boolean isMatchThingModel(ThingModel thingModel) {
        j.h(thingModel, "thingModel");
        return false;
    }

    public final void setAvatar(String str) {
        this.avatar = str;
    }

    public final void setLang(String str) {
        this.lang = str;
    }

    public final void setLocation(String str) {
        this.location = str;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public Map<String, Object> toMap() {
        return toMap(null);
    }

    public Map<String, Object> toMap(Map<String, ? extends Object> oldMap) {
        return oldMap == null ? new HashMap() : new HashMap(oldMap);
    }

    public DeviceInfoParams() {
        this(null, null, null, null);
    }
}
