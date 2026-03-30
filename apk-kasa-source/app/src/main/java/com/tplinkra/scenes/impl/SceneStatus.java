package com.tplinkra.scenes.impl;

/* JADX INFO: loaded from: classes7.dex */
public enum SceneStatus {
    DRAFT,
    PUBLISHED;

    public static SceneStatus fromValue(String str) {
        return valueOf(str);
    }

    public String value() {
        return name();
    }
}
