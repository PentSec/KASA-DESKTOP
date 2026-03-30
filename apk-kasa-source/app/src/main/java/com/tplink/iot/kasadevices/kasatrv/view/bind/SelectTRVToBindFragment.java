package com.tplink.iot.kasadevices.kasatrv.view.bind;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.databinding.FragmentSelectTrvToBindBinding;
import com.tplink.iot.kasadevices.kasatrv.adapter.BindTrvAdapter;
import com.tplink.iot.kasadevices.kasatrv.adapter.GroupItemAdapter;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity;
import com.tplink.iot.kasadevices.kasatrv.view.bind.BindTRVProcessFragment;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110BindTrvViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libbaseui.base.widget.LinearSlideItemLayout;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoundTRVInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: SelectTRVToBindFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001KB\u0007¢\u0006\u0004\bH\u0010IJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0016J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u0006\u0010\u0015\u001a\u00020\u0005J\u0012\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0016\u0010\u001c\u001a\u00020\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0016J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001aH\u0016J\b\u0010!\u001a\u00020 H\u0016R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00107\u001a\u0002038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010$\u001a\u0004\b5\u00106R8\u0010=\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020 09j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020 `:088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001a088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u001c\u0010A\u001a\b\u0012\u0004\u0012\u00020@088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010<R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020B088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010<R\u0016\u0010G\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006L"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/bind/SelectTRVToBindFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSelectTrvToBindBinding;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindTrvAdapter$b;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "Fe", "ce", "de", "pe", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/GroupItemAdapter$a;", MigrationParams.Trait.GROUP, "ne", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initView", "onResume", "Zc", "Ke", "Landroid/view/View;", "v", "onClick", "", "", "selectList", "i2", "e1", "deviceIdMd5", "b2", "", "onBackPressed", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel;", "i", "Lpf0/f;", "Wd", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel;", "mViewModel", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindTrvAdapter;", "k", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindTrvAdapter;", "bindTrvAdapter", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/GroupItemAdapter;", "o", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/GroupItemAdapter;", "groupAdapter", "p", "Ljava/lang/String;", "mParentDeviceIdMd5", "Lcom/tplink/iot/kasadevices/kasatrv/view/bind/KasaKE110BindTRVBaseActivity;", "q", "Sd", "()Lcom/tplink/iot/kasadevices/kasatrv/view/bind/KasaKE110BindTRVBaseActivity;", "activity", "", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "r", "Ljava/util/List;", "trvBoundInfoList", "s", "boundDeviceList", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", "trvGroupList", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "w", "canBindTRVList", "x", "Z", "isFromList", "<init>", "()V", "z", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SelectTRVToBindFragment extends IoTMVVMBaseFragment<FragmentSelectTrvToBindBinding> implements BindTrvAdapter.b, View.OnClickListener {
    private static final String A;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private BindTrvAdapter bindTrvAdapter;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private GroupItemAdapter groupAdapter;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isFromList;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f43614y = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<Ke110BindTrvViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.SelectTRVToBindFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Ke110BindTrvViewModel invoke() {
            SelectTRVToBindFragment selectTRVToBindFragment = this.this$0;
            String mDeviceIdMD5 = selectTRVToBindFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = selectTRVToBindFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (Ke110BindTrvViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(selectTRVToBindFragment.requireActivity(), mDeviceIdMD5)).get(Ke110BindTrvViewModel.class));
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String mParentDeviceIdMd5 = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f activity = kotlin.b.b(new yf0.a<KasaKE110BindTRVBaseActivity>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.SelectTRVToBindFragment$activity$2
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

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private List<HashMap<String, Boolean>> trvBoundInfoList = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private List<String> boundDeviceList = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private List<GroupInfo> trvGroupList = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final List<BaseALIoTDevice> canBindTRVList = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.bind.SelectTRVToBindFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SelectTRVToBindFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/bind/SelectTRVToBindFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "FROM_LIST", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return SelectTRVToBindFragment.A;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = SelectTRVToBindFragment.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "SelectTRVToBindFragment::class.java.simpleName");
        A = simpleName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fe() {
        LinearLayout linearLayout = getMBinding().f34692d;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.llGroup");
        linearLayout.setVisibility(this.trvGroupList.isEmpty() ^ true ? 0 : 8);
        GroupItemAdapter groupItemAdapter = this.groupAdapter;
        if (groupItemAdapter == null) {
            kotlin.jvm.internal.j.y("groupAdapter");
            groupItemAdapter = null;
        }
        List<GroupInfo> list = this.trvGroupList;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new GroupItemAdapter.Model((GroupInfo) it.next(), false, 2, null));
        }
        BaseQuickAdapter.k0(groupItemAdapter, CollectionsKt___CollectionsKt.q0(arrayList), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Ke110BindTrvViewModel Wd() {
        return (Ke110BindTrvViewModel) this.mViewModel.getValue();
    }

    private final void ce() {
        BindTrvAdapter bindTrvAdapter = this.bindTrvAdapter;
        if (bindTrvAdapter == null) {
            kotlin.jvm.internal.j.y("bindTrvAdapter");
            bindTrvAdapter = null;
        }
        if (bindTrvAdapter.r()) {
            pe();
        } else {
            de();
        }
    }

    private final void de() {
        BindTRVProcessFragment.Companion companion = BindTRVProcessFragment.INSTANCE;
        String mDeviceIdMD5 = getMDeviceIdMD5();
        BindTrvAdapter bindTrvAdapter = this.bindTrvAdapter;
        if (bindTrvAdapter == null) {
            kotlin.jvm.internal.j.y("bindTrvAdapter");
            bindTrvAdapter = null;
        }
        BindTRVProcessFragment bindTRVProcessFragmentB = companion.b(mDeviceIdMD5, bindTrvAdapter.q());
        FragmentManager parentFragmentManager = getParentFragmentManager();
        kotlin.jvm.internal.j.g(parentFragmentManager, "parentFragmentManager");
        bindTRVProcessFragmentB.showSingle(parentFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(SelectTRVToBindFragment this$0, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(baseQuickAdapter, "<anonymous parameter 0>");
        kotlin.jvm.internal.j.h(view, "<anonymous parameter 1>");
        GroupItemAdapter groupItemAdapter = this$0.groupAdapter;
        GroupItemAdapter groupItemAdapter2 = null;
        if (groupItemAdapter == null) {
            kotlin.jvm.internal.j.y("groupAdapter");
            groupItemAdapter = null;
        }
        groupItemAdapter.t0(i11);
        GroupItemAdapter groupItemAdapter3 = this$0.groupAdapter;
        if (groupItemAdapter3 == null) {
            kotlin.jvm.internal.j.y("groupAdapter");
        } else {
            groupItemAdapter2 = groupItemAdapter3;
        }
        GroupItemAdapter.Model modelJ = groupItemAdapter2.J(i11);
        if (modelJ != null) {
            this$0.ne(modelJ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ne(GroupItemAdapter.Model model) {
        BindTrvAdapter bindTrvAdapter = this.bindTrvAdapter;
        if (bindTrvAdapter == null) {
            kotlin.jvm.internal.j.y("bindTrvAdapter");
            bindTrvAdapter = null;
        }
        bindTrvAdapter.t(model.getGroupInfo(), model.getIsSelected());
    }

    private final void pe() {
        new TPMaterialDialogV3.Builder(requireContext()).setTitle(R.string.ke110_change_bind_dialog_title).setMessage(R.string.ke110_change_bind_dialog_message).n(R.string.ke110_button_change_binding, R.color.common_iot_main_blue, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.x
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                SelectTRVToBindFragment.re(this.f43647a, view);
            }
        }).k(R.string.button_cancel, R.color.common_iot_light_black, null).setCancelable(false).c(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(SelectTRVToBindFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.de();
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

    public final void Ke() {
        if (this.canBindTRVList.isEmpty()) {
            Sd().Od(NoExistingTRVFragment.INSTANCE.a(), null);
        }
    }

    public final KasaKE110BindTRVBaseActivity Sd() {
        return (KasaKE110BindTRVBaseActivity) this.activity.getValue();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        LiveData<BoundTRVInfo> liveDataG = Wd().G();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<BoundTRVInfo, pf0.j> lVar = new yf0.l<BoundTRVInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.SelectTRVToBindFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BoundTRVInfo boundTRVInfo) {
                invoke2(boundTRVInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BoundTRVInfo boundTRVInfo) {
                List<String> boundDeviceList;
                if (boundTRVInfo != null && (boundDeviceList = boundTRVInfo.getBoundDeviceList()) != null) {
                    SelectTRVToBindFragment selectTRVToBindFragment = this.this$0;
                    selectTRVToBindFragment.boundDeviceList.clear();
                    selectTRVToBindFragment.boundDeviceList.addAll(boundDeviceList);
                }
                List<GroupInfo> value = this.this$0.Wd().E().getValue();
                List<GroupInfo> list = value;
                if (!(list == null || list.isEmpty())) {
                    this.this$0.trvGroupList.clear();
                    SelectTRVToBindFragment selectTRVToBindFragment2 = this.this$0;
                    for (GroupInfo groupInfo : value) {
                        if (g80.e.A(groupInfo, selectTRVToBindFragment2.mParentDeviceIdMd5)) {
                            List list2 = selectTRVToBindFragment2.boundDeviceList;
                            List<String> thingNames = groupInfo.getThingNames();
                            kotlin.jvm.internal.j.g(thingNames, "group.thingNames");
                            if (!list2.containsAll(thingNames)) {
                                selectTRVToBindFragment2.trvGroupList.add(groupInfo);
                            }
                        }
                    }
                }
                this.this$0.Fe();
            }
        };
        liveDataG.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SelectTRVToBindFragment.ve(lVar, obj);
            }
        });
        MutableLiveData<List<HashMap<String, Boolean>>> mutableLiveDataM = Wd().M();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<List<? extends HashMap<String, Boolean>>, pf0.j> lVar2 = new yf0.l<List<? extends HashMap<String, Boolean>>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.SelectTRVToBindFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends HashMap<String, Boolean>> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends HashMap<String, Boolean>> it) {
                this.this$0.trvBoundInfoList.clear();
                List list = this.this$0.trvBoundInfoList;
                kotlin.jvm.internal.j.g(it, "it");
                list.addAll(it);
                qb0.a.f(SelectTRVToBindFragment.INSTANCE.a(), "trvBoundInfoList = " + g80.l.k(this.this$0.trvBoundInfoList));
                BindTrvAdapter bindTrvAdapter = this.this$0.bindTrvAdapter;
                if (bindTrvAdapter == null) {
                    kotlin.jvm.internal.j.y("bindTrvAdapter");
                    bindTrvAdapter = null;
                }
                bindTrvAdapter.s(this.this$0.Wd().y().getValue(), this.this$0.boundDeviceList, it, this.this$0.mParentDeviceIdMd5);
            }
        };
        mutableLiveDataM.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SelectTRVToBindFragment.xe(lVar2, obj);
            }
        });
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataY = Wd().y();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar3 = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.SelectTRVToBindFragment$subscribeToViewModel$3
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
                for (BaseALIoTDevice baseALIoTDevice : list) {
                    if (TextUtils.equals(baseALIoTDevice.getParentDeviceIDMD5(), this.this$0.mParentDeviceIdMd5) && es.g.e(baseALIoTDevice) && !this.this$0.boundDeviceList.contains(baseALIoTDevice.getDeviceId()) && !baseALIoTDevice.isDeviceOffLine()) {
                        this.this$0.canBindTRVList.add(baseALIoTDevice);
                    }
                }
                this.this$0.Ke();
            }
        };
        mediatorLiveDataY.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SelectTRVToBindFragment.De(lVar3, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f43614y.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.adapter.BindTrvAdapter.b
    public void b2(String deviceIdMd5) {
        kotlin.jvm.internal.j.h(deviceIdMd5, "deviceIdMd5");
        Intent intent = new Intent(Sd(), (Class<?>) KasaTRVDetailNewActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_id_md5", deviceIdMd5);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.adapter.BindTrvAdapter.b
    public void e1() {
        f0.C(requireActivity(), getString(R.string.ke110_bind_trv_reached_maximum_dialog));
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_select_trv_to_bind;
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.adapter.BindTrvAdapter.b
    public void i2(List<String> selectList) {
        String string;
        kotlin.jvm.internal.j.h(selectList, "selectList");
        int size = selectList.size();
        if (size > 0) {
            string = getString(R.string.ke110_button_bind) + '(' + size + ')';
        } else {
            string = getString(R.string.ke110_button_bind);
            kotlin.jvm.internal.j.g(string, "getString(R.string.ke110_button_bind)");
        }
        getMBinding().f34689a.setText(string);
        getMBinding().f34689a.setEnabled(size > 0);
        List listC0 = CollectionsKt___CollectionsKt.c0(selectList, this.boundDeviceList);
        for (GroupInfo groupInfo : this.trvGroupList) {
            List<String> thingNames = groupInfo.getThingNames();
            kotlin.jvm.internal.j.g(thingNames, "group.thingNames");
            boolean zContainsAll = listC0.containsAll(thingNames);
            GroupItemAdapter groupItemAdapter = this.groupAdapter;
            if (groupItemAdapter == null) {
                kotlin.jvm.internal.j.y("groupAdapter");
                groupItemAdapter = null;
            }
            String id2 = groupInfo.getId();
            kotlin.jvm.internal.j.g(id2, "group.id");
            groupItemAdapter.u0(id2, zContainsAll);
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        BindTrvAdapter bindTrvAdapter = new BindTrvAdapter(contextRequireContext);
        bindTrvAdapter.u(this);
        bindTrvAdapter.setHasStableIds(true);
        this.bindTrvAdapter = bindTrvAdapter;
        RecyclerView recyclerView = getMBinding().f34693e;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        BindTrvAdapter bindTrvAdapter2 = this.bindTrvAdapter;
        GroupItemAdapter groupItemAdapter = null;
        if (bindTrvAdapter2 == null) {
            kotlin.jvm.internal.j.y("bindTrvAdapter");
            bindTrvAdapter2 = null;
        }
        recyclerView.setAdapter(bindTrvAdapter2);
        Button button = getMBinding().f34689a;
        button.setOnClickListener(this);
        BindTrvAdapter bindTrvAdapter3 = this.bindTrvAdapter;
        if (bindTrvAdapter3 == null) {
            kotlin.jvm.internal.j.y("bindTrvAdapter");
            bindTrvAdapter3 = null;
        }
        button.setEnabled(true ^ bindTrvAdapter3.q().isEmpty());
        GroupItemAdapter groupItemAdapter2 = new GroupItemAdapter();
        groupItemAdapter2.r0(new a1.d() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.y
            @Override // a1.d
            public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
                SelectTRVToBindFragment.fe(this.f43648a, baseQuickAdapter, view, i11);
            }
        });
        this.groupAdapter = groupItemAdapter2;
        RecyclerView initView$lambda$6 = getMBinding().f34694f;
        GroupItemAdapter groupItemAdapter3 = this.groupAdapter;
        if (groupItemAdapter3 == null) {
            kotlin.jvm.internal.j.y("groupAdapter");
        } else {
            groupItemAdapter = groupItemAdapter3;
        }
        initView$lambda$6.setAdapter(groupItemAdapter);
        initView$lambda$6.addItemDecoration(new LinearSlideItemLayout(com.tplink.iot.Utils.j.a(requireContext(), 14.0f)));
        kotlin.jvm.internal.j.g(initView$lambda$6, "initView$lambda$6");
        com.tplink.iot.Utils.extension.z.m(initView$lambda$6);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (Sd().getIsFromOB()) {
            Sd().setResult(0);
        } else {
            Wd().V(!this.isFromList);
        }
        return super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_bottom) {
            ce();
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BaseALIoTDevice mParentDevice = Wd().getMParentDevice();
        String deviceIdMD5 = mParentDevice != null ? mParentDevice.getDeviceIdMD5() : null;
        if (deviceIdMD5 == null) {
            deviceIdMD5 = "";
        }
        this.mParentDeviceIdMd5 = deviceIdMD5;
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        Yc(string != null ? string : "");
        Bundle arguments2 = getArguments();
        this.isFromList = arguments2 != null ? arguments2.getBoolean("FROM_LIST") : false;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Wd().C();
        ze0.a aVarU = Wd().z().u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.SelectTRVToBindFragment.onResume.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                f0.w(SelectTRVToBindFragment.this.requireActivity());
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.u
            @Override // df0.g
            public final void accept(Object obj) {
                SelectTRVToBindFragment.je(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.v
            @Override // df0.a
            public final void run() {
                SelectTRVToBindFragment.le();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.SelectTRVToBindFragment.onResume.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                f0.A(SelectTRVToBindFragment.this.requireActivity(), R.string.common_operation_failed);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.w
            @Override // df0.g
            public final void accept(Object obj) {
                SelectTRVToBindFragment.me(lVar2, obj);
            }
        }).C();
    }
}
