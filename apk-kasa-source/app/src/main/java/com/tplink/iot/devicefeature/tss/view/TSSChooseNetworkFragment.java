package com.tplink.iot.devicefeature.tss.view;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.iot.databinding.FragmentTssChooseNetworkBinding;
import com.tplink.iot.devicefeature.tss.adapter.TSSNetworkAdapter;
import com.tplink.iot.devicefeature.tss.viewmodel.TSSViewModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;

/* JADX INFO: compiled from: TSSChooseNetworkFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000f\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u000267B\u0007¢\u0006\u0004\b3\u00104J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0016\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\u0012\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u000eH\u0016J\u0012\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00068"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/view/TSSChooseNetworkFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentTssChooseNetworkBinding;", "Lgp/d;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "gd", "", "", "networks", "jd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "getLayoutId", "initView", "Landroid/widget/FrameLayout;", "wrapperView", "customizeWrapperView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroid/view/View;", "view", "position", "c", "v", "onClick", "Lcom/tplink/iot/devicefeature/tss/view/TSSChooseNetworkFragment$a;", "callback", "cd", "Lcom/tplink/iot/devicefeature/tss/viewmodel/TSSViewModel;", "g", "Lpf0/f;", "Zc", "()Lcom/tplink/iot/devicefeature/tss/viewmodel/TSSViewModel;", "mTSSViewModel", "Lcom/tplink/iot/devicefeature/tss/adapter/TSSNetworkAdapter;", "i", "Lcom/tplink/iot/devicefeature/tss/adapter/TSSNetworkAdapter;", "mAdapter", "", "k", "Ljava/util/List;", "mNetworks", "o", "Lcom/tplink/iot/devicefeature/tss/view/TSSChooseNetworkFragment$a;", "mCallback", "p", "Ljava/lang/String;", "mProvisioneeDeviceId", "<init>", "()V", "r", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TSSChooseNetworkFragment extends BaseBottomSheetFragment<FragmentTssChooseNetworkBinding> implements gp.d, View.OnClickListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTSSViewModel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final TSSNetworkAdapter mAdapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final List<String> mNetworks;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private a mCallback;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String mProvisioneeDeviceId;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f39524q = new LinkedHashMap();

    /* JADX INFO: compiled from: TSSChooseNetworkFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/view/TSSChooseNetworkFragment$a;", "", "", "provisioneeDeviceId", "ssid", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(String str, String str2);
    }

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.tss.view.TSSChooseNetworkFragment$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TSSChooseNetworkFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/view/TSSChooseNetworkFragment$b;", "", "", "provisioneeDeviceId", "Lcom/tplink/iot/devicefeature/tss/view/TSSChooseNetworkFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final TSSChooseNetworkFragment a(String provisioneeDeviceId) {
            Bundle bundle = new Bundle();
            bundle.putString("device_id", provisioneeDeviceId);
            TSSChooseNetworkFragment tSSChooseNetworkFragment = new TSSChooseNetworkFragment();
            tSSChooseNetworkFragment.setArguments(bundle);
            return tSSChooseNetworkFragment;
        }

        private Companion() {
        }
    }

    public TSSChooseNetworkFragment() {
        final yf0.a<Fragment> aVar = new yf0.a<Fragment>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSChooseNetworkFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Fragment invoke() {
                return this;
            }
        };
        this.mTSSViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(TSSViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSChooseNetworkFragment$special$$inlined$viewModels$default$2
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
        this.mAdapter = new TSSNetworkAdapter();
        this.mNetworks = new ArrayList();
    }

    private final TSSViewModel Zc() {
        return (TSSViewModel) this.mTSSViewModel.getValue();
    }

    private final void gd() {
        String strA;
        DeviceProvisioneeInfoResult deviceProvisioneeInfoResultW = Zc().w(this.mProvisioneeDeviceId);
        List<String> sSIDs = deviceProvisioneeInfoResultW != null ? deviceProvisioneeInfoResultW.getSSIDs() : null;
        if (sSIDs == null) {
            sSIDs = r.i();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = sSIDs.iterator();
        while (it.hasNext()) {
            try {
                strA = ac0.a.a((String) it.next());
            } catch (Exception unused) {
                strA = null;
            }
            if (strA != null) {
                arrayList.add(strA);
            }
        }
        jd(arrayList);
    }

    private final void jd(List<String> list) {
        this.mNetworks.clear();
        this.mNetworks.addAll(list);
        this.mAdapter.q(this.mNetworks);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f39524q.clear();
    }

    @Override // gp.d
    public void c(View view, int i11) {
        a aVar = this.mCallback;
        if (aVar != null) {
            aVar.a(this.mProvisioneeDeviceId, this.mNetworks.get(i11));
        }
        dismissAllowingStateLoss();
    }

    public final void cd(a callback) {
        kotlin.jvm.internal.j.h(callback, "callback");
        this.mCallback = callback;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void customizeWrapperView(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(0);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_tss_choose_network;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().skipCollapsed(true).cancelable(true).hideable(false).topRoundCorner(false).topSpacedPixels(wb0.a.a(requireContext(), 180.0f));
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().d(this);
        RecyclerView recyclerView = getMBinding().f35932a;
        TSSNetworkAdapter tSSNetworkAdapter = this.mAdapter;
        tSSNetworkAdapter.p(this);
        recyclerView.setAdapter(tSSNetworkAdapter);
        gd();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.view_bg) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.mProvisioneeDeviceId = arguments != null ? arguments.getString("device_id") : null;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
