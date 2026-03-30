package com.tplink.hellotp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes3.dex */
public class CheckableContainerLayout extends ConstraintLayout implements Checkable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Checkable f21973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CheckableImageView f21974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f21975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i f21976d;

    public CheckableContainerLayout(Context context) {
        super(context);
    }

    private View A(ViewGroup viewGroup) {
        View viewA = null;
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt instanceof Checkable) {
                return childAt;
            }
            if ((childAt instanceof ViewGroup) && (viewA = A((ViewGroup) childAt)) != null) {
                return viewA;
            }
        }
        return viewA;
    }

    @Nullable
    private View y() {
        int i11 = u7.i.checkable;
        this.f21974b = (CheckableImageView) findViewById(i11);
        View viewFindViewById = findViewById(i11);
        return (viewFindViewById == null || !(viewFindViewById instanceof Checkable)) ? A(this) : viewFindViewById;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        Checkable checkable = this.f21973a;
        return checkable != null && checkable.isChecked();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f21973a = (Checkable) y();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z11) {
        i iVar;
        Checkable checkable = this.f21973a;
        if (checkable != null) {
            if (checkable.isChecked() != z11 && (iVar = this.f21976d) != null) {
                iVar.v9(this, z11);
            }
            this.f21973a.setChecked(z11);
        }
    }

    public void setOnCheckedChangeListener(i iVar) {
        if (iVar != null) {
            this.f21975c = iVar;
        }
        this.f21976d = iVar;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        Checkable checkable = this.f21973a;
        setChecked(!(checkable != null && checkable.isChecked()));
    }

    public void w(boolean z11) {
        setEnabled(z11);
        setClickable(z11);
        if (z11) {
            this.f21974b.setImageResource(u7.h.radio_button_teal);
        } else {
            this.f21974b.setImageResource(u7.h.radio_button_disable);
        }
    }

    public CheckableContainerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CheckableContainerLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
