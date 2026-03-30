package com.tplink.iot.view.cloudconnect;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.feedback.FeedbackActivity;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.viewmodel.cloudconnect.CloudConnectViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStatus;
import df0.g;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ze0.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class CloudConnectActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPRefreshableButton2 f49491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f49492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f49493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f49494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CloudConnectViewModel f49495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BaseALIoTDevice f49496f;

    class a implements w0.i {
        a() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            FeedbackActivity.Hh(CloudConnectActivity.this, true);
        }
    }

    class b implements Observer<CloudConnectStatus> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CloudConnectStatus cloudConnectStatus) {
            CloudConnectActivity.this.ph(cloudConnectStatus);
        }
    }

    private void hh() {
        this.f49492b.setVisibility(8);
        this.f49491a.setText(getString(R.string.try_again));
        this.f49491a.h();
    }

    private void ih(int i11) {
        this.f49492b.setText(getString(R.string.cloud_connect_error_code, i11 + ""));
        this.f49492b.setVisibility(8);
        this.f49491a.setText(getString(R.string.try_again));
        this.f49491a.h();
    }

    private void initView() {
        TextView textView = (TextView) findViewById(R.id.tv_error_code);
        this.f49492b = textView;
        if (this.f49494d == 0) {
            textView.setVisibility(8);
        } else {
            textView.setText(getString(R.string.cloud_connect_error_code, this.f49494d + ""));
            this.f49492b.setVisibility(8);
        }
        TPRefreshableButton2 tPRefreshableButton2 = (TPRefreshableButton2) findViewById(R.id.btn_cloud_connect);
        this.f49491a = tPRefreshableButton2;
        tPRefreshableButton2.setOnClickListener(this);
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        View viewFindViewById = findViewById(R.id.tv_tip2);
        BaseALIoTDevice baseALIoTDevice = this.f49495e.getBaseALIoTDevice();
        if (baseALIoTDevice != null && baseALIoTDevice.isTapoSubDevice()) {
            viewFindViewById.setVisibility(8);
        }
        TextView textView2 = (TextView) findViewById(R.id.tv_contact_us);
        String string = getString(R.string.quicksetup_common_contact_us_end);
        w0.g(textView2, getString(R.string.quicksetup_common_contact_us_problem, string), string, ContextCompat.getColor(this, R.color.common_iot_main_blue), new a());
    }

    private void jh() {
        gotoActivityByDeviceIdMD5(CloudConnectSuccessActivity.class, this.f49493c);
        finish();
    }

    private boolean kh(ThingDevice thingDevice) {
        return z.l(this.f49496f) ? z.h(this.f49496f).contains(ac0.a.h(thingDevice.getThingName())) : ac0.a.h(thingDevice.getThingName()).equals(this.f49493c);
    }

    private void lh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f49493c = intent.getStringExtra("device_id_md5");
            this.f49494d = intent.getIntExtra("error_code", 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mh(n<List<ThingDevice>> nVar) {
        List<ThingDevice> listA;
        this.f49491a.h();
        if (nVar == null || nVar.b() != 0 || (listA = nVar.a()) == null || listA.isEmpty()) {
            return;
        }
        Iterator<ThingDevice> it = listA.iterator();
        while (it.hasNext()) {
            if (kh(it.next())) {
                this.f49495e.D();
                jh();
                qb0.a.f("CloudConnectActivity", "Find IoT Thing");
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(Long l11) throws Exception {
        this.f49495e.E();
    }

    public static void oh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) CloudConnectActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("error_code", i11);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph(CloudConnectStatus cloudConnectStatus) {
        if (cloudConnectStatus == null) {
            hh();
            return;
        }
        if (cloudConnectStatus.getErrorCode() == 1 && CloudConnectStatus.ERROR_MSG_CLOUD_SEND_CONNECT_FAIL.equals(cloudConnectStatus.getErrorMsg())) {
            hh();
        } else {
            if (cloudConnectStatus.getErrorCode() == 2) {
                return;
            }
            if (cloudConnectStatus.getErrorCode() == 0) {
                qh();
            } else {
                ih(cloudConnectStatus.getErrorCode());
            }
        }
    }

    private void qh() {
        q.f1(2L, TimeUnit.SECONDS).G(new g() { // from class: xu.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92901a.nh((Long) obj);
            }
        }).L0();
    }

    private void rh() {
        this.f49495e.z().observe(this, new b());
        this.f49495e.A().observe(this, new Observer() { // from class: xu.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f92900a.mh((n) obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_cloud_connect) {
            this.f49495e.F();
        } else {
            if (id2 != R.id.img_back) {
                return;
            }
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_cloud_connect);
        lh();
        this.f49495e = (CloudConnectViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f49493c)).get(CloudConnectViewModel.class);
        this.f49496f = TPIoTClientManager.W0(this.f49493c);
        initView();
        rh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        TPRefreshableButton2 tPRefreshableButton2 = this.f49491a;
        if (tPRefreshableButton2 != null) {
            tPRefreshableButton2.h();
        }
        CloudConnectViewModel cloudConnectViewModel = this.f49495e;
        if (cloudConnectViewModel != null) {
            cloudConnectViewModel.H();
        }
    }
}
