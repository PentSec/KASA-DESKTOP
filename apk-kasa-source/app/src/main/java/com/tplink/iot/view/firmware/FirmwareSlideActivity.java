package com.tplink.iot.view.firmware;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.errorwiring.CheckKS230WiringActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.iot.adapter.firmware.FirmwareMainAdapter;
import com.tplink.iot.model.firmware.IotSeriesBean;
import com.tplink.iot.viewmodel.firmware.FirmwareSlideViewModel;
import com.tplink.iot.widget.ListContentLongDialog;
import com.tplink.iot.widget.g;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import fv.p;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import uo.l;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class FirmwareSlideActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PullToRefreshContainer f50184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f50185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f50186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f50187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f50188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView f50189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPCircleProgressBar f50190g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f50191i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f50192k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private FirmwareMainAdapter f50193o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private FirmwareSlideViewModel f50195q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<IotSeriesBean> f50196r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ListContentLongDialog f50197s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<IotSeriesBean> f50194p = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f50198v = false;

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            CheckKS230WiringActivity.oh(FirmwareSlideActivity.this);
        }
    }

    private void Ah() {
        Intent intent = getIntent();
        l.c(intent != null ? intent.getStringExtra("entry") : "");
    }

    public static void Bh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) FirmwareSlideActivity.class);
        intent.putExtra("entry", str);
        context.startActivity(intent);
    }

    private void Ch() {
        if (!g0.g(this)) {
            f0.F(this, R.string.home_network_unstable);
        }
    }

    private void Dh(int i11) {
        if (this.f50198v) {
            return;
        }
        this.f50198v = true;
        new TPMaterialDialogV3.Builder(this).i(getString(i11)).o(R.string.common_ok, new TPMaterialDialogV3.d() { // from class: fv.h
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                this.f76174a.uh(view);
            }
        }).show();
    }

    private void Eh() {
        this.f50195q.v().observe(this, new Observer() { // from class: fv.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76168a.vh((List) obj);
            }
        });
        this.f50195q.y().observe(this, new Observer() { // from class: fv.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76169a.wh((Boolean) obj);
            }
        });
        this.f50195q.w().observe(this, new Observer() { // from class: fv.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76170a.xh((Boolean) obj);
            }
        });
        this.f50195q.z().observe(this, new Observer() { // from class: fv.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76171a.yh((Boolean) obj);
            }
        });
        this.f50195q.u().observe(this, new Observer() { // from class: fv.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76172a.ph((p20.a) obj);
            }
        });
        this.f50195q.t().observe(this, new Observer() { // from class: fv.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76173a.zh((Pair) obj);
            }
        });
    }

    private void Fh(List<IotSeriesBean> list) {
        oh();
        if (list == null || list.size() == 0) {
            this.f50191i.setVisibility(8);
            this.f50188e.setVisibility(8);
            this.f50189f.setVisibility(8);
            this.f50186c.setVisibility(0);
            this.f50187d.setVisibility(0);
            return;
        }
        this.f50191i.setVisibility(0);
        this.f50187d.setVisibility(8);
        this.f50186c.setVisibility(0);
        this.f50188e.setVisibility(0);
        this.f50189f.setVisibility(0);
        this.f50193o.t(list);
    }

    private int getLayoutId() {
        return m.i() ? R.layout.activity_firmware_slide_kasa : R.layout.activity_firmware_slide;
    }

    private void oh() {
        this.f50190g.i();
        this.f50185b.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph(@Nullable p20.a<n<List<String>>> aVar) {
        n<List<String>> nVarA;
        if (aVar == null || (nVarA = aVar.a()) == null) {
            return;
        }
        int iB = nVarA.b();
        if (iB == 2) {
            f0.A(this, R.string.common_operation_failed);
            return;
        }
        if (iB == 1) {
            ListContentLongDialog listContentLongDialog = this.f50197s;
            if (listContentLongDialog == null || !listContentLongDialog.isShowing()) {
                List<String> listA = nVarA.a();
                List<String> listK = this.f50195q.K(nVarA.a());
                final FirmwareSlideViewModel firmwareSlideViewModel = this.f50195q;
                Objects.requireNonNull(firmwareSlideViewModel);
                ListContentLongDialog listContentLongDialogB = p.b(this, listA, listK, new yf0.l() { // from class: fv.i
                    @Override // yf0.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(firmwareSlideViewModel.B((String) obj));
                    }
                });
                this.f50197s = listContentLongDialogB;
                listContentLongDialogB.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fv.j
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.f76176a.sh(dialogInterface);
                    }
                });
                this.f50197s.show();
            }
        }
    }

    private void rh() {
        setToolbarTitle(R.string.firmware_slide_update_title);
        this.f50184a = (PullToRefreshContainer) findViewById(R.id.refresh_layout);
        this.f50190g = (TPCircleProgressBar) findViewById(R.id.circle_progress_bar);
        this.f50185b = findViewById(R.id.layout_loading);
        this.f50187d = findViewById(R.id.layout_empty);
        this.f50186c = findViewById(R.id.layout_result);
        this.f50189f = (RecyclerView) findViewById(R.id.recycler_view);
        this.f50191i = (TextView) findViewById(R.id.tv_not_power_off_hint);
        this.f50188e = findViewById(R.id.ll_bottom_button);
        this.f50192k = findViewById(R.id.btn_update_all);
        this.f50190g.setProgressBarColor(ContextCompat.getColor(this, R.color.common_iot_light_gray));
        this.f50184a.setHeader(new g());
        this.f50184a.setEnableHeader(true);
        this.f50184a.setEnableFooter(false);
        this.f50184a.setListener(new a());
        this.f50192k.setOnClickListener(this);
        this.f50189f.setLayoutManager(new LinearLayoutManager(this));
        FirmwareMainAdapter firmwareMainAdapter = new FirmwareMainAdapter(this, this.f50194p);
        this.f50193o = firmwareMainAdapter;
        this.f50189f.setAdapter(firmwareMainAdapter);
        this.f50193o.u(new FirmwareMainAdapter.c() { // from class: fv.a
            @Override // com.tplink.iot.adapter.firmware.FirmwareMainAdapter.c
            public final void a() {
                this.f76167a.th();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(DialogInterface dialogInterface) {
        this.f50197s = null;
    }

    private void showLoadingView() {
        this.f50186c.setVisibility(8);
        this.f50185b.setVisibility(0);
        this.f50190g.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void th() {
        this.f50195q.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(View view) {
        this.f50198v = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(List list) {
        this.f50196r = list;
        Fh(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            showLoadingView();
        } else {
            oh();
            Ch();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh(Boolean bool) {
        if (bool == null || bool.booleanValue()) {
            return;
        }
        this.f50184a.A();
        Ch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(Boolean bool) {
        this.f50192k.setEnabled(bool != null && bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(Pair pair) {
        int iIntValue = ((Integer) pair.getSecond()).intValue();
        if (iIntValue == -3004) {
            Dh(R.string.robot_fw_update_failed);
        } else if (iIntValue == -3008) {
            Dh(R.string.robot_power_switch_turn_off);
        } else if (iIntValue == -3001) {
            Dh(R.string.robot_operation_start_clean_failed_low_battery);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_update_all) {
            this.f50195q.J(this.f50196r);
            l.a();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        this.f50195q = (FirmwareSlideViewModel) ViewModelProviders.of(this).get(FirmwareSlideViewModel.class);
        rh();
        Eh();
        this.f50195q.A();
        Ah();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        FirmwareSlideViewModel firmwareSlideViewModel = this.f50195q;
        if (firmwareSlideViewModel != null) {
            firmwareSlideViewModel.s();
        }
        super.onDestroy();
    }

    public void qh(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(str));
        ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).b3();
        if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
            ((ALKasaDevice) baseALIoTDeviceW0).getDeviceContext().setDeviceCheckState(1);
            AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) getSupportFragmentManager().findFragmentByTag("TAG_WIRING_ISSUE_DIALOG");
            if (alertStyleDialogFragmentGd == null) {
                View viewInflate = LayoutInflater.from(this).inflate(R.layout.view_wiring_issue_alert_msg, (ViewGroup) null);
                ((TextView) viewInflate.findViewById(R.id.message)).setText(getString(R.string.ks230_wiring_state_abnormal_alert_msg, baseALIoTDeviceW0.getDeviceName()));
                alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", "", AlertStyleDialogFragment.Lc(this).setCancelable(false).setView(viewInflate).setPositiveButton(R.string.text_troubleshooting, new b()).setNegativeButton(R.string.text_later, (DialogInterface.OnClickListener) null));
            }
            if (alertStyleDialogFragmentGd.isVisible()) {
                return;
            }
            alertStyleDialogFragmentGd.sd(this, "TAG_WIRING_ISSUE_DIALOG");
        }
    }

    class a implements PullToRefreshContainer.f {
        a() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            FirmwareSlideActivity.this.f50195q.G();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
