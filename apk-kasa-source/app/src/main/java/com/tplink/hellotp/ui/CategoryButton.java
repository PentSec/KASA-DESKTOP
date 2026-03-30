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
public class CategoryButton extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AppSVGImageView f21968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f21969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f21970c;

    public CategoryButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View.inflate(context, u7.j.widget_category_button, this);
        this.f21970c = context;
        this.f21968a = (AppSVGImageView) findViewById(u7.i.iv_category_button);
        this.f21969b = (TextView) findViewById(u7.i.tv_category_button_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.CategoryButton);
        try {
            setTitleText(typedArrayObtainStyledAttributes.getString(r.CategoryButton_title_text));
            setImageView(typedArrayObtainStyledAttributes.getString(r.CategoryButton_title_image));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setImageView(String str) {
        this.f21968a.setImageAsset(str);
    }

    public void setTitleText(CharSequence charSequence) {
        this.f21969b.setText(charSequence);
    }
}
