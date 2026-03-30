package com.tplink.iot.kasadevices.kasatrv.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.databinding.ActivityKasaTrvSetProgressCalibrationBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetProgressCalibrationActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: KasaTRVSetProgressCalibrationActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\u0012\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0014\u001a\u00020\u0005H\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSetProgressCalibrationActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvSetProgressCalibrationBinding;", "", "rh", "Lpf0/j;", "th", "mh", "nh", "", "status", "sh", "getLayoutId", "setupDataBinding", "initData", "initView", "subscribeToViewModel", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onDestroy", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "ph", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "b", "Z", "mShowToast", "Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "c", "oh", "()Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "mGroupSettingViewModel", "", "d", "Ljava/lang/String;", "mGroupId", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSetProgressCalibrationActivity extends IoTMVVMBaseActivity<ActivityKasaTrvSetProgressCalibrationBinding> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean mShowToast;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f43413e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetProgressCalibrationActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVSetProgressCalibrationActivity kasaTRVSetProgressCalibrationActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVSetProgressCalibrationActivity, new IoTViewModelFactory(kasaTRVSetProgressCalibrationActivity, kasaTRVSetProgressCalibrationActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGroupSettingViewModel = kotlin.b.b(new yf0.a<GroupSettingViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetProgressCalibrationActivity$mGroupSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupSettingViewModel invoke() {
            return (GroupSettingViewModel) new ViewModelProvider(this.this$0).get(GroupSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetProgressCalibrationActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVSetProgressCalibrationActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSetProgressCalibrationActivity$a;", "", "Landroid/app/Activity;", "activity", "", "groupId", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String groupId) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(groupId, "groupId");
            Intent intent = new Intent(activity, (Class<?>) KasaTRVSetProgressCalibrationActivity.class);
            intent.putExtra("GROUP_ID", groupId);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetProgressCalibrationActivity$subscribeToViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: KasaTRVSetProgressCalibrationActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "", "syncFailedDeviceIds", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass3 extends Lambda implements yf0.l<List<String>, pf0.j> {
        AnonymousClass3() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(KasaTRVSetProgressCalibrationActivity this$0, List list, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.mh();
            this$0.oh().k0(list);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<String> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final List<String> list) {
            KasaTRVSetProgressCalibrationActivity.this.nh();
            if (list.size() == 0) {
                TSnackbar.x(KasaTRVSetProgressCalibrationActivity.this, R.string.wss_success, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
            } else {
                final KasaTRVSetProgressCalibrationActivity kasaTRVSetProgressCalibrationActivity = KasaTRVSetProgressCalibrationActivity.this;
                com.tplink.iot.Utils.iot.t.k(kasaTRVSetProgressCalibrationActivity, list, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.g6
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        KasaTRVSetProgressCalibrationActivity.AnonymousClass3.b(kasaTRVSetProgressCalibrationActivity, list, dialogInterface, i11);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mh() {
        this.mShowToast = true;
        if (getMBinding().f27814a.d()) {
            return;
        }
        getMBinding().f27814a.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nh() {
        getMBinding().f27814a.h();
        getMBinding().f27814a.setText(getString(R.string.trv_calibrate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupSettingViewModel oh() {
        return (GroupSettingViewModel) this.mGroupSettingViewModel.getValue();
    }

    private final TRVSettingsViewModel ph() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(KasaTRVSetProgressCalibrationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.th();
        f00.g.d(this$0.getMDeviceIdMD5());
    }

    private final boolean rh() {
        return this.mGroupId.length() > 0;
    }

    private final void sh(int i11) {
        if (this.mShowToast) {
            this.mShowToast = false;
            if (i11 == -1) {
                getMBinding().f27819f.setMessage(R.string.trv_device_error_tip);
            } else {
                getMBinding().f27819f.setMessage(R.string.trv_finish_progress_calibration);
            }
            getMBinding().f27819f.f(3000);
        }
    }

    private final void th() {
        mh();
        if (rh()) {
            oh().j0(this.mGroupId);
        } else {
            ph().P2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(KasaTRVSetProgressCalibrationActivity this$0, ProgressCalibrationInfoResult progressCalibrationInfoResult) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (progressCalibrationInfoResult == null) {
            return;
        }
        if (progressCalibrationInfoResult.getStatus() == 1) {
            this$0.mh();
        } else {
            this$0.nh();
            this$0.sh(progressCalibrationInfoResult.getStatus());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(KasaTRVSetProgressCalibrationActivity this$0, p20.a aVar) {
        Boolean bool;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aVar == null || (bool = (Boolean) aVar.a()) == null || bool.booleanValue()) {
            return;
        }
        com.tplink.iot.Utils.extension.l.l(this$0, null, 1, null);
        this$0.nh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43413e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43413e;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_kasa_trv_set_progress_calibration;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("GROUP_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mGroupId = stringExtra;
        if (rh()) {
            oh().Y(this.mGroupId);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_progress_calibration_title);
        String string = getString(R.string.trv_calibration_introduce2);
        kotlin.jvm.internal.j.g(string, "getString(R.string.trv_calibration_introduce2)");
        List listM0 = StringsKt__StringsKt.m0(string, new String[]{"\n"}, false, 0, 6, null);
        if (listM0.size() >= 2) {
            getMBinding().f27821i.setText((CharSequence) listM0.get(0));
            getMBinding().f27822k.setText((CharSequence) listM0.get(1));
        } else {
            getMBinding().f27821i.setText(getString(R.string.trv_calibration_introduce2));
            LinearLayout linearLayout = getMBinding().f27818e;
            kotlin.jvm.internal.j.g(linearLayout, "mBinding.llTip2");
            linearLayout.setVisibility(8);
        }
        getMBinding().f27814a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.c6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVSetProgressCalibrationActivity.qh(this.f43659a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (rh()) {
            return;
        }
        ph().c1();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (rh()) {
            oh().A();
        } else {
            ph().a1();
        }
        super.onDestroy();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        ph().J1().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.d6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSetProgressCalibrationActivity.uh(this.f43784a, (ProgressCalibrationInfoResult) obj);
            }
        });
        ph().H1().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.e6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSetProgressCalibrationActivity.vh(this.f43862a, (p20.a) obj);
            }
        });
        MediatorLiveData<List<String>> mediatorLiveDataN = oh().N();
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        mediatorLiveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.f6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSetProgressCalibrationActivity.wh(anonymousClass3, obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
    }
}
