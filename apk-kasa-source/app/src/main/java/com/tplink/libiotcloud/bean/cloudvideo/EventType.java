package com.tplink.libiotcloud.bean.cloudvideo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface EventType {
    public static final String BABY_CRY = "BABY_CRY";
    public static final String INTRUSION = "INTRUSION";
    public static final String LINE_CROSSING = "LINE_CROSSING";
    public static final String MOTION = "MOTION";
    public static final String OCCLUSION = "OCCLUSION";
    public static final String PERSON = "PD";
    public static final String PERSON_ENHANCED = "PERSON_ENHANCED";
    public static final String PET = "PET";
    public static final String VEHICLE = "VEHICLE";
}
