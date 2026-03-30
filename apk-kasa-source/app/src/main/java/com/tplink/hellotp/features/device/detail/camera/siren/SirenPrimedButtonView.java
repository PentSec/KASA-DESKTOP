package com.tplink.hellotp.features.device.detail.camera.siren;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.ui.CheckableImageParentView;
import com.tplink.hellotp.ui.TimeDonutProgress;
import u7.f;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SirenPrimedButtonView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CheckableImageParentView f13307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TimeDonutProgress f13308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CircularProgressView f13309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f13310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f13311e;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SirenPrimedButtonView.this.f13310d == null || SirenPrimedButtonView.this.f13309c.getVisibility() == 0) {
                return;
            }
            SirenPrimedButtonView.this.f13310d.onClick(view);
        }
    }

    public SirenPrimedButtonView(Context context) {
        super(context);
        this.f13311e = new a();
    }

    private void setProgressColor(boolean z11) {
        this.f13309c.setColor(ContextCompat.getColor(getContext(), z11 ? f.button_camera_siren_progress_on : f.button_camera_siren_progress));
    }

    public boolean A() {
        return this.f13307a.isChecked();
    }

    public boolean B() {
        return !this.f13307a.isChecked();
    }

    public void E(boolean z11) {
        this.f13309c.setVisibility(z11 ? 0 : 4);
        this.f13307a.setEnabled(!z11);
        this.f13307a.setProgress(z11);
        setProgressColor(this.f13307a.isChecked());
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        CheckableImageParentView checkableImageParentView = (CheckableImageParentView) findViewById(i.button_siren);
        this.f13307a = checkableImageParentView;
        checkableImageParentView.setShouldChangeStateImmediatelyOnClick(false);
        this.f13309c = (CircularProgressView) findViewById(i.progress_view);
        this.f13308b = (TimeDonutProgress) findViewById(i.progress_siren_time);
        this.f13307a.setOnClickListener(this.f13311e);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        CheckableImageParentView checkableImageParentView = this.f13307a;
        if (checkableImageParentView == null) {
            return;
        }
        checkableImageParentView.setEnabled(z11);
    }

    public void setOn(boolean z11) {
        this.f13307a.setChecked(z11);
        if (!z11) {
            this.f13308b.k();
        }
        this.f13308b.setVisibility(z11 ? 0 : 4);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f13310d = onClickListener;
    }

    public void setSirenDuration(long j11) {
        this.f13308b.setMaxDuration(j11);
    }

    public void setTimeProgress(long j11) {
        this.f13308b.setTimeProgress(j11);
    }

    public void setTimeProgressListener(Animator.AnimatorListener animatorListener) {
        this.f13308b.setTimeProgressListener(animatorListener);
    }

    public SirenPrimedButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13311e = new a();
    }

    public SirenPrimedButtonView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13311e = new a();
    }
}
