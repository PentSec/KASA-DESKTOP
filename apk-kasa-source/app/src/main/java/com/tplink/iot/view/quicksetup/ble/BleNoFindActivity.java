package com.tplink.iot.view.quicksetup.ble;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.extension.w;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.quicksetup.base.ble.d;
import com.tplink.iot.view.quicksetup.base.c;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libutility.enumerate.EnumDeviceType;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class BleNoFindActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f55650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPMaterialDialogV2 f55651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55652c;

    class a implements TPMaterialDialogV2.d {
        a() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            s.i(EnumDeviceType.TAPO_PLUG.getDeviceType(), BleNoFindActivity.this.f55652c, "NotFindDevicePage");
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55654a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f55654a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55654a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55654a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55654a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void gh() {
        if (!d.f(this)) {
            startActivityForResult(new Intent(this, (Class<?>) BleAllowActivity.class), 501);
        } else if (d.b(this)) {
            ih();
        } else {
            startActivityForResult(new Intent(this, (Class<?>) LocationAllowActivity.class), 500);
        }
    }

    private void hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55652c = extras.getString("device_model");
    }

    private void ih() {
        setResult(-1);
        finish();
    }

    private void initView() {
        j.n0(this, (TextView) findViewById(R.id.tv_contact_us), this.f55652c);
        Button button = (Button) findViewById(R.id.btn_bottom);
        button.setText(getString(R.string.try_again));
        button.setOnClickListener(this);
        ((ImageView) findViewById(R.id.img_close)).setOnClickListener(this);
        ViewStub viewStub = (ViewStub) findViewById(R.id.ble_no_find_tips_container);
        viewStub.setLayoutResource(gx.a.c(this.f55652c));
        this.f55650a = viewStub.inflate();
        kh();
    }

    private void jh() {
        PointTextView pointTextView = (PointTextView) this.f55650a.findViewById(R.id.tv_ffs_hint);
        int iF = c.F(this.f55652c);
        String string = getString(R.string.ffs_set_it_up_again);
        w0.j(pointTextView.getContentTextView(), getString(R.string.ffs_check_led_status_or_troubleshooting, getString(iF), string), string, ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: dx.d
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f74861a.mh();
            }
        });
        if (!c.O1(this.f55652c)) {
            pointTextView.setVisibility(8);
        }
        if (c.P1(this.f55652c)) {
            View viewFindViewById = this.f55650a.findViewById(R.id.tv_ble_hint1);
            viewFindViewById.setVisibility(0);
            w.d(viewFindViewById, m.i() ? getString(R.string.quicksetup_no_find_disable_after_15min, 15) : getString(R.string.ble_device_bluetooth_disable_after_several_minutes, 15));
            View viewFindViewById2 = this.f55650a.findViewById(R.id.tv_ble_hint2);
            viewFindViewById2.setVisibility(0);
            w.d(viewFindViewById2, m.i() ? getString(R.string.quicksetup_no_find_ecosystem) : getString(R.string.ble_check_if_add_device_to_another_ecosystem));
        }
        w.d(this.f55650a.findViewById(R.id.tv_reset_hint), c.h1(this, this.f55652c));
        View viewFindViewById3 = this.f55650a.findViewById(R.id.tv_ble_hint3);
        if (viewFindViewById3 != null && gx.a.f(this.f55652c)) {
            viewFindViewById3.setVisibility(0);
        }
        ph();
    }

    private void kh() {
        int i11 = b.f55654a[ix.b.l(this.f55652c).ordinal()];
        if (i11 == 1 || i11 == 2) {
            jh();
        } else if (i11 == 3 || i11 == 4) {
            lh();
        }
    }

    private void lh() {
        if (yc0.c.y(this.f55652c)) {
            View viewFindViewById = this.f55650a.findViewById(R.id.tv_ble_hint1);
            viewFindViewById.setVisibility(0);
            w.d(viewFindViewById, getString(R.string.quicksetup_no_find_disable_after_15min_restart, 15));
            this.f55650a.findViewById(R.id.tv_ble_hint2).setVisibility(0);
        }
        TextView textView = (TextView) this.f55650a.findViewById(R.id.tv_reset_hint);
        if (l.n(this.f55652c)) {
            textView.setText(getString(R.string.ks240_offline_troubleshooting_press_and_hold_reset_button_to_reset_hint, 5));
        } else {
            l.q(this, textView);
        }
        ph();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh() {
        com.tplink.iot.view.quicksetup.base.d.p(this, this.f55652c);
    }

    public static void nh(Activity activity, String str, int i11) {
        Intent intent = new Intent(activity, (Class<?>) BleNoFindActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device_model", str);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, i11);
    }

    private void oh() {
        j.q0(this, new a());
    }

    private void ph() {
        w.f(this.f55650a.findViewById(R.id.ll_ob_type), j.c0(this.f55652c));
        w.f(this.f55650a.findViewById(R.id.image_version_tips), false);
        w.d(this.f55650a.findViewById(R.id.tv_ob_type), getString(R.string.ob_opt_confirm_correct_device_version));
        w.d(this.f55650a.findViewById(R.id.tv_choose_version_tips), getString(R.string.ob_opt_select_correct_mode_tips));
        View viewFindViewById = this.f55650a.findViewById(R.id.tv_action_switch_ob_version);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 500 && i12 == -1) {
            ih();
        } else if (i11 == 501 && i12 == -1) {
            ih();
        } else {
            super.onActivityResult(i11, i12, intent);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        oh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            gh();
        } else if (id2 == R.id.img_close) {
            oh();
        } else {
            if (id2 != R.id.tv_action_switch_ob_version) {
                return;
            }
            j.M(this, this.f55652c);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_ble_no_find);
        hh();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55651b;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            return;
        }
        this.f55651b.dismiss();
    }
}
