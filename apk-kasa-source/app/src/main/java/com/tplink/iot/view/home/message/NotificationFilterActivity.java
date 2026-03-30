package com.tplink.iot.view.home.message;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.model.notification.NotificationCenterManager;
import com.tplink.iot.view.home.message.filter.MsgFilterData;
import com.tplink.iot.view.home.message.filter.NotificationFilterAdapter;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.widget.DateSelectView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class NotificationFilterActivity extends BaseActivity implements View.OnClickListener, DateSelectView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecyclerView f50865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DateSelectView f50866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DateSelectView f50867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f50868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f50869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private NotificationFilterAdapter f50870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Long f50871g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Long f50872i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f50873k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<String> f50874o;

    /* JADX INFO: Access modifiers changed from: private */
    public void hh() {
        if (lh()) {
            if (this.f50873k.getVisibility() == 8) {
                com.tplink.iot.Utils.o0.a(this.f50873k);
            }
        } else if (this.f50873k.getVisibility() == 0) {
            com.tplink.iot.Utils.o0.d(this.f50873k);
        }
    }

    private String ih(long j11) {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date(j11));
    }

    private List<nv.b> jh() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nv.b("system", getString(R.string.activity_center_filter_msg_system), false));
        arrayList.add(new nv.b("device_share", getString(R.string.share_device_share_devices), false));
        arrayList.add(new nv.b("device_alert", getString(R.string.activity_center_filter_msg_device_alert), false));
        arrayList.add(new nv.b("sensor_trigger", getString(R.string.lk_iot_device_trigger_title), false));
        arrayList.add(new nv.b("camera_notification", getString(R.string.activity_center_filter_msg_camera), false));
        return arrayList;
    }

    private void kh() {
        setToolbarTitle(R.string.memory_filter);
        this.f50868d = (TextView) findViewById(R.id.tv_start_time);
        this.f50869e = (TextView) findViewById(R.id.tv_end_time);
        this.f50868d.setOnClickListener(this);
        this.f50869e.setOnClickListener(this);
        this.f50873k = findViewById(R.id.view_bottom_operation);
        findViewById(R.id.tv_clear).setOnClickListener(this);
        this.f50866b = (DateSelectView) findViewById(R.id.start_time_selector);
        this.f50867c = (DateSelectView) findViewById(R.id.end_time_selector);
        this.f50866b.setOnSelectDateListener(this, "start_tag");
        this.f50867c.setOnSelectDateListener(this, "end_tag");
        Long l11 = this.f50871g;
        if (l11 != null) {
            this.f50868d.setText(ih(l11.longValue()));
            this.f50866b.setTime(this.f50871g.longValue());
        }
        Long l12 = this.f50872i;
        if (l12 != null) {
            this.f50869e.setText(ih(l12.longValue()));
            this.f50867c.setTime(this.f50872i.longValue());
        }
        this.f50866b.post(new Runnable() { // from class: com.tplink.iot.view.home.message.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f50890a.mh();
            }
        });
        this.f50867c.post(new Runnable() { // from class: com.tplink.iot.view.home.message.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.f50892a.nh();
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.type_recycler);
        this.f50865a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f50870f = new NotificationFilterAdapter();
        this.f50870f.q(jh(), this.f50874o);
        this.f50865a.setAdapter(this.f50870f);
        this.f50870f.r(new NotificationFilterAdapter.b() { // from class: com.tplink.iot.view.home.message.g0
            @Override // com.tplink.iot.view.home.message.filter.NotificationFilterAdapter.b
            public final void a() {
                this.f50903a.hh();
            }
        });
        this.f50873k.setVisibility(this.f50871g == null && this.f50872i == null && com.tplink.iot.Utils.o.b(this.f50874o) ? 8 : 0);
    }

    private boolean lh() {
        return (this.f50866b.getStartTime() == null && this.f50867c.getStartTime() == null && com.tplink.iot.Utils.o.b(this.f50870f.p())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh() {
        this.f50866b.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh() {
        this.f50867c.setVisibility(8);
    }

    @Override // com.tplink.iot.widget.DateSelectView.a
    public void Hg(String str, long j11) {
        if ("start_tag".equals(str)) {
            if (j11 == -1) {
                this.f50868d.setText(R.string.quicksetup_ap_password_input_select);
            } else {
                this.f50868d.setText(ih(j11));
            }
        } else if ("end_tag".equals(str)) {
            if (j11 == -1) {
                this.f50869e.setText(R.string.quicksetup_ap_password_input_select);
            } else {
                this.f50869e.setText(ih(j11));
            }
        }
        hh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.tv_clear) {
            this.f50866b.a();
            this.f50867c.a();
            this.f50866b.setVisibility(8);
            this.f50867c.setVisibility(8);
            this.f50870f.o();
            hh();
            return;
        }
        if (id2 == R.id.tv_end_time) {
            if (this.f50867c.getVisibility() == 0) {
                this.f50867c.setVisibility(8);
                return;
            } else {
                this.f50867c.setVisibility(0);
                return;
            }
        }
        if (id2 != R.id.tv_start_time) {
            return;
        }
        if (this.f50866b.getVisibility() == 0) {
            this.f50866b.setVisibility(8);
        } else {
            this.f50866b.setVisibility(0);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_notification_filter);
        MsgFilterData msgFilterDataD = ((NotificationCenterManager) s7.b.a(u10.a.g(), NotificationCenterManager.class)).D();
        if (msgFilterDataD != null) {
            this.f50871g = msgFilterDataD.getStartTime();
            this.f50872i = msgFilterDataD.getEndTime();
            this.f50874o = msgFilterDataD.getFilterTypes();
        }
        kh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_done, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_done) {
            if (this.f50866b.getStartTime() != null && this.f50867c.getStartTime() != null && this.f50866b.getStartTime().longValue() >= this.f50867c.getStartTime().longValue()) {
                TSnackbar.x(this, R.string.activity_center_time_travel_paradox_msg, 3000).O();
                return true;
            }
            MsgFilterData msgFilterData = new MsgFilterData(this.f50866b.getStartTime(), this.f50867c.getEndTime(), this.f50870f.p());
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putSerializable("extra_filter_data", msgFilterData);
            intent.putExtras(bundle);
            setResult(-1, intent);
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
