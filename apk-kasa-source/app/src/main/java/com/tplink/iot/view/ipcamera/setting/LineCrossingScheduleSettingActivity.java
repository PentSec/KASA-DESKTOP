package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityLineCrossingScheduleSettingBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.LineCrossingScheduleViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.RecordPlanBean;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class LineCrossingScheduleSettingActivity extends AppCompatActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LineCrossingScheduleViewModel f53440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivityLineCrossingScheduleSettingBinding f53441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53442c = 3;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ih() {
        this.f53441b.f28170g.setRecordPlanCustomBeans(null);
    }

    private void initView() {
        this.f53441b.f28170g.setMaxPeriodsNumOneDay(10);
        this.f53441b.f28170g.setEnableLongClick(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh(ArrayList arrayList) {
        this.f53441b.f28170g.setRecordPlanCustomBeans(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(View view) {
        onBackPressed();
    }

    public static void mh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) LineCrossingScheduleSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void nh() {
        this.f53440a.H(false);
        this.f53441b.f28170g.setRecordPlanCustomBeans(this.f53440a.v());
        this.f53441b.f28170g.H(false);
    }

    private void oh() {
        new UniversalDialog.a().r(getString(R.string.schedule_clear_all_notice)).t(getString(R.string.common_cancel)).v(getString(R.string.common_clear_all)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.z6
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f54840a.ih();
            }
        }).m().show(getSupportFragmentManager(), "CLEAR");
    }

    private void ph(boolean z11) {
        if (!z11) {
            ArrayList<RecordPlanBean> allRecordPlanBeans = this.f53441b.f28170g.getAllRecordPlanBeans();
            qb0.a.f("ScheduleSettingActivity", "savePlans" + allRecordPlanBeans.size());
            String strK = this.f53440a.K(allRecordPlanBeans);
            if (!TextUtils.isEmpty(strK)) {
                new UniversalDialog.a().r(getString(R.string.setting_set_schedules_tip, 6) + "\n" + getString(R.string.exceeded_on, strK)).v(getString(R.string.common_ok)).m().show(getSupportFragmentManager(), "Error");
                return;
            }
        }
        this.f53440a.H(z11);
        this.f53441b.f28170g.H(z11);
    }

    private void qh() {
        this.f53441b.f28170g.setAllWeekRecordPlanByType(1);
    }

    private void rh() {
        Toolbar toolbar = this.f53441b.f28175q;
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.c7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f54161a.lh(view);
                }
            });
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f53440a.f60098c.get()) {
            finish();
        } else if (this.f53440a.z()) {
            nh();
        } else {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.edit /* 2131363809 */:
                ph(!this.f53440a.f60102g.get());
                break;
            case R.id.record_custom_clear_all_tv /* 2131367410 */:
                oh();
                break;
            case R.id.record_custom_select_all_tv /* 2131367411 */:
                qh();
                break;
            case R.id.right_btn /* 2131367592 */:
                ph(!this.f53440a.f60102g.get());
                break;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f53442c = getIntent().getIntExtra("detection_home_mode", 3);
        this.f53441b = (ActivityLineCrossingScheduleSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_line_crossing_schedule_setting);
        LineCrossingScheduleViewModel lineCrossingScheduleViewModel = (LineCrossingScheduleViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(LineCrossingScheduleViewModel.class);
        this.f53440a = lineCrossingScheduleViewModel;
        this.f53441b.e(lineCrossingScheduleViewModel);
        this.f53441b.d(this);
        rh();
        initView();
        this.f53440a.w().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.a7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53804a.jh((ArrayList) obj);
            }
        });
        this.f53440a.y(this.f53442c);
        this.f53440a.F();
        g80.i.d(this.f53440a.f60104k, this, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.b7
            @Override // h80.b
            public final void a(Object obj) {
                this.f54098a.kh((String) obj);
            }
        });
    }
}
