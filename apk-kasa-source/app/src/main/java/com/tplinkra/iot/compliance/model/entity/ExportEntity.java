package com.tplinkra.iot.compliance.model.entity;

/* JADX INFO: loaded from: classes7.dex */
public class ExportEntity<T> extends AbstractExportEntity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f72797c;

    public ExportEntity(String str, T t11) {
        super(str);
        this.f72797c = t11;
    }

    public T getRecord() {
        return this.f72797c;
    }

    public void setRecord(T t11) {
        this.f72797c = t11;
    }
}
