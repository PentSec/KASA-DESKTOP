package com.tplink.iot.view.quicksetup.firmware;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityAutoUpdateHintBinding;
import com.tplink.iot.devices.dimmerplug.view.DimmerPlugConnectLampsActivity;
import com.tplink.iot.devices.lightstrip.view.LightStripPlacementGuideActivity;
import com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingTestActivity;
import com.tplink.iot.kasadevices.kasahub.view.KasaHubAddChildDeviceActivity;
import com.tplink.iot.view.iothub.HubAddChildDeviceActivity;
import com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateTimePickerDialog;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QsFirmwareViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.v;
import ix.a;
import java.util.LinkedHashMap;
import java.util.Map;
import jr.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import uo.s;
import wq.c;

/* JADX INFO: compiled from: AutoUpdateHintActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ;2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0016B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006<"}, d2 = {"Lcom/tplink/iot/view/quicksetup/firmware/AutoUpdateHintActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog$a;", "Lpf0/j;", "eh", "kh", "ih", "hh", "gh", "jh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "", "startTimeIndex", "J2", "onBackPressed", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "a", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "commonQuickSetupBean", "", "b", "Ljava/lang/String;", "mDeviceIdMD5", "c", "mDeviceModel", "Lcom/tplink/iot/databinding/ActivityAutoUpdateHintBinding;", "d", "Lcom/tplink/iot/databinding/ActivityAutoUpdateHintBinding;", "mBinding", "Lcom/tplink/iot/viewmodel/quicksetup/QsFirmwareViewModel;", "e", "Lcom/tplink/iot/viewmodel/quicksetup/QsFirmwareViewModel;", "viewModel", "", "f", "Z", "is24HourFormat", "", "g", "[Ljava/lang/String;", "mTimeRangeArr", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog;", "i", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog;", "mTimePickerDialog", "k", "I", "mTime", "fh", "()Z", "mIsFromDiscovery", "<init>", "()V", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoUpdateHintActivity extends BaseActivity implements View.OnClickListener, AutoUpdateTimePickerDialog.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private CommonQuickSetupBean commonQuickSetupBean;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ActivityAutoUpdateHintBinding mBinding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private QsFirmwareViewModel viewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean is24HourFormat;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String[] mTimeRangeArr;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private AutoUpdateTimePickerDialog mTimePickerDialog;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f56392o = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mTime = 180;

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.firmware.AutoUpdateHintActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AutoUpdateHintActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/quicksetup/firmware/AutoUpdateHintActivity$a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "quickSetupInfoBean", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context context, CommonQuickSetupBean quickSetupInfoBean) {
            j.h(context, "context");
            j.h(quickSetupInfoBean, "quickSetupInfoBean");
            Intent intent = new Intent(context, (Class<?>) AutoUpdateHintActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("common_quick_setup_bean", quickSetupInfoBean);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void eh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.commonQuickSetupBean = (CommonQuickSetupBean) extras.getSerializable("common_quick_setup_bean");
    }

    private final boolean fh() {
        CommonQuickSetupBean commonQuickSetupBean = this.commonQuickSetupBean;
        if (commonQuickSetupBean != null) {
            return commonQuickSetupBean.isFromQuickDiscovery();
        }
        return false;
    }

    private final void gh() {
        Intent intentC;
        if (c.e(this.mDeviceModel)) {
            intentC = DimmerPlugConnectLampsActivity.INSTANCE.a(this, this.mDeviceIdMD5, true, this.commonQuickSetupBean);
        } else if (yc0.c.z(this.mDeviceModel)) {
            WiFiSwitchDimmingTestActivity.Companion companion = WiFiSwitchDimmingTestActivity.INSTANCE;
            QsFirmwareViewModel qsFirmwareViewModel = this.viewModel;
            if (qsFirmwareViewModel == null) {
                j.y("viewModel");
                qsFirmwareViewModel = null;
            }
            String strB = qsFirmwareViewModel.B();
            j.g(strB, "viewModel.dimmerDeviceIdMd5");
            intentC = WiFiSwitchDimmingTestActivity.Companion.c(companion, this, strB, true, null, 8, null);
        } else {
            intentC = WiFiSwitchDimmingTestActivity.Companion.c(WiFiSwitchDimmingTestActivity.INSTANCE, this, this.mDeviceIdMD5, true, null, 8, null);
        }
        startActivity(intentC);
    }

    private final void hh() {
        a.d(this, fh());
    }

    private final void ih() {
        QsFirmwareViewModel qsFirmwareViewModel = this.viewModel;
        QsFirmwareViewModel qsFirmwareViewModel2 = null;
        if (qsFirmwareViewModel == null) {
            j.y("viewModel");
            qsFirmwareViewModel = null;
        }
        if (qsFirmwareViewModel.H()) {
            gh();
            return;
        }
        if (b.i(this.mDeviceModel)) {
            jh();
            return;
        }
        QsFirmwareViewModel qsFirmwareViewModel3 = this.viewModel;
        if (qsFirmwareViewModel3 == null) {
            j.y("viewModel");
            qsFirmwareViewModel3 = null;
        }
        if (!qsFirmwareViewModel3.G()) {
            hh();
            return;
        }
        QsFirmwareViewModel qsFirmwareViewModel4 = this.viewModel;
        if (qsFirmwareViewModel4 == null) {
            j.y("viewModel");
        } else {
            qsFirmwareViewModel2 = qsFirmwareViewModel4;
        }
        if (qsFirmwareViewModel2.I()) {
            KasaHubAddChildDeviceActivity.vh(this, this.mDeviceIdMD5, false, true);
        } else {
            HubAddChildDeviceActivity.wh(this, this.mDeviceIdMD5, false, true);
        }
    }

    private final void jh() {
        String str = this.mDeviceModel;
        if (str != null) {
            LightStripPlacementGuideActivity.INSTANCE.b(this, str, true, fh());
        }
    }

    private final void kh() {
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialog = this.mTimePickerDialog;
        if (autoUpdateTimePickerDialog != null) {
            j.e(autoUpdateTimePickerDialog);
            if (autoUpdateTimePickerDialog.isVisible()) {
                return;
            }
        }
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialogJc = AutoUpdateTimePickerDialog.Jc(this.mTime, this.is24HourFormat);
        this.mTimePickerDialog = autoUpdateTimePickerDialogJc;
        if (autoUpdateTimePickerDialogJc != null) {
            autoUpdateTimePickerDialogJc.Lc(this);
        }
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialog2 = this.mTimePickerDialog;
        if (autoUpdateTimePickerDialog2 != null) {
            autoUpdateTimePickerDialog2.show(getSupportFragmentManager(), (String) null);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateTimePickerDialog.a
    public void J2(int i11) {
        this.mTime = i11 * 60;
        ActivityAutoUpdateHintBinding activityAutoUpdateHintBinding = this.mBinding;
        String[] strArr = null;
        if (activityAutoUpdateHintBinding == null) {
            j.y("mBinding");
            activityAutoUpdateHintBinding = null;
        }
        TextView textView = activityAutoUpdateHintBinding.f25665a;
        String[] strArr2 = this.mTimeRangeArr;
        if (strArr2 == null) {
            j.y("mTimeRangeArr");
        } else {
            strArr = strArr2;
        }
        textView.setText(strArr[i11]);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        QsFirmwareViewModel qsFirmwareViewModel = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.btn_got_it) {
            if (numValueOf != null && numValueOf.intValue() == R.id.auto_update_time) {
                kh();
                return;
            }
            return;
        }
        QsFirmwareViewModel qsFirmwareViewModel2 = this.viewModel;
        if (qsFirmwareViewModel2 == null) {
            j.y("viewModel");
        } else {
            qsFirmwareViewModel = qsFirmwareViewModel2;
        }
        qsFirmwareViewModel.L(this.mTime);
        ih();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        String[] strArrE;
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_auto_update_hint);
        j.g(contentView, "setContentView(this, R.l…ctivity_auto_update_hint)");
        this.mBinding = (ActivityAutoUpdateHintBinding) contentView;
        eh();
        CommonQuickSetupBean commonQuickSetupBean = this.commonQuickSetupBean;
        ActivityAutoUpdateHintBinding activityAutoUpdateHintBinding = null;
        String deviceIdMD5 = commonQuickSetupBean != null ? commonQuickSetupBean.getDeviceIdMD5() : null;
        if (deviceIdMD5 == null) {
            deviceIdMD5 = "";
        }
        this.mDeviceIdMD5 = deviceIdMD5;
        this.mDeviceModel = com.tplink.iot.view.quicksetup.base.j.u(this.commonQuickSetupBean);
        this.viewModel = (QsFirmwareViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, this.mDeviceIdMD5)).get(QsFirmwareViewModel.class);
        boolean zU = y.u(this);
        this.is24HourFormat = zU;
        if (zU) {
            strArrE = v.f();
            j.g(strArrE, "getAutoUpdateTimeRangeList24Hour()");
        } else {
            strArrE = v.e();
            j.g(strArrE, "getAutoUpdateTimeRangeList()");
        }
        this.mTimeRangeArr = strArrE;
        ActivityAutoUpdateHintBinding activityAutoUpdateHintBinding2 = this.mBinding;
        if (activityAutoUpdateHintBinding2 == null) {
            j.y("mBinding");
            activityAutoUpdateHintBinding2 = null;
        }
        TextView textView = activityAutoUpdateHintBinding2.f25665a;
        String[] strArr = this.mTimeRangeArr;
        if (strArr == null) {
            j.y("mTimeRangeArr");
            strArr = null;
        }
        textView.setText(strArr[3]);
        activityAutoUpdateHintBinding2.f25665a.setOnClickListener(this);
        activityAutoUpdateHintBinding2.f25666b.setOnClickListener(this);
        TextView tvHubTip = activityAutoUpdateHintBinding2.f25670f;
        j.g(tvHubTip, "tvHubTip");
        QsFirmwareViewModel qsFirmwareViewModel = this.viewModel;
        if (qsFirmwareViewModel == null) {
            j.y("viewModel");
            qsFirmwareViewModel = null;
        }
        tvHubTip.setVisibility(qsFirmwareViewModel.G() ? 0 : 8);
        if (m.i()) {
            ActivityAutoUpdateHintBinding activityAutoUpdateHintBinding3 = this.mBinding;
            if (activityAutoUpdateHintBinding3 == null) {
                j.y("mBinding");
            } else {
                activityAutoUpdateHintBinding = activityAutoUpdateHintBinding3;
            }
            activityAutoUpdateHintBinding.f25667c.setVisibility(8);
        }
        s.o(this.commonQuickSetupBean);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
