package com.tplink.iot.kasadevices.kasatrv.view.bind;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentNoExistingTrvBinding;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110BindTrvViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: NoExistingTRVFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/bind/NoExistingTRVFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentNoExistingTrvBinding;", "Lpf0/j;", "initView", "", "getLayoutId", "", "onBackPressed", "Lcom/tplink/iot/kasadevices/kasatrv/view/bind/KasaKE110BindTRVBaseActivity;", "i", "Lpf0/f;", "jd", "()Lcom/tplink/iot/kasadevices/kasatrv/view/bind/KasaKE110BindTRVBaseActivity;", "activity", "k", "Z", "isFromList", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel;", "o", "kd", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110BindTrvViewModel;", "mViewModel", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NoExistingTRVFragment extends IoTMVVMBaseFragment<FragmentNoExistingTrvBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f43598r;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isFromList;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f43602p = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f activity = kotlin.b.b(new yf0.a<KasaKE110BindTRVBaseActivity>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.NoExistingTRVFragment$activity$2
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

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<Ke110BindTrvViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.NoExistingTRVFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Ke110BindTrvViewModel invoke() {
            NoExistingTRVFragment noExistingTRVFragment = this.this$0;
            String mDeviceIdMD5 = noExistingTRVFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = noExistingTRVFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (Ke110BindTrvViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(noExistingTRVFragment.requireActivity(), mDeviceIdMD5)).get(Ke110BindTrvViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.bind.NoExistingTRVFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NoExistingTRVFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/bind/NoExistingTRVFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "FROM_LIST", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return NoExistingTRVFragment.f43598r;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = NoExistingTRVFragment.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "NoExistingTRVFragment::class.java.simpleName");
        f43598r = simpleName;
    }

    private final Ke110BindTrvViewModel kd() {
        return (Ke110BindTrvViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f43602p.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_no_existing_trv;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        Bundle arguments = getArguments();
        this.isFromList = arguments != null ? arguments.getBoolean("FROM_LIST") : false;
    }

    public final KasaKE110BindTRVBaseActivity jd() {
        return (KasaKE110BindTRVBaseActivity) this.activity.getValue();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (jd().getIsFromOB()) {
            kd().W(false);
        } else {
            kd().V(!this.isFromList);
        }
        return super.onBackPressed();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
