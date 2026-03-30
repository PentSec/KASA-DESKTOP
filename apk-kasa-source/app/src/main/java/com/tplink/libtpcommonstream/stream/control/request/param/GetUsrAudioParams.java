package com.tplink.libtpcommonstream.stream.control.request.param;

import android.text.TextUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetUsrAudioParams {

    @c("audio_file_id")
    private String audioID;

    @c(AppMeasurementSdk.ConditionalUserProperty.NAME)
    private String name;

    @c("type")
    private String type;

    public GetUsrAudioParams() {
        this("custom_hello", "alarm");
    }

    public String getAudioID() {
        return this.audioID;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public void setAudioID(String audioID) {
        this.audioID = audioID;
    }

    public GetUsrAudioParams(String name, String type) {
        if (TextUtils.isEmpty(name)) {
            this.name = "custom_hello";
        } else {
            this.name = name;
        }
        if (TextUtils.isEmpty(type)) {
            this.type = "alarm";
        } else {
            this.type = type;
        }
    }
}
