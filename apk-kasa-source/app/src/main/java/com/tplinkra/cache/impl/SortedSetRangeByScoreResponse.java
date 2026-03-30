package com.tplinkra.cache.impl;

import com.tplinkra.iot.common.Response;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class SortedSetRangeByScoreResponse extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Double> f72166a;

    public Map<String, Double> getMemberScores() {
        return this.f72166a;
    }

    public void setMemberScores(Map<String, Double> map) {
        this.f72166a = map;
    }
}
