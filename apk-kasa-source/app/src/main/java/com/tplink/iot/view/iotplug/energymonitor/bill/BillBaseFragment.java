package com.tplink.iot.view.iotplug.energymonitor.bill;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewGroupKt;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSettingKasaStyleFragment;
import com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillTypeKasaStyleFragment;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BillBaseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\bA\u0010BJ\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J&\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0015H&J\b\u0010\u0017\u001a\u00020\u0015H&J\u0012\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0015H\u0016R\"\u0010\"\u001a\u00028\u00008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u00100\u001a\u00020+8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u00104R$\u0010<\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010@\u001a\u0004\u0018\u00010=8&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006C"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillBaseFragment;", "Landroidx/databinding/ViewDataBinding;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Landroid/view/View$OnClickListener;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "kd", "initView", "td", "pd", "", "getLayoutId", "jd", "v", "onClick", "titleId", "sd", "c", "Landroidx/databinding/ViewDataBinding;", "getMBinding", "()Landroidx/databinding/ViewDataBinding;", "setMBinding", "(Landroidx/databinding/ViewDataBinding;)V", "mBinding", "", "d", "Ljava/lang/String;", "Yc", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingViewModel;", "e", "Lpf0/f;", "cd", "()Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingViewModel;", "mViewModel", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingActivity;", "f", "Wc", "()Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingActivity;", "activity", "g", "Landroid/view/View;", "gd", "()Landroid/view/View;", "setSaveItemView", "(Landroid/view/View;)V", "saveItemView", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Zc", "()Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "mOnMenuItemClickListener", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class BillBaseFragment<T extends ViewDataBinding> extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public T mBinding;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private View saveItemView;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f51290i = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<BillSettingViewModel>(this) { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment$mViewModel$2
        final /* synthetic */ BillBaseFragment<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final BillSettingViewModel invoke() {
            BillBaseFragment<T> billBaseFragment = this.this$0;
            String mDeviceIdMD5 = billBaseFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = billBaseFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (BillSettingViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(billBaseFragment.requireActivity(), mDeviceIdMD5)).get(BillSettingViewModel.class));
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f activity = kotlin.b.b(new yf0.a<BillSettingActivity>(this) { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment$activity$2
        final /* synthetic */ BillBaseFragment<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final BillSettingActivity invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingActivity");
            return (BillSettingActivity) activity;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(final BillBaseFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0 instanceof BillSettingKasaStyleFragment) {
            this$0.Wc().finish();
            return;
        }
        if (!(this$0 instanceof BillTypeKasaStyleFragment)) {
            this$0.Wc().getSupportFragmentManager().popBackStack();
            return;
        }
        LiveData<ElectricityPriceConfig> liveDataM = this$0.cd().M();
        LifecycleOwner viewLifecycleOwner = ((BillTypeKasaStyleFragment) this$0).getViewLifecycleOwner();
        final yf0.l<ElectricityPriceConfig, pf0.j> lVar = new yf0.l<ElectricityPriceConfig, pf0.j>(this$0) { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment$onViewCreated$1$1$1$1
            final /* synthetic */ BillBaseFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this$0;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ElectricityPriceConfig electricityPriceConfig) {
                invoke2(electricityPriceConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ElectricityPriceConfig electricityPriceConfig) {
                if (this.this$0.cd().a0(electricityPriceConfig)) {
                    this.this$0.Wc().finish();
                } else {
                    this.this$0.Wc().getSupportFragmentManager().popBackStack();
                }
            }
        };
        liveDataM.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillBaseFragment.rd(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final BillSettingActivity Wc() {
        return (BillSettingActivity) this.activity.getValue();
    }

    /* JADX INFO: renamed from: Yc, reason: from getter */
    protected final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    public abstract Toolbar.OnMenuItemClickListener Zc();

    public void _$_clearFindViewByIdCache() {
        this.f51290i.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final BillSettingViewModel cd() {
        return (BillSettingViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: gd, reason: from getter */
    public final View getSaveItemView() {
        return this.saveItemView;
    }

    public abstract int getLayoutId();

    public final T getMBinding() {
        T t11 = this.mBinding;
        if (t11 != null) {
            return t11;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(Wc(), getMBinding().getRoot().findViewById(R.id.toolbar));
    }

    public abstract int jd();

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(inflater, getLayoutId(), container, false);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(inflater, getLayoutId(), container, false)");
        setMBinding(viewDataBindingInflate);
        return getMBinding().getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        ViewDataBinding mBinding = getMBinding();
        mBinding.setLifecycleOwner(getViewLifecycleOwner());
        TextView textView = (TextView) mBinding.getRoot().findViewById(R.id.toolbar_title);
        if (textView != null) {
            textView.setText(jd());
        }
        Toolbar toolbar = (Toolbar) mBinding.getRoot().findViewById(R.id.toolbar);
        if (toolbar != null) {
            kotlin.jvm.internal.j.g(toolbar, "findViewById<Toolbar>(R.id.toolbar)");
            toolbar.inflateMenu(R.menu.common_save);
            Iterator<View> it = ViewGroupKt.getChildren(toolbar).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                View next = it.next();
                if (next instanceof ActionMenuView) {
                    this.saveItemView = next.findViewById(R.id.common_save);
                    break;
                }
            }
            toolbar.setOnMenuItemClickListener(Zc());
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BillBaseFragment.qd(this.f51363a, view2);
                }
            });
        }
        kd();
        initView();
        td();
        pd();
    }

    public void sd(int i11) {
        TextView textView = (TextView) getMBinding().getRoot().findViewById(R.id.toolbar_title);
        if (textView != null) {
            textView.setText(i11);
        }
    }

    public final void setMBinding(T t11) {
        kotlin.jvm.internal.j.h(t11, "<set-?>");
        this.mBinding = t11;
    }

    public void onClick(View view) {
    }

    public void kd() {
    }

    public void pd() {
    }

    public void td() {
    }
}
