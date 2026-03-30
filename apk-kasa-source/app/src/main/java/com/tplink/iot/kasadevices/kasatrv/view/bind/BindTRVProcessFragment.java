package com.tplink.iot.kasadevices.kasatrv.view.bind;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.databinding.FragmentBindTrvProcessBinding;
import com.tplink.iot.kasadevices.kasatrv.adapter.BindProcessAdapter;
import com.tplink.iot.kasadevices.kasatrv.adapter.BindTrvItemBean;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110BindTrvViewModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.libpag.PAGFile;
import org.libpag.PAGView;

/* JADX INFO: compiled from: BindTRVProcessFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 M2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001NB\u0007¢\u0006\u0004\bK\u0010LJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0016\u0010\u0010\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\fH\u0002J\u001a\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0012\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010 \u001a\u00020\u0004H\u0016J\b\u0010!\u001a\u00020\u0004H\u0016R\u001b\u0010'\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020(0\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00107\u001a\u0002038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010$\u001a\u0004\b5\u00106R\"\u0010>\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010B\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00109\u001a\u0004\b@\u0010;\"\u0004\bA\u0010=R\"\u0010D\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u00109\u001a\u0004\bD\u0010;\"\u0004\bE\u0010=R\u001b\u0010J\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010$\u001a\u0004\bH\u0010I¨\u0006O"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/bind/BindTRVProcessFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentBindTrvProcessBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "Od", "fe", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "devices", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/e;", "ud", "", "isRetry", "td", "data", "yd", "ce", "isBack", "Gd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "v", "onClick", "onResume", "onStop", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel;", "g", "Lpf0/f;", "Ed", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel;", "mViewModel", "", "i", "Ljava/lang/String;", "getMDeviceIdMd5", "()Ljava/lang/String;", "setMDeviceIdMd5", "(Ljava/lang/String;)V", "mDeviceIdMd5", "k", "Ljava/util/List;", "trvList", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindProcessAdapter;", "o", "Dd", "()Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindProcessAdapter;", "mAdapter", "p", "Z", "Cd", "()Z", "setBindComplete", "(Z)V", "bindComplete", "q", "Ld", "Wd", "isStartToBind", "r", "isAlreadySetSmart", "Sd", "Lcom/tplink/iot/kasadevices/kasatrv/view/bind/KasaKE110BindTRVBaseActivity;", "s", "Ad", "()Lcom/tplink/iot/kasadevices/kasatrv/view/bind/KasaKE110BindTRVBaseActivity;", "activity", "<init>", "()V", "w", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BindTRVProcessFragment extends BaseBottomSheetFragment<FragmentBindTrvProcessBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f43580x;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean bindComplete;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isAlreadySetSmart;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f43589v = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(Ke110BindTrvViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.BindTRVProcessFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelStore invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.d(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.BindTRVProcessFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMd5 = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private List<String> trvList = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mAdapter = kotlin.b.b(new yf0.a<BindProcessAdapter>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.BindTRVProcessFragment$mAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final BindProcessAdapter invoke() {
            Context contextRequireContext = this.this$0.requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
            return new BindProcessAdapter(contextRequireContext);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isStartToBind = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f activity = kotlin.b.b(new yf0.a<KasaKE110BindTRVBaseActivity>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.BindTRVProcessFragment$activity$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final KasaKE110BindTRVBaseActivity invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.kasadevices.kasatrv.view.bind.KasaKE110BindTRVBaseActivity");
            return (KasaKE110BindTRVBaseActivity) activity;
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.bind.BindTRVProcessFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BindTRVProcessFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0007R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/bind/BindTRVProcessFragment$a;", "", "", "deviceIdMD5", "", "deviceList", "Lcom/tplink/iot/kasadevices/kasatrv/view/bind/BindTRVProcessFragment;", "b", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "DEVICE_LIST", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return BindTRVProcessFragment.f43580x;
        }

        public final BindTRVProcessFragment b(String deviceIdMD5, List<String> deviceList) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(deviceList, "deviceList");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putSerializable("device_list", (Serializable) deviceList);
            BindTRVProcessFragment bindTRVProcessFragment = new BindTRVProcessFragment();
            bindTRVProcessFragment.setArguments(bundle);
            return bindTRVProcessFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = BindTRVProcessFragment.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "BindTRVProcessFragment::class.java.simpleName");
        f43580x = simpleName;
    }

    private final void Gd(boolean z11) {
        dismiss();
        if (Ad().getIsFromOB()) {
            Ed().W(!z11);
            return;
        }
        if (z11 || this.isAlreadySetSmart) {
            Ed().V(z11);
            return;
        }
        SmartControlGuideFragment smartControlGuideFragmentB = SmartControlGuideFragment.INSTANCE.b(this.mDeviceIdMd5);
        FragmentManager fragmentManagerRequireFragmentManager = requireFragmentManager();
        kotlin.jvm.internal.j.g(fragmentManagerRequireFragmentManager, "requireFragmentManager()");
        smartControlGuideFragmentB.showSingle(fragmentManagerRequireFragmentManager);
    }

    private final void Od() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("device_list") : null;
        kotlin.jvm.internal.j.f(serializable, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        this.trvList = (List) serializable;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMd5 = string;
    }

    private final void ce() {
        new TPMaterialDialogV3.Builder(requireContext()).setTitle(R.string.ke110_exit_bind_dialog_title).setMessage(R.string.ke110_message_exit_binding).n(R.string.button_exit, R.color.common_iot_light_black, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.r
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                BindTRVProcessFragment.de(this.f43642a, view);
            }
        }).k(R.string.button_cancel, R.color.common_iot_light_black, null).setCancelable(false).c(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(BindTRVProcessFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Button button = this$0.getMBinding().f31451d;
        kotlin.jvm.internal.j.g(button, "mBinding.btnFinish");
        this$0.Gd(!(button.getVisibility() == 0));
    }

    private final void fe() {
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataY = Ed().y();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.BindTRVProcessFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> list) {
                ArrayList arrayList = new ArrayList();
                for (BaseALIoTDevice baseALIoTDevice : list) {
                    if (this.this$0.trvList.contains(baseALIoTDevice.getDeviceId())) {
                        arrayList.add(baseALIoTDevice);
                    }
                }
                if (this.this$0.Ed().B().getValue() == null) {
                    this.this$0.Ed().B().setValue(this.this$0.ud(arrayList));
                }
            }
        };
        mediatorLiveDataY.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BindTRVProcessFragment.je(lVar, obj);
            }
        });
        MutableLiveData<List<BindTrvItemBean>> mutableLiveDataB = Ed().B();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<List<? extends BindTrvItemBean>, pf0.j> lVar2 = new yf0.l<List<? extends BindTrvItemBean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.BindTRVProcessFragment$subscribeToViewModel$2

            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            public static final class a<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t11, T t12) {
                    return rf0.b.a(Integer.valueOf(((BindTrvItemBean) t12).getStatus()), Integer.valueOf(((BindTrvItemBean) t11).getStatus()));
                }
            }

            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BindTrvItemBean> list) {
                invoke2((List<BindTrvItemBean>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BindTrvItemBean> list) {
                if (list != null) {
                    BindTRVProcessFragment bindTRVProcessFragment = this.this$0;
                    bindTRVProcessFragment.yd(list);
                    if (bindTRVProcessFragment.getBindComplete()) {
                        list = SequencesKt___SequencesKt.s(SequencesKt___SequencesKt.q(CollectionsKt___CollectionsKt.F(list), new a()));
                    }
                    bindTRVProcessFragment.Dd().q(list);
                    if (bindTRVProcessFragment.getIsStartToBind()) {
                        bindTRVProcessFragment.td(false);
                        bindTRVProcessFragment.Wd(false);
                    }
                }
            }
        };
        mutableLiveDataB.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BindTRVProcessFragment.le(lVar2, obj);
            }
        });
        LiveData<SmartControlScheduleInfo> liveDataK = Ed().K();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<SmartControlScheduleInfo, pf0.j> lVar3 = new yf0.l<SmartControlScheduleInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.BindTRVProcessFragment$subscribeToViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleInfo smartControlScheduleInfo) {
                invoke2(smartControlScheduleInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleInfo smartControlScheduleInfo) {
                this.this$0.Sd(smartControlScheduleInfo != null && kotlin.jvm.internal.j.c(smartControlScheduleInfo.getEnable(), Boolean.TRUE));
            }
        };
        liveDataK.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BindTRVProcessFragment.me(lVar3, obj);
            }
        });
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
    public final void td(boolean z11) {
        List<BindTrvItemBean> listM = z11 ? Dd().m() : Dd().n();
        if (z11) {
            this.bindComplete = false;
        }
        if (!listM.isEmpty()) {
            Ed().S(listM);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<BindTrvItemBean> ud(List<? extends BaseALIoTDevice> devices) {
        if (CollectionUtils.isEmpty(devices)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<? extends BaseALIoTDevice> it = devices.iterator();
        while (it.hasNext()) {
            arrayList.add(new BindTrvItemBean(it.next(), !r3.isDeviceOffLine(), 0, 4, null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yd(List<BindTrvItemBean> list) {
        int i11 = 0;
        int i12 = 0;
        for (BindTrvItemBean bindTrvItemBean : list) {
            if (bindTrvItemBean.getStatus() == 2) {
                i12++;
            }
            if (bindTrvItemBean.getStatus() == 0) {
                i11++;
            }
        }
        String str = f43580x;
        qb0.a.d(str, "Loading = " + ((list.size() - i11) - i12) + "  Success = " + i11 + "   Fail = " + i12);
        int i13 = i12 + i11;
        if (i13 != list.size()) {
            FragmentBindTrvProcessBinding mBinding = getMBinding();
            mBinding.f31451d.setVisibility(8);
            mBinding.f31452e.setVisibility(8);
            Button btnDoneForNow = mBinding.f31450c;
            kotlin.jvm.internal.j.g(btnDoneForNow, "btnDoneForNow");
            btnDoneForNow.setVisibility(8);
            TextView btnContinueBind = mBinding.f31449b;
            kotlin.jvm.internal.j.g(btnContinueBind, "btnContinueBind");
            btnContinueBind.setVisibility(8);
            mBinding.f31461s.setText(getString(R.string.ke110_status_binding));
            mBinding.f31460r.setVisibility(4);
            mBinding.f31458p.setVisibility(0);
            mBinding.f31456k.setVisibility(8);
            int iB = ag0.c.b((i13 / list.size()) * 100.0f);
            qb0.a.d(str, "Binding Process = " + iB + " %");
            mBinding.f31448a.setProgressModeAndTextParamsWithAnim(iB, getString(R.string.ke110_status_binding_process, Integer.valueOf(iB)), 100);
            return;
        }
        this.bindComplete = true;
        if (i12 == 0) {
            FragmentBindTrvProcessBinding mBinding2 = getMBinding();
            mBinding2.f31448a.setVisibility(8);
            mBinding2.f31451d.setVisibility(0);
            mBinding2.f31451d.setText(getString(Ad().getIsFromOB() ? R.string.ke110_ob_button_done_for_now : R.string.common_finish));
            Button btnDoneForNow2 = mBinding2.f31450c;
            kotlin.jvm.internal.j.g(btnDoneForNow2, "btnDoneForNow");
            btnDoneForNow2.setVisibility(8);
            TextView btnContinueBind2 = mBinding2.f31449b;
            kotlin.jvm.internal.j.g(btnContinueBind2, "btnContinueBind");
            btnContinueBind2.setVisibility(Ad().getIsFromOB() ? 0 : 8);
            mBinding2.f31452e.setVisibility(8);
            mBinding2.f31461s.setText(R.string.ke110_binding_successful);
            mBinding2.f31460r.setVisibility(0);
            mBinding2.f31460r.setText(getString(R.string.ke110_binding_success_hint));
            mBinding2.f31456k.setImageResource(2131233360);
            mBinding2.f31456k.setVisibility(0);
            mBinding2.f31458p.setVisibility(8);
            return;
        }
        boolean z11 = i12 == list.size();
        FragmentBindTrvProcessBinding mBinding3 = getMBinding();
        mBinding3.f31451d.setVisibility(8);
        TextView btnSkip = mBinding3.f31452e;
        kotlin.jvm.internal.j.g(btnSkip, "btnSkip");
        btnSkip.setVisibility(Ad().getIsFromOB() ^ true ? 0 : 8);
        Button btnDoneForNow3 = mBinding3.f31450c;
        kotlin.jvm.internal.j.g(btnDoneForNow3, "btnDoneForNow");
        btnDoneForNow3.setVisibility(Ad().getIsFromOB() ? 0 : 8);
        TextView btnContinueBind3 = mBinding3.f31449b;
        kotlin.jvm.internal.j.g(btnContinueBind3, "btnContinueBind");
        btnContinueBind3.setVisibility(Ad().getIsFromOB() ? 0 : 8);
        mBinding3.f31448a.setModeAndTextParams(0, getString(R.string.ke110_retry_faild_devices));
        if (z11) {
            mBinding3.f31461s.setText(R.string.ke110_bind_all_failed);
            mBinding3.f31456k.setImageResource(R.drawable.icon_fail);
            mBinding3.f31452e.setText(R.string.ke110_button_try_later);
        } else {
            mBinding3.f31461s.setText(getString(R.string.ke110_binding_success_and_fail_title, Integer.valueOf(i11), Integer.valueOf(i12)));
            mBinding3.f31456k.setImageResource(R.drawable.ic_warn);
            mBinding3.f31452e.setText(R.string.ke110_button_skip_failed_devices);
        }
        mBinding3.f31456k.setVisibility(0);
        mBinding3.f31458p.setVisibility(8);
        mBinding3.f31460r.setText(getString(R.string.ke110_binding_success_and_fail_hint));
        mBinding3.f31460r.setVisibility(0);
    }

    public final KasaKE110BindTRVBaseActivity Ad() {
        return (KasaKE110BindTRVBaseActivity) this.activity.getValue();
    }

    /* JADX INFO: renamed from: Cd, reason: from getter */
    public final boolean getBindComplete() {
        return this.bindComplete;
    }

    public final BindProcessAdapter Dd() {
        return (BindProcessAdapter) this.mAdapter.getValue();
    }

    public final Ke110BindTrvViewModel Ed() {
        return (Ke110BindTrvViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: renamed from: Ld, reason: from getter */
    public final boolean getIsStartToBind() {
        return this.isStartToBind;
    }

    public final void Sd(boolean z11) {
        this.isAlreadySetSmart = z11;
    }

    public final void Wd(boolean z11) {
        this.isStartToBind = z11;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f43589v.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_bind_trv_process;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).skipCollapsed(true).topRoundCorner(true).hideable(false).draggable(false).cancelable(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        Od();
        FragmentBindTrvProcessBinding mBinding = getMBinding();
        mBinding.getRoot().setBackground(null);
        mBinding.f31455i.setOnClickListener(this);
        mBinding.f31448a.setOnClickListener(this);
        mBinding.f31451d.setOnClickListener(this);
        mBinding.f31452e.setOnClickListener(this);
        mBinding.f31449b.setOnClickListener(this);
        mBinding.f31450c.setOnClickListener(this);
        mBinding.f31459q.setLayoutManager(new LinearLayoutManager(requireContext()));
        mBinding.f31459q.setAdapter(Dd());
        PAGView pAGView = mBinding.f31458p;
        pAGView.setComposition(PAGFile.Load(pAGView.getContext().getAssets(), "kasa/trv/trv_binding.pag"));
        pAGView.setRepeatCount(0);
        pAGView.play();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            ce();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_bind) {
            td(kotlin.jvm.internal.j.c(getMBinding().f31448a.getText(), getString(R.string.ke110_retry_faild_devices)));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_finish) {
            this.bindComplete = true;
            Gd(false);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_skip) {
            if (kotlin.jvm.internal.j.c(getMBinding().f31452e.getText(), getString(R.string.ke110_button_try_later))) {
                Gd(true);
                return;
            } else {
                Gd(false);
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_continue_bind) {
            Gd(true);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_done_for_now) {
            Gd(false);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Ed().O();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        if (this.bindComplete) {
            Ed().B().setValue(null);
        }
        super.onStop();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        fe();
    }
}
