package com.tplink.libbaseui.base.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: IoTMVVMBaseFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000f\b&\u0018\u0000 0*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00011B\u0007¢\u0006\u0004\b.\u0010/J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017J$\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u001a\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017J\b\u0010\u0010\u001a\u00020\u0006H\u0017J\u0010\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\b\u0010\u0015\u001a\u00020\u0014H'J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0014\u0010-\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00062"}, d2 = {"Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onDestroyView", "", "deviceIdMD5", "Wc", "", "getLayoutId", "initView", "Zc", "Vc", "c", "Landroidx/databinding/ViewDataBinding;", "_binding", "d", "Ljava/lang/String;", "Uc", "()Ljava/lang/String;", "Yc", "(Ljava/lang/String;)V", "mDeviceIdMD5", "", "e", "Z", "getMIsViewCreated", "()Z", "setMIsViewCreated", "(Z)V", "mIsViewCreated", "getMBinding", "()Landroidx/databinding/ViewDataBinding;", "mBinding", "<init>", "()V", "g", "a", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class IoTMVVMBaseFragment<VDB extends ViewDataBinding> extends BaseFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private VDB _binding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mIsViewCreated;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f64292f = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: com.tplink.libbaseui.base.view.IoTMVVMBaseFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IoTMVVMBaseFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J'\u0010\b\u001a\u00028\u0001\"\f\b\u0001\u0010\u0007*\u0006\u0012\u0002\b\u00030\u0006*\u00028\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment$a;", "", "", "deviceIdMD5", "Landroid/os/Bundle;", "a", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "F", "b", "(Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;Ljava/lang/String;)Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final Bundle a(String deviceIdMD5) {
            Bundle bundle = new Bundle();
            if (deviceIdMD5 == null) {
                deviceIdMD5 = "";
            }
            bundle.putString("device_id_md5", deviceIdMD5);
            return bundle;
        }

        public final <F extends IoTMVVMBaseFragment<?>> F b(F f11, String deviceIdMD5) {
            j.h(f11, "<this>");
            j.h(deviceIdMD5, "deviceIdMD5");
            Bundle arguments = f11.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putString("device_id_md5", deviceIdMD5);
            f11.setArguments(arguments);
            return f11;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: Uc, reason: from getter */
    public final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    public final void Wc(String str) {
        Bundle bundle = new Bundle();
        if (str == null) {
            str = "";
        }
        bundle.putString("device_id_md5", str);
        setArguments(bundle);
    }

    protected final void Yc(String str) {
        j.h(str, "<set-?>");
        this.mDeviceIdMD5 = str;
    }

    public void _$_clearFindViewByIdCache() {
        this.f64292f.clear();
    }

    @LayoutRes
    public abstract int getLayoutId();

    /* JADX INFO: Access modifiers changed from: protected */
    public final VDB getMBinding() {
        VDB vdb = this._binding;
        j.e(vdb);
        return vdb;
    }

    protected final boolean getMIsViewCreated() {
        return this.mIsViewCreated;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        this._binding = (VDB) DataBindingUtil.inflate(inflater, getLayoutId(), container, false);
        return getMBinding().getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onDestroyView() {
        super.onDestroyView();
        this.mIsViewCreated = false;
        this._binding = null;
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        this.mIsViewCreated = true;
        getMBinding().setLifecycleOwner(getViewLifecycleOwner());
        initView();
        Zc();
        Vc();
    }

    public void Vc() {
    }

    public void Zc() {
    }

    public void initView() {
    }
}
