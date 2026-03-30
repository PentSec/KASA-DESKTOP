package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplinkra.iot.devices.camera.Sensitivity;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CameraSensitivityChoiceView extends LinearLayout implements TPBubbleSeekBar.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ListItemViewWithCheckBox f16702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListItemViewWithCheckBox f16703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ListItemViewWithCheckBox f16704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f16705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPBubbleSeekBar f16706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Resources f16707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Sensitivity f16708g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f16709i;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == i.low_sensitivity) {
                CameraSensitivityChoiceView.this.g();
            } else if (view.getId() == i.medium_sensitivity) {
                CameraSensitivityChoiceView.this.h();
            } else if (view.getId() == i.high_sensitivity) {
                CameraSensitivityChoiceView.this.e();
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16711a;

        static {
            int[] iArr = new int[Sensitivity.values().length];
            f16711a = iArr;
            try {
                iArr[Sensitivity.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16711a[Sensitivity.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16711a[Sensitivity.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public CameraSensitivityChoiceView(Context context) {
        super(context);
        this.f16709i = new a();
    }

    private void d() {
        this.f16704c.setItemTitle(this.f16707f.getString(p.kc_camera_sensitivity_more_sensitive));
        this.f16704c.setItemText(this.f16707f.getString(p.kc_camera_sensitivity_more_sensitive_description));
        this.f16703b.setItemTitle(this.f16707f.getString(p.kc_camera_sensitivity_normal));
        this.f16702a.setItemTitle(this.f16707f.getString(p.kc_camera_sensitivity_less_sensitive));
        this.f16702a.setItemText(this.f16707f.getString(p.kc_camera_sensitivity_less_sensitive_description));
        this.f16702a.setOnClickListener(this.f16709i);
        this.f16703b.setOnClickListener(this.f16709i);
        this.f16704c.setOnClickListener(this.f16709i);
        TPBubbleSeekBar tPBubbleSeekBar = this.f16706e;
        if (tPBubbleSeekBar != null) {
            tPBubbleSeekBar.setOnProgressChangedListener(this);
        }
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f16702a.setChecked(false);
        this.f16703b.setChecked(false);
        this.f16704c.setChecked(true);
        TPBubbleSeekBar tPBubbleSeekBar = this.f16706e;
        if (tPBubbleSeekBar != null) {
            tPBubbleSeekBar.setProgress(3.0f);
        }
        this.f16708g = Sensitivity.HIGH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.f16702a.setChecked(true);
        this.f16703b.setChecked(false);
        this.f16704c.setChecked(false);
        TPBubbleSeekBar tPBubbleSeekBar = this.f16706e;
        if (tPBubbleSeekBar != null) {
            tPBubbleSeekBar.setProgress(1.0f);
        }
        this.f16708g = Sensitivity.LOW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.f16702a.setChecked(false);
        this.f16703b.setChecked(true);
        this.f16704c.setChecked(false);
        TPBubbleSeekBar tPBubbleSeekBar = this.f16706e;
        if (tPBubbleSeekBar != null) {
            tPBubbleSeekBar.setProgress(2.0f);
        }
        this.f16708g = Sensitivity.MEDIUM;
    }

    public Sensitivity getSensitivityMode() {
        return this.f16708g;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        this.f16702a = (ListItemViewWithCheckBox) findViewById(i.low_sensitivity);
        this.f16703b = (ListItemViewWithCheckBox) findViewById(i.medium_sensitivity);
        this.f16704c = (ListItemViewWithCheckBox) findViewById(i.high_sensitivity);
        this.f16706e = (TPBubbleSeekBar) findViewById(i.sound_sensitivity_level_seekbar);
        this.f16705d = findViewById(i.sound_sensitivity_level_seekbar_container);
        this.f16707f = getResources();
        d();
    }

    public void setSensitivityMode(Sensitivity sensitivity) {
        if (sensitivity == null) {
            h();
            return;
        }
        int i11 = b.f16711a[sensitivity.ordinal()];
        if (i11 == 1) {
            g();
        } else if (i11 == 2) {
            h();
        } else {
            if (i11 != 3) {
                return;
            }
            e();
        }
    }

    public void setToSeekBarMode(boolean z11) {
        this.f16702a.setVisibility(z11 ? 8 : 0);
        this.f16703b.setVisibility(z11 ? 8 : 0);
        this.f16704c.setVisibility(z11 ? 8 : 0);
        View view = this.f16705d;
        if (view != null) {
            view.setVisibility(z11 ? 0 : 8);
        }
    }

    @Override // com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar.k
    public void x(TPBubbleSeekBar tPBubbleSeekBar, int i11, float f11) {
        if (i11 == 1) {
            this.f16708g = Sensitivity.LOW;
        } else if (i11 == 2) {
            this.f16708g = Sensitivity.MEDIUM;
        } else {
            if (i11 != 3) {
                return;
            }
            this.f16708g = Sensitivity.HIGH;
        }
    }

    public CameraSensitivityChoiceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16709i = new a();
    }

    public CameraSensitivityChoiceView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16709i = new a();
    }

    @Override // com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar.k
    public void B(TPBubbleSeekBar tPBubbleSeekBar, int i11, float f11, boolean z11) {
    }

    @Override // com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar.k
    public void f(TPBubbleSeekBar tPBubbleSeekBar, int i11, float f11, boolean z11) {
    }
}
