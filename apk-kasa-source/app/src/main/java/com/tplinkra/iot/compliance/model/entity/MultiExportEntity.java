package com.tplinkra.iot.compliance.model.entity;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MultiExportEntity<T> extends AbstractExportEntity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<T> f72798c;

    public MultiExportEntity(String str, List<T> list) {
        super(str);
        new ArrayList();
        this.f72798c = list;
    }

    public List<T> getRecords() {
        return this.f72798c;
    }

    public void setRecords(List<T> list) {
        this.f72798c = list;
    }
}
