package com.tplink.iot.cloud.bean.smart.common;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SmartReferAction {
    private int action;
    private String avatarUrl;
    private int delaySeconds;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24856id;
    private String name;

    public SmartReferAction() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartReferAction smartReferAction = (SmartReferAction) obj;
        return this.action == smartReferAction.action && this.delaySeconds == smartReferAction.delaySeconds && Objects.equals(this.f24856id, smartReferAction.f24856id) && Objects.equals(this.name, smartReferAction.name) && Objects.equals(this.avatarUrl, smartReferAction.avatarUrl);
    }

    public int getAction() {
        return this.action;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public int getDelaySeconds() {
        return this.delaySeconds;
    }

    public String getId() {
        return this.f24856id;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return Objects.hash(this.f24856id, this.name, this.avatarUrl, Integer.valueOf(this.action), Integer.valueOf(this.delaySeconds));
    }

    public void setAction(int i11) {
        this.action = i11;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setDelaySeconds(int i11) {
        this.delaySeconds = i11;
    }

    public void setId(String str) {
        this.f24856id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public SmartReferAction(String str, int i11, int i12) {
        this.f24856id = str;
        this.action = i11;
        this.delaySeconds = i12;
    }
}
