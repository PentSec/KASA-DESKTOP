package com.tplink.iot.view.cloudconnect;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.viewmodel.cloudconnect.CloudConnectViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStatus;
import df0.g;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class CloudConnectingActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f49509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudConnectViewModel f49510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f49511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ValueAnimator f49512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPRefreshableButton2 f49513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BaseALIoTDevice f49514f;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CloudConnectingActivity.this.f49511c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class b implements Observer<CloudConnectStatus> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CloudConnectStatus cloudConnectStatus) {
            CloudConnectingActivity.this.rh(cloudConnectStatus);
        }
    }

    private void ih(int i11) {
        CloudConnectActivity.oh(this, this.f49509a, i11);
        finish();
    }

    private void jh() {
        gotoActivityByDeviceIdMD5(CloudConnectSuccessActivity.class, this.f49509a);
        finish();
    }

    private boolean kh(ThingDevice thingDevice) {
        return z.l(this.f49514f) ? z.h(this.f49514f).contains(ac0.a.h(thingDevice.getThingName())) : ac0.a.h(thingDevice.getThingName()).equals(this.f49509a);
    }

    private void lh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f49509a = intent.getStringExtra("device_id_md5");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mh(n<List<ThingDevice>> nVar) {
        boolean z11;
        if (nVar == null) {
            ih(0);
            return;
        }
        if (nVar.b() != 0) {
            ih(0);
            return;
        }
        List<ThingDevice> listA = nVar.a();
        if (listA == null || listA.isEmpty()) {
            z11 = false;
        } else {
            Iterator<ThingDevice> it = listA.iterator();
            while (it.hasNext()) {
                if (kh(it.next())) {
                    this.f49510b.D();
                    jh();
                    qb0.a.f("CloudConnectingActivity", "Find IoT Thing");
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        if (z11) {
            return;
        }
        ih(0);
    }

    private void nh() {
        this.f49511c = (ImageView) findViewById(R.id.connect_line);
        TPRefreshableButton2 tPRefreshableButton2 = (TPRefreshableButton2) findViewById(R.id.btn_cloud_connect);
        this.f49513e = tPRefreshableButton2;
        tPRefreshableButton2.g();
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        ((ImageView) findViewById(R.id.img_device)).setImageResource(q.i(so.a.b(this.f49509a)));
    }

    private void oh() {
        if (m.i()) {
            Drawable drawable = getDrawable(R.mipmap.connect_line);
            drawable.setTint(ContextCompat.getColor(this, R.color.color_00CCB4));
            this.f49511c.setImageDrawable(drawable);
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(500L);
        this.f49512d = duration;
        duration.addUpdateListener(new a());
        this.f49512d.setRepeatCount(-1);
        this.f49512d.setRepeatMode(2);
        this.f49512d.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(Long l11) throws Exception {
        this.f49510b.E();
    }

    public static void qh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) CloudConnectingActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rh(CloudConnectStatus cloudConnectStatus) {
        if (cloudConnectStatus == null) {
            ih(0);
        } else {
            if (cloudConnectStatus.getErrorCode() == 2) {
                return;
            }
            if (cloudConnectStatus.getErrorCode() == 0) {
                sh();
            } else {
                ih(cloudConnectStatus.getErrorCode());
            }
        }
    }

    private void sh() {
        ze0.q.f1(2L, TimeUnit.SECONDS).G(new g() { // from class: xu.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92906a.ph((Long) obj);
            }
        }).L0();
    }

    private void th() {
        this.f49510b.y().observe(this, new b());
        this.f49510b.A().observe(this, new Observer() { // from class: xu.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f92905a.mh((n) obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.img_back) {
            return;
        }
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_cloud_connecting);
        lh();
        this.f49510b = (CloudConnectViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f49509a)).get(CloudConnectViewModel.class);
        nh();
        oh();
        th();
        this.f49510b.w();
        this.f49514f = TPIoTClientManager.W0(this.f49509a);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ValueAnimator valueAnimator = this.f49512d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f49512d.removeAllUpdateListeners();
            this.f49512d = null;
        }
        TPRefreshableButton2 tPRefreshableButton2 = this.f49513e;
        if (tPRefreshableButton2 != null) {
            tPRefreshableButton2.h();
        }
        CloudConnectViewModel cloudConnectViewModel = this.f49510b;
        if (cloudConnectViewModel != null) {
            cloudConnectViewModel.G();
        }
    }
}
