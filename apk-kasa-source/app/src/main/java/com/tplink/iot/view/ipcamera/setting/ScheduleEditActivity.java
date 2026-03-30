package com.tplink.iot.view.ipcamera.setting;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import butterknife.OnClick;
import com.tplink.iot.Utils.TPMaterialDialog;
import com.tplink.iot.databinding.ActivityScheduleEditBinding;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmSettingViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.TimeScrollPickerDialog;
import com.tplink.libtapocameranetwork.model.BitwiseWeekDay;
import com.tplink.libtapocameranetwork.model.BitwiseWeekDayUtils;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ScheduleEditActivity extends BaseActivity implements View.OnClickListener, TimeScrollPickerDialog.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityScheduleEditBinding f53631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AlarmSettingViewModel f53632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f53633e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean[] f53637k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    String f53638o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f53629a = "tag_start_time";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f53630b = "tag_end_time";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPMaterialDialog f53634f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f53635g = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f53636i = -1;

    private void jh() {
        if (kh()) {
            new UniversalDialog.a().r(getString(R.string.camera_alarm_leave_message)).v(getString(R.string.camera_alarm_stay)).t(getString(R.string.camera_alarm_leave)).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.setting.na
                @Override // com.tplink.iot.widget.UniversalDialog.c
                public final void a() {
                    this.f54489a.lh();
                }
            }).m().show(getSupportFragmentManager(), "");
        } else {
            finish();
        }
    }

    private boolean kh() {
        boolean[] zArrS0 = this.f53632d.s0(this.f53631c.f29559d.getWeekDay());
        for (int i11 = 0; i11 < zArrS0.length; i11++) {
            if (zArrS0[i11] != this.f53637k[i11]) {
                return true;
            }
        }
        int i12 = this.f53635g;
        AlarmSettingViewModel alarmSettingViewModel = this.f53632d;
        return (i12 == alarmSettingViewModel.f59761v && this.f53636i == alarmSettingViewModel.f59762w) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(View view) {
        qh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(View view) {
        sh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(View view) {
        rh();
    }

    private void qh() {
        if (this.f53631c.f29559d.getWeekDay() == 0) {
            TPMaterialDialog tPMaterialDialogCreate = new TPMaterialDialog.Builder(this).setCancelable(true).c(false).setMessage(R.string.Mode_edit_week_day_tip).k(R.string.common_ok, R.color.common_iot_main_blue, new TPMaterialDialog.c() { // from class: com.tplink.iot.view.ipcamera.setting.ra
                @Override // com.tplink.iot.Utils.TPMaterialDialog.c
                public final void onClick(View view) {
                    ScheduleEditActivity.mh(view);
                }
            }).create();
            this.f53634f = tPMaterialDialogCreate;
            tPMaterialDialogCreate.show();
            return;
        }
        boolean[] zArrS0 = this.f53632d.s0(this.f53631c.f29559d.getWeekDay());
        for (int i11 = 0; i11 < zArrS0.length && !zArrS0[i11]; i11++) {
        }
        Intent intent = new Intent();
        intent.putExtra("startTime", this.f53632d.f59761v);
        intent.putExtra("endTime", this.f53632d.f59762w);
        intent.putExtra("weekDayArr", zArrS0);
        if (this.f53638o.equals("add")) {
            setResult(100, intent);
        } else {
            setResult(101, intent);
        }
        finish();
    }

    private List<BitwiseWeekDay> th(boolean[] zArr) {
        ArrayList arrayList = new ArrayList();
        List<BitwiseWeekDay> allDays = BitwiseWeekDayUtils.getAllDays();
        if (zArr.length == allDays.size()) {
            for (int i11 = 0; i11 < zArr.length; i11++) {
                if (zArr[i11]) {
                    arrayList.add(allDays.get(i11));
                }
            }
        }
        return arrayList;
    }

    protected void initData() {
        Intent intent = getIntent();
        this.f53638o = intent.getStringExtra(RtspHeaders.Values.MODE);
        boolean booleanExtra = intent.getBooleanExtra("deletable", true);
        this.f53633e = intent.getBooleanExtra("canPastMidnight", false);
        if (!this.f53638o.equals("modify")) {
            this.f53631c.f29562g.setTitle(R.string.mode_edit_add_schedule_title);
            this.f53631c.f29560e.setVisibility(8);
            return;
        }
        this.f53635g = intent.getIntExtra("startTime", 0);
        int intExtra = intent.getIntExtra("endTime", 0);
        this.f53636i = intExtra;
        AlarmSettingViewModel alarmSettingViewModel = this.f53632d;
        int i11 = this.f53635g;
        alarmSettingViewModel.f59761v = i11;
        alarmSettingViewModel.f59762w = intExtra;
        alarmSettingViewModel.f59763x.set(alarmSettingViewModel.L(i11));
        AlarmSettingViewModel alarmSettingViewModel2 = this.f53632d;
        alarmSettingViewModel2.f59764y.set(alarmSettingViewModel2.L(alarmSettingViewModel2.f59762w));
        AlarmSettingViewModel alarmSettingViewModel3 = this.f53632d;
        alarmSettingViewModel3.H.set(alarmSettingViewModel3.f59761v >= alarmSettingViewModel3.f59762w);
        this.f53631c.f29562g.setTitle(R.string.mode_edit_schedule_entry_title);
        boolean[] zArr = (boolean[]) intent.getSerializableExtra("weekDayArr");
        this.f53637k = new boolean[zArr.length];
        for (int i12 = 0; i12 < zArr.length; i12++) {
            this.f53637k[i12] = zArr[i12];
        }
        this.f53631c.f29559d.setWeekDay(BitwiseWeekDayUtils.daysToRawSet(th(zArr)));
        if (booleanExtra) {
            return;
        }
        this.f53631c.f29560e.setVisibility(8);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        jh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f53631c = (ActivityScheduleEditBinding) DataBindingUtil.setContentView(this, R.layout.activity_schedule_edit);
        AlarmSettingViewModel alarmSettingViewModel = (AlarmSettingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(AlarmSettingViewModel.class);
        this.f53632d = alarmSettingViewModel;
        this.f53631c.d(alarmSettingViewModel);
        initData();
        this.f53631c.f29559d.setWeekDay(BitwiseWeekDayUtils.daysToRawSet(th((boolean[]) getIntent().getSerializableExtra("weekDayArr"))));
        this.f53631c.f29558c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.oa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54503a.nh(view);
            }
        });
        this.f53631c.f29561f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.pa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54517a.oh(view);
            }
        });
        this.f53631c.f29556a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.qa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54620a.ph(view);
            }
        });
        setSupportActionBar(this.f53631c.f29562g);
    }

    @OnClick
    public void onDeleteClick() {
        setResult(102);
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (16908332 != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        jh();
        return false;
    }

    void rh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        AlarmSettingViewModel alarmSettingViewModel = this.f53632d;
        com.tplink.libbaseui.base.utils.x.b(supportFragmentManager, alarmSettingViewModel.f59762w, true, true, alarmSettingViewModel.f59761v, true, this, "tag_end_time");
    }

    void sh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        AlarmSettingViewModel alarmSettingViewModel = this.f53632d;
        com.tplink.libbaseui.base.utils.x.b(supportFragmentManager, alarmSettingViewModel.f59761v, true, false, alarmSettingViewModel.f59762w, true, this, "tag_start_time");
    }

    @Override // com.tplink.libbaseui.base.widget.TimeScrollPickerDialog.a
    public void x7(TimeScrollPickerDialog timeScrollPickerDialog, int i11) {
        if ("tag_start_time".equals(timeScrollPickerDialog.getTag())) {
            AlarmSettingViewModel alarmSettingViewModel = this.f53632d;
            alarmSettingViewModel.f59761v = i11;
            alarmSettingViewModel.f59763x.set(alarmSettingViewModel.L(i11));
        } else if ("tag_end_time".equals(timeScrollPickerDialog.getTag())) {
            AlarmSettingViewModel alarmSettingViewModel2 = this.f53632d;
            alarmSettingViewModel2.f59762w = i11;
            alarmSettingViewModel2.f59764y.set(alarmSettingViewModel2.L(i11));
        }
        AlarmSettingViewModel alarmSettingViewModel3 = this.f53632d;
        alarmSettingViewModel3.H.set(alarmSettingViewModel3.f59761v >= alarmSettingViewModel3.f59762w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void mh(View view) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
