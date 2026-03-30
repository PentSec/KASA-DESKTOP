package com.tplink.iot.musicphonerhythm.bean;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhythmSupportModeResult {

    @c(RtspHeaders.Values.MODE)
    private ArrayList<String> mode;

    public MusicRhythmSupportModeResult(ArrayList<String> arrayList) {
        this.mode = arrayList;
    }

    public ArrayList<String> getMode() {
        return this.mode;
    }

    public void setMode(ArrayList<String> arrayList) {
        this.mode = arrayList;
    }

    public MusicRhythmSupportModeResult() {
        this.mode = null;
    }
}
