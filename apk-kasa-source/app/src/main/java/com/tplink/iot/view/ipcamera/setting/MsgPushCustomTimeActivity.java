package com.tplink.iot.view.ipcamera.setting;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.PointerIconCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.TimeScrollPickerDialog;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;

/* JADX INFO: loaded from: classes5.dex */
public class MsgPushCustomTimeActivity extends BaseActivity implements View.OnClickListener, TimeScrollPickerDialog.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f53524i;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f53527p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f53528q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f53529r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f53530s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private WeekdayPickerView f53531v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f53517a = "tag_start_time";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f53518b = "tag_end_time";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53519c = 540;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53520d = PointerIconCompat.TYPE_GRAB;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53521e = BR.liveTagVisible;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f53522f = 540;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f53523g = PointerIconCompat.TYPE_GRAB;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f53525k = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f53526o = false;

    private boolean fh() {
        return (this.f53519c == this.f53522f && this.f53520d == this.f53523g && this.f53521e == this.f53524i) ? false : true;
    }

    private void gh() {
        this.f53527p = (TextView) findViewById(R.id.start_time);
        this.f53528q = (TextView) findViewById(R.id.end_time);
        this.f53529r = (TextView) findViewById(R.id.item_schedule_next_day_tv);
        this.f53530s = (TextView) findViewById(R.id.divider1);
        this.f53531v = (WeekdayPickerView) findViewById(R.id.weekday_picker_view);
        this.f53527p.setOnClickListener(this);
        this.f53528q.setOnClickListener(this);
        this.f53529r.setOnClickListener(this);
        findViewById(R.id.save_btn).setOnClickListener(this);
        this.f53531v.setWeekDay(this.f53524i);
        this.f53529r.setVisibility(this.f53522f >= this.f53523g ? 0 : 4);
        if (this.f53525k) {
            this.f53530s.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hh() {
        finish();
    }

    private void initData() {
        Intent intent = getIntent();
        if (intent != null) {
            int intExtra = intent.getIntExtra("startTime", 540);
            this.f53522f = intExtra;
            this.f53519c = intExtra;
            int intExtra2 = intent.getIntExtra("endTime", PointerIconCompat.TYPE_GRAB);
            this.f53523g = intExtra2;
            this.f53520d = intExtra2;
            int intExtra3 = intent.getIntExtra("weekday", BR.liveTagVisible);
            this.f53524i = intExtra3;
            this.f53521e = intExtra3;
            this.f53525k = intent.getBooleanExtra("hideDivider", false);
            this.f53526o = intent.getBooleanExtra("enableStartTimeEqualEndTime", false);
        }
    }

    private void m() {
        if (fh()) {
            new UniversalDialog.a().r(getString(R.string.camera_alarm_leave_message)).v(getString(R.string.camera_alarm_stay)).t(getString(R.string.camera_alarm_leave)).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.setting.n8
                @Override // com.tplink.iot.widget.UniversalDialog.c
                public final void a() {
                    this.f54487a.hh();
                }
            }).m().show(getSupportFragmentManager(), "");
        } else {
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.end_time /* 2131363878 */:
            case R.id.item_schedule_next_day_tv /* 2131364831 */:
                com.tplink.libbaseui.base.utils.x.b(getSupportFragmentManager(), this.f53523g, true, true, this.f53522f, this.f53526o, this, "tag_end_time");
                break;
            case R.id.save_btn /* 2131367825 */:
                if (this.f53522f == this.f53523g && !this.f53526o) {
                    TSnackbar.x(this, R.string.Mode_edit_time_pick_equal, -1).O();
                } else if (this.f53531v.getWeekDay() != 0) {
                    Intent intent = new Intent();
                    intent.putExtra("startTime", this.f53522f);
                    intent.putExtra("endTime", this.f53523g);
                    intent.putExtra("weekday", this.f53531v.getWeekDay());
                    setResult(-1, intent);
                    finish();
                } else {
                    TSnackbar.x(this, R.string.Mode_edit_week_day_tip, -1).O();
                }
                break;
            case R.id.start_time /* 2131368248 */:
                com.tplink.libbaseui.base.utils.x.b(getSupportFragmentManager(), this.f53522f, true, false, this.f53523g, this.f53526o, this, "tag_start_time");
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_msg_push_custom_time);
        setToolbarTitle(R.string.custom_time);
        initData();
        gh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (16908332 != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        m();
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f53527p.setText(com.tplink.libbaseui.base.utils.y.a(this, this.f53522f));
        this.f53528q.setText(com.tplink.libbaseui.base.utils.y.a(this, this.f53523g));
    }

    @Override // com.tplink.libbaseui.base.widget.TimeScrollPickerDialog.a
    public void x7(TimeScrollPickerDialog timeScrollPickerDialog, int i11) {
        if ("tag_start_time".equals(timeScrollPickerDialog.getTag())) {
            this.f53522f = i11;
            this.f53527p.setText(com.tplink.libbaseui.base.utils.y.a(this, i11));
        } else if ("tag_end_time".equals(timeScrollPickerDialog.getTag())) {
            this.f53523g = i11;
            this.f53528q.setText(com.tplink.libbaseui.base.utils.y.a(this, i11));
        }
        this.f53529r.setVisibility(this.f53522f >= this.f53523g ? 0 : 4);
    }
}
