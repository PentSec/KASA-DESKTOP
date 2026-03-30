package com.tplink.iot.view.smart.automation;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartLog;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.databinding.FragmentSmartAutomationListBinding;
import com.tplink.iot.view.smart.model.DeleteSmartResult;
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
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import g80.u;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartAutomationFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00016B\u0007¢\u0006\u0004\b3\u00104J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u001a\u0010\n\u001a\u00020\u00032\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H\u0002J\u001a\u0010\u000b\u001a\u00020\u00032\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J&\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\u0006\u0010\u001d\u001a\u00020\u0003R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u00102\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00067"}, d2 = {"Lcom/tplink/iot/view/smart/automation/SmartAutomationFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "initView", "Gd", "fe", "Lcom/tplink/libtapoiotnetwork/bean/common/IoTDataWrapper;", "", "dataWrapper", "Dd", "Ed", "Ke", "Wd", "Sd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "onResume", "", "isVisibleToUser", "setUserVisibleHint", "onRefresh", "qc", "de", "Lcom/tplink/iot/databinding/FragmentSmartAutomationListBinding;", "c", "Lcom/tplink/iot/databinding/FragmentSmartAutomationListBinding;", "mBinding", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "d", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mActionViewModel", "Lcom/tplink/iot/viewmodel/smart/SmartLogViewModel;", "e", "Lcom/tplink/iot/viewmodel/smart/SmartLogViewModel;", "mSmartLogViewModel", "Lcom/tplink/iot/view/smart/automation/SmartAutomationAdapter;", "f", "Lcom/tplink/iot/view/smart/automation/SmartAutomationAdapter;", "mAdapter", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "g", "Ljava/util/List;", "mCachedAutomations", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartAutomationFragment extends BaseFragment implements PullToRefreshContainer.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FragmentSmartAutomationListBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private SmartActionViewModel mActionViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private SmartLogViewModel mSmartLogViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private SmartAutomationAdapter mAdapter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartInfo> mCachedAutomations;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f57632i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.automation.SmartAutomationFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartAutomationFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/view/smart/automation/SmartAutomationFragment$a;", "", "Lcom/tplink/iot/view/smart/automation/SmartAutomationFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SmartAutomationFragment a() {
            return new SmartAutomationFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SmartAutomationFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57633a;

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
            f57633a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dd(IoTDataWrapper<Integer> ioTDataWrapper) {
        f0.j();
        int i11 = b.f57633a[ay.a.a(ioTDataWrapper).ordinal()];
        if (i11 == 1) {
            de();
            Sd();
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
    public static final void De(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ed(IoTDataWrapper<Integer> ioTDataWrapper) {
        Integer data;
        if (ioTDataWrapper == null || (data = ioTDataWrapper.getData()) == null || data.intValue() == 0) {
            return;
        }
        int iA = u.a(ioTDataWrapper.getThrowable());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.tplink.iot.view.smart.utils.i.g(activity, iA, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Gd() {
        FragmentSmartAutomationListBinding fragmentSmartAutomationListBinding = this.mBinding;
        if (fragmentSmartAutomationListBinding != null) {
            fragmentSmartAutomationListBinding.f34815c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.automation.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SmartAutomationFragment.Ld(this.f57647a, view);
                }
            });
            fragmentSmartAutomationListBinding.f34813a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.automation.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SmartAutomationFragment.Od(this.f57650a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ke() {
        SmartAutomationAdapter smartAutomationAdapter;
        List<? extends SmartInfo> list = this.mCachedAutomations;
        if (list == null || (smartAutomationAdapter = this.mAdapter) == null) {
            return;
        }
        smartAutomationAdapter.G(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(SmartAutomationFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        LifecycleOwner parentFragment = this$0.getParentFragment();
        zx.a aVar = parentFragment instanceof zx.a ? (zx.a) parentFragment : null;
        if (aVar != null) {
            aVar.M2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(SmartAutomationFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        LifecycleOwner parentFragment = this$0.getParentFragment();
        zx.a aVar = parentFragment instanceof zx.a ? (zx.a) parentFragment : null;
        if (aVar != null) {
            aVar.P2(false);
        }
        this$0.Wd();
    }

    private final void Sd() {
        zo.a.t();
    }

    private final void Wd() {
        zo.a.u();
    }

    public static final SmartAutomationFragment ce() {
        return INSTANCE.a();
    }

    private final void fe() {
        SmartActionViewModel smartActionViewModel = this.mActionViewModel;
        SmartLogViewModel smartLogViewModel = null;
        if (smartActionViewModel == null) {
            kotlin.jvm.internal.j.y("mActionViewModel");
            smartActionViewModel = null;
        }
        MediatorLiveData<List<com.tplink.iot.model.smart.b>> mediatorLiveDataL0 = smartActionViewModel.l0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<List<com.tplink.iot.model.smart.b>, pf0.j> lVar = new yf0.l<List<com.tplink.iot.model.smart.b>, pf0.j>() { // from class: com.tplink.iot.view.smart.automation.SmartAutomationFragment$subscribeData$1$1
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
                FragmentSmartAutomationListBinding fragmentSmartAutomationListBinding = this.this$0.mBinding;
                if (fragmentSmartAutomationListBinding == null || (pullToRefreshContainer = fragmentSmartAutomationListBinding.f34817e) == null) {
                    return;
                }
                pullToRefreshContainer.A();
            }
        };
        mediatorLiveDataL0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.smart.automation.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartAutomationFragment.De(lVar, obj);
            }
        });
        MutableLiveData<List<SmartInfo>> mutableLiveDataQ = smartActionViewModel.Q();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<List<SmartInfo>, pf0.j> lVar2 = new yf0.l<List<SmartInfo>, pf0.j>() { // from class: com.tplink.iot.view.smart.automation.SmartAutomationFragment$subscribeData$1$2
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
                this.this$0.mCachedAutomations = list;
                this.this$0.Ke();
            }
        };
        mutableLiveDataQ.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.view.smart.automation.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartAutomationFragment.je(lVar2, obj);
            }
        });
        SingleLiveEvent<IoTDataWrapper<Integer>> singleLiveEventY = smartActionViewModel.Y();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final SmartAutomationFragment$subscribeData$1$3 smartAutomationFragment$subscribeData$1$3 = new SmartAutomationFragment$subscribeData$1$3(this);
        singleLiveEventY.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.view.smart.automation.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartAutomationFragment.le(smartAutomationFragment$subscribeData$1$3, obj);
            }
        });
        SingleLiveEvent<IoTDataWrapper<Integer>> singleLiveEventV = smartActionViewModel.V();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final SmartAutomationFragment$subscribeData$1$4 smartAutomationFragment$subscribeData$1$4 = new SmartAutomationFragment$subscribeData$1$4(this);
        singleLiveEventV.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.view.smart.automation.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartAutomationFragment.me(smartAutomationFragment$subscribeData$1$4, obj);
            }
        });
        MutableLiveData<List<ThingInfo>> mutableLiveDataS = smartActionViewModel.S();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        final yf0.l<List<ThingInfo>, pf0.j> lVar3 = new yf0.l<List<ThingInfo>, pf0.j>() { // from class: com.tplink.iot.view.smart.automation.SmartAutomationFragment$subscribeData$1$5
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
                this.this$0.Ke();
            }
        };
        mutableLiveDataS.observe(viewLifecycleOwner5, new Observer() { // from class: com.tplink.iot.view.smart.automation.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartAutomationFragment.ne(lVar3, obj);
            }
        });
        MutableLiveData<List<GroupInfo>> mutableLiveDataR = smartActionViewModel.R();
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        final yf0.l<List<GroupInfo>, pf0.j> lVar4 = new yf0.l<List<GroupInfo>, pf0.j>() { // from class: com.tplink.iot.view.smart.automation.SmartAutomationFragment$subscribeData$1$6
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
                this.this$0.Ke();
            }
        };
        mutableLiveDataR.observe(viewLifecycleOwner6, new Observer() { // from class: com.tplink.iot.view.smart.automation.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartAutomationFragment.pe(lVar4, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataX = smartActionViewModel.X();
        LifecycleOwner viewLifecycleOwner7 = getViewLifecycleOwner();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar5 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.view.smart.automation.SmartAutomationFragment$subscribeData$1$7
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
                this.this$0.Ke();
            }
        };
        liveDataX.observe(viewLifecycleOwner7, new Observer() { // from class: com.tplink.iot.view.smart.automation.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartAutomationFragment.re(lVar5, obj);
            }
        });
        LiveData<List<CustomizedEffect>> liveDataT = smartActionViewModel.T();
        LifecycleOwner viewLifecycleOwner8 = getViewLifecycleOwner();
        final yf0.l<List<CustomizedEffect>, pf0.j> lVar6 = new yf0.l<List<CustomizedEffect>, pf0.j>() { // from class: com.tplink.iot.view.smart.automation.SmartAutomationFragment$subscribeData$1$8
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
                this.this$0.Ke();
            }
        };
        liveDataT.observe(viewLifecycleOwner8, new Observer() { // from class: com.tplink.iot.view.smart.automation.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartAutomationFragment.ve(lVar6, obj);
            }
        });
        LiveData<List<DeviceCloudProductV2>> liveDataW = smartActionViewModel.W();
        LifecycleOwner viewLifecycleOwner9 = getViewLifecycleOwner();
        final yf0.l<List<DeviceCloudProductV2>, pf0.j> lVar7 = new yf0.l<List<DeviceCloudProductV2>, pf0.j>() { // from class: com.tplink.iot.view.smart.automation.SmartAutomationFragment$subscribeData$1$9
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
                this.this$0.Ke();
            }
        };
        liveDataW.observe(viewLifecycleOwner9, new Observer() { // from class: com.tplink.iot.view.smart.automation.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartAutomationFragment.xe(lVar7, obj);
            }
        });
        SmartLogViewModel smartLogViewModel2 = this.mSmartLogViewModel;
        if (smartLogViewModel2 == null) {
            kotlin.jvm.internal.j.y("mSmartLogViewModel");
        } else {
            smartLogViewModel = smartLogViewModel2;
        }
        SingleLiveEvent<List<SmartLog>> singleLiveEventS = smartLogViewModel.s();
        LifecycleOwner viewLifecycleOwner10 = getViewLifecycleOwner();
        final yf0.l<List<SmartLog>, pf0.j> lVar8 = new yf0.l<List<SmartLog>, pf0.j>() { // from class: com.tplink.iot.view.smart.automation.SmartAutomationFragment$subscribeData$2$1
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
        singleLiveEventS.observe(viewLifecycleOwner10, new Observer() { // from class: com.tplink.iot.view.smart.automation.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartAutomationFragment.Fe(lVar8, obj);
            }
        });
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
            this.mAdapter = new SmartAutomationAdapter(activity, smartActionViewModel);
            FragmentSmartAutomationListBinding fragmentSmartAutomationListBinding = this.mBinding;
            if (fragmentSmartAutomationListBinding != null && (recyclerView = fragmentSmartAutomationListBinding.f34816d) != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                recyclerView.setAdapter(this.mAdapter);
                recyclerView.setNestedScrollingEnabled(true);
            }
        }
        FragmentSmartAutomationListBinding fragmentSmartAutomationListBinding2 = this.mBinding;
        if (fragmentSmartAutomationListBinding2 != null && (pullToRefreshContainer = fragmentSmartAutomationListBinding2.f34817e) != null) {
            pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
            pullToRefreshContainer.setEnableFooter(false);
            pullToRefreshContainer.setListener(this);
        }
        int i11 = com.tplink.libbaseui.base.core.m.i() ? 2131234679 : R.mipmap.empty;
        FragmentSmartAutomationListBinding fragmentSmartAutomationListBinding3 = this.mBinding;
        if (fragmentSmartAutomationListBinding3 == null || (textView = fragmentSmartAutomationListBinding3.f34818f) == null) {
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, ResourcesCompat.getDrawable(getResources(), i11, null), (Drawable) null, (Drawable) null);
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

    public void _$_clearFindViewByIdCache() {
        this.f57632i.clear();
    }

    public final void de() {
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        this.mActionViewModel = (SmartActionViewModel) new ViewModelProvider(this).get(SmartActionViewModel.class);
        this.mSmartLogViewModel = (SmartLogViewModel) new ViewModelProvider(this).get(SmartLogViewModel.class);
        FragmentSmartAutomationListBinding fragmentSmartAutomationListBinding = (FragmentSmartAutomationListBinding) DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.fragment_smart_automation_list, container, false);
        fragmentSmartAutomationListBinding.setLifecycleOwner(getActivity());
        SmartActionViewModel smartActionViewModel = this.mActionViewModel;
        if (smartActionViewModel == null) {
            kotlin.jvm.internal.j.y("mActionViewModel");
            smartActionViewModel = null;
        }
        fragmentSmartAutomationListBinding.d(smartActionViewModel);
        this.mBinding = fragmentSmartAutomationListBinding;
        initView();
        Gd();
        fe();
        FragmentSmartAutomationListBinding fragmentSmartAutomationListBinding2 = this.mBinding;
        if (fragmentSmartAutomationListBinding2 != null) {
            return fragmentSmartAutomationListBinding2.getRoot();
        }
        return null;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
    public void onRefresh() {
        de();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        de();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        if (z11) {
            de();
            return;
        }
        if (isVisible()) {
            String strF = r10.d.H0().f("new_smart_info", "");
            SmartActionViewModel smartActionViewModel = this.mActionViewModel;
            boolean zQ = false;
            if (smartActionViewModel != null) {
                if (smartActionViewModel == null) {
                    kotlin.jvm.internal.j.y("mActionViewModel");
                    smartActionViewModel = null;
                }
                SmartInfo smartInfoD = smartActionViewModel.D(strF);
                if (smartInfoD != null) {
                    zQ = com.tplink.iot.view.smart.utils.h.f57770a.q(smartInfoD);
                }
            }
            if (zQ) {
                r10.d.H0().k("new_smart_info", null);
            }
        }
    }

    @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
    public void qc() {
    }
}
