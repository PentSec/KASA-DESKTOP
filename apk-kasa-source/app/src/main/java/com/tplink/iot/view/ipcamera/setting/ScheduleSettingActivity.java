package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RadioGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityScheduleSettingBinding;
import com.tplink.iot.view.ipcamera.setting.DetectionCloseDialog;
import com.tplink.iot.view.ipcamera.setting.detection.DetectionSettingActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.RecordPlanViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.RecordTypeDialogFragment;
import com.tplink.iot.viewmodel.ipcamera.setting.hf;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.model.RecordPlanBean;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ScheduleSettingActivity extends BaseActivity implements RecordTypeDialogFragment.a, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecordPlanViewModel f53643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivityScheduleSettingBinding f53644b;

    class a implements DetectionCloseDialog.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DetectionCloseDialog f53645a;

        a(DetectionCloseDialog detectionCloseDialog) {
            this.f53645a = detectionCloseDialog;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Boolean bool) throws Exception {
            ScheduleSettingActivity.this.f53643a.f60268a.set(false);
            ScheduleSettingActivity.this.finish();
        }

        @Override // com.tplink.iot.view.ipcamera.setting.DetectionCloseDialog.a
        public void a() {
            ScheduleSettingActivity.this.f53643a.f60268a.set(true);
            ScheduleSettingActivity.this.f53643a.v().M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.cb
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f54165a.d((Boolean) obj);
                }
            });
            this.f53645a.dismiss();
        }

        @Override // com.tplink.iot.view.ipcamera.setting.DetectionCloseDialog.a
        public void b() {
            ScheduleSettingActivity scheduleSettingActivity = ScheduleSettingActivity.this;
            DetectionSettingActivity.sh(scheduleSettingActivity, scheduleSettingActivity.f53643a.w());
            this.f53645a.dismiss();
        }
    }

    private void Ah(boolean z11) {
        setToolbarTitle(getString(z11 ? R.string.plug_edit_schedule : R.string.setting_recording_schedule));
        if (!z11) {
            ArrayList<RecordPlanBean> allRecordPlanBeans = this.f53644b.f29592o.getAllRecordPlanBeans();
            qb0.a.f("ScheduleSettingActivity", "savePlans" + allRecordPlanBeans.size());
            String strN = this.f53643a.N(allRecordPlanBeans);
            if (!TextUtils.isEmpty(strN)) {
                new UniversalDialog.a().r(getString(R.string.up_to_time_can_set_a_day, 10) + "\n" + getString(R.string.exceeded_on, strN)).v(getString(R.string.common_ok)).m().show(getSupportFragmentManager(), "Error");
                return;
            }
        }
        this.f53643a.L(z11);
        this.f53644b.f29592o.H(z11);
        hf.a().b(this.f53643a.w()).h0();
    }

    private void Bh() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isBatCam", this.f53643a.f60271d.get());
        RecordTypeDialogFragment recordTypeDialogFragment = new RecordTypeDialogFragment();
        recordTypeDialogFragment.setArguments(bundle);
        recordTypeDialogFragment.show(getSupportFragmentManager(), "SELECT-ALL");
    }

    private void Ch() {
        Toolbar toolbar = this.f53644b.f29598w;
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.bb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f54151a.wh(view);
                }
            });
        }
    }

    private void initView() {
        if (this.f53643a.f60271d.get()) {
            this.f53644b.f29596s.check(R.id.item_motion);
            this.f53644b.f29592o.setCurrentRecordType(2);
            this.f53644b.f29592o.setBatCam(true);
        }
        this.f53644b.f29592o.setMaxPeriodsNumOneDay(10);
    }

    private void oh() {
        if (!this.f53643a.A() && this.f53643a.z() && this.f53643a.B()) {
            qb0.a.f("ScheduleSettingActivity", "detect disable");
            new UniversalDialog.a().r(getString(R.string.device_setting_detetion_close_msg_v2)).v(getString(R.string.device_enable)).t(getString(R.string.action_cancel)).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.setting.sa
                @Override // com.tplink.iot.widget.UniversalDialog.c
                public final void a() {
                    this.f54686a.ph();
                }
            }).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.ta
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f54702a.qh();
                }
            }).m().show(getSupportFragmentManager(), "");
            return;
        }
        if (!this.f53643a.A() && this.f53643a.z()) {
            qb0.a.f("ScheduleSettingActivity", "detect disable but detect required");
            DetectionCloseDialog detectionCloseDialog = new DetectionCloseDialog();
            detectionCloseDialog.Tc(new a(detectionCloseDialog));
            detectionCloseDialog.show(getSupportFragmentManager(), "");
            return;
        }
        if (this.f53643a.z() || this.f53643a.B()) {
            qb0.a.f("ScheduleSettingActivity", "normal exit");
            finish();
        } else {
            qb0.a.f("ScheduleSettingActivity", "schedule table is empty");
            new UniversalDialog.a().r(getString(R.string.device_record_schedule_empty)).v(getString(R.string.common_add)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.ua
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f54755a.rh();
                }
            }).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.setting.va
                @Override // com.tplink.iot.widget.UniversalDialog.c
                public final void a() {
                    this.f54771a.th();
                }
            }).m().show(getSupportFragmentManager(), "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        this.f53644b.f29592o.setCurrentRecordType(i11 != R.id.item_motion ? 1 : 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh() {
        DetectionSettingActivity.sh(this, this.f53643a.w());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh() {
        this.f53643a.f60270c.set(true);
        this.f53644b.f29592o.H(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(Boolean bool) throws Exception {
        this.f53643a.f60268a.set(false);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void th() {
        this.f53643a.f60268a.set(true);
        this.f53643a.v().M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.ab
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f53808a.sh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh() {
        this.f53644b.f29592o.setRecordPlanCustomBeans(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(View view) {
        onBackPressed();
    }

    public static void xh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) ScheduleSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    private void yh() {
        this.f53643a.L(false);
        this.f53644b.f29592o.setRecordPlanCustomBeans(this.f53643a.y());
        this.f53644b.f29592o.H(false);
    }

    private void zh() {
        new UniversalDialog.a().r(getString(R.string.schedule_clear_all_notice)).t(getString(R.string.common_cancel)).v(getString(R.string.common_clear_all)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.za
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f54843a.uh();
            }
        }).m().show(getSupportFragmentManager(), "CLEAR");
    }

    @Override // com.tplink.iot.viewmodel.ipcamera.setting.RecordTypeDialogFragment.a
    public void Cd(int i11) {
        this.f53644b.f29592o.setAllWeekRecordPlanByType(i11);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f53643a.f60268a.get()) {
            finish();
        } else if (this.f53643a.C()) {
            yh();
        } else {
            oh();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.edit /* 2131363809 */:
                Ah(!this.f53643a.f60270c.get());
                break;
            case R.id.record_custom_clear_all_tv /* 2131367410 */:
                zh();
                break;
            case R.id.record_custom_select_all_tv /* 2131367411 */:
                Bh();
                break;
            case R.id.right_btn /* 2131367592 */:
                Ah(!this.f53643a.f60270c.get());
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f53644b = (ActivityScheduleSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_schedule_setting);
        RecordPlanViewModel recordPlanViewModel = (RecordPlanViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(RecordPlanViewModel.class);
        this.f53643a = recordPlanViewModel;
        this.f53644b.f(recordPlanViewModel);
        this.f53644b.e(this);
        this.f53644b.d(new RadioGroup.OnCheckedChangeListener() { // from class: com.tplink.iot.view.ipcamera.setting.wa
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                this.f54801a.onCheckedChanged(radioGroup, i11);
            }
        });
        Ch();
        initView();
        RecordPlanViewModel recordPlanViewModel2 = this.f53643a;
        final RecordCustomSettingView recordCustomSettingView = this.f53644b.f29592o;
        Objects.requireNonNull(recordCustomSettingView);
        recordPlanViewModel2.P(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.xa
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                recordCustomSettingView.setRecordPlanCustomBeans((ArrayList) obj);
            }
        });
        this.f53643a.f60268a.set(true);
        this.f53643a.K(stringExtra);
        g80.i.d(this.f53643a.f60277o, this, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.ya
            @Override // h80.b
            public final void a(Object obj) {
                this.f54832a.vh((String) obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity
    public void setToolbarTitle(CharSequence charSequence) {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (toolbar != null) {
            toolbar.setTitle(charSequence);
        }
    }
}
