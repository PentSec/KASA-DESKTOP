package com.tplink.iot.kasadevices.kasatrv.view.bind;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110BindTrvViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.o;
import com.tplink.libcloud.utils.SingleLiveEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaKE110BindTRVBaseActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ\u001a\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0010\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0011\u001a\u00020\tH\u0016J\b\u0010\u0012\u001a\u00020\tH\u0016R\"\u0010\u0019\u001a\u00020\u00038\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014R\u001b\u0010!\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010,\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(¨\u00060"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/bind/KasaKE110BindTRVBaseActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "", "tag", "Landroidx/fragment/app/Fragment;", "gh", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "initData", "subscribeToViewModel", "initView", "bundle", "Od", "f8", "Le", "onBackPressed", "a", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "b", "mParentDeviceIdMd5", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel;", "c", "Lpf0/f;", "hh", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel;", "mViewModel", "", "d", "Z", "isAdd", "()Z", "setAdd", "(Z)V", "e", "ih", "setFromOB", "isFromOB", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKE110BindTRVBaseActivity extends BaseActivity implements h2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public String mDeviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isFromOB;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f43596f = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mParentDeviceIdMd5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<Ke110BindTrvViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.KasaKE110BindTRVBaseActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Ke110BindTrvViewModel invoke() {
            KasaKE110BindTRVBaseActivity kasaKE110BindTRVBaseActivity = this.this$0;
            return (Ke110BindTrvViewModel) ((AndroidViewModel) new ViewModelProvider(kasaKE110BindTRVBaseActivity, new IoTViewModelFactory(kasaKE110BindTRVBaseActivity, kasaKE110BindTRVBaseActivity.getMDeviceIdMD5())).get(Ke110BindTrvViewModel.class));
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isAdd = true;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.bind.KasaKE110BindTRVBaseActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaKE110BindTRVBaseActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/bind/KasaKE110BindTRVBaseActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "isAdd", "Lpf0/j;", "a", "IS_ADD", "Ljava/lang/String;", "IS_FROM_OB", "PARENT_DEVICEID_MD5", "SELECTED_ID", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, boolean z11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) KasaKE110BindTRVBaseActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("IS_ADD", z11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final Fragment gh(String tag) {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(tag);
        return fragmentFindFragmentByTag != null ? fragmentFindFragmentByTag : kotlin.jvm.internal.j.c(tag, BindTRVProcessFragment.INSTANCE.a()) ? new BindTRVProcessFragment() : kotlin.jvm.internal.j.c(tag, SelectTRVToBindFragment.INSTANCE.a()) ? new SelectTRVToBindFragment() : kotlin.jvm.internal.j.c(tag, BindTRVListFragment.f43561q) ? new BindTRVListFragment() : kotlin.jvm.internal.j.c(tag, SmartControlGuideFragment.INSTANCE.a()) ? new SmartControlGuideFragment() : kotlin.jvm.internal.j.c(tag, NoExistingTRVFragment.INSTANCE.a()) ? new NoExistingTRVFragment() : new Fragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Od(String tag, Bundle bundle) {
        kotlin.jvm.internal.j.h(tag, "tag");
        Fragment fragmentGh = gh(tag);
        if (bundle != null) {
            fragmentGh.setArguments(bundle);
        }
        Bundle arguments = fragmentGh.getArguments();
        if (arguments != null) {
            arguments.putString("device_id_md5", getMDeviceIdMD5());
        }
        if (getSupportFragmentManager().isDestroyed()) {
            return;
        }
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right).replace(R.id.fl_container, fragmentGh, tag).addToBackStack(null).commit();
    }

    public final String getMDeviceIdMD5() {
        String str = this.mDeviceIdMD5;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.j.y("mDeviceIdMD5");
        return null;
    }

    public final Ke110BindTrvViewModel hh() {
        return (Ke110BindTrvViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: renamed from: ih, reason: from getter */
    public final boolean getIsFromOB() {
        return this.isFromOB;
    }

    public final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        setMDeviceIdMD5(stringExtra);
        BaseALIoTDevice mParentDevice = hh().getMParentDevice();
        String deviceIdMD5 = mParentDevice != null ? mParentDevice.getDeviceIdMD5() : null;
        this.mParentDeviceIdMd5 = deviceIdMD5 != null ? deviceIdMD5 : "";
        this.isAdd = getIntent().getBooleanExtra("IS_ADD", true);
        this.isFromOB = getIntent().getBooleanExtra("IS_FROM_OB", false);
    }

    public final void initView() {
        if (this.isAdd) {
            Od(SelectTRVToBindFragment.INSTANCE.a(), null);
            return;
        }
        String TAG = BindTRVListFragment.f43561q;
        kotlin.jvm.internal.j.g(TAG, "TAG");
        Od(TAG, null);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (o.a.b(this)) {
            return;
        }
        if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
            getSupportFragmentManager().popBackStack();
        } else {
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setSoftInputMode(32);
        setContentView(R.layout.activity_kasa_ke110_bind_trv_base);
        initData();
        initView();
        subscribeToViewModel();
    }

    public final void setMDeviceIdMD5(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.mDeviceIdMD5 = str;
    }

    public final void subscribeToViewModel() {
        SingleLiveEvent<Boolean> singleLiveEventD = hh().D();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.KasaKE110BindTRVBaseActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean isFinish) {
                kotlin.jvm.internal.j.g(isFinish, "isFinish");
                if (isFinish.booleanValue()) {
                    KasaKE110BindTRVBaseActivity.this.finish();
                    return;
                }
                KasaKE110BindTRVBaseActivity kasaKE110BindTRVBaseActivity = KasaKE110BindTRVBaseActivity.this;
                String TAG = BindTRVListFragment.f43561q;
                kotlin.jvm.internal.j.g(TAG, "TAG");
                kasaKE110BindTRVBaseActivity.Od(TAG, null);
            }
        };
        singleLiveEventD.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaKE110BindTRVBaseActivity.jh(lVar, obj);
            }
        });
        SingleLiveEvent<Boolean> singleLiveEventN = hh().N();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.KasaKE110BindTRVBaseActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean isDone) {
                kotlin.jvm.internal.j.g(isDone, "isDone");
                if (isDone.booleanValue()) {
                    KasaKE110BindTRVBaseActivity.this.setResult(-1);
                } else {
                    KasaKE110BindTRVBaseActivity.this.setResult(0);
                }
                KasaKE110BindTRVBaseActivity.this.finish();
            }
        };
        singleLiveEventN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaKE110BindTRVBaseActivity.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void f8(String str) {
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Le() {
    }
}
