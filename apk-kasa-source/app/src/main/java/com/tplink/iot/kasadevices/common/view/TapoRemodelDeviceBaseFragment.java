package com.tplink.iot.kasadevices.common.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentBaseTapoRemodelDeviceBinding;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: TapoRemodelDeviceBaseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\b&\u0018\u0000 `*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0004 \u0001*\u00020\u00032\u00020\u00052\u00020\u0006:\u0001aB\u0015\u0012\f\u0010]\u001a\b\u0012\u0004\u0012\u00028\u000102¢\u0006\u0004\b^\u0010_J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0007H\u0002J\u0018\u0010\u000f\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\rH\u0002J\u0012\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0014J&\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0004J\u001a\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u001f\u001a\u00020\u0007H\u0016J\b\u0010 \u001a\u00020\u0007H\u0016J\b\u0010!\u001a\u00020\u0007H\u0017J\u0012\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010$\u001a\u00020\u0007H\u0017J\u0012\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%H\u0015J\b\u0010(\u001a\u00020\u0007H\u0016J\u001a\u0010,\u001a\u00020\u00072\u0010\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010)H\u0014J\u0010\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\rH\u0014J\b\u0010/\u001a\u00020\u0007H\u0016J\b\u00101\u001a\u000200H&J\u001a\u00106\u001a\u00020\u00072\n\u00103\u001a\u0006\u0012\u0002\b\u0003022\u0006\u00105\u001a\u000204J\u0010\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020702H&J\b\u00109\u001a\u00020\u0007H&R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\"\u0010G\u001a\u0002048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001b\u0010O\u001a\u00028\u00018DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR$\u0010V\u001a\u0004\u0018\u00010%8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0014\u0010Y\u001a\u00020:8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010\\\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006b"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/TapoRemodelDeviceBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "ContentExtVDB", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "VM", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "Cd", "Ld", "Sd", "Wd", "Lp20/a;", "", NotificationCompat.CATEGORY_EVENT, "ud", "cloudConnected", "me", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Ad", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "yd", "view", "onViewCreated", "onResume", "onPause", "initView", "v", "onClick", "ce", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "ne", "onDestroyView", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "dataWrapper", "Gd", "isLocalOnly", "Ed", "Dd", "", "gd", "Ljava/lang/Class;", "activity", "", "deviceIdMD5", "td", "Landroidx/appcompat/app/AppCompatActivity;", "jd", "cd", "Lcom/tplink/iot/databinding/FragmentBaseTapoRemodelDeviceBinding;", "c", "Lcom/tplink/iot/databinding/FragmentBaseTapoRemodelDeviceBinding;", "_mBinding", "d", "Landroidx/databinding/ViewDataBinding;", "_mContentExtBinding", "e", "Ljava/lang/String;", "rd", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "f", "Z", "mIsFirstIn", "g", "Lpf0/f;", "sd", "()Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "mViewModel", "i", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "kd", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Od", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "mBaseALIoTDevice", "pd", "()Lcom/tplink/iot/databinding/FragmentBaseTapoRemodelDeviceBinding;", "mBinding", "qd", "()Landroidx/databinding/ViewDataBinding;", "mContentExtBinding", "vmClz", "<init>", "(Ljava/lang/Class;)V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class TapoRemodelDeviceBaseFragment<ContentExtVDB extends ViewDataBinding, VM extends IoTDetailBaseViewModel> extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FragmentBaseTapoRemodelDeviceBinding _mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ContentExtVDB _mContentExtBinding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFirstIn;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f42456k;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TapoRemodelDeviceBaseFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0006\u001a\u00028\u0002\"\b\b\u0002\u0010\u0003*\u00020\u0002*\u00028\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/TapoRemodelDeviceBaseFragment$a;", "", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "F", "", "deviceIdMD5", "a", "(Lcom/tplink/libbaseui/base/core/BaseFragment;Ljava/lang/String;)Lcom/tplink/libbaseui/base/core/BaseFragment;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final <F extends BaseFragment> F a(F f11, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(f11, "<this>");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle arguments = f11.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putString("device_id_md5", deviceIdMD5);
            f11.setArguments(arguments);
            return f11;
        }

        private Companion() {
        }
    }

    public TapoRemodelDeviceBaseFragment(final Class<VM> vmClz) {
        kotlin.jvm.internal.j.h(vmClz, "vmClz");
        this.f42456k = new LinkedHashMap();
        this.mDeviceIdMD5 = "";
        this.mIsFirstIn = true;
        this.mViewModel = kotlin.b.b(new yf0.a<VM>(this) { // from class: com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment$mViewModel$2
            final /* synthetic */ TapoRemodelDeviceBaseFragment<ContentExtVDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVM; */
            @Override // yf0.a
            public final IoTDetailBaseViewModel invoke() {
                FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
                return (IoTDetailBaseViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(this.this$0.requireActivity(), this.this$0.getMDeviceIdMD5())).get(vmClz);
            }
        });
    }

    private final void Cd() {
        FragmentBaseTapoRemodelDeviceBinding fragmentBaseTapoRemodelDeviceBinding = this._mBinding;
        if (fragmentBaseTapoRemodelDeviceBinding != null) {
            fragmentBaseTapoRemodelDeviceBinding.f(this);
            fragmentBaseTapoRemodelDeviceBinding.setLifecycleOwner(this);
        }
        ContentExtVDB contentextvdb = this._mContentExtBinding;
        if (contentextvdb != null) {
            contentextvdb.setLifecycleOwner(this);
            contentextvdb.setVariable(BR.onClickListener, this);
        }
    }

    private final void Ld() {
        CardView cardView = pd().f31256b;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            Wd();
        }
    }

    private final void Sd() {
        if (sd().getIsUserRoleTypeDevice()) {
            pd().f31257c.setVisibility(0);
        } else {
            pd().f31257c.setVisibility(8);
            Wd();
        }
        qb0.a.b("IoTDetail showLocalOnlyOrUserDeviceTips isUserRoleTypeDevice: " + sd().getIsUserRoleTypeDevice());
    }

    private final void Wd() {
        boolean zP0 = sd().p0();
        ImageView imageView = pd().f31262i;
        kotlin.jvm.internal.j.g(imageView, "mBinding.imgMoreLocal");
        imageView.setVisibility(zP0 && !sd().r0() ? 0 : 8);
        if (zP0 && sd().j0()) {
            sd().G();
        } else {
            pd().f31256b.setVisibility(8);
            Ed(false);
        }
        qb0.a.b("IoTDetail showLocalView isNoCloud: " + sd().j0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void me(boolean z11) {
        if (!z11) {
            boolean zJ0 = sd().j0();
            CardView cardView = pd().f31256b;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
            cardView.setVisibility(zJ0 ? 0 : 8);
            Ed(zJ0);
            return;
        }
        if (!kotlin.jvm.internal.j.c(sd().q0().getValue(), Boolean.TRUE)) {
            CardView cardView2 = pd().f31256b;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.cardLocalOnly");
            cardView2.setVisibility(8);
            Ed(false);
            return;
        }
        boolean zK0 = sd().k0();
        CardView cardView3 = pd().f31256b;
        kotlin.jvm.internal.j.g(cardView3, "mBinding.cardLocalOnly");
        cardView3.setVisibility(zK0 ? 0 : 8);
        Ed(zK0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ud(p20.a<Boolean> aVar) {
        Boolean boolA;
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        me(boolA.booleanValue());
    }

    protected void Ad() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
    }

    protected void Gd(zy.n<CloudConnectStateResult> nVar) {
        if (nVar == null) {
            return;
        }
        CloudConnectStateResult cloudConnectStateResultA = nVar.a();
        boolean z11 = false;
        if (cloudConnectStateResultA != null && cloudConnectStateResultA.getStatus() == 0) {
            z11 = true;
        }
        me(z11);
    }

    protected final void Od(BaseALIoTDevice baseALIoTDevice) {
        this.mBaseALIoTDevice = baseALIoTDevice;
    }

    public void _$_clearFindViewByIdCache() {
        this.f42456k.clear();
    }

    public abstract void cd();

    @CallSuper
    public void ce() {
        LiveData<BaseALIoTDevice> liveDataM = sd().M();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>(this) { // from class: com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment$subscribeToViewModel$1
            final /* synthetic */ TapoRemodelDeviceBaseFragment<ContentExtVDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                this.this$0.Od(baseALIoTDevice);
                this.this$0.ne(baseALIoTDevice);
            }
        };
        liveDataM.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoRemodelDeviceBaseFragment.de(lVar, obj);
            }
        });
        LiveData<zy.n<CloudConnectStateResult>> liveDataN = sd().N();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final TapoRemodelDeviceBaseFragment$subscribeToViewModel$2 tapoRemodelDeviceBaseFragment$subscribeToViewModel$2 = new TapoRemodelDeviceBaseFragment$subscribeToViewModel$2(this);
        liveDataN.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoRemodelDeviceBaseFragment.fe(tapoRemodelDeviceBaseFragment$subscribeToViewModel$2, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataO = sd().O();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final TapoRemodelDeviceBaseFragment$subscribeToViewModel$3 tapoRemodelDeviceBaseFragment$subscribeToViewModel$3 = new TapoRemodelDeviceBaseFragment$subscribeToViewModel$3(this);
        liveDataO.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoRemodelDeviceBaseFragment.je(tapoRemodelDeviceBaseFragment$subscribeToViewModel$3, obj);
            }
        });
        LiveData<Boolean> liveDataA0 = sd().a0();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>(this) { // from class: com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment$subscribeToViewModel$4
            final /* synthetic */ TapoRemodelDeviceBaseFragment<ContentExtVDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool != null) {
                    this.this$0.pd().f31264o.setVisibility(bool.booleanValue() ? 0 : 8);
                }
            }
        };
        liveDataA0.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoRemodelDeviceBaseFragment.le(lVar2, obj);
            }
        });
    }

    public abstract int gd();

    @CallSuper
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(requireActivity(), pd().f31266q);
        Sd();
        pd().f31259e.setVisibility(8);
        TPSmartRefreshLayout tPSmartRefreshLayout = pd().f31269v;
        tPSmartRefreshLayout.H(false);
        tPSmartRefreshLayout.F(false);
    }

    public abstract Class<? extends AppCompatActivity> jd();

    /* JADX INFO: renamed from: kd, reason: from getter */
    protected final BaseALIoTDevice getMBaseALIoTDevice() {
        return this.mBaseALIoTDevice;
    }

    @CallSuper
    protected void ne(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            FragmentBaseTapoRemodelDeviceBinding fragmentBaseTapoRemodelDeviceBindingPd = pd();
            String strF = com.tplink.iot.Utils.iot.q.f(requireContext(), baseALIoTDevice);
            kotlin.jvm.internal.j.g(strF, "getDeviceName(requireContext(), device)");
            fragmentBaseTapoRemodelDeviceBindingPd.f31271x.setText(StringsKt__StringsKt.F0(strF).toString());
            String roomLocation = com.tplink.iot.Utils.iot.q.o(baseALIoTDevice);
            kotlin.jvm.internal.j.g(roomLocation, "roomLocation");
            if (!(roomLocation.length() > 0)) {
                fragmentBaseTapoRemodelDeviceBindingPd.f31270w.setVisibility(8);
            } else {
                fragmentBaseTapoRemodelDeviceBindingPd.f31270w.setVisibility(0);
                fragmentBaseTapoRemodelDeviceBindingPd.f31270w.setText(roomLocation);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = pd().f31263k.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            requireActivity().onBackPressed();
            return;
        }
        int id3 = pd().f31261g.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            td(jd(), this.mDeviceIdMD5);
            return;
        }
        int id4 = pd().f31256b.getId();
        if (numValueOf != null && numValueOf.intValue() == id4) {
            cd();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Ad();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        this._mBinding = FragmentBaseTapoRemodelDeviceBinding.d(inflater, container, false);
        yd(inflater);
        return pd().getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._mBinding = null;
        this._mContentExtBinding = null;
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        sd().A0();
        super.onPause();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        sd().y0();
        Ld();
        if (this.mIsFirstIn) {
            this.mIsFirstIn = false;
            sd().R();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        Cd();
        initView();
        ce();
        Dd();
    }

    protected final FragmentBaseTapoRemodelDeviceBinding pd() {
        FragmentBaseTapoRemodelDeviceBinding fragmentBaseTapoRemodelDeviceBinding = this._mBinding;
        kotlin.jvm.internal.j.e(fragmentBaseTapoRemodelDeviceBinding);
        return fragmentBaseTapoRemodelDeviceBinding;
    }

    protected final ContentExtVDB qd() {
        ContentExtVDB contentextvdb = this._mContentExtBinding;
        kotlin.jvm.internal.j.e(contentextvdb);
        return contentextvdb;
    }

    /* JADX INFO: renamed from: rd, reason: from getter */
    protected final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    protected final VM sd() {
        return (VM) this.mViewModel.getValue();
    }

    public final void td(Class<?> activity, String deviceIdMD5) {
        kotlin.jvm.internal.j.h(activity, "activity");
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        Intent intent = new Intent(requireContext(), activity);
        intent.putExtra("device_id_md5", deviceIdMD5);
        startActivity(intent);
    }

    protected final void yd(LayoutInflater inflater) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        this._mContentExtBinding = (ContentExtVDB) DataBindingUtil.inflate(inflater, gd(), pd().f31260f, true);
    }

    protected void Ed(boolean z11) {
    }

    public void Dd() {
    }
}
