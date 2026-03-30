package com.tplink.iot.kasadevices.switchstrip.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentBaseIotChildDeviceDetailKasauiBinding;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.kasadevices.common.DeviceBackgroundResolver;
import com.tplink.iot.kasadevices.common.feature.AwayModeKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.RuntimeKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.ScheduleListKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.TimerKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.UsageKasaStyleActivity;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: StripChildBaseFragmentKasaUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0013\b&\u0018\u0000 |*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0004 \u0001*\u00020\u0003*\n\b\u0002\u0010\u0005 \u0001*\u00020\u00032\u00020\u00062\u00020\u00072\u00020\b:\u0001CB#\u0012\f\u0010x\u001a\b\u0012\u0004\u0012\u00028\u00010;\u0012\f\u0010y\u001a\b\u0012\u0004\u0012\u00028\u00020;¢\u0006\u0004\bz\u0010{J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u0011\u001a\u00020\t2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000fH\u0002J\b\u0010\u0012\u001a\u00020\tH\u0002J\b\u0010\u0013\u001a\u00020\tH\u0002J\b\u0010\u0014\u001a\u00020\tH\u0002J\b\u0010\u0015\u001a\u00020\fH\u0002J\u0012\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0019\u001a\u00020\tH\u0014J&\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010 \u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0005J\u001a\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010#\u001a\u00020\tH\u0017J\b\u0010$\u001a\u00020\tH\u0017J\b\u0010%\u001a\u00020\tH\u0016J\u0012\u0010'\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010(\u001a\u00020\tH\u0017J\u0010\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0016J\b\u0010,\u001a\u00020\tH\u0017J\u0012\u0010/\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010-H\u0015J\u001a\u00103\u001a\u00020\t2\u0010\u00102\u001a\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u000100H\u0014J\u0010\u00105\u001a\u00020\t2\u0006\u00104\u001a\u00020\fH\u0014J\b\u00106\u001a\u00020)H'J\u000e\u00109\u001a\b\u0012\u0004\u0012\u00020807H&J\b\u0010:\u001a\u00020\tH&J \u0010?\u001a\u00020\t2\f\u0010<\u001a\b\u0012\u0002\b\u0003\u0018\u00010;2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016J\b\u0010@\u001a\u00020\tH&J\b\u0010A\u001a\u00020\tH&R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\"\u0010O\u001a\u00020=8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010S\u001a\u00020=8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bP\u0010J\u001a\u0004\bQ\u0010L\"\u0004\bR\u0010NR\u001b\u0010X\u001a\u00028\u00018DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001b\u0010[\u001a\u00028\u00028DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bY\u0010U\u001a\u0004\bZ\u0010WR$\u0010b\u001a\u0004\u0018\u00010-8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010i\u001a\u00020\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR$\u0010q\u001a\u0004\u0018\u00010j8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0014\u0010t\u001a\u00020B8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\br\u0010sR\u0014\u0010w\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bu\u0010v¨\u0006}"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/view/StripChildBaseFragmentKasaUi;", "Landroidx/databinding/ViewDataBinding;", "ContentExtVDB", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "parentVM", "vm", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$e;", "Lpf0/j;", "Cd", "Dd", "", "cloudConnected", "xe", "Lp20/a;", NotificationCompat.CATEGORY_EVENT, "ud", "ce", "de", "Od", "Ed", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Ad", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "yd", "view", "onViewCreated", "onResume", "onPause", "onDestroyView", "v", "onClick", "initView", "", "identifier", "r7", "fe", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "De", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "dataWrapper", "Ld", "isLocalOnly", "Gd", "Wc", "", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$c;", "Vc", "ve", "Ljava/lang/Class;", "activity", "", "deviceIdMD5", "sd", "re", "td", "Lcom/tplink/iot/databinding/FragmentBaseIotChildDeviceDetailKasauiBinding;", "a", "Lcom/tplink/iot/databinding/FragmentBaseIotChildDeviceDetailKasauiBinding;", "_mBinding", "b", "Landroidx/databinding/ViewDataBinding;", "_mContentExtBinding", "c", "Ljava/lang/String;", "pd", "()Ljava/lang/String;", "setMParentDeviceIdMd5", "(Ljava/lang/String;)V", "mParentDeviceIdMd5", "d", "jd", "setMDeviceIdMD5", "mDeviceIdMD5", "e", "Lpf0/f;", "qd", "()Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "mParentViewModel", "f", "rd", "mViewModel", "g", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Zc", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Sd", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "mBaseALIoTDevice", "i", "Z", "kd", "()Z", "Wd", "(Z)V", "mIsToggleFromUser", "Lcom/tplink/iot/kasadevices/common/DeviceBackgroundResolver;", "k", "Lcom/tplink/iot/kasadevices/common/DeviceBackgroundResolver;", "Yc", "()Lcom/tplink/iot/kasadevices/common/DeviceBackgroundResolver;", "setDeviceBackgroundResolver", "(Lcom/tplink/iot/kasadevices/common/DeviceBackgroundResolver;)V", "deviceBackgroundResolver", "cd", "()Lcom/tplink/iot/databinding/FragmentBaseIotChildDeviceDetailKasauiBinding;", "mBinding", "gd", "()Landroidx/databinding/ViewDataBinding;", "mContentExtBinding", "parentVMClz", "vmClz", "<init>", "(Ljava/lang/Class;Ljava/lang/Class;)V", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class StripChildBaseFragmentKasaUi<ContentExtVDB extends ViewDataBinding, parentVM extends IoTDetailBaseViewModel, vm extends IoTDetailBaseViewModel> extends Fragment implements View.OnClickListener, MultiFeaturesGridView.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private FragmentBaseIotChildDeviceDetailKasauiBinding _mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ContentExtVDB _mContentExtBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mParentDeviceIdMd5;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mParentViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsToggleFromUser;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private DeviceBackgroundResolver deviceBackgroundResolver;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f44833o;

    public StripChildBaseFragmentKasaUi(final Class<parentVM> parentVMClz, final Class<vm> vmClz) {
        kotlin.jvm.internal.j.h(parentVMClz, "parentVMClz");
        kotlin.jvm.internal.j.h(vmClz, "vmClz");
        this.f44833o = new LinkedHashMap();
        this.mParentDeviceIdMd5 = "";
        this.mDeviceIdMD5 = "";
        this.mParentViewModel = kotlin.b.b(new yf0.a<parentVM>(this) { // from class: com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi$mParentViewModel$2
            final /* synthetic */ StripChildBaseFragmentKasaUi<ContentExtVDB, parentVM, vm> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TparentVM; */
            @Override // yf0.a
            public final IoTDetailBaseViewModel invoke() {
                FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
                StripChildBaseFragmentKasaUi<ContentExtVDB, parentVM, vm> stripChildBaseFragmentKasaUi = this.this$0;
                return (IoTDetailBaseViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(stripChildBaseFragmentKasaUi, stripChildBaseFragmentKasaUi.getMParentDeviceIdMd5())).get(parentVMClz);
            }
        });
        this.mViewModel = kotlin.b.b(new yf0.a<vm>(this) { // from class: com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi$mViewModel$2
            final /* synthetic */ StripChildBaseFragmentKasaUi<ContentExtVDB, parentVM, vm> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()Tvm; */
            @Override // yf0.a
            public final IoTDetailBaseViewModel invoke() {
                Fragment fragment = this.this$0;
                StripChildBaseFragmentKasaUi<ContentExtVDB, parentVM, vm> stripChildBaseFragmentKasaUi = this.this$0;
                return (IoTDetailBaseViewModel) new ViewModelProvider(fragment, new IoTViewModelFactory(stripChildBaseFragmentKasaUi, stripChildBaseFragmentKasaUi.getMDeviceIdMD5())).get(vmClz);
            }
        });
    }

    private final void Cd() {
        FragmentBaseIotChildDeviceDetailKasauiBinding fragmentBaseIotChildDeviceDetailKasauiBinding = this._mBinding;
        if (fragmentBaseIotChildDeviceDetailKasauiBinding != null) {
            fragmentBaseIotChildDeviceDetailKasauiBinding.f(rd());
            fragmentBaseIotChildDeviceDetailKasauiBinding.h(this);
            fragmentBaseIotChildDeviceDetailKasauiBinding.setLifecycleOwner(this);
        }
        ContentExtVDB contentextvdb = this._mContentExtBinding;
        if (contentextvdb == null) {
            return;
        }
        contentextvdb.setLifecycleOwner(this);
    }

    private final void Dd() {
        List<MultiFeaturesGridView.FeatureData> listVc = Vc();
        int i11 = listVc.size() != 4 ? 3 : 4;
        MultiFeaturesGridView multiFeaturesGridView = cd().A;
        multiFeaturesGridView.f(i11);
        multiFeaturesGridView.setFeatureData(listVc);
        multiFeaturesGridView.setOnFeatureItemClickListener(this);
    }

    private final boolean Ed() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        return (baseALIoTDevice == null || baseALIoTDevice.isThingOnline()) ? false : true;
    }

    private final void Od() {
        CardView cardView = cd().f31216b;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            de();
        }
    }

    private final void ce() {
        if (rd().getIsUserRoleTypeDevice()) {
            cd().f31217c.setVisibility(0);
        } else {
            cd().f31217c.setVisibility(8);
            de();
        }
        qb0.a.b("IoTDetail showLocalOnlyOrUserDeviceTips isUserRoleTypeDevice: " + rd().getIsUserRoleTypeDevice());
    }

    private final void de() {
        boolean zP0 = rd().p0();
        ImageView imageView = cd().f31222i;
        kotlin.jvm.internal.j.g(imageView, "mBinding.imgMoreLocal");
        imageView.setVisibility(zP0 ? 0 : 8);
        if (!zP0 || !rd().j0()) {
            cd().f31216b.setVisibility(8);
            Gd(false);
        }
        if (Ed()) {
            CardView cardView = cd().f31216b;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
            cardView.setVisibility(0);
            cd().I.setVisibility(8);
        }
        qb0.a.b("IoTDetail showLocalView isNoCloud: " + rd().j0());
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ud(p20.a<Boolean> aVar) {
        Boolean boolA;
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        xe(boolA.booleanValue());
    }

    private final void xe(boolean z11) {
        if (Ed()) {
            CardView cardView = cd().f31216b;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
            cardView.setVisibility(0);
            cd().I.setVisibility(8);
            return;
        }
        if (!z11) {
            boolean zJ0 = rd().j0();
            CardView cardView2 = cd().f31216b;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.cardLocalOnly");
            cardView2.setVisibility(zJ0 ? 0 : 8);
            Gd(zJ0);
            return;
        }
        if (!kotlin.jvm.internal.j.c(rd().q0().getValue(), Boolean.TRUE)) {
            CardView cardView3 = cd().f31216b;
            kotlin.jvm.internal.j.g(cardView3, "mBinding.cardLocalOnly");
            cardView3.setVisibility(8);
            Gd(false);
            return;
        }
        boolean zK0 = rd().k0();
        CardView cardView4 = cd().f31216b;
        kotlin.jvm.internal.j.g(cardView4, "mBinding.cardLocalOnly");
        cardView4.setVisibility(zK0 ? 0 : 8);
        Gd(zK0);
    }

    protected void Ad() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("PARENT_DEVICE_ID_MD5") : null;
        this.mParentDeviceIdMd5 = string2 != null ? string2 : "";
    }

    @CallSuper
    protected void De(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            FragmentBaseIotChildDeviceDetailKasauiBinding fragmentBaseIotChildDeviceDetailKasauiBindingCd = cd();
            String strF = com.tplink.iot.Utils.iot.q.f(requireContext(), baseALIoTDevice);
            kotlin.jvm.internal.j.g(strF, "getDeviceName(requireContext(), device)");
            fragmentBaseIotChildDeviceDetailKasauiBindingCd.L.setText(StringsKt__StringsKt.F0(strF).toString());
            String roomLocation = com.tplink.iot.Utils.iot.q.o(baseALIoTDevice);
            kotlin.jvm.internal.j.g(roomLocation, "roomLocation");
            if (!(roomLocation.length() > 0)) {
                fragmentBaseIotChildDeviceDetailKasauiBindingCd.I.setVisibility(8);
            } else {
                fragmentBaseIotChildDeviceDetailKasauiBindingCd.I.setVisibility(4);
                fragmentBaseIotChildDeviceDetailKasauiBindingCd.I.setText(roomLocation);
            }
        }
    }

    protected void Ld(zy.n<CloudConnectStateResult> nVar) {
        if (nVar == null) {
            return;
        }
        CloudConnectStateResult cloudConnectStateResultA = nVar.a();
        boolean z11 = false;
        if (cloudConnectStateResultA != null && cloudConnectStateResultA.getStatus() == 0) {
            z11 = true;
        }
        xe(z11);
    }

    protected final void Sd(BaseALIoTDevice baseALIoTDevice) {
        this.mBaseALIoTDevice = baseALIoTDevice;
    }

    public abstract List<MultiFeaturesGridView.FeatureData> Vc();

    @LayoutRes
    public abstract int Wc();

    protected final void Wd(boolean z11) {
        this.mIsToggleFromUser = z11;
    }

    /* JADX INFO: renamed from: Yc, reason: from getter */
    protected final DeviceBackgroundResolver getDeviceBackgroundResolver() {
        return this.deviceBackgroundResolver;
    }

    /* JADX INFO: renamed from: Zc, reason: from getter */
    protected final BaseALIoTDevice getMBaseALIoTDevice() {
        return this.mBaseALIoTDevice;
    }

    public void _$_clearFindViewByIdCache() {
        this.f44833o.clear();
    }

    protected final FragmentBaseIotChildDeviceDetailKasauiBinding cd() {
        FragmentBaseIotChildDeviceDetailKasauiBinding fragmentBaseIotChildDeviceDetailKasauiBinding = this._mBinding;
        kotlin.jvm.internal.j.e(fragmentBaseIotChildDeviceDetailKasauiBinding);
        return fragmentBaseIotChildDeviceDetailKasauiBinding;
    }

    @CallSuper
    public void fe() {
        LiveData<BaseALIoTDevice> liveDataM = rd().M();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>(this) { // from class: com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi$subscribeToViewModel$1
            final /* synthetic */ StripChildBaseFragmentKasaUi<ContentExtVDB, parentVM, vm> this$0;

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
                this.this$0.Sd(baseALIoTDevice);
                this.this$0.ve();
                this.this$0.De(baseALIoTDevice);
            }
        };
        liveDataM.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StripChildBaseFragmentKasaUi.je(lVar, obj);
            }
        });
        LiveData<zy.n<CloudConnectStateResult>> liveDataN = qd().N();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final StripChildBaseFragmentKasaUi$subscribeToViewModel$2 stripChildBaseFragmentKasaUi$subscribeToViewModel$2 = new StripChildBaseFragmentKasaUi$subscribeToViewModel$2(this);
        liveDataN.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StripChildBaseFragmentKasaUi.le(stripChildBaseFragmentKasaUi$subscribeToViewModel$2, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataO = qd().O();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final StripChildBaseFragmentKasaUi$subscribeToViewModel$3 stripChildBaseFragmentKasaUi$subscribeToViewModel$3 = new StripChildBaseFragmentKasaUi$subscribeToViewModel$3(this);
        liveDataO.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StripChildBaseFragmentKasaUi.me(stripChildBaseFragmentKasaUi$subscribeToViewModel$3, obj);
            }
        });
        LiveData<Boolean> liveDataA0 = rd().a0();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>(this) { // from class: com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi$subscribeToViewModel$4
            final /* synthetic */ StripChildBaseFragmentKasaUi<ContentExtVDB, parentVM, vm> this$0;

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
                    this.this$0.cd().f31227r.setVisibility(bool.booleanValue() ? 0 : 8);
                }
            }
        };
        liveDataA0.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StripChildBaseFragmentKasaUi.ne(lVar2, obj);
            }
        });
        LiveData<String> liveDataP = rd().P();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        final yf0.l<String, pf0.j> lVar3 = new yf0.l<String, pf0.j>(this) { // from class: com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi$subscribeToViewModel$5
            final /* synthetic */ StripChildBaseFragmentKasaUi<ContentExtVDB, parentVM, vm> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                this.this$0.re();
            }
        };
        liveDataP.observe(viewLifecycleOwner5, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StripChildBaseFragmentKasaUi.pe(lVar3, obj);
            }
        });
    }

    protected final ContentExtVDB gd() {
        ContentExtVDB contentextvdb = this._mContentExtBinding;
        kotlin.jvm.internal.j.e(contentextvdb);
        return contentextvdb;
    }

    @CallSuper
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(requireActivity(), cd().f31233z);
        ce();
        if (ds.a.f74850a.k(this.mDeviceIdMD5)) {
            cd().H.setVisibility(0);
            cd().f31231x.setVisibility(0);
        } else {
            cd().H.setVisibility(8);
            cd().f31231x.setVisibility(8);
        }
        Dd();
    }

    /* JADX INFO: renamed from: jd, reason: from getter */
    protected final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    /* JADX INFO: renamed from: kd, reason: from getter */
    protected final boolean getMIsToggleFromUser() {
        return this.mIsToggleFromUser;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            requireActivity().onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.fl_setting) {
            td();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.card_local_only && rd().p0()) {
            CloudConnectGetStateActivity.qh(requireContext(), this.mDeviceIdMD5);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Ad();
        this.deviceBackgroundResolver = new DeviceBackgroundResolver(requireContext());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        this._mBinding = FragmentBaseIotChildDeviceDetailKasauiBinding.d(inflater, container, false);
        yd(inflater);
        return cd().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._mBinding = null;
        this._mContentExtBinding = null;
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onPause() {
        rd().A0();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onResume() {
        super.onResume();
        rd().y0();
        Od();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        Cd();
        initView();
        fe();
    }

    /* JADX INFO: renamed from: pd, reason: from getter */
    protected final String getMParentDeviceIdMd5() {
        return this.mParentDeviceIdMd5;
    }

    protected final parentVM qd() {
        return (parentVM) this.mParentViewModel.getValue();
    }

    @Override // com.tplink.iot.widget.viewgroup.MultiFeaturesGridView.e
    public void r7(int i11) {
        if (i11 == 0) {
            ScheduleListKasaStyleActivity.nh(getContext(), this.mDeviceIdMD5, false);
            return;
        }
        if (i11 == 1) {
            sd(AwayModeKasaStyleActivity.class, this.mDeviceIdMD5);
            return;
        }
        if (i11 == 2) {
            sd(TimerKasaStyleActivity.class, this.mDeviceIdMD5);
        } else {
            if (i11 != 3) {
                return;
            }
            if (so.a.h(this.mDeviceIdMD5, EnumIoTComponent.ENERGY_MONITORING)) {
                UsageKasaStyleActivity.qh(getContext(), this.mDeviceIdMD5);
            } else {
                RuntimeKasaStyleActivity.mh(getContext(), this.mDeviceIdMD5);
            }
        }
    }

    protected final vm rd() {
        return (vm) this.mViewModel.getValue();
    }

    public abstract void re();

    public void sd(Class<?> cls, String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent(activity, cls);
            intent.putExtra("device_id_md5", str);
            activity.startActivity(intent);
        }
    }

    public abstract void td();

    public abstract void ve();

    @CallSuper
    protected final void yd(LayoutInflater inflater) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        this._mContentExtBinding = (ContentExtVDB) DataBindingUtil.inflate(inflater, Wc(), cd().f31218d, true);
    }

    protected void Gd(boolean z11) {
    }
}
