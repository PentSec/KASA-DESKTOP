package com.tplink.iot.view.iotplug.settings.led;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.x;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libbaseui.base.widget.TimeOffsetPickerDialog;

/* JADX INFO: loaded from: classes5.dex */
public class LedOffsetSettingActivity extends BaseActivity implements View.OnClickListener, TimeOffsetPickerDialog.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ItemSettingLayout f51661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ItemSettingLayout f51662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f51663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f51664d;

    public static void eh(Activity activity, int i11, int i12) {
        Intent intent = new Intent(activity, (Class<?>) LedOffsetSettingActivity.class);
        intent.putExtra("tag_sunset_offset", i11);
        intent.putExtra("tag_sunrise_offset", i12);
        activity.startActivityForResult(intent, 101);
    }

    @Override // com.tplink.libbaseui.base.widget.TimeOffsetPickerDialog.a
    public void I5(TimeOffsetPickerDialog timeOffsetPickerDialog, int i11) {
        if ("tag_sunset_offset".equals(timeOffsetPickerDialog.getTag())) {
            this.f51663c = i11;
            this.f51661a.setItemInfo(y.q(this, i11));
        }
        if ("tag_sunrise_offset".equals(timeOffsetPickerDialog.getTag())) {
            this.f51664d = i11;
            this.f51662b.setItemInfo(y.q(this, i11));
        }
    }

    @Override // android.app.Activity
    public void finish() {
        Intent intent = new Intent(this, (Class<?>) LedScheduleActivity.class);
        intent.putExtra("tag_sunset_offset", this.f51663c);
        intent.putExtra("tag_sunrise_offset", this.f51664d);
        setResult(101, intent);
        super.finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.item_sunrise_offset) {
            x.c(getSupportFragmentManager(), this.f51664d, this, "tag_sunrise_offset");
        } else {
            if (id2 != R.id.item_sunset_offset) {
                return;
            }
            x.c(getSupportFragmentManager(), this.f51663c, this, "tag_sunset_offset");
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_led_offset_setting);
        setToolbarTitle(getString(R.string.led_offset_settings));
        if (getIntent() != null) {
            this.f51663c = getIntent().getIntExtra("tag_sunset_offset", 0);
            this.f51664d = getIntent().getIntExtra("tag_sunrise_offset", 0);
        }
        this.f51661a = (ItemSettingLayout) findViewById(R.id.item_sunset_offset);
        this.f51662b = (ItemSettingLayout) findViewById(R.id.item_sunrise_offset);
        this.f51661a.setOnClickListener(this);
        this.f51662b.setOnClickListener(this);
        this.f51661a.setItemInfo(y.q(this, this.f51663c));
        this.f51662b.setItemInfo(y.q(this, this.f51664d));
    }
}
