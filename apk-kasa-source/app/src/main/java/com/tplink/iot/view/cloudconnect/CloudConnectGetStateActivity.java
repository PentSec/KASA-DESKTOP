package com.tplink.iot.view.cloudconnect;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.viewmodel.cloudconnect.CloudConnectViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import df0.g;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ze0.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class CloudConnectGetStateActivity extends BaseActivity {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f49499d = "CloudConnectGetStateActivity";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f49500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudConnectViewModel f49501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BaseALIoTDevice f49502c;

    class a implements Observer<n<CloudConnectStateResult>> {

        /* JADX INFO: renamed from: com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity$a$a, reason: collision with other inner class name */
        class C0386a implements g<Long> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n f49504a;

            C0386a(n nVar) {
                this.f49504a = nVar;
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Long l11) throws Exception {
                CloudConnectGetStateActivity.this.nh(this.f49504a);
            }
        }

        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<CloudConnectStateResult> nVar) {
            q.f1(2L, TimeUnit.SECONDS).o0(bf0.a.a()).G(new C0386a(nVar)).L0();
        }
    }

    class b implements f0.g {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.f0.g
        public void onDismiss() {
            CloudConnectGetStateActivity.this.finish();
        }
    }

    private void hh() {
        CloudConnectActivity.oh(this, this.f49500a, 0);
        finish();
    }

    private void ih() {
        gotoActivityByDeviceIdMD5(CloudConnectSuccessActivity.class, this.f49500a);
        finish();
    }

    private boolean jh(ThingDevice thingDevice) {
        return z.l(this.f49502c) ? z.h(this.f49502c).contains(ac0.a.h(thingDevice.getThingName())) : ac0.a.h(thingDevice.getThingName()).equals(this.f49500a);
    }

    private void kh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f49500a = intent.getStringExtra("device_id_md5");
        }
    }

    private void lh() {
        f0.B(this, R.string.common_operation_failed, new b());
    }

    private void mh(CloudConnectStateResult cloudConnectStateResult) {
        if (cloudConnectStateResult == null) {
            lh();
            return;
        }
        int status = cloudConnectStateResult.getStatus();
        if (status == 0) {
            rh();
        } else if (status != 2) {
            CloudConnectActivity.oh(this, this.f49500a, cloudConnectStateResult.getStatus());
            finish();
        } else {
            CloudConnectingActivity.qh(this, this.f49500a);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh(n<CloudConnectStateResult> nVar) {
        f0.j();
        if (nVar == null || nVar.b() != 0) {
            lh();
        } else {
            mh(nVar.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh(n<List<ThingDevice>> nVar) {
        boolean z11;
        f0.j();
        if (nVar == null) {
            hh();
            return;
        }
        if (nVar.b() != 0) {
            hh();
            return;
        }
        List<ThingDevice> listA = nVar.a();
        if (listA == null || listA.isEmpty()) {
            z11 = false;
        } else {
            for (ThingDevice thingDevice : listA) {
                if (jh(thingDevice)) {
                    this.f49501b.D();
                    ih();
                    String str = f49499d;
                    qb0.a.f(str, "Find IoT Thing");
                    qb0.a.d(str, xc0.b.i(thingDevice));
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        if (z11) {
            return;
        }
        hh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(Long l11) throws Exception {
        this.f49501b.E();
    }

    public static void qh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) CloudConnectGetStateActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    private void rh() {
        f0.w(this);
        q.f1(2L, TimeUnit.SECONDS).G(new g() { // from class: xu.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92903a.ph((Long) obj);
            }
        }).L0();
    }

    private void sh() {
        this.f49501b.u().observe(this, new a());
        this.f49501b.A().observe(this, new Observer() { // from class: xu.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f92902a.oh((n) obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_cloud_connect_get_state);
        kh();
        this.f49501b = (CloudConnectViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f49500a)).get(CloudConnectViewModel.class);
        sh();
        f0.w(this);
        this.f49501b.v();
        this.f49502c = TPIoTClientManager.W0(this.f49500a);
    }
}
