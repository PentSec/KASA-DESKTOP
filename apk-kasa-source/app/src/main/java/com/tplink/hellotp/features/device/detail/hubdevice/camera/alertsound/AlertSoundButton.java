package com.tplink.hellotp.features.device.detail.hubdevice.camera.alertsound;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ao.a;
import ao.b;
import com.tplink.hellotp.ui.PulsingView;
import com.tplink.hellotp.ui.TimeDonutProgress;
import com.tplink.hellotp.ui.swipebutton.AppSwipeButton;
import com.tplinkra.common.utils.Utils;
import java.util.concurrent.TimeUnit;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AlertSoundButton extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TimeDonutProgress f13841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f13842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AppSwipeButton f13843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PulsingView f13844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f13845e;

    public AlertSoundButton(Context context) {
        super(context);
    }

    private void A(boolean z11) {
        this.f13845e.setVisibility(z11 ? 0 : 4);
    }

    private void setAlertSoundProgressView(AlertSoundState alertSoundState) {
        this.f13841a.setVisibility(alertSoundState.g() ? 0 : 4);
        if (!alertSoundState.g()) {
            this.f13841a.k();
            return;
        }
        long J = Utils.J(alertSoundState.d(), 30);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f13841a.setMaxDuration(timeUnit.toMillis(J));
        this.f13841a.setTimeProgress(timeUnit.toMillis(Utils.J(alertSoundState.f(), 30)));
    }

    private void y(boolean z11) {
        this.f13844d.setVisibility(z11 ? 0 : 4);
        this.f13844d.g(z11);
    }

    public void B(boolean z11) {
        if (z11) {
            this.f13843c.S(true);
        } else {
            if (this.f13843c.I()) {
                return;
            }
            this.f13843c.S(false);
        }
    }

    public void B0(boolean z11) {
        this.f13842b.setVisibility(z11 ? 0 : 4);
    }

    public void Cc(AlertSoundState alertSoundState) {
        B(alertSoundState.g());
        setAlertSoundProgressView(alertSoundState);
        y(alertSoundState.g());
        A(alertSoundState.g());
        if (alertSoundState.g()) {
            setActivated(true);
        }
    }

    public void E(boolean z11) {
        if (this.f13843c.I()) {
            this.f13843c.T(z11, true, true);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f13844d = (PulsingView) findViewById(i.view_alert_sound_pulse);
        this.f13843c = (AppSwipeButton) findViewById(i.button_swipe);
        this.f13841a = (TimeDonutProgress) findViewById(i.progress_alert_sound);
        this.f13845e = (TextView) findViewById(i.text_button_section_title);
        this.f13842b = findViewById(i.progress_view);
    }

    public void setOnStateChangeListener(a aVar) {
        this.f13843c.setOnStateChangeListener(aVar);
    }

    public void setOnSwipeActiveListener(b bVar) {
        this.f13843c.setOnSwipeActiveListener(bVar);
    }

    public void setTimeProgressListener(Animator.AnimatorListener animatorListener) {
        this.f13841a.setTimeProgressListener(animatorListener);
    }

    public void w(View.OnTouchListener onTouchListener) {
        this.f13843c.u(onTouchListener);
    }

    public AlertSoundButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AlertSoundButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
