package com.tplink.hellotp.features.activitycenterold.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class FloatingFilterView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f12096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f12097b;

    public FloatingFilterView(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f12096a = findViewById(i.close_button);
        this.f12097b = (TextView) findViewById(i.filter_count_view);
    }

    public void setCloseButtonClickListener(View.OnClickListener onClickListener) {
        this.f12096a.setOnClickListener(onClickListener);
    }

    public void setFilterCount(String str) {
        this.f12097b.setText(str);
    }

    public FloatingFilterView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FloatingFilterView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
    }
}
