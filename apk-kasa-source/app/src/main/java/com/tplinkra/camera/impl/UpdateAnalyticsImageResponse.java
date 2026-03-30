package com.tplinkra.camera.impl;

import com.tplinkra.common.media.Image;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateAnalyticsImageResponse extends Response {
    private Image image;

    public Image getImage() {
        return this.image;
    }

    public void setImage(Image image) {
        this.image = image;
    }
}
