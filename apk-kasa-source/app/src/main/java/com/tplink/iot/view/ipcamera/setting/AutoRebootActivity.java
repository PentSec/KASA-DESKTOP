package com.tplink.iot.view.ipcamera.setting;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityAutoRebootBinding;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.AutoRebootSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.RebootInfoCache;

/* JADX INFO: loaded from: classes5.dex */
public class AutoRebootActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f53278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AutoRebootSettingViewModel f53279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityAutoRebootBinding f53280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MenuItem f53281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53282e = 180;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f53283f = false;

    class a implements Observer<RebootInfoCache> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(RebootInfoCache rebootInfoCache) {
            if (rebootInfoCache != null) {
                AutoRebootActivity autoRebootActivity = AutoRebootActivity.this;
                autoRebootActivity.f53282e = (autoRebootActivity.f53279b.y(rebootInfoCache.getTime()) / 30) * 30;
                boolean z11 = rebootInfoCache.getEnable() == OptionSwitch.ON;
                AutoRebootActivity.this.f53280c.f25654a.setChecked(z11);
                NumberPickerView numberPickerView = AutoRebootActivity.this.f53280c.f25659f;
                AutoRebootActivity autoRebootActivity2 = AutoRebootActivity.this;
                numberPickerView.setValue(autoRebootActivity2.nh(autoRebootActivity2.f53282e));
                TextView textView = AutoRebootActivity.this.f53280c.f25658e;
                String[] strArr = AutoRebootActivity.this.f53278a;
                AutoRebootActivity autoRebootActivity3 = AutoRebootActivity.this;
                textView.setText(strArr[autoRebootActivity3.nh(autoRebootActivity3.f53282e)]);
                AutoRebootActivity.this.f53280c.f25656c.setVisibility(z11 ? 0 : 8);
            }
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (num != null) {
                if (num.intValue() == 0) {
                    AutoRebootActivity.this.finish();
                } else if (num.intValue() == -1) {
                    AutoRebootActivity autoRebootActivity = AutoRebootActivity.this;
                    com.tplink.libbaseui.base.utils.f0.C(autoRebootActivity, autoRebootActivity.getString(R.string.common_operation_failed));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int nh(int i11) {
        return (i11 / 30) % 48;
    }

    private void oh() {
        setToolbarTitle(R.string.setting_auto_restart);
        this.f53280c.f25659f.S(this.f53278a);
        this.f53280c.f25659f.setValue(nh(this.f53282e));
        this.f53280c.f25658e.setText(this.f53278a[nh(this.f53282e)]);
        this.f53280c.f25659f.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.view.ipcamera.setting.g1
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView, int i11, int i12) {
                this.f54340a.qh(numberPickerView, i11, i12);
            }
        });
        this.f53280c.f25654a.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.ipcamera.setting.h1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f54353a.rh(compoundButton, z11);
            }
        });
        this.f53280c.f25655b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54411a.sh(view);
            }
        });
    }

    private boolean ph() {
        AutoRebootSettingViewModel autoRebootSettingViewModel = this.f53279b;
        RebootInfoCache rebootInfoCache = autoRebootSettingViewModel.f59837g;
        if (rebootInfoCache == null) {
            return true;
        }
        return (this.f53280c.f25654a.isChecked() == (this.f53279b.f59837g.getEnable() == OptionSwitch.ON) && this.f53282e == (autoRebootSettingViewModel.y(rebootInfoCache.getTime()) / 30) * 30) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(NumberPickerView numberPickerView, int i11, int i12) {
        this.f53282e = i12 * 30;
        ActivityAutoRebootBinding activityAutoRebootBinding = this.f53280c;
        activityAutoRebootBinding.f25658e.setText(activityAutoRebootBinding.f25659f.getContentByCurrValue());
        this.f53281d.setEnabled(ph());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(CompoundButton compoundButton, boolean z11) {
        if (compoundButton.isPressed()) {
            this.f53280c.f25656c.setVisibility(z11 ? 0 : 8);
            this.f53281d.setEnabled(ph());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(View view) {
        this.f53280c.f25659f.setVisibility(this.f53280c.f25659f.getVisibility() == 0 ? 4 : 0);
    }

    public static void th(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) AutoRebootActivity.class);
        intent.putExtra("device_id_md5", str);
        activity.startActivity(intent);
    }

    private void uh() {
        this.f53279b.v().observe(this, new a());
        this.f53279b.w().observe(this, new b());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f53280c = (ActivityAutoRebootBinding) DataBindingUtil.setContentView(this, R.layout.activity_auto_reboot);
        AutoRebootSettingViewModel autoRebootSettingViewModel = (AutoRebootSettingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, getIntent().getStringExtra("device_id_md5"))).get(AutoRebootSettingViewModel.class);
        this.f53279b = autoRebootSettingViewModel;
        this.f53280c.d(autoRebootSettingViewModel);
        boolean zU = com.tplink.libbaseui.base.utils.y.u(this);
        this.f53283f = zU;
        this.f53278a = zU ? com.tplink.libbaseui.base.widget.v.k() : com.tplink.libbaseui.base.widget.v.l();
        oh();
        this.f53279b.G();
        uh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        this.f53281d = menuItemFindItem;
        menuItemFindItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            this.f53279b.J(this.f53280c.f25654a.isChecked(), this.f53282e);
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
