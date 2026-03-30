package com.tplink.hellotp.features.onboarding.template;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ButtonWithProgress extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f19737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CircularProgressView f19738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19739c;

    public ButtonWithProgress(@NonNull Context context) {
        super(context);
    }

    public boolean a() {
        return this.f19739c;
    }

    public void b() {
        c(false);
    }

    public void c(boolean z11) {
        if (this.f19739c && z11) {
            return;
        }
        this.f19739c = z11;
        this.f19737a.setVisibility(z11 ? 4 : 0);
        this.f19738b.setVisibility(z11 ? 0 : 4);
        setClickable(!z11);
    }

    public void d(boolean z11) {
        if (this.f19739c && z11) {
            return;
        }
        this.f19739c = z11;
        this.f19737a.setVisibility(z11 ? 4 : 0);
        this.f19738b.setVisibility(z11 ? 0 : 4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f19737a = (TextView) findViewById(i.button_primary);
        this.f19738b = (CircularProgressView) findViewById(i.progress_indicator);
    }

    public void setButtonText(String str) {
        TextView textView = this.f19737a;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f19737a.setEnabled(z11);
    }

    public ButtonWithProgress(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ButtonWithProgress(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
    }
}
