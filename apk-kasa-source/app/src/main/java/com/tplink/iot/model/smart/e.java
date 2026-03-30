package com.tplink.iot.model.smart;

import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.smart.common.SmartGroupAction;
import com.tplink.iot.cloud.bean.smart.common.SmartReferAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;

/* JADX INFO: compiled from: SmartActionTaskBean.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f46661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SmartReferAction f46662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SmartThingAction f46663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SmartGroupAction f46664d;

    public e(SmartReferAction smartReferAction, int i11) {
        this.f46662b = smartReferAction;
        this.f46661a = i11;
    }

    public int a() {
        SmartReferAction smartReferAction = this.f46662b;
        if (smartReferAction != null) {
            return smartReferAction.getAction();
        }
        return -1;
    }

    public int b() {
        return this.f46661a;
    }

    public String c() {
        SmartThingAction smartThingAction = this.f46663c;
        if (smartThingAction != null) {
            return smartThingAction.getCategory();
        }
        return null;
    }

    @Nullable
    public String d() {
        SmartGroupAction smartGroupAction = this.f46664d;
        if (smartGroupAction != null) {
            return smartGroupAction.getId();
        }
        return null;
    }

    public String e() {
        SmartReferAction smartReferAction = this.f46662b;
        if (smartReferAction != null) {
            return smartReferAction.getId();
        }
        return null;
    }

    @Nullable
    public String f() {
        SmartThingAction smartThingAction = this.f46663c;
        if (smartThingAction != null) {
            return smartThingAction.getNickname();
        }
        return null;
    }

    public SmartGroupAction g() {
        return this.f46664d;
    }

    public SmartReferAction h() {
        return this.f46662b;
    }

    public SmartThingAction i() {
        return this.f46663c;
    }

    @Nullable
    public String j() {
        SmartThingAction smartThingAction = this.f46663c;
        if (smartThingAction != null) {
            return smartThingAction.getThingName();
        }
        return null;
    }

    public e(SmartThingAction smartThingAction, int i11) {
        this.f46663c = smartThingAction;
        this.f46661a = i11;
    }

    public e(SmartGroupAction smartGroupAction, int i11) {
        this.f46664d = smartGroupAction;
        this.f46661a = i11;
    }
}
