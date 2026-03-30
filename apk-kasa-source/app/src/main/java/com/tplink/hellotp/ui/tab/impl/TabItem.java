package com.tplink.hellotp.ui.tab.impl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes3.dex */
public final class TabItem extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CharSequence f22919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Drawable f22920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f22921c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, R.styleable.TabItem);
        this.f22919a = tintTypedArrayObtainStyledAttributes.getText(R.styleable.TabItem_android_text);
        this.f22920b = tintTypedArrayObtainStyledAttributes.getDrawable(R.styleable.TabItem_android_icon);
        this.f22921c = tintTypedArrayObtainStyledAttributes.getResourceId(R.styleable.TabItem_android_layout, 0);
        tintTypedArrayObtainStyledAttributes.recycle();
    }
}
