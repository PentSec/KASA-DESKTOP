package com.tplink.hellotp.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class SelectModeView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AppSVGImageView f22153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f22154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextView f22155c;

    public SelectModeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View.inflate(context, u7.j.select_mode_view, this);
        AppSVGImageView appSVGImageView = (AppSVGImageView) findViewById(u7.i.iv_mode_image);
        this.f22153a = appSVGImageView;
        TextView textView = (TextView) findViewById(u7.i.tv_mode_title);
        this.f22154b = textView;
        TextView textView2 = (TextView) findViewById(u7.i.tv_mode_text);
        this.f22155c = textView2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.SelectModeButton);
        try {
            appSVGImageView.setImageAsset(typedArrayObtainStyledAttributes.getString(r.SelectModeButton_select_mode_image));
            textView.setText(typedArrayObtainStyledAttributes.getString(r.SelectModeButton_select_mode_title));
            textView2.setText(typedArrayObtainStyledAttributes.getString(r.SelectModeButton_select_mode_text));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void w(boolean z11) {
        this.f22154b.setTextColor(z11 ? getResources().getColor(u7.f.white) : getResources().getColor(u7.f.gray_matterhorn));
        this.f22155c.setTextColor(z11 ? getResources().getColor(u7.f.white) : getResources().getColor(u7.f.grey));
        setBackground(z11 ? getResources().getDrawable(u7.h.app_icon_rounded_corner_background) : getResources().getDrawable(u7.h.app_icon_rounded_corner_white_background));
    }
}
