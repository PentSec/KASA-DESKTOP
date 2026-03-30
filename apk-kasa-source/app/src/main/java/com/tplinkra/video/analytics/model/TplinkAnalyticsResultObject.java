package com.tplinkra.video.analytics.model;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class TplinkAnalyticsResultObject {
    private String classification;
    private List<Integer> position;

    public String getClassification() {
        return this.classification;
    }

    public List<Integer> getPosition() {
        return this.position;
    }

    public void setClassification(String str) {
        this.classification = str;
    }

    public void setPosition(List<Integer> list) {
        this.position = list;
    }
}
