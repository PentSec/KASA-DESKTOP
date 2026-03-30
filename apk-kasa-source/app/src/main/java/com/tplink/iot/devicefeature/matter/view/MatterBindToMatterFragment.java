package com.tplink.iot.devicefeature.matter.view;

import an.h;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.CountDownTimer;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentMatterBindToMatterBinding;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.PermissionRequestIoTMVVMBaseFragment;
import com.tplink.iot.devicefeature.matter.adapter.MatterBindPlatformAdapter;
import com.tplink.iot.devicefeature.matter.utils.MatterUiUtilsKt;
import com.tplink.iot.devicefeature.matter.viewmodel.MatterSetupCodeViewModel;
import com.tplink.iot.devicefeature.matter.widget.RectLoadingView;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterBindFabric;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterCommissionedStatusResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterSetupInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterStartCommissionResult;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import ze0.q;

/* JADX INFO: compiled from: MatterBindToMatterFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u00042\u00020\u0006:\u0001KB\u0007¢\u0006\u0004\bH\u0010IJ\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\u001a\u0010\u000e\u001a\u00020\u00072\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bH\u0002J\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010\u0012\u001a\u00020\fH\u0002J\u0012\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002J\u0012\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u0007H\u0002J\b\u0010\u001a\u001a\u00020\u0007H\u0002J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0013H\u0002J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0010\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\fH\u0002J\u0010\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\fH\u0002J\u0010\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0005H\u0002J\b\u0010&\u001a\u00020\fH\u0016J\b\u0010'\u001a\u00020\u0007H\u0016J\u0018\u0010,\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0016J\u0010\u0010/\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-H\u0016J\u0012\u00102\u001a\u00020\u00072\b\u00101\u001a\u0004\u0018\u000100H\u0016J\b\u00103\u001a\u00020\u0007H\u0016J\b\u00104\u001a\u00020\u0007H\u0016J\b\u00105\u001a\u00020\u0007H\u0016J\b\u00106\u001a\u00020\u0007H\u0016J\u0010\u00108\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u0005H\u0016J\b\u00109\u001a\u00020\u0007H\u0016R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006L"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/view/MatterBindToMatterFragment;", "Lcom/tplink/iot/devicecommon/view/PermissionRequestIoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentMatterBindToMatterBinding;", "Landroid/view/View$OnClickListener;", "Lrp/a;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterBindFabric;", "Lan/h$c;", "Lpf0/j;", "ne", "me", "pe", "Lp20/a;", "", NotificationCompat.CATEGORY_EVENT, "le", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterSetupInfo;", "info", "je", "ce", "", "restart", "Fe", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterCommissionedStatusResult;", "result", "de", "fe", "xe", "visible", "qf", "", FirebaseAnalytics.Param.CONTENT, "De", "seconds", "tf", "timeInSeconds", "Ve", "fabric", "ve", "getLayoutId", "initView", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "inflater", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Landroid/view/View;", "v", "onClick", "Zc", "Vc", "onDestroyView", "gd", "value", "re", "we", "Lcom/tplink/iot/devicefeature/matter/viewmodel/MatterSetupCodeViewModel;", "o", "Lpf0/f;", "Wd", "()Lcom/tplink/iot/devicefeature/matter/viewmodel/MatterSetupCodeViewModel;", "mViewModel", "Landroid/os/CountDownTimer;", "p", "Landroid/os/CountDownTimer;", "mExpiredTimeCountdownTimer", "Lcom/tplink/iot/devicefeature/matter/adapter/MatterBindPlatformAdapter;", "q", "Lcom/tplink/iot/devicefeature/matter/adapter/MatterBindPlatformAdapter;", "mBindPlatformAdapter", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MatterBindToMatterFragment extends PermissionRequestIoTMVVMBaseFragment<FragmentMatterBindToMatterBinding> implements View.OnClickListener, rp.a<MatterBindFabric>, h.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private CountDownTimer mExpiredTimeCountdownTimer;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private MatterBindPlatformAdapter mBindPlatformAdapter;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f39452r = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<MatterSetupCodeViewModel>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterBindToMatterFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final MatterSetupCodeViewModel invoke() {
            MatterBindToMatterFragment matterBindToMatterFragment = this.this$0;
            return (MatterSetupCodeViewModel) ((AndroidViewModel) new ViewModelProvider(matterBindToMatterFragment, new TPBaseDeviceViewModelFactory(matterBindToMatterFragment, matterBindToMatterFragment.getMDeviceIdMD5())).get(MatterSetupCodeViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.matter.view.MatterBindToMatterFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MatterBindToMatterFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/view/MatterBindToMatterFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/devicefeature/matter/view/MatterBindToMatterFragment;", "a", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final MatterBindToMatterFragment a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            return (MatterBindToMatterFragment) IoTMVVMBaseFragment.INSTANCE.b(new MatterBindToMatterFragment(), deviceIdMD5);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MatterBindToMatterFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/devicefeature/matter/view/MatterBindToMatterFragment$b", "Landroid/os/CountDownTimer;", "", "millisUntilFinished", "Lpf0/j;", "onTick", "onFinish", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends CountDownTimer {
        b(long j11) {
            super(j11, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (MatterBindToMatterFragment.this.isVisible()) {
                MatterBindToMatterFragment.this.Fe(true);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            if (MatterBindToMatterFragment.this.isVisible()) {
                MatterBindToMatterFragment.this.tf((int) (j11 / 1000));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void De(String str) {
        ToastTipBarView toastTipBarView = ((FragmentMatterBindToMatterBinding) getMBinding()).f33480x;
        toastTipBarView.setMessage(str);
        toastTipBarView.h(3000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fe(final boolean z11) {
        q<MatterStartCommissionResult> qVarO0 = Wd().i(z11).o0(bf0.a.a());
        final yf0.l<MatterStartCommissionResult, pf0.j> lVar = new yf0.l<MatterStartCommissionResult, pf0.j>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterBindToMatterFragment$startCommission$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(MatterStartCommissionResult matterStartCommissionResult) {
                invoke2(matterStartCommissionResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MatterStartCommissionResult matterStartCommissionResult) {
                if (matterStartCommissionResult.getExpiredTime() > 0) {
                    if (z11) {
                        MatterBindToMatterFragment matterBindToMatterFragment = this;
                        String string = matterBindToMatterFragment.getString(R.string.setup_code_is_updated_hint);
                        kotlin.jvm.internal.j.g(string, "getString(R.string.setup_code_is_updated_hint)");
                        matterBindToMatterFragment.De(string);
                    }
                    this.Ve(matterStartCommissionResult.getExpiredTime());
                }
            }
        };
        qVarO0.G(new df0.g() { // from class: com.tplink.iot.devicefeature.matter.view.f
            @Override // df0.g
            public final void accept(Object obj) {
                MatterBindToMatterFragment.Le(lVar, obj);
            }
        }).L0();
    }

    static /* synthetic */ void Ke(MatterBindToMatterFragment matterBindToMatterFragment, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        matterBindToMatterFragment.Fe(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ve(int i11) {
        CountDownTimer countDownTimer = this.mExpiredTimeCountdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        b bVar = new b(((long) i11) * 1000);
        bVar.start();
        this.mExpiredTimeCountdownTimer = bVar;
    }

    private final MatterSetupCodeViewModel Wd() {
        return (MatterSetupCodeViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ye(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ze(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int ce() {
        int width = ((FragmentMatterBindToMatterBinding) getMBinding()).f33476r.getWidth();
        return width > 0 ? width : wb0.a.a(requireContext(), 140.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void de(MatterCommissionedStatusResult matterCommissionedStatusResult) {
        if (matterCommissionedStatusResult == null) {
            return;
        }
        com.tplink.iot.devicefeature.matter.utils.c cVar = com.tplink.iot.devicefeature.matter.utils.c.f39444a;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        List<MatterBindFabric> bindFabrics = matterCommissionedStatusResult.getBindFabrics();
        if (bindFabrics == null) {
            bindFabrics = r.i();
        }
        List<pq.a> listB = cVar.b(contextRequireContext, bindFabrics);
        MatterBindPlatformAdapter matterBindPlatformAdapter = this.mBindPlatformAdapter;
        if (matterBindPlatformAdapter != null) {
            matterBindPlatformAdapter.y(listB);
        }
    }

    private final void fe() {
        String setupCode;
        MatterSetupInfo value = Wd().a().getValue();
        if (value == null || (setupCode = value.getSetupCode()) == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        MatterUiUtilsKt.b(contextRequireContext, setupCode, getString(R.string.matter_setup_code));
        String string = getString(R.string.code_copied);
        kotlin.jvm.internal.j.g(string, "getString(R.string.code_copied)");
        De(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ff(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void je(MatterSetupInfo matterSetupInfo) {
        if (matterSetupInfo == null) {
            return;
        }
        String setupPayload = matterSetupInfo.getSetupPayload();
        if (setupPayload == null) {
            setupPayload = "";
        }
        int iCe = ce();
        Bitmap bitmapF = MatterUiUtilsKt.f(setupPayload, iCe, iCe);
        ((FragmentMatterBindToMatterBinding) getMBinding()).f33476r.setImageBitmap(bitmapF);
        ((FragmentMatterBindToMatterBinding) getMBinding()).f33466e.f37591f.setImageBitmap(bitmapF);
        String setupCode = matterSetupInfo.getSetupCode();
        String strA = com.tplink.libtapoiotapi.iotcomponent.matter.j.a(setupCode != null ? setupCode : "");
        ((FragmentMatterBindToMatterBinding) getMBinding()).X.setText(strA);
        ((FragmentMatterBindToMatterBinding) getMBinding()).f33466e.f37597q.setText(strA);
        if (com.tplink.libtapoiotapi.iotcomponent.matter.j.c(matterSetupInfo)) {
            Ke(this, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void le(p20.a<Integer> aVar) {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        RectLoadingView rectLoadingView = ((FragmentMatterBindToMatterBinding) getMBinding()).f33478v;
        kotlin.jvm.internal.j.g(rectLoadingView, "mBinding.rectLoadingView");
        MatterUiUtilsKt.j(aVar, contextRequireContext, rectLoadingView, new MatterBindToMatterFragment$handleSetupInfoRequestEvent$1(Wd()), new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterBindToMatterFragment$handleSetupInfoRequestEvent$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                TextView textView = MatterBindToMatterFragment.td(this.this$0).I;
                kotlin.jvm.internal.j.g(textView, "mBinding.tvFailedHint");
                textView.setVisibility(i11 == -1 ? 0 : 8);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void me() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        MatterBindPlatformAdapter matterBindPlatformAdapter = new MatterBindPlatformAdapter(contextRequireContext);
        matterBindPlatformAdapter.H(this);
        ((FragmentMatterBindToMatterBinding) getMBinding()).f33479w.setAdapter(matterBindPlatformAdapter);
        this.mBindPlatformAdapter = matterBindPlatformAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ne() {
        FragmentMatterBindToMatterBinding fragmentMatterBindToMatterBinding = (FragmentMatterBindToMatterBinding) getMBinding();
        String string = getString(R.string.text_kasa);
        kotlin.jvm.internal.j.g(string, "getString(R.string.text_kasa)");
        String string2 = getString(R.string.matter_app_hub_and_its_connected_devices, string);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.matte…devices, deviceBrandName)");
        fragmentMatterBindToMatterBinding.L.setText(getString(R.string.matter_add_device_to_matter_via_code, string2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void pe() {
        WssAmazonInstrWebActivity.lh(requireActivity(), "https://www.tp-link.com/en/support/faq/3754/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void qf(boolean z11) {
        View root = ((FragmentMatterBindToMatterBinding) getMBinding()).f33466e.getRoot();
        kotlin.jvm.internal.j.g(root, "mBinding.cardInfoForSave.root");
        root.setVisibility(z11 ^ true ? 4 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentMatterBindToMatterBinding td(MatterBindToMatterFragment matterBindToMatterFragment) {
        return (FragmentMatterBindToMatterBinding) matterBindToMatterFragment.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tf(int i11) {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        String strD = to.a.d(contextRequireContext, i11);
        String string = getString(R.string.expires_in_time, strD);
        kotlin.jvm.internal.j.g(string, "getString(R.string.expires_in_time, timeText)");
        int color = ContextCompat.getColor(requireContext(), R.color.common_iot_red);
        w0.d(((FragmentMatterBindToMatterBinding) getMBinding()).H, string, strD, color);
        FragmentMatterBindToMatterBinding fragmentMatterBindToMatterBinding = (FragmentMatterBindToMatterBinding) getMBinding();
        TextView tvExpireTime = fragmentMatterBindToMatterBinding.H;
        kotlin.jvm.internal.j.g(tvExpireTime, "tvExpireTime");
        tvExpireTime.setVisibility(0);
        TextView tvExpireHint = fragmentMatterBindToMatterBinding.B;
        kotlin.jvm.internal.j.g(tvExpireHint, "tvExpireHint");
        tvExpireHint.setVisibility(0);
        String strB = e00.a.b(System.currentTimeMillis() + ((long) (i11 * 1000)));
        String string2 = getString(R.string.expires_at_time, strB);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.expir…_time, expiredAtTimeText)");
        w0.d(((FragmentMatterBindToMatterBinding) getMBinding()).f33466e.f37594k, string2, strB, color);
        TextView textView = ((FragmentMatterBindToMatterBinding) getMBinding()).f33466e.f37594k;
        kotlin.jvm.internal.j.g(textView, "mBinding.cardInfoForSave.tvExpireTime1");
        textView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ve(MatterBindFabric matterBindFabric) {
        Wd().m(matterBindFabric.getFabricIndex());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void xe() {
        if (Wd().a().getValue() == null) {
            return;
        }
        String str = Wd().s() + '_' + Wd().r() + "_MatterSetupCode.png";
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.tplink.iot.Utils.extension.l.x(activity, null, 1, null);
        }
        qf(true);
        Window window = requireActivity().getWindow();
        kotlin.jvm.internal.j.g(window, "requireActivity().window");
        View root = ((FragmentMatterBindToMatterBinding) getMBinding()).f33466e.getRoot();
        kotlin.jvm.internal.j.g(root, "mBinding.cardInfoForSave.root");
        MatterUiUtilsKt.d(window, root, false, new MatterBindToMatterFragment$saveSetupCodePicture$1(this, str), 4, null);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Vc() {
        Wd().f();
        Wd().d();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        MutableLiveData<p20.a<Integer>> mutableLiveDataK = Wd().k();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final MatterBindToMatterFragment$subscribeToViewModel$1 matterBindToMatterFragment$subscribeToViewModel$1 = new MatterBindToMatterFragment$subscribeToViewModel$1(this);
        mutableLiveDataK.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.devicefeature.matter.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MatterBindToMatterFragment.Ye(matterBindToMatterFragment$subscribeToViewModel$1, obj);
            }
        });
        MutableLiveData<p20.a<Integer>> mutableLiveDataE = Wd().e();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<p20.a<Integer>, pf0.j> lVar = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterBindToMatterFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    RxJavaTransformersKt.t(activity, aVar, null, null, 6, null);
                }
            }
        };
        mutableLiveDataE.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.devicefeature.matter.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MatterBindToMatterFragment.Ze(lVar, obj);
            }
        });
        MutableLiveData<p20.a<Integer>> mutableLiveDataJ = Wd().j();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<p20.a<Integer>, pf0.j> lVar2 = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterBindToMatterFragment$subscribeToViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    RxJavaTransformersKt.t(activity, aVar, null, null, 6, null);
                }
            }
        };
        mutableLiveDataJ.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.devicefeature.matter.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MatterBindToMatterFragment.ff(lVar2, obj);
            }
        });
        LiveData<MatterSetupInfo> liveDataA = Wd().a();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final MatterBindToMatterFragment$subscribeToViewModel$4 matterBindToMatterFragment$subscribeToViewModel$4 = new MatterBindToMatterFragment$subscribeToViewModel$4(this);
        liveDataA.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.devicefeature.matter.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MatterBindToMatterFragment.jf(matterBindToMatterFragment$subscribeToViewModel$4, obj);
            }
        });
        LiveData<MatterCommissionedStatusResult> liveDataC = Wd().c();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        final MatterBindToMatterFragment$subscribeToViewModel$5 matterBindToMatterFragment$subscribeToViewModel$5 = new MatterBindToMatterFragment$subscribeToViewModel$5(this);
        liveDataC.observe(viewLifecycleOwner5, new Observer() { // from class: com.tplink.iot.devicefeature.matter.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MatterBindToMatterFragment.nf(matterBindToMatterFragment$subscribeToViewModel$5, obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.PermissionRequestIoTMVVMBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39452r.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.PermissionRequestIoTMVVMBaseFragment
    public void gd() {
        xe();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_matter_bind_to_matter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        FragmentMatterBindToMatterBinding fragmentMatterBindToMatterBinding = (FragmentMatterBindToMatterBinding) getMBinding();
        fragmentMatterBindToMatterBinding.d(this);
        fragmentMatterBindToMatterBinding.e(Wd());
        TextView textView = (TextView) fragmentMatterBindToMatterBinding.getRoot().findViewById(R.id.toolbar_title);
        if (textView != null) {
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
            textView.setText(MatterUiUtilsKt.h(contextRequireContext));
        }
        ne();
        me();
        setHasOptionsMenu(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = ((FragmentMatterBindToMatterBinding) getMBinding()).f33472o.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            fe();
            return;
        }
        int id3 = ((FragmentMatterBindToMatterBinding) getMBinding()).Y.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            an.h.a(getActivity(), null, getString(R.string.screenshot_request_permission_message), this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        kotlin.jvm.internal.j.h(menu, "menu");
        kotlin.jvm.internal.j.h(inflater, "inflater");
        menu.clear();
        inflater.inflate(R.menu.menu_question, menu);
    }

    @Override // com.tplink.iot.devicecommon.view.PermissionRequestIoTMVVMBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        CountDownTimer countDownTimer = this.mExpiredTimeCountdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != R.id.action_question) {
            return super.onOptionsItemSelected(item);
        }
        pe();
        return true;
    }

    @Override // rp.a
    /* JADX INFO: renamed from: re, reason: merged with bridge method [inline-methods] */
    public void T4(final MatterBindFabric value) {
        kotlin.jvm.internal.j.h(value, "value");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.tplink.iot.Utils.extension.l.I(activity, new yf0.l<u, pf0.j>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterBindToMatterFragment.onClick.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(u uVar) {
                    invoke2(uVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(u showTPMaterialDialogV3) {
                    kotlin.jvm.internal.j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                    showTPMaterialDialogV3.m(R.string.unbind_connected_service_title);
                    showTPMaterialDialogV3.l(R.string.unbind_connected_service_message);
                    u.g(showTPMaterialDialogV3, R.string.common_cancel, showTPMaterialDialogV3.getBtnColorBlack(), null, 4, null);
                    int btnColorRed = showTPMaterialDialogV3.getBtnColorRed();
                    final MatterBindToMatterFragment matterBindToMatterFragment = MatterBindToMatterFragment.this;
                    final MatterBindFabric matterBindFabric = value;
                    showTPMaterialDialogV3.i(R.string.action_unbind, btnColorRed, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterBindToMatterFragment.onClick.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            matterBindToMatterFragment.ve(matterBindFabric);
                        }
                    });
                }
            });
        }
    }

    @Override // an.h.c
    public void we() {
        xe();
    }
}
