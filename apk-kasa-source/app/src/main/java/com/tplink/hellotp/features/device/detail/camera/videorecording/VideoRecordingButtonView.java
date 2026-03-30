package com.tplink.hellotp.features.device.detail.camera.videorecording;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.TimeDonutProgress;
import com.tplink.hellotp.util.a0;
import u7.f;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class VideoRecordingButtonView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CheckableImageView f13324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TimeDonutProgress f13325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CircularProgressView f13326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f13327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f13328e;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VideoRecordingButtonView.this.f13327d == null || VideoRecordingButtonView.this.f13326c.getVisibility() == 0) {
                return;
            }
            VideoRecordingButtonView.this.f13327d.onClick(view);
        }
    }

    public VideoRecordingButtonView(Context context) {
        super(context);
        this.f13328e = new a();
    }

    private void B() {
        this.f13326c.setColor(ContextCompat.getColor(getContext(), a0.k(getContext()) ? f.button_camera_recording_progress_portrait : f.button_camera_recording_progress_landscape));
    }

    public boolean A() {
        return this.f13324a.isChecked();
    }

    public void P5(boolean z11) {
        this.f13326c.setVisibility(z11 ? 0 : 4);
        this.f13324a.setEnabled(!z11);
        this.f13324a.setProgress(z11);
        B();
    }

    public long getMaxDuration() {
        return this.f13325b.getMaxDuration();
    }

    public long getTimeLeft() {
        return this.f13325b.getTimeProgress();
    }

    public void m5(boolean z11) {
        this.f13324a.setChecked(z11);
        if (!z11) {
            this.f13325b.k();
        }
        this.f13325b.setVisibility(z11 ? 0 : 4);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f13324a = (CheckableImageView) findViewById(i.btn_recording);
        this.f13326c = (CircularProgressView) findViewById(i.recording_progress_view);
        this.f13325b = (TimeDonutProgress) findViewById(i.progress_recording_time);
        this.f13324a.setOnClickListener(this.f13328e);
        this.f13324a.setShouldChangeStateImmediatelyOnClick(false);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        CheckableImageView checkableImageView = this.f13324a;
        if (checkableImageView == null) {
            return;
        }
        checkableImageView.setEnabled(z11);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f13327d = onClickListener;
    }

    public void setRecordingDuration(long j11) {
        this.f13325b.setMaxDuration(j11);
    }

    public void setTimeProgress(long j11) {
        this.f13325b.setTimeProgress(j11);
    }

    public void setTimeProgressListener(Animator.AnimatorListener animatorListener) {
        this.f13325b.setTimeProgressListener(animatorListener);
    }

    public VideoRecordingButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13328e = new a();
    }

    public VideoRecordingButtonView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13328e = new a();
    }
}
