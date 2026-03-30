package com.tplink.iot.kasadevices.kasatrv.view.bind;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.iot.databinding.FragmentSmartControlGuideBinding;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110BindTrvViewModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartControlGuideFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001$B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u001b\u0010\u0013\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/bind/SmartControlGuideFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentSmartControlGuideBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "jd", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel;", "g", "Lpf0/f;", "gd", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel;", "mViewModel", "", "i", "Ljava/lang/String;", "getMDeviceIdMd5", "()Ljava/lang/String;", "setMDeviceIdMd5", "(Ljava/lang/String;)V", "mDeviceIdMd5", "Lcom/tplink/iot/kasadevices/kasatrv/view/bind/KasaKE110BindTRVBaseActivity;", "k", "cd", "()Lcom/tplink/iot/kasadevices/kasatrv/view/bind/KasaKE110BindTRVBaseActivity;", "activity", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartControlGuideFragment extends BaseBottomSheetFragment<FragmentSmartControlGuideBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f43616q;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f43620o = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(Ke110BindTrvViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.SmartControlGuideFragment$special$$inlined$activityViewModels$default$1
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
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.SmartControlGuideFragment$special$$inlined$activityViewModels$default$2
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
    private final pf0.f activity = kotlin.b.b(new yf0.a<KasaKE110BindTRVBaseActivity>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.SmartControlGuideFragment$activity$2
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

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.bind.SmartControlGuideFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartControlGuideFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/bind/SmartControlGuideFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/kasadevices/kasatrv/view/bind/SmartControlGuideFragment;", "b", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return SmartControlGuideFragment.f43616q;
        }

        public final SmartControlGuideFragment b(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            SmartControlGuideFragment smartControlGuideFragment = new SmartControlGuideFragment();
            smartControlGuideFragment.setArguments(bundle);
            return smartControlGuideFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = SmartControlGuideFragment.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "SmartControlGuideFragment::class.java.simpleName");
        f43616q = simpleName;
    }

    private final void jd() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMd5 = string;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f43620o.clear();
    }

    public final KasaKE110BindTRVBaseActivity cd() {
        return (KasaKE110BindTRVBaseActivity) this.activity.getValue();
    }

    public final Ke110BindTrvViewModel gd() {
        return (Ke110BindTrvViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_smart_control_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).skipCollapsed(true).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        jd();
        FragmentSmartControlGuideBinding mBinding = getMBinding();
        mBinding.getRoot().setBackground(null);
        mBinding.f34828c.setOnClickListener(this);
        mBinding.f34826a.setOnClickListener(this);
        mBinding.f34827b.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if ((numValueOf != null && numValueOf.intValue() == R.id.img_close) || (numValueOf != null && numValueOf.intValue() == R.id.btn_skip)) {
            dismiss();
            gd().V(true);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_set_smart) {
            dismiss();
            KasaTRVSmartControlScheduleActivity.Companion aVar = KasaTRVSmartControlScheduleActivity.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            aVar.a(fragmentActivityRequireActivity, gd().getMDeviceIdMD5(), true);
            cd().finish();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
