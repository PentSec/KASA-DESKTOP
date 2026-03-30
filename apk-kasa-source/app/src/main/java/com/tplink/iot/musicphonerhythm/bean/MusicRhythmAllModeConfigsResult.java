package com.tplink.iot.musicphonerhythm.bean;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import java.util.ArrayList;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhythmAllModeConfigsResult {

    @c(PreviewAudio.AUDIO_ENABLE)
    private boolean enable;

    @c("rule_list")
    private ArrayList<MusicRhythmModeConfigParams> ruleList;

    @c("rule_max_count")
    private int ruleMaxCount;

    @c("start_index")
    private int startIndex;

    @c("sum")
    private int sum;

    public ArrayList<MusicRhythmModeConfigParams> getRuleList() {
        return this.ruleList;
    }

    public int getRuleMaxCount() {
        return this.ruleMaxCount;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public int getSum() {
        return this.sum;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z11) {
        this.enable = z11;
    }

    public void setRuleList(ArrayList<MusicRhythmModeConfigParams> arrayList) {
        this.ruleList = arrayList;
    }

    public void setRuleMaxCount(int i11) {
        this.ruleMaxCount = i11;
    }

    public void setStartIndex(int i11) {
        this.startIndex = i11;
    }

    public void setSum(int i11) {
        this.sum = i11;
    }
}
