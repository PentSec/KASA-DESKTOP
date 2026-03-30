package com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide;

import android.view.View;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class SmartModeGuidePagerViewModel implements Serializable {
    private View.OnClickListener buttonClickListener;
    private int buttonTextId;
    private int descriptionTextId;
    private String firstAnimationPath;
    private String fragmentClassName;
    private int layoutResourceId;
    private String secondAnimationPath;
    private View.OnClickListener svgClickListener;
    private String svgPath;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f13791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f13792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f13793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f13794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f13795e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f13796f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f13797g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private View.OnClickListener f13798h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private View.OnClickListener f13799i;

        public SmartModeGuidePagerViewModel j() {
            return new SmartModeGuidePagerViewModel(this);
        }

        public a k(View.OnClickListener onClickListener) {
            this.f13799i = onClickListener;
            return this;
        }

        public a l(int i11) {
            this.f13797g = i11;
            return this;
        }

        public a m(String str) {
            this.f13794d = str;
            return this;
        }

        public a n(String str) {
            this.f13791a = str;
            return this;
        }

        public a o(int i11) {
            this.f13792b = i11;
            return this;
        }

        public a p(String str) {
            this.f13795e = str;
            return this;
        }

        public a q(String str) {
            this.f13793c = str;
            return this;
        }
    }

    public SmartModeGuidePagerViewModel(a aVar) {
        this.fragmentClassName = aVar.f13791a;
        this.layoutResourceId = aVar.f13792b;
        this.svgPath = aVar.f13793c;
        this.firstAnimationPath = aVar.f13794d;
        this.secondAnimationPath = aVar.f13795e;
        this.descriptionTextId = aVar.f13796f;
        this.buttonTextId = aVar.f13797g;
        this.svgClickListener = aVar.f13798h;
        this.buttonClickListener = aVar.f13799i;
    }

    public View.OnClickListener getButtonClickListener() {
        return this.buttonClickListener;
    }

    public int getButtonTextId() {
        return this.buttonTextId;
    }

    public int getDescriptionTextId() {
        return this.descriptionTextId;
    }

    public String getFirstAnimationPath() {
        return this.firstAnimationPath;
    }

    public String getFragmentClassName() {
        return this.fragmentClassName;
    }

    public int getLayoutResourceId() {
        return this.layoutResourceId;
    }

    public String getSecondAnimationPath() {
        return this.secondAnimationPath;
    }

    public View.OnClickListener getSvgClickListener() {
        return this.svgClickListener;
    }

    public String getSvgPath() {
        return this.svgPath;
    }

    public void setButtonClickListener(View.OnClickListener onClickListener) {
        this.buttonClickListener = onClickListener;
    }

    public void setButtonTextId(int i11) {
        this.buttonTextId = i11;
    }

    public void setDescriptionTextId(int i11) {
        this.descriptionTextId = i11;
    }

    public void setFirstAnimationPath(String str) {
        this.firstAnimationPath = str;
    }

    public void setFragmentClassName(String str) {
        this.fragmentClassName = str;
    }

    public void setLayoutResourceId(int i11) {
        this.layoutResourceId = i11;
    }

    public void setSecondAnimationPath(String str) {
        this.secondAnimationPath = str;
    }

    public void setSvgClickListener(View.OnClickListener onClickListener) {
        this.svgClickListener = onClickListener;
    }

    public void setSvgPath(String str) {
        this.svgPath = str;
    }
}
