package com.tplink.iot.view.firmware;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.model.firmware.EnumIoTSeriesState;
import com.tplink.iot.model.firmware.IotSeriesBean;
import com.tplink.iot.viewmodel.firmware.FirmwareSlideDetailViewModel;
import com.tplink.iot.viewmodel.firmware.factory.IotFirmwareViewModelFactory;
import com.tplink.iot.widget.FirmwareDetailLayout;
import com.tplink.iot.widget.ProgressBarButton;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import fv.p;
import java.util.List;
import java.util.Objects;
import lt.h0;
import x7.i;
import yf0.l;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class FirmwareSlideDetailActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f50201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f50202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f50203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f50204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f50205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f50206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f50207g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f50208i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FirmwareDetailLayout f50209k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private FirmwareDetailLayout f50210o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private FirmwareDetailLayout f50211p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private FirmwareDetailLayout f50212q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ProgressBarButton f50213r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private IotSeriesBean f50214s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private FirmwareSlideDetailViewModel f50215v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f50216w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f50217x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f50218y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private KasaUserFormFactors f50219z;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f50220a;

        static {
            int[] iArr = new int[EnumIoTSeriesState.values().length];
            f50220a = iArr;
            try {
                iArr[EnumIoTSeriesState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50220a[EnumIoTSeriesState.CHECKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50220a[EnumIoTSeriesState.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50220a[EnumIoTSeriesState.SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50220a[EnumIoTSeriesState.INSTALLING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh(@Nullable p20.a<n<List<String>>> aVar) {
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
            List<String> listA = nVarA.a();
            List<String> listY = this.f50215v.y(nVarA.a());
            final FirmwareSlideDetailViewModel firmwareSlideDetailViewModel = this.f50215v;
            Objects.requireNonNull(firmwareSlideDetailViewModel);
            p.b(this, listA, listY, new l() { // from class: fv.n
                @Override // yf0.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(firmwareSlideDetailViewModel.t((String) obj));
                }
            }).show();
        }
    }

    private void ih() {
        setToolbarTitle(R.string.firmware_slide_update_title);
        this.f50202b = (ImageView) findViewById(R.id.iv_iot_series_avatar);
        this.f50203c = (TextView) findViewById(R.id.tv_iot_series_name);
        this.f50204d = (TextView) findViewById(R.id.tv_iot_series_update_instr);
        this.f50206f = findViewById(R.id.ll_new_version_info);
        this.f50207g = (TextView) findViewById(R.id.tv_new_version);
        this.f50208i = (TextView) findViewById(R.id.tv_what_new);
        this.f50205e = (TextView) findViewById(R.id.tv_not_power_off_hint);
        this.f50209k = (FirmwareDetailLayout) findViewById(R.id.fdl_success);
        this.f50210o = (FirmwareDetailLayout) findViewById(R.id.fdl_failed);
        this.f50211p = (FirmwareDetailLayout) findViewById(R.id.fdl_battery_disallow);
        this.f50212q = (FirmwareDetailLayout) findViewById(R.id.fdl_transfer_failed);
        this.f50209k.setMode(1);
        this.f50210o.setMode(2);
        this.f50211p.setMode(3);
        this.f50212q.setMode(4);
        ProgressBarButton progressBarButton = (ProgressBarButton) findViewById(R.id.btn_bottom_update);
        this.f50213r = progressBarButton;
        progressBarButton.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh(IotSeriesBean iotSeriesBean) {
        this.f50214s = iotSeriesBean;
        nh(iotSeriesBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(Integer num) {
        this.f50210o.setMode(num.intValue());
        nh(this.f50214s);
    }

    private void lh(IotSeriesBean iotSeriesBean) {
        int i11 = a.f50220a[iotSeriesBean.getCurrentState().ordinal()];
        if (i11 == 1) {
            this.f50213r.setModeAndTextParams(0, getString(R.string.fw_update_now));
            return;
        }
        if (i11 == 2) {
            this.f50213r.setModeAndTextParams(2, getString(R.string.firmware_checking));
            return;
        }
        if (i11 == 3) {
            this.f50213r.setProgressModeAndTextParams(iotSeriesBean.getProgress(), String.format(getString(R.string.fw_downloading_prefix), iotSeriesBean.getProgress() + "%"));
            return;
        }
        if (i11 != 4) {
            if (i11 != 5) {
                return;
            }
            this.f50213r.setModeAndTextParams(2, getString(R.string.fw_installing));
        } else {
            if (this.f50217x == this.f50216w) {
                if (this.f50218y == 0) {
                    this.f50213r.setModeAndTextParams(0, getString(R.string.common_done));
                } else {
                    this.f50213r.setModeAndTextParams(4, getString(R.string.common_waiting));
                }
            } else {
                this.f50213r.setModeAndTextParams(0, getString(R.string.try_again));
            }
            uo.l.b(iotSeriesBean);
        }
    }

    private void mh() {
        this.f50215v.s().observe(this, new Observer() { // from class: fv.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76177a.jh((IotSeriesBean) obj);
            }
        });
        this.f50215v.r().observe(this, new Observer() { // from class: fv.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76178a.hh((p20.a) obj);
            }
        });
        this.f50215v.q().observe(this, new Observer() { // from class: fv.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76179a.kh((Integer) obj);
            }
        });
    }

    private void nh(IotSeriesBean iotSeriesBean) {
        if (iotSeriesBean == null) {
            return;
        }
        if (h0.d(iotSeriesBean).booleanValue()) {
            this.f50205e.setVisibility(8);
        }
        this.f50216w = iotSeriesBean.getIoTDeviceStateList().size();
        this.f50217x = iotSeriesBean.getSuccessCount();
        this.f50218y = iotSeriesBean.getDownloadedButNotTransferredList().size();
        String strA = h0.a(this, iotSeriesBean, true);
        String strA2 = h0.a(this, iotSeriesBean, false);
        this.f50202b.setImageResource(q.k(iotSeriesBean.getCountrySpecs(), iotSeriesBean.getModel(), h0.b(iotSeriesBean), this.f50219z));
        this.f50203c.setText(iotSeriesBean.getModel());
        this.f50208i.setText(iotSeriesBean.getReleaseNote());
        if (n00.a.d(this)) {
            this.f50208i.setTextDirection(3);
            this.f50208i.setGravity(5);
        }
        this.f50207g.setText(String.format(getString(R.string.fw_new_firmware_version_with_version), q.B(iotSeriesBean.getNewVersion())));
        EnumIoTSeriesState currentState = iotSeriesBean.getCurrentState();
        EnumIoTSeriesState enumIoTSeriesState = EnumIoTSeriesState.SUCCESS;
        this.f50206f.setVisibility(currentState == enumIoTSeriesState && this.f50217x == this.f50216w && this.f50218y == 0 ? 8 : 0);
        if (iotSeriesBean.getCurrentState() != enumIoTSeriesState) {
            this.f50204d.setVisibility(0);
            this.f50204d.setTextColor(ContextCompat.getColor(this, R.color.common_iot_dark_black));
            this.f50204d.setText(this.f50216w == 1 ? String.format(getString(R.string.firmware_series_update_text_format_2), strA) : String.format(getString(R.string.firmware_series_update_text_format), Integer.valueOf(this.f50216w), strA2));
        } else {
            int i11 = this.f50217x;
            if (i11 == this.f50216w) {
                this.f50204d.setVisibility(0);
                this.f50204d.setTextColor(ContextCompat.getColor(this, R.color.common_iot_green));
                this.f50204d.setText(R.string.firmware_update_complete);
            } else if (i11 == 0) {
                this.f50204d.setVisibility(0);
                this.f50204d.setTextColor(ContextCompat.getColor(this, R.color.common_iot_red));
                this.f50204d.setText(R.string.firmware_update_failed);
            } else {
                this.f50204d.setVisibility(8);
            }
        }
        this.f50209k.setIotSeriesBean(iotSeriesBean);
        this.f50210o.setIotSeriesBean(iotSeriesBean);
        this.f50211p.setIotSeriesBean(iotSeriesBean);
        this.f50212q.setIotSeriesBean(iotSeriesBean);
        lh(iotSeriesBean);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_bottom_update) {
            IotSeriesBean iotSeriesBean = this.f50214s;
            if (iotSeriesBean != null && iotSeriesBean.getCurrentState() == EnumIoTSeriesState.SUCCESS && this.f50217x == this.f50216w) {
                onBackPressed();
            } else {
                this.f50215v.w();
                uo.l.a();
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_firmware_slide_detail);
        this.f50201a = getIntent().getStringExtra("series_key");
        this.f50215v = (FirmwareSlideDetailViewModel) ViewModelProviders.of(this, new IotFirmwareViewModelFactory(this, this.f50201a)).get(FirmwareSlideDetailViewModel.class);
        KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) i.u().h().get(KasaUserFormFactors.class);
        this.f50219z = kasaUserFormFactors;
        kasaUserFormFactors.init();
        ih();
        mh();
    }
}
