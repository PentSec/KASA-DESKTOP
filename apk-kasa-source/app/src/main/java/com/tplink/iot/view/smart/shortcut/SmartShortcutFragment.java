package com.tplink.iot.view.smart.shortcut;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartLog;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.databinding.FragmentSmartShortcutListBinding;
import com.tplink.iot.view.smart.model.DeleteSmartResult;
import com.tplink.iot.view.smart.shortcut.SmartShortcutAdapter;
import com.tplink.iot.view.smart.utils.LocalSmartUtils;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.iot.viewmodel.smart.SmartLogViewModel;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.RunShortCutResultBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartShortcutFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 >2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b<\u0010=J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\u001a\u0010\u0011\u001a\u00020\u00042\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\b\u0010\u0013\u001a\u00020\u0004H\u0002J\b\u0010\u0014\u001a\u00020\u0004H\u0002J\u0012\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J&\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0002H\u0016J\b\u0010 \u001a\u00020\u0004H\u0016J\b\u0010!\u001a\u00020\u0002H\u0016J\u0006\u0010\"\u001a\u00020\u0004J\u000e\u0010#\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001e\u0010;\u001a\n\u0012\u0004\u0012\u000208\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006@"}, d2 = {"Lcom/tplink/iot/view/smart/shortcut/SmartShortcutFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "", "edit", "Lpf0/j;", "Ld", "sortable", "Od", "initView", "ce", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/RunShortCutResultBean;", "resultBean", "Wd", "pe", "Lcom/tplink/libtapoiotnetwork/bean/common/IoTDataWrapper;", "", "dataWrapper", "Sd", "jf", "le", "je", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "isVisibleToUser", "setUserVisibleHint", "onResume", "onBackPressed", "ne", "S6", "Lcom/tplink/iot/databinding/FragmentSmartShortcutListBinding;", "c", "Lcom/tplink/iot/databinding/FragmentSmartShortcutListBinding;", "mBinding", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "d", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mActionViewModel", "Lcom/tplink/iot/viewmodel/smart/SmartLogViewModel;", "e", "Lcom/tplink/iot/viewmodel/smart/SmartLogViewModel;", "mSmartLogViewModel", "Lcom/tplink/iot/view/smart/shortcut/SmartShortcutAdapter;", "f", "Lcom/tplink/iot/view/smart/shortcut/SmartShortcutAdapter;", "mAdapter", "g", "I", "columnCount", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "i", "Ljava/util/List;", "mCachedShortcuts", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartShortcutFragment extends BaseFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FragmentSmartShortcutListBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private SmartActionViewModel mActionViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private SmartLogViewModel mSmartLogViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private SmartShortcutAdapter mAdapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartInfo> mCachedShortcuts;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f57687k = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int columnCount = 2;

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.shortcut.SmartShortcutFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartShortcutFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/smart/shortcut/SmartShortcutFragment$a;", "", "", "columnCount", "Lcom/tplink/iot/view/smart/shortcut/SmartShortcutFragment;", "a", "", "ARG_COLUMN_COUNT", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SmartShortcutFragment a(int columnCount) {
            SmartShortcutFragment smartShortcutFragment = new SmartShortcutFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("smart_shortcut_list_column-count", columnCount);
            smartShortcutFragment.setArguments(bundle);
            return smartShortcutFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SmartShortcutFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57688a;

        static {
            int[] iArr = new int[DeleteSmartResult.values().length];
            try {
                iArr[DeleteSmartResult.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeleteSmartResult.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeleteSmartResult.ERROR_DEVICE_OFFLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f57688a = iArr;
        }
    }

    /* JADX INFO: compiled from: SmartShortcutFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/view/smart/shortcut/SmartShortcutFragment$c", "Lcom/tplink/iot/view/smart/shortcut/SmartShortcutAdapter$a;", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SmartShortcutAdapter.a {
        c() {
        }

        @Override // com.tplink.iot.view.smart.shortcut.SmartShortcutAdapter.a
        public void a() {
            SmartShortcutFragment.this.S6(true);
            SmartShortcutFragment.this.Ld(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ke(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ld(boolean z11) {
        LifecycleOwner parentFragment = getParentFragment();
        zx.a aVar = parentFragment instanceof zx.a ? (zx.a) parentFragment : null;
        if (aVar != null) {
            aVar.S6(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Od(boolean z11) {
        LifecycleOwner parentFragment = getParentFragment();
        zx.a aVar = parentFragment instanceof zx.a ? (zx.a) parentFragment : null;
        if (aVar != null) {
            aVar.P4(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Sd(IoTDataWrapper<Integer> ioTDataWrapper) {
        f0.j();
        int i11 = b.f57688a[ay.a.a(ioTDataWrapper).ordinal()];
        if (i11 == 1) {
            ne();
            je();
        } else if (i11 == 2) {
            com.tplink.iot.view.smart.utils.h.B(getActivity());
        } else {
            if (i11 != 3) {
                return;
            }
            LocalSmartUtils.c(getActivity());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ve(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Wd(RunShortCutResultBean runShortCutResultBean) {
        if (runShortCutResultBean.getSmartId() != null) {
            if (runShortCutResultBean.getCode() == 404) {
                f0.A(requireActivity(), R.string.smart_action_condition_fail_toast);
                ne();
                return;
            }
            if (runShortCutResultBean.isSuccess()) {
                List<String> failedDeviceNames = runShortCutResultBean.getFailedDeviceNames();
                if (failedDeviceNames != null && !failedDeviceNames.isEmpty()) {
                    Context context = getContext();
                    kotlin.jvm.internal.j.g(failedDeviceNames, "failedDeviceNames");
                    String string = getString(R.string.smart_action_execute_fail_title);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.smart…ction_execute_fail_title)");
                    String string2 = getString(R.string.smart_action_execute_fail_summary);
                    kotlin.jvm.internal.j.g(string2, "getString(R.string.smart…ion_execute_fail_summary)");
                    com.tplink.iot.view.smart.utils.h.C(context, failedDeviceNames, string, string2);
                }
            } else {
                f0.A(requireActivity(), R.string.operation_failed_try_again);
            }
            SmartShortcutAdapter smartShortcutAdapter = this.mAdapter;
            if (smartShortcutAdapter != null) {
                smartShortcutAdapter.O(runShortCutResultBean);
            }
        }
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

    private final void ce() {
        FragmentSmartShortcutListBinding fragmentSmartShortcutListBinding = this.mBinding;
        if (fragmentSmartShortcutListBinding != null) {
            fragmentSmartShortcutListBinding.f34838c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.shortcut.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SmartShortcutFragment.fe(this.f57711a, view);
                }
            });
            fragmentSmartShortcutListBinding.f34836a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.shortcut.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SmartShortcutFragment.de(this.f57712a, view);
                }
            });
        }
        SmartShortcutAdapter smartShortcutAdapter = this.mAdapter;
        if (smartShortcutAdapter != null) {
            smartShortcutAdapter.K(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(SmartShortcutFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        LifecycleOwner parentFragment = this$0.getParentFragment();
        zx.a aVar = parentFragment instanceof zx.a ? (zx.a) parentFragment : null;
        if (aVar != null) {
            aVar.P2(true);
        }
        this$0.le();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(SmartShortcutFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        LifecycleOwner parentFragment = this$0.getParentFragment();
        zx.a aVar = parentFragment instanceof zx.a ? (zx.a) parentFragment : null;
        if (aVar != null) {
            aVar.M2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ff(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initView() {
        TextView textView;
        PullToRefreshContainer pullToRefreshContainer;
        RecyclerView recyclerView;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            SmartActionViewModel smartActionViewModel = this.mActionViewModel;
            if (smartActionViewModel == null) {
                kotlin.jvm.internal.j.y("mActionViewModel");
                smartActionViewModel = null;
            }
            this.mAdapter = new SmartShortcutAdapter(activity, smartActionViewModel);
            FragmentSmartShortcutListBinding fragmentSmartShortcutListBinding = this.mBinding;
            if (fragmentSmartShortcutListBinding != null && (recyclerView = fragmentSmartShortcutListBinding.f34839d) != null) {
                recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), this.columnCount));
                recyclerView.setAdapter(this.mAdapter);
                recyclerView.setNestedScrollingEnabled(true);
            }
        }
        FragmentSmartShortcutListBinding fragmentSmartShortcutListBinding2 = this.mBinding;
        if (fragmentSmartShortcutListBinding2 != null && (pullToRefreshContainer = fragmentSmartShortcutListBinding2.f34840e) != null) {
            pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
            pullToRefreshContainer.setEnableFooter(false);
            pullToRefreshContainer.setListener(new d());
        }
        int i11 = com.tplink.libbaseui.base.core.m.i() ? 2131234679 : R.mipmap.empty;
        FragmentSmartShortcutListBinding fragmentSmartShortcutListBinding3 = this.mBinding;
        if (fragmentSmartShortcutListBinding3 == null || (textView = fragmentSmartShortcutListBinding3.f34841f) == null) {
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, ResourcesCompat.getDrawable(getResources(), i11, null), (Drawable) null, (Drawable) null);
    }

    private final void je() {
        zo.a.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jf() {
        SmartShortcutAdapter smartShortcutAdapter;
        List<? extends SmartInfo> list = this.mCachedShortcuts;
        if (list == null || (smartShortcutAdapter = this.mAdapter) == null) {
            return;
        }
        smartShortcutAdapter.J(list);
    }

    private final void le() {
        zo.a.r();
    }

    public static final SmartShortcutFragment me(int i11) {
        return INSTANCE.a(i11);
    }

    private final void pe() {
        SmartActionViewModel smartActionViewModel = this.mActionViewModel;
        SmartLogViewModel smartLogViewModel = null;
        if (smartActionViewModel == null) {
            kotlin.jvm.internal.j.y("mActionViewModel");
            smartActionViewModel = null;
        }
        MediatorLiveData<List<com.tplink.iot.model.smart.b>> mediatorLiveDataL0 = smartActionViewModel.l0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<List<com.tplink.iot.model.smart.b>, pf0.j> lVar = new yf0.l<List<com.tplink.iot.model.smart.b>, pf0.j>() { // from class: com.tplink.iot.view.smart.shortcut.SmartShortcutFragment$subscribeData$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<com.tplink.iot.model.smart.b> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<com.tplink.iot.model.smart.b> list) {
                PullToRefreshContainer pullToRefreshContainer;
                if (f0.o()) {
                    f0.j();
                }
                FragmentSmartShortcutListBinding fragmentSmartShortcutListBinding = this.this$0.mBinding;
                if (fragmentSmartShortcutListBinding == null || (pullToRefreshContainer = fragmentSmartShortcutListBinding.f34840e) == null) {
                    return;
                }
                pullToRefreshContainer.A();
            }
        };
        mediatorLiveDataL0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.smart.shortcut.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartShortcutFragment.re(lVar, obj);
            }
        });
        MutableLiveData<List<SmartInfo>> mutableLiveDataH0 = smartActionViewModel.h0();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<List<SmartInfo>, pf0.j> lVar2 = new yf0.l<List<SmartInfo>, pf0.j>() { // from class: com.tplink.iot.view.smart.shortcut.SmartShortcutFragment$subscribeData$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<SmartInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SmartInfo> list) {
                if (f0.o()) {
                    f0.j();
                }
                this.this$0.Od(list.size() > 1);
                this.this$0.mCachedShortcuts = list;
                this.this$0.jf();
            }
        };
        mutableLiveDataH0.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.view.smart.shortcut.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartShortcutFragment.ve(lVar2, obj);
            }
        });
        MutableLiveData<List<ThingInfo>> mutableLiveDataS = smartActionViewModel.S();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<List<ThingInfo>, pf0.j> lVar3 = new yf0.l<List<ThingInfo>, pf0.j>() { // from class: com.tplink.iot.view.smart.shortcut.SmartShortcutFragment$subscribeData$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<ThingInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<ThingInfo> list) {
                this.this$0.jf();
            }
        };
        mutableLiveDataS.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.view.smart.shortcut.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartShortcutFragment.xe(lVar3, obj);
            }
        });
        MutableLiveData<List<GroupInfo>> mutableLiveDataR = smartActionViewModel.R();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final yf0.l<List<GroupInfo>, pf0.j> lVar4 = new yf0.l<List<GroupInfo>, pf0.j>() { // from class: com.tplink.iot.view.smart.shortcut.SmartShortcutFragment$subscribeData$1$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<GroupInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<GroupInfo> list) {
                this.this$0.jf();
            }
        };
        mutableLiveDataR.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.view.smart.shortcut.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartShortcutFragment.De(lVar4, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataX = smartActionViewModel.X();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar5 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.view.smart.shortcut.SmartShortcutFragment$subscribeData$1$5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                this.this$0.jf();
            }
        };
        liveDataX.observe(viewLifecycleOwner5, new Observer() { // from class: com.tplink.iot.view.smart.shortcut.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartShortcutFragment.Fe(lVar5, obj);
            }
        });
        LiveData<List<CustomizedEffect>> liveDataT = smartActionViewModel.T();
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        final yf0.l<List<CustomizedEffect>, pf0.j> lVar6 = new yf0.l<List<CustomizedEffect>, pf0.j>() { // from class: com.tplink.iot.view.smart.shortcut.SmartShortcutFragment$subscribeData$1$6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<CustomizedEffect> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<CustomizedEffect> list) {
                this.this$0.jf();
            }
        };
        liveDataT.observe(viewLifecycleOwner6, new Observer() { // from class: com.tplink.iot.view.smart.shortcut.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartShortcutFragment.Ke(lVar6, obj);
            }
        });
        LiveData<List<DeviceCloudProductV2>> liveDataW = smartActionViewModel.W();
        LifecycleOwner viewLifecycleOwner7 = getViewLifecycleOwner();
        final yf0.l<List<DeviceCloudProductV2>, pf0.j> lVar7 = new yf0.l<List<DeviceCloudProductV2>, pf0.j>() { // from class: com.tplink.iot.view.smart.shortcut.SmartShortcutFragment$subscribeData$1$7
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<DeviceCloudProductV2> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<DeviceCloudProductV2> list) {
                this.this$0.jf();
            }
        };
        liveDataW.observe(viewLifecycleOwner7, new Observer() { // from class: com.tplink.iot.view.smart.shortcut.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartShortcutFragment.Le(lVar7, obj);
            }
        });
        SingleLiveEvent<IoTDataWrapper<Integer>> singleLiveEventV = smartActionViewModel.V();
        LifecycleOwner viewLifecycleOwner8 = getViewLifecycleOwner();
        final SmartShortcutFragment$subscribeData$1$8 smartShortcutFragment$subscribeData$1$8 = new SmartShortcutFragment$subscribeData$1$8(this);
        singleLiveEventV.observe(viewLifecycleOwner8, new Observer() { // from class: com.tplink.iot.view.smart.shortcut.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartShortcutFragment.Ve(smartShortcutFragment$subscribeData$1$8, obj);
            }
        });
        SingleLiveEvent<RunShortCutResultBean> singleLiveEventZ = smartActionViewModel.Z();
        LifecycleOwner viewLifecycleOwner9 = getViewLifecycleOwner();
        final yf0.l<RunShortCutResultBean, pf0.j> lVar8 = new yf0.l<RunShortCutResultBean, pf0.j>() { // from class: com.tplink.iot.view.smart.shortcut.SmartShortcutFragment$subscribeData$1$9
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RunShortCutResultBean runShortCutResultBean) {
                invoke2(runShortCutResultBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RunShortCutResultBean resultBean) {
                SmartShortcutFragment smartShortcutFragment = this.this$0;
                kotlin.jvm.internal.j.g(resultBean, "resultBean");
                smartShortcutFragment.Wd(resultBean);
            }
        };
        singleLiveEventZ.observe(viewLifecycleOwner9, new Observer() { // from class: com.tplink.iot.view.smart.shortcut.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartShortcutFragment.Ye(lVar8, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataG0 = smartActionViewModel.g0();
        LifecycleOwner viewLifecycleOwner10 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar9 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.smart.shortcut.SmartShortcutFragment$subscribeData$1$10
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean empty) {
                kotlin.jvm.internal.j.g(empty, "empty");
                if (empty.booleanValue()) {
                    this.this$0.S6(false);
                    this.this$0.Ld(false);
                }
            }
        };
        mutableLiveDataG0.observe(viewLifecycleOwner10, new Observer() { // from class: com.tplink.iot.view.smart.shortcut.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartShortcutFragment.Ze(lVar9, obj);
            }
        });
        SmartLogViewModel smartLogViewModel2 = this.mSmartLogViewModel;
        if (smartLogViewModel2 == null) {
            kotlin.jvm.internal.j.y("mSmartLogViewModel");
        } else {
            smartLogViewModel = smartLogViewModel2;
        }
        SingleLiveEvent<List<SmartLog>> singleLiveEventS = smartLogViewModel.s();
        LifecycleOwner viewLifecycleOwner11 = getViewLifecycleOwner();
        final yf0.l<List<SmartLog>, pf0.j> lVar10 = new yf0.l<List<SmartLog>, pf0.j>() { // from class: com.tplink.iot.view.smart.shortcut.SmartShortcutFragment$subscribeData$2$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<SmartLog> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SmartLog> list) {
                SmartActionViewModel smartActionViewModel2 = this.this$0.mActionViewModel;
                if (smartActionViewModel2 == null) {
                    kotlin.jvm.internal.j.y("mActionViewModel");
                    smartActionViewModel2 = null;
                }
                smartActionViewModel2.D0(!com.tplink.iot.Utils.o.b(list));
            }
        };
        singleLiveEventS.observe(viewLifecycleOwner11, new Observer() { // from class: com.tplink.iot.view.smart.shortcut.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartShortcutFragment.ff(lVar10, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void S6(boolean z11) {
        SmartShortcutAdapter smartShortcutAdapter;
        SmartActionViewModel smartActionViewModel = this.mActionViewModel;
        if (smartActionViewModel == null) {
            kotlin.jvm.internal.j.y("mActionViewModel");
            smartActionViewModel = null;
        }
        smartActionViewModel.A0(z11);
        smartActionViewModel.i0().postValue(Boolean.valueOf(z11 ? false : smartActionViewModel.d0()));
        FragmentSmartShortcutListBinding fragmentSmartShortcutListBinding = this.mBinding;
        if (fragmentSmartShortcutListBinding != null) {
            fragmentSmartShortcutListBinding.f34840e.setEnable(!z11);
        }
        if (z11 || (smartShortcutAdapter = this.mAdapter) == null) {
            return;
        }
        smartShortcutAdapter.v(z11);
    }

    public void _$_clearFindViewByIdCache() {
        this.f57687k.clear();
    }

    public final void ne() {
        SmartActionViewModel smartActionViewModel = this.mActionViewModel;
        if (smartActionViewModel == null || this.mSmartLogViewModel == null) {
            return;
        }
        SmartLogViewModel smartLogViewModel = null;
        if (smartActionViewModel == null) {
            kotlin.jvm.internal.j.y("mActionViewModel");
            smartActionViewModel = null;
        }
        smartActionViewModel.N();
        smartActionViewModel.K();
        smartActionViewModel.J();
        smartActionViewModel.U();
        smartActionViewModel.L();
        SmartLogViewModel smartLogViewModel2 = this.mSmartLogViewModel;
        if (smartLogViewModel2 == null) {
            kotlin.jvm.internal.j.y("mSmartLogViewModel");
        } else {
            smartLogViewModel = smartLogViewModel2;
        }
        smartLogViewModel.w(smartLogViewModel.y());
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        SmartShortcutAdapter smartShortcutAdapter = this.mAdapter;
        if (!(smartShortcutAdapter != null && smartShortcutAdapter.getMEditShortcutMode())) {
            return super.onBackPressed();
        }
        S6(false);
        Ld(false);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.columnCount = arguments.getInt("smart_shortcut_list_column-count");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        this.mActionViewModel = (SmartActionViewModel) new ViewModelProvider(this).get(SmartActionViewModel.class);
        this.mSmartLogViewModel = (SmartLogViewModel) new ViewModelProvider(this).get(SmartLogViewModel.class);
        FragmentSmartShortcutListBinding fragmentSmartShortcutListBinding = (FragmentSmartShortcutListBinding) DataBindingUtil.inflate(LayoutInflater.from(getActivity()), R.layout.fragment_smart_shortcut_list, container, false);
        fragmentSmartShortcutListBinding.setLifecycleOwner(getActivity());
        SmartActionViewModel smartActionViewModel = this.mActionViewModel;
        if (smartActionViewModel == null) {
            kotlin.jvm.internal.j.y("mActionViewModel");
            smartActionViewModel = null;
        }
        fragmentSmartShortcutListBinding.d(smartActionViewModel);
        this.mBinding = fragmentSmartShortcutListBinding;
        initView();
        ce();
        pe();
        FragmentSmartShortcutListBinding fragmentSmartShortcutListBinding2 = this.mBinding;
        if (fragmentSmartShortcutListBinding2 != null) {
            return fragmentSmartShortcutListBinding2.getRoot();
        }
        return null;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ne();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        if (z11) {
            ne();
            return;
        }
        if (isVisible()) {
            String strF = r10.d.H0().f("new_smart_info", "");
            SmartActionViewModel smartActionViewModel = this.mActionViewModel;
            boolean z12 = false;
            if (smartActionViewModel != null) {
                if (smartActionViewModel == null) {
                    kotlin.jvm.internal.j.y("mActionViewModel");
                    smartActionViewModel = null;
                }
                SmartInfo smartInfoD = smartActionViewModel.D(strF);
                if (smartInfoD != null) {
                    z12 = com.tplink.iot.view.smart.utils.h.f57770a.z(smartInfoD);
                }
            }
            if (z12) {
                r10.d.H0().k("new_smart_info", null);
            }
        }
    }

    /* JADX INFO: compiled from: SmartShortcutFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/smart/shortcut/SmartShortcutFragment$d", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements PullToRefreshContainer.f {
        d() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            SmartShortcutFragment.this.ne();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
