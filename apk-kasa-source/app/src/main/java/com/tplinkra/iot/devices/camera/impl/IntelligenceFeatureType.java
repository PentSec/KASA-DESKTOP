package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.common.schema.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public enum IntelligenceFeatureType {
    PERSON(1),
    BABY_CRY(2),
    FACE(3),
    PACKAGE(4),
    VEHICLE(5);

    private int value;

    IntelligenceFeatureType(int i11) {
        this.value = i11;
    }

    @Nullable
    public static IntelligenceFeatureType fromValue(int i11) {
        for (IntelligenceFeatureType intelligenceFeatureType : values()) {
            if (intelligenceFeatureType.value == i11) {
                return intelligenceFeatureType;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
