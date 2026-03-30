package com.tplink.iot.devicefeature.tss.view;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.databinding.FragmentTssProvisioneeDeviceCardBinding;
import com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment;
import com.tplink.iot.devicefeature.tss.utils.TSSUtils;
import com.tplink.iot.devicefeature.tss.viewmodel.TSSViewModel;
import com.tplink.iot.devicefeature.tss.widget.ShakeAnimationHelper;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TSSProvisioneeDeviceCardFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001'B\u0007¢\u0006\u0004\b$\u0010%J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0014\u0010\u0013\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lcom/tplink/iot/devicefeature/tss/view/TSSProvisioneeDeviceCardFragment;", "Lcom/tplink/iot/devicecommon/view/base/DataBindingBaseFragment;", "Lcom/tplink/iot/databinding/FragmentTssProvisioneeDeviceCardBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "provisioneeInfo", "Lpf0/j;", "Vc", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "Lrp/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Wc", "Lcom/tplink/iot/devicefeature/tss/viewmodel/TSSViewModel;", "f", "Lpf0/f;", "Uc", "()Lcom/tplink/iot/devicefeature/tss/viewmodel/TSSViewModel;", "mTSSViewModel", "", "g", "Ljava/lang/String;", "mProvisioneeDeviceId", "i", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "mProvisioneeInfo", "k", "Lrp/a;", "mItemClickListener", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TSSProvisioneeDeviceCardFragment extends DataBindingBaseFragment<FragmentTssProvisioneeDeviceCardBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTSSViewModel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mProvisioneeDeviceId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DeviceProvisioneeInfoResult mProvisioneeInfo;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private rp.a<DeviceProvisioneeInfoResult> mItemClickListener;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f39547o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.tss.view.TSSProvisioneeDeviceCardFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TSSProvisioneeDeviceCardFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/view/TSSProvisioneeDeviceCardFragment$a;", "", "", "provisioneeDeviceId", "Lcom/tplink/iot/devicefeature/tss/view/TSSProvisioneeDeviceCardFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final TSSProvisioneeDeviceCardFragment a(String provisioneeDeviceId) {
            Bundle bundle = new Bundle();
            bundle.putString("device_id", provisioneeDeviceId);
            TSSProvisioneeDeviceCardFragment tSSProvisioneeDeviceCardFragment = new TSSProvisioneeDeviceCardFragment();
            tSSProvisioneeDeviceCardFragment.setArguments(bundle);
            return tSSProvisioneeDeviceCardFragment;
        }

        private Companion() {
        }
    }

    public TSSProvisioneeDeviceCardFragment() {
        final yf0.a<Fragment> aVar = new yf0.a<Fragment>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSProvisioneeDeviceCardFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Fragment invoke() {
                return this;
            }
        };
        this.mTSSViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(TSSViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSProvisioneeDeviceCardFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) aVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.j.d(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, null);
    }

    private final TSSViewModel Uc() {
        return (TSSViewModel) this.mTSSViewModel.getValue();
    }

    private final void Vc(DeviceProvisioneeInfoResult deviceProvisioneeInfoResult) {
        TSSUtils tSSUtils = TSSUtils.f39511a;
        getMBinding().f35948g.setText(getString(R.string.tss_found_a_device_title, tSSUtils.h(deviceProvisioneeInfoResult)));
        int iG = tSSUtils.g(deviceProvisioneeInfoResult);
        getMBinding().f35947f.setText(getString(R.string.mac_prefix, q.b(deviceProvisioneeInfoResult.getDeviceMac())));
        getMBinding().f35944c.setImageResource(iG);
        getMBinding().f35946e.setText(tSSUtils.f(deviceProvisioneeInfoResult));
    }

    public final void Wc(rp.a<DeviceProvisioneeInfoResult> listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mItemClickListener = listener;
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39547o.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_tss_provisionee_device_card;
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        getMBinding().d(this);
        DeviceProvisioneeInfoResult deviceProvisioneeInfoResultW = Uc().w(this.mProvisioneeDeviceId);
        if (deviceProvisioneeInfoResultW != null) {
            this.mProvisioneeInfo = deviceProvisioneeInfoResultW;
            Vc(deviceProvisioneeInfoResultW);
        }
        ShakeAnimationHelper shakeAnimationHelper = ShakeAnimationHelper.f39603a;
        ImageView imageView = getMBinding().f35944c;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivDeviceImage");
        ShakeAnimationHelper.c(shakeAnimationHelper, imageView, 16.0f, null, 4, null).g();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        DeviceProvisioneeInfoResult deviceProvisioneeInfoResult;
        rp.a<DeviceProvisioneeInfoResult> aVar;
        String str;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_close) {
            Fragment parentFragment = getParentFragment();
            if (!(parentFragment instanceof TSSHomeProvisioneeDevicesFragment) || (str = this.mProvisioneeDeviceId) == null) {
                return;
            }
            ((TSSHomeProvisioneeDevicesFragment) parentFragment).yd(str);
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.btn_add_device || (deviceProvisioneeInfoResult = this.mProvisioneeInfo) == null || (aVar = this.mItemClickListener) == null) {
            return;
        }
        aVar.T4(deviceProvisioneeInfoResult);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.mProvisioneeDeviceId = arguments != null ? arguments.getString("device_id") : null;
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
