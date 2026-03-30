package com.tplink.iot.robot.tab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.robot.factory.RobotViewModelFactory;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotBaseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0004 \u0001*\u00020\u00032\u00020\u00052\u00020\u0006B\u0015\u0012\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000100¢\u0006\u0004\b2\u00103J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0011\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0012H'J\b\u0010\u0014\u001a\u00020\tH\u0015J\b\u0010\u0015\u001a\u00020\tH\u0015J\b\u0010\u0016\u001a\u00020\tH\u0014J\b\u0010\u0017\u001a\u00020\tH\u0014R\"\u0010\u001e\u001a\u00028\u00008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010*\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R\u001b\u0010/\u001a\u00028\u00018DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00064"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Landroidx/lifecycle/AndroidViewModel;", "VM", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Landroid/view/View$OnClickListener;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "onActivityCreated", "", "getLayoutId", "Zc", "cd", "kd", "gd", "c", "Landroidx/databinding/ViewDataBinding;", "Uc", "()Landroidx/databinding/ViewDataBinding;", "jd", "(Landroidx/databinding/ViewDataBinding;)V", "binding", "", "d", "Ljava/lang/String;", "Wc", "()Ljava/lang/String;", "setDeviceIdMD5", "(Ljava/lang/String;)V", "deviceIdMD5", "e", "Vc", "setDeviceId", "deviceId", "f", "Lpf0/f;", "Yc", "()Landroidx/lifecycle/AndroidViewModel;", "viewModel", "Ljava/lang/Class;", "vmClz", "<init>", "(Ljava/lang/Class;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class RobotBaseFragment<VDB extends ViewDataBinding, VM extends AndroidViewModel> extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    protected VDB binding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String deviceId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f viewModel;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f48649g;

    public RobotBaseFragment(final Class<VM> vmClz) {
        kotlin.jvm.internal.j.h(vmClz, "vmClz");
        this.f48649g = new LinkedHashMap();
        this.deviceIdMD5 = "";
        this.deviceId = "";
        this.viewModel = kotlin.b.b(new yf0.a<VM>(this) { // from class: com.tplink.iot.robot.tab.RobotBaseFragment$viewModel$2
            final /* synthetic */ RobotBaseFragment<VDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVM; */
            @Override // yf0.a
            public final AndroidViewModel invoke() {
                Fragment fragment = this.this$0;
                RobotBaseFragment<VDB, VM> robotBaseFragment = this.this$0;
                return (AndroidViewModel) new ViewModelProvider(fragment, new RobotViewModelFactory(robotBaseFragment, robotBaseFragment.getDeviceIdMD5())).get(vmClz);
            }
        });
    }

    protected final VDB Uc() {
        VDB vdb = this.binding;
        if (vdb != null) {
            return vdb;
        }
        kotlin.jvm.internal.j.y("binding");
        return null;
    }

    /* JADX INFO: renamed from: Vc, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: Wc, reason: from getter */
    public final String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    protected final VM Yc() {
        return (VM) this.viewModel.getValue();
    }

    @CallSuper
    protected void Zc() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.deviceIdMD5 = string;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("device_id") : null;
        this.deviceId = string2 != null ? string2 : "";
    }

    public void _$_clearFindViewByIdCache() {
        this.f48649g.clear();
    }

    @LayoutRes
    public abstract int getLayoutId();

    protected final void jd(VDB vdb) {
        kotlin.jvm.internal.j.h(vdb, "<set-?>");
        this.binding = vdb;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        cd();
        kd();
        gd();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Zc();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(inflater, getLayoutId(), container, false);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(inflater, getLayoutId(), container, false)");
        jd(viewDataBindingInflate);
        return Uc().getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @CallSuper
    protected void cd() {
    }

    protected void gd() {
    }

    protected void kd() {
    }
}
