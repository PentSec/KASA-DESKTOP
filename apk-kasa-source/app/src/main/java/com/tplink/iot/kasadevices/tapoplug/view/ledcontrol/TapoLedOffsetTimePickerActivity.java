package com.tplink.iot.kasadevices.tapoplug.view.ledcontrol;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.databinding.DataBindingUtil;
import com.tplink.iot.databinding.ActivityLedOffsetTimeKasaUiBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.InnerTimeOffsetPicker;
import com.tplink.libbaseui.base.widget.InnerTimePicker;

/* JADX INFO: loaded from: classes4.dex */
public class TapoLedOffsetTimePickerActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityLedOffsetTimeKasaUiBinding f45022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f45023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f45026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InnerTimePicker.a f45027f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InnerTimeOffsetPicker.a f45028g = new b();

    class b implements InnerTimeOffsetPicker.a {
        b() {
        }

        @Override // com.tplink.libbaseui.base.widget.InnerTimeOffsetPicker.a
        public void a() {
            int timeOffset = TapoLedOffsetTimePickerActivity.this.f45022a.f27985c.getTimeOffset();
            TextView textView = TapoLedOffsetTimePickerActivity.this.f45022a.f27983a;
            TapoLedOffsetTimePickerActivity tapoLedOffsetTimePickerActivity = TapoLedOffsetTimePickerActivity.this;
            textView.setText(timeOffset == 0 ? tapoLedOffsetTimePickerActivity.getString(R.string.no_offset) : y.t(tapoLedOffsetTimePickerActivity.getApplicationContext(), timeOffset));
            if (TapoLedOffsetTimePickerActivity.this.f45026e) {
                TapoLedOffsetTimePickerActivity.this.f45024c = timeOffset;
            } else {
                TapoLedOffsetTimePickerActivity.this.f45025d = timeOffset;
            }
        }
    }

    public static void ih(Activity activity, boolean z11, String str, int i11, int i12) {
        Intent intent = new Intent(activity, (Class<?>) TapoLedOffsetTimePickerActivity.class);
        intent.putExtra("tag_start", z11);
        intent.putExtra("tag_night_mode", str);
        intent.putExtra("tag_start_time", i11);
        intent.putExtra("tag_end_time", i12);
        activity.startActivityForResult(intent, 101);
    }

    private void initData() {
        if (getIntent() == null) {
            return;
        }
        this.f45023b = getIntent().getStringExtra("tag_night_mode");
        this.f45026e = getIntent().getBooleanExtra("tag_start", false);
        this.f45024c = getIntent().getIntExtra("tag_start_time", 0);
        this.f45025d = getIntent().getIntExtra("tag_end_time", 0);
    }

    private void initView() {
        setToolbarTitle(getString(this.f45026e ? R.string.common_start_time : R.string.common_end_time));
        this.f45022a.f27985c.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.f45022a.f27986d.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.f45022a.f27986d.setOnTimePickerChangeListener(this.f45027f);
        this.f45022a.f27985c.setOnTimePickerChangeListener(this.f45028g);
        if (TextUtils.equals(this.f45023b, "custom")) {
            this.f45022a.f27984b.setText(getString(R.string.custom_time));
            this.f45022a.f27986d.setVisibility(0);
            this.f45022a.f27986d.setMinuteOfDay(this.f45026e ? this.f45024c : this.f45025d);
            this.f45022a.f27985c.setVisibility(4);
            this.f45022a.f27983a.setText(y.a(this, this.f45026e ? this.f45024c : this.f45025d));
            return;
        }
        if (TextUtils.equals(this.f45023b, "sunrise_sunset")) {
            this.f45022a.f27984b.setText(getString(this.f45026e ? R.string.sunset : R.string.sunrise));
            this.f45022a.f27986d.setVisibility(4);
            this.f45022a.f27985c.setVisibility(0);
            this.f45022a.f27985c.setOffsetTime(this.f45026e ? this.f45024c : this.f45025d, false, -1);
            int i11 = this.f45026e ? this.f45024c : this.f45025d;
            this.f45022a.f27983a.setText(i11 == 0 ? getString(R.string.no_offset) : y.t(this, i11));
        }
    }

    @Override // android.app.Activity
    public void finish() {
        Intent intent = new Intent(this, (Class<?>) TapoLedScheduleKasaUiActivity.class);
        intent.putExtra("tag_start_time", this.f45024c);
        intent.putExtra("tag_end_time", this.f45025d);
        intent.putExtra("tag_start", this.f45026e);
        intent.putExtra("tag_night_mode", this.f45023b);
        setResult(101, intent);
        super.finish();
    }

    public void initDataBinding() {
        ActivityLedOffsetTimeKasaUiBinding activityLedOffsetTimeKasaUiBinding = (ActivityLedOffsetTimeKasaUiBinding) DataBindingUtil.setContentView(this, R.layout.activity_led_offset_time_kasa_ui);
        this.f45022a = activityLedOffsetTimeKasaUiBinding;
        activityLedOffsetTimeKasaUiBinding.setLifecycleOwner(this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initDataBinding();
        initView();
    }

    class a implements InnerTimePicker.a {
        a() {
        }

        @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
        public void x3() {
            int minutesOfDay = TapoLedOffsetTimePickerActivity.this.f45022a.f27986d.getMinutesOfDay();
            TapoLedOffsetTimePickerActivity.this.f45022a.f27983a.setText(y.a(TapoLedOffsetTimePickerActivity.this.getApplicationContext(), minutesOfDay));
            if (TapoLedOffsetTimePickerActivity.this.f45026e) {
                TapoLedOffsetTimePickerActivity.this.f45024c = minutesOfDay;
            } else {
                TapoLedOffsetTimePickerActivity.this.f45025d = minutesOfDay;
            }
        }

        @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
        public void R1() {
        }
    }
}
