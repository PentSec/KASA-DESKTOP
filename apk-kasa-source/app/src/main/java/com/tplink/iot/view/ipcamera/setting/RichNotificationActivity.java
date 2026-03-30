package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.view.ipcamera.widget.dialog.RichNotificationSettingDialogFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.MsgPushViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.r;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RichNotificationActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Toolbar f53616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CheckBox f53617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CameraLoadingView f53618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MsgPushViewModel f53619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CloudVideoViewModel f53620g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceCloudProductV2 f53621i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.a f53622k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final r.a f53623o = new c();

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            com.tplink.iot.Utils.f1.e(RichNotificationActivity.this, com.tplink.libbaseui.base.utils.v.D());
        }
    }

    class b implements Observer<List<OrderInfo>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            RichNotificationActivity.this.f53620g.d1().removeObserver(this);
            if (RichNotificationActivity.this.f53620g.X0(list)) {
                com.tplink.iot.Utils.f1.e(RichNotificationActivity.this, com.tplink.libbaseui.base.utils.v.D());
            } else {
                RichNotificationActivity richNotificationActivity = RichNotificationActivity.this;
                com.tplink.iot.Utils.f1.e(richNotificationActivity, com.tplink.libbaseui.base.utils.v.A(com.tplink.iot.Utils.iot.m.o(richNotificationActivity.f53614a), com.tplink.iot.Utils.iot.m.r(RichNotificationActivity.this.f53614a)));
            }
        }
    }

    class c implements r.a {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.r.a
        public void z8() {
            if (TextUtils.isEmpty(RichNotificationActivity.this.f53615b)) {
                return;
            }
            RichNotificationActivity.this.f53620g.G0(RichNotificationActivity.this.f53615b);
        }
    }

    class d implements RichNotificationSettingDialogFragment.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RichNotificationSettingDialogFragment f53627a;

        d(RichNotificationSettingDialogFragment richNotificationSettingDialogFragment) {
            this.f53627a = richNotificationSettingDialogFragment;
        }

        @Override // com.tplink.iot.view.ipcamera.widget.dialog.RichNotificationSettingDialogFragment.b
        public void a() {
            RichNotificationActivity.this.f53619f.f60160f.set(true);
            RichNotificationActivity.this.f53619f.R();
            this.f53627a.dismiss();
        }

        @Override // com.tplink.iot.view.ipcamera.widget.dialog.RichNotificationSettingDialogFragment.b
        public void b() {
            RichNotificationActivity.this.f53619f.f60160f.set(true);
            RichNotificationActivity.this.f53619f.K0(true);
            this.f53627a.dismiss();
        }

        @Override // com.tplink.iot.view.ipcamera.widget.dialog.RichNotificationSettingDialogFragment.b
        public void cancel() {
            this.f53627a.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ah(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Ch(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    public static void Fh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) RichNotificationActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    private void Gh() {
        this.f53620g.d1().observe(this, new b());
    }

    private void Hh() {
        RichNotificationSettingDialogFragment richNotificationSettingDialogFragment = new RichNotificationSettingDialogFragment();
        richNotificationSettingDialogFragment.Jc(new d(richNotificationSettingDialogFragment));
        richNotificationSettingDialogFragment.setCancelable(false);
        richNotificationSettingDialogFragment.show(getSupportFragmentManager(), "RichNotificationSettingDialogFragment");
    }

    private void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f53614a = stringExtra;
        this.f53615b = com.tplink.iot.Utils.iot.m.o(stringExtra);
        this.f53622k = new io.reactivex.disposables.a();
        String str = this.f53614a;
        if (str == null) {
            str = "";
        }
        this.f53619f = (MsgPushViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(MsgPushViewModel.class);
        this.f53620g = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f53619f.Y(3);
        if (!TextUtils.isEmpty(this.f53615b)) {
            this.f53620g.G0(this.f53615b);
        }
        com.tplink.libbaseui.base.utils.r.a().c(this.f53623o);
    }

    private void initView() {
        this.f53616c = (Toolbar) findViewById(R.id.mtb);
        this.f53617d = (CheckBox) findViewById(R.id.rich_notification_switch);
        this.f53618e = (CameraLoadingView) findViewById(R.id.live_loading_view);
        this.f53616c.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.ca
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54164a.Bh(view);
            }
        });
        this.f53617d.setOnClickListener(this);
    }

    private void th() {
        this.f53619f.U().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.ha
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54362a.uh((Boolean) obj);
            }
        });
        this.f53619f.f60153a.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.ia
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54421a.vh((Boolean) obj);
            }
        });
        this.f53619f.f60195y.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.ja
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54435a.wh((p20.a) obj);
            }
        });
        this.f53620g.I0().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.ka
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54448a.xh((DeviceCloudProductV2) obj);
            }
        });
        this.f53620g.a1().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.la
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54461a.yh((Boolean) obj);
            }
        });
        this.f53619f.f60191x.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.ma
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54476a.zh((p20.a) obj);
            }
        });
        this.f53619f.f60154b.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.da
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54177a.Ah((Boolean) obj);
            }
        });
        this.f53619f.f60199z.observe(this, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(Boolean bool) {
        this.f53617d.setChecked(org.apache.commons.lang.b.d(bool));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f53618e.b();
        } else {
            this.f53618e.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(p20.a aVar) {
        if (org.apache.commons.lang.b.d((Boolean) aVar.a())) {
            Gh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh(DeviceCloudProductV2 deviceCloudProductV2) {
        this.f53621i = deviceCloudProductV2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f53618e.b();
        } else {
            this.f53618e.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(p20.a aVar) {
        if (org.apache.commons.lang.b.d((Boolean) aVar.a())) {
            Hh();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345) {
            this.f53622k.c(com.tplink.iot.Utils.iot.m.z(this.f53614a, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.ea
                @Override // h80.b
                public final void a(Object obj) {
                    RichNotificationActivity.Dh((Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.fa
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    RichNotificationActivity.Eh((Integer) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.ga
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    RichNotificationActivity.Ch((Throwable) obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.rich_notification_switch) {
            return;
        }
        if (!this.f53619f.f60160f.get()) {
            this.f53617d.setChecked(false);
        }
        this.f53619f.N();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_rich_notification);
        initData();
        initView();
        th();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f53622k.dispose();
        com.tplink.libbaseui.base.utils.r.a().d(this.f53623o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Dh(Boolean bool) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Eh(Integer num) throws Exception {
    }
}
