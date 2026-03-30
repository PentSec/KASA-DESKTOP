package com.tplink.iot.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class DiffuseCircleView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f62496a;

    public DiffuseCircleView(Context context) {
        super(context);
        this.f62496a = getResources().getColor(R.color.white);
    }

    public DiffuseCircleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62496a = getResources().getColor(R.color.white);
    }

    public DiffuseCircleView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62496a = getResources().getColor(R.color.white);
        context.obtainStyledAttributes(attributeSet, oo.b.DiffuseCircleView, i11, 0);
    }
}
