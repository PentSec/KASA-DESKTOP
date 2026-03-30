package com.tplink.libtpnetwork.IoTNetwork.bean.common.result;

import com.google.gson.h;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class PresetRuleResult {

    @c("start_index")
    private int startIndex;
    private List<h> states;
    private int sum;

    public int getStartIndex() {
        return this.startIndex;
    }

    public List<h> getStates() {
        return this.states;
    }

    public int getSum() {
        return this.sum;
    }

    public void setStartIndex(int i11) {
        this.startIndex = i11;
    }

    public void setStates(List<h> list) {
        this.states = list;
    }

    public void setSum(int i11) {
        this.sum = i11;
    }
}
