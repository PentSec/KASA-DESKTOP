package com.tplink.iot.devicefeature.matter.view;

import an.h;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentMatterSetupCodeBinding;
import com.tplink.iot.devicecommon.view.PermissionRequestIoTMVVMBaseFragment;
import com.tplink.iot.devicefeature.matter.utils.MatterUiUtilsKt;
import com.tplink.iot.devicefeature.matter.viewmodel.MatterSetupCodeViewModel;
import com.tplink.iot.devicefeature.matter.widget.RectLoadingView;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterSetupInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MatterSetupCodeFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001)B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u001a\u0010\n\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H\u0002J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\u000e\u001a\u00020\bH\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\bH\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\u0012\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0005H\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0016J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\b\u0010\u001f\u001a\u00020\u0005H\u0016R\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006*"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/view/MatterSetupCodeFragment;", "Lcom/tplink/iot/devicecommon/view/PermissionRequestIoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentMatterSetupCodeBinding;", "Landroid/view/View$OnClickListener;", "Lan/h$c;", "Lpf0/j;", "Ld", "Lp20/a;", "", NotificationCompat.CATEGORY_EVENT, "Ed", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterSetupInfo;", "info", "Dd", "Ad", "Cd", "Gd", "", "visible", "de", "", FirebaseAnalytics.Param.CONTENT, "Sd", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "Zc", "Vc", "gd", "we", "Lcom/tplink/iot/devicefeature/matter/viewmodel/MatterSetupCodeViewModel;", "o", "Lpf0/f;", "yd", "()Lcom/tplink/iot/devicefeature/matter/viewmodel/MatterSetupCodeViewModel;", "mViewModel", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class MatterSetupCodeFragment extends PermissionRequestIoTMVVMBaseFragment<FragmentMatterSetupCodeBinding> implements View.OnClickListener, h.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f39460p = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<MatterSetupCodeViewModel>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterSetupCodeFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final MatterSetupCodeViewModel invoke() {
            MatterSetupCodeFragment matterSetupCodeFragment = this.this$0;
            return (MatterSetupCodeViewModel) ((AndroidViewModel) new ViewModelProvider(matterSetupCodeFragment, new TPBaseDeviceViewModelFactory(matterSetupCodeFragment, matterSetupCodeFragment.getMDeviceIdMD5())).get(MatterSetupCodeViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.matter.view.MatterSetupCodeFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MatterSetupCodeFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/view/MatterSetupCodeFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/devicefeature/matter/view/MatterSetupCodeFragment;", "a", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final MatterSetupCodeFragment a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            return (MatterSetupCodeFragment) IoTMVVMBaseFragment.INSTANCE.b(new MatterSetupCodeFragment(), deviceIdMD5);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int Ad() {
        int width = ((FragmentMatterSetupCodeBinding) getMBinding()).f33495k.getWidth();
        return width > 0 ? width : wb0.a.a(requireContext(), 140.0f);
    }

    private final void Cd() {
        String setupCode;
        MatterSetupInfo value = yd().a().getValue();
        if (value == null || (setupCode = value.getSetupCode()) == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        MatterUiUtilsKt.b(contextRequireContext, setupCode, getString(R.string.matter_setup_code));
        String string = getString(R.string.code_copied);
        kotlin.jvm.internal.j.g(string, "getString(R.string.code_copied)");
        Sd(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Dd(MatterSetupInfo matterSetupInfo) {
        if (matterSetupInfo == null) {
            return;
        }
        String setupPayload = matterSetupInfo.getSetupPayload();
        if (setupPayload == null) {
            setupPayload = "";
        }
        int iAd = Ad();
        Bitmap bitmapF = MatterUiUtilsKt.f(setupPayload, iAd, iAd);
        ((FragmentMatterSetupCodeBinding) getMBinding()).f33495k.setImageBitmap(bitmapF);
        ((FragmentMatterSetupCodeBinding) getMBinding()).f33489c.f37591f.setImageBitmap(bitmapF);
        String setupCode = matterSetupInfo.getSetupCode();
        String strA = com.tplink.libtapoiotapi.iotcomponent.matter.j.a(setupCode != null ? setupCode : "");
        ((FragmentMatterSetupCodeBinding) getMBinding()).f33503x.setText(strA);
        ((FragmentMatterSetupCodeBinding) getMBinding()).f33489c.f37597q.setText(strA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Ed(p20.a<Integer> aVar) {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        RectLoadingView rectLoadingView = ((FragmentMatterSetupCodeBinding) getMBinding()).f33497p;
        kotlin.jvm.internal.j.g(rectLoadingView, "mBinding.rectLoadingView");
        MatterUiUtilsKt.k(aVar, contextRequireContext, rectLoadingView, new MatterSetupCodeFragment$handleRequestEvent$1(yd()), null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Gd() {
        if (yd().a().getValue() == null) {
            return;
        }
        String str = yd().s() + '_' + yd().r() + "_MatterSetupCode.png";
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.tplink.iot.Utils.extension.l.x(activity, null, 1, null);
        }
        de(true);
        Window window = requireActivity().getWindow();
        kotlin.jvm.internal.j.g(window, "requireActivity().window");
        View root = ((FragmentMatterSetupCodeBinding) getMBinding()).f33489c.getRoot();
        kotlin.jvm.internal.j.g(root, "mBinding.cardInfoForSave.root");
        MatterUiUtilsKt.d(window, root, false, new MatterSetupCodeFragment$saveSetupCodePicture$1(this, str), 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ld() {
        String string = getString(R.string.common_here);
        kotlin.jvm.internal.j.g(string, "getString(R.string.common_here)");
        String string2 = getString(R.string.matter_learn_more_hint, string);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.matter_learn_more_hint, here)");
        w0.i(requireContext(), ((FragmentMatterSetupCodeBinding) getMBinding()).f33502w, string2, string, true, new w0.i() { // from class: com.tplink.iot.devicefeature.matter.view.j
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                MatterSetupCodeFragment.Od(this.f39472a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(MatterSetupCodeFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WssAmazonInstrWebActivity.lh(this$0.requireActivity(), "https://www.tapo.com/faq/296/?app=tapo");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Sd(String str) {
        ToastTipBarView toastTipBarView = ((FragmentMatterSetupCodeBinding) getMBinding()).f33498q;
        toastTipBarView.setMessage(str);
        toastTipBarView.h(3000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void de(boolean z11) {
        View root = ((FragmentMatterSetupCodeBinding) getMBinding()).f33489c.getRoot();
        kotlin.jvm.internal.j.g(root, "mBinding.cardInfoForSave.root");
        root.setVisibility(z11 ^ true ? 4 : 0);
    }

    private final MatterSetupCodeViewModel yd() {
        return (MatterSetupCodeViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Vc() {
        yd().f();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        MutableLiveData<p20.a<Integer>> mutableLiveDataK = yd().k();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final MatterSetupCodeFragment$subscribeToViewModel$1 matterSetupCodeFragment$subscribeToViewModel$1 = new MatterSetupCodeFragment$subscribeToViewModel$1(this);
        mutableLiveDataK.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.devicefeature.matter.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MatterSetupCodeFragment.Wd(matterSetupCodeFragment$subscribeToViewModel$1, obj);
            }
        });
        LiveData<MatterSetupInfo> liveDataA = yd().a();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final MatterSetupCodeFragment$subscribeToViewModel$2 matterSetupCodeFragment$subscribeToViewModel$2 = new MatterSetupCodeFragment$subscribeToViewModel$2(this);
        liveDataA.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.devicefeature.matter.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MatterSetupCodeFragment.ce(matterSetupCodeFragment$subscribeToViewModel$2, obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.PermissionRequestIoTMVVMBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39460p.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.PermissionRequestIoTMVVMBaseFragment
    public void gd() {
        Gd();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_matter_setup_code;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        FragmentMatterSetupCodeBinding fragmentMatterSetupCodeBinding = (FragmentMatterSetupCodeBinding) getMBinding();
        fragmentMatterSetupCodeBinding.d(this);
        fragmentMatterSetupCodeBinding.e(yd());
        TextView textView = (TextView) fragmentMatterSetupCodeBinding.getRoot().findViewById(R.id.toolbar_title);
        if (textView != null) {
            textView.setText(R.string.matter_setup_code);
        }
        Ld();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = ((FragmentMatterSetupCodeBinding) getMBinding()).f33492f.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            Cd();
            return;
        }
        int id3 = ((FragmentMatterSetupCodeBinding) getMBinding()).f33504y.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            an.h.a(getActivity(), null, getString(R.string.screenshot_request_permission_message), this);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.PermissionRequestIoTMVVMBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // an.h.c
    public void we() {
        Gd();
    }
}
