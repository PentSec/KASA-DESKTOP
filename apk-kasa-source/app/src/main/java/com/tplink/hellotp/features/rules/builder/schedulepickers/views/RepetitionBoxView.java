package com.tplink.hellotp.features.rules.builder.schedulepickers.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.hellotp.features.rules.builder.schedulepickers.model.RepeatInfo;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class RepetitionBoxView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ConstraintLayout f20399a;

    public RepetitionBoxView(Context context) {
        super(context);
    }

    private boolean a(View view) {
        return (view instanceof CheckBox) && ((CheckBox) view).isChecked();
    }

    private void b(View view, boolean z11) {
        if (view instanceof CheckBox) {
            ((CheckBox) view).setChecked(z11);
        }
    }

    public void c(RepeatInfo repeatInfo) {
        for (int i11 = 0; i11 < this.f20399a.getChildCount(); i11++) {
            b(this.f20399a.getChildAt(i11), repeatInfo.getSingleDayRepeatInfo(i11));
        }
    }

    public RepeatInfo getRepeatInfo() {
        RepeatInfo repeatInfo = new RepeatInfo();
        for (int i11 = 0; i11 < this.f20399a.getChildCount(); i11++) {
            repeatInfo.setSingleDayRepeatInfo(i11, a(this.f20399a.getChildAt(i11)));
        }
        return repeatInfo;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20399a = (ConstraintLayout) findViewById(i.repetition_box);
    }

    public RepetitionBoxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RepetitionBoxView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
