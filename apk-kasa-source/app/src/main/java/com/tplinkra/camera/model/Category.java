package com.tplinkra.camera.model;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class Category {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageLabel f72198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageLabel f72199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageLabel f72200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageLabel f72201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<? extends ImageCoordinate> f72202e;

    public ImageLabel getClassifier() {
        return this.f72198a;
    }

    public ImageLabel getCoordinate() {
        return this.f72201d;
    }

    public List<? extends ImageCoordinate> getCoordinates() {
        return this.f72202e;
    }

    public ImageLabel getFeedback() {
        return this.f72200c;
    }

    public ImageLabel getRekognition() {
        return this.f72199b;
    }

    public void setClassifier(ImageLabel imageLabel) {
        this.f72198a = imageLabel;
    }

    public void setCoordinate(ImageLabel imageLabel) {
        this.f72201d = imageLabel;
    }

    public void setCoordinates(List<? extends ImageCoordinate> list) {
        this.f72202e = list;
    }

    public void setFeedback(ImageLabel imageLabel) {
        this.f72200c = imageLabel;
    }

    public void setRekognition(ImageLabel imageLabel) {
        this.f72199b = imageLabel;
    }
}
