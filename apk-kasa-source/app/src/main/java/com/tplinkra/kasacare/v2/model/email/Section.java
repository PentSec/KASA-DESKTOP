package com.tplinkra.kasacare.v2.model.email;

import com.tplinkra.common.media.Image;

/* JADX INFO: loaded from: classes7.dex */
public class Section {
    private String description;
    private Image image;
    private CallToAction primaryCta;
    private String subtitle;
    private String title;

    public String getDescription() {
        return this.description;
    }

    public Image getImage() {
        return this.image;
    }

    public CallToAction getPrimaryCta() {
        return this.primaryCta;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public void setPrimaryCta(CallToAction callToAction) {
        this.primaryCta = callToAction;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
