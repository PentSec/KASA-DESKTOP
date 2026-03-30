package com.tplinkra.camera.model;

/* JADX INFO: loaded from: classes7.dex */
public class ImageLabel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f72220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f72221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f72222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f72223d;

    public Boolean getAnimal() {
        return this.f72221b;
    }

    public Boolean getOther() {
        return this.f72223d;
    }

    public Boolean getPerson() {
        return this.f72220a;
    }

    public Boolean getVehicle() {
        return this.f72222c;
    }

    public void setAnimal(Boolean bool) {
        this.f72221b = bool;
    }

    public void setOther(Boolean bool) {
        this.f72223d = bool;
    }

    public void setPerson(Boolean bool) {
        this.f72220a = bool;
    }

    public void setVehicle(Boolean bool) {
        this.f72222c = bool;
    }
}
