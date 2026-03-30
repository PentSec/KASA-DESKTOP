package com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.gentleoffcircularpicker;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.hellotp.ui.circularseekbar.CircularSeekBar;
import java.util.concurrent.TimeUnit;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class GentleOffCircularPicker extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CircularSeekBar f17304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f17305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f17306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    CircularSeekBar.a f17308e;

    public GentleOffCircularPicker(Context context) {
        super(context);
        this.f17308e = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(float f11) {
        B((int) f11);
        this.f17304a.setProgress(com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.gentleoffcircularpicker.a.c(r2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(int i11) {
        int iD = com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.gentleoffcircularpicker.a.d(i11);
        String str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(iD / 60));
        String str2 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(iD % 60));
        this.f17305b.setText(str);
        this.f17306c.setText(str2);
        this.f17307d = iD;
    }

    private void E(int i11) {
        int iA = com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.gentleoffcircularpicker.a.a(i11);
        this.f17304a.setProgress(iA);
        B(iA);
    }

    public int getPickerTimeInMillSecs() {
        return (int) TimeUnit.MILLISECONDS.convert(this.f17307d, TimeUnit.SECONDS);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        CircularSeekBar circularSeekBar = (CircularSeekBar) findViewById(i.circular_seek_bar);
        this.f17304a = circularSeekBar;
        circularSeekBar.setMax(100.0f);
        this.f17304a.setOnSeekBarChangeListener(this.f17308e);
        this.f17305b = (TextView) findViewById(i.picker_time_min);
        this.f17306c = (TextView) findViewById(i.picker_time_sec);
        setGentleOffTime(60);
    }

    public void setGentleOffTime(int i11) {
        int iConvert = (int) TimeUnit.SECONDS.convert(i11, TimeUnit.MILLISECONDS);
        if (iConvert < 60) {
            iConvert = 60;
        }
        if (iConvert > 600) {
            iConvert = 600;
        }
        E(iConvert);
    }

    public GentleOffCircularPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17308e = new a();
    }

    public GentleOffCircularPicker(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17308e = new a();
    }

    class a implements CircularSeekBar.a {
        a() {
        }

        @Override // com.tplink.hellotp.ui.circularseekbar.CircularSeekBar.a
        public void b(CircularSeekBar circularSeekBar) {
            GentleOffCircularPicker.this.A(circularSeekBar.getProgress());
        }

        @Override // com.tplink.hellotp.ui.circularseekbar.CircularSeekBar.a
        public void c(CircularSeekBar circularSeekBar, float f11, boolean z11) {
            if (z11) {
                GentleOffCircularPicker.this.B((int) f11);
            }
        }

        @Override // com.tplink.hellotp.ui.circularseekbar.CircularSeekBar.a
        public void a(CircularSeekBar circularSeekBar) {
        }
    }
}
