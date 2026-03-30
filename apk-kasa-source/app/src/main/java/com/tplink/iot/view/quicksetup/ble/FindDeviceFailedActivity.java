package com.tplink.iot.view.quicksetup.ble;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.extension.w;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.base.c;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.common.SetupSuccessActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libutility.enumerate.EnumDeviceType;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class FindDeviceFailedActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBean f55716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f55717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPRefreshableButton2 f55718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f55719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickSetupViewModel f55720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f55721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f55722g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f55723i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f55724k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f55725o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TPMaterialDialogV2 f55726p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f55727q = 0;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                FindDeviceFailedActivity.this.gh();
            } else {
                FindDeviceFailedActivity.this.jh();
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55729a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f55729a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55729a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55729a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55729a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gh() {
        TPRefreshableButton2 tPRefreshableButton2 = this.f55718c;
        if (tPRefreshableButton2 != null) {
            tPRefreshableButton2.setText(getString(R.string.try_again));
            this.f55718c.h();
        }
    }

    private void hh() {
        this.f55727q = System.currentTimeMillis();
        this.f55720e.o0(this.f55716a.getResultDeviceIdMD5(), this.f55724k, this.f55725o);
    }

    private void ih() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55716a = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
        this.f55717b = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
    }

    private void initView() {
        j.n0(this, (TextView) findViewById(R.id.tv_contact_us), this.f55721f);
        ((ImageView) findViewById(R.id.img_close)).setOnClickListener(this);
        ViewStub viewStub = (ViewStub) findViewById(R.id.ble_pairing_failed_tips_container);
        viewStub.setLayoutResource(gx.a.d(this.f55722g, this.f55721f));
        this.f55719d = viewStub.inflate();
        lh();
        View viewFindViewById = this.f55719d.findViewById(R.id.failed_to_connect_one);
        QuickSetupInfoBean quickSetupInfoBean = this.f55716a;
        String ssid = quickSetupInfoBean != null ? quickSetupInfoBean.getSsid() : null;
        if (ssid == null) {
            ssid = "";
        }
        String string = getString(R.string.quicksetup_connected_network_and_tablet, ssid);
        if (viewFindViewById instanceof PointTextView) {
            w0.e((PointTextView) viewFindViewById, string, ssid, ContextCompat.getColor(this, R.color.common_iot_purple));
        } else if (viewFindViewById instanceof TextView) {
            w0.d((TextView) viewFindViewById, string, ssid, ContextCompat.getColor(this, R.color.common_iot_purple));
        }
        TPRefreshableButton2 tPRefreshableButton2 = (TPRefreshableButton2) findViewById(R.id.btn_bottom);
        this.f55718c = tPRefreshableButton2;
        tPRefreshableButton2.setText(getString(R.string.try_again));
        this.f55718c.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh() {
        CommonQuickSetupBean commonQuickSetupBean;
        QuickSetupInfoBean quickSetupInfoBean = this.f55716a;
        if (quickSetupInfoBean != null) {
            if (this.f55724k) {
                quickSetupInfoBean.setDeviceIdMD5(quickSetupInfoBean.getResultDeviceIdMD5());
            }
            commonQuickSetupBean = new CommonQuickSetupBean(this.f55716a.getDeviceIdMD5(), this.f55716a.getComponentResult());
        } else {
            commonQuickSetupBean = null;
        }
        SetupSuccessActivity.oh(this, commonQuickSetupBean, this.f55717b, 0L);
        nh();
        finish();
    }

    private void kh() {
        ((ImageView) this.f55719d.findViewById(R.id.img_ble_state)).setImageResource(c.L0(this.f55721f));
        w.d(this.f55719d.findViewById(R.id.tv_reset_title1), getString(c.G(this.f55721f)));
        w.d(this.f55719d.findViewById(R.id.tv_reset_title2), getString(c.H(this.f55721f)));
    }

    private void lh() {
        int i11 = b.f55729a[ix.b.l(this.f55721f).ordinal()];
        if (i11 == 1 || i11 == 2) {
            kh();
        } else if (i11 == 3 || i11 == 4) {
            mh();
        }
    }

    private void mh() {
        l.q(this, this.f55719d.findViewById(R.id.tv_reset_hint));
        ImageView imageView = (ImageView) this.f55719d.findViewById(R.id.iv_reset);
        if (imageView != null) {
            imageView.setImageResource(l.i(this.f55721f));
        }
    }

    private void nh() {
        if (this.f55716a != null) {
            s.Z(this.f55716a.getDeviceType(), this.f55716a.getDeviceModel(), this.f55716a.getDeviceIdMD5(), (int) ((System.currentTimeMillis() - this.f55727q) / 1000));
        }
    }

    public static void oh(Context context, QuickSetupInfoBean quickSetupInfoBean, QuickSetupDeviceInfoBean quickSetupDeviceInfoBean) {
        Intent intent = new Intent(context, (Class<?>) FindDeviceFailedActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_info_bean", quickSetupInfoBean);
        bundle.putSerializable("device_info", quickSetupDeviceInfoBean);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void ph() {
        this.f55720e.C0().observe(this, new a());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        qh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            hh();
        } else {
            if (id2 != R.id.img_close) {
                return;
            }
            qh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_find_device_failed);
        ih();
        QuickSetupInfoBean quickSetupInfoBean = this.f55716a;
        if (quickSetupInfoBean != null) {
            this.f55723i = quickSetupInfoBean.getDeviceIdMD5();
            this.f55721f = this.f55716a.getDeviceModel();
            this.f55722g = this.f55716a.getDeviceType();
        }
        this.f55724k = j.R(this.f55716a);
        this.f55725o = j.d0(this.f55716a);
        if (this.f55724k) {
            QuickSetupInfoBean quickSetupInfoBean2 = this.f55716a;
            this.f55720e = (QuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBean2 == null ? "" : quickSetupInfoBean2.getDeviceIdMD5())).get(QuickSetupViewModel.class);
        } else {
            this.f55720e = (QuickSetupViewModel) ViewModelProviders.of(this).get(QuickSetupViewModel.class);
        }
        initView();
        ph();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (k.a() == 0) {
            return;
        }
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55726p;
        if (tPMaterialDialogV2 != null && tPMaterialDialogV2.isShowing()) {
            this.f55726p.dismiss();
        }
        this.f55720e.e0();
        if (this.f55724k) {
            this.f55720e.o1(this.f55723i);
        }
        gh();
        super.onDestroy();
    }

    public void qh() {
        this.f55726p = j.s0(this);
    }
}
