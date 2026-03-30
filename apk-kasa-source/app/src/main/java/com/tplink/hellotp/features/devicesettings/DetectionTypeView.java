package com.tplink.hellotp.features.devicesettings;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import u7.h;
import u7.i;
import u7.j;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class DetectionTypeView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f15794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageView f15795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextView f15796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f15797d;

    public DetectionTypeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View.inflate(context, j.detection_type_layout, this);
        this.f15797d = context;
        this.f15794a = (ImageView) findViewById(i.iv_detection_type);
        this.f15796c = (TextView) findViewById(i.tv_detection_type);
        this.f15795b = (ImageView) findViewById(i.iv_alert);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.DetectionTypeView);
        try {
            setTitleText(typedArrayObtainStyledAttributes.getString(r.DetectionTypeView_detection_tag_text));
            setImageView(typedArrayObtainStyledAttributes.getResourceId(r.DetectionTypeView_detection_tag_image, h.detection_list_motion_detection));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setImageView(int i11) {
        this.f15794a.setImageResource(i11);
    }

    public void setTitleText(CharSequence charSequence) {
        this.f15796c.setText(charSequence);
    }

    public void setTitleTextAlpha(float f11) {
        this.f15796c.setAlpha(f11);
    }

    public void w(boolean z11) {
        this.f15795b.setVisibility(z11 ? 0 : 8);
    }
}
