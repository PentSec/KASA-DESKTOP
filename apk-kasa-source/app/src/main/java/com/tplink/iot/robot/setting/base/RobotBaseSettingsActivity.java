package com.tplink.iot.robot.setting.base;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModelProvider;
import androidx.view.ComponentActivity;
import com.tplink.iot.robot.factory.RobotViewModelFactory;
import com.tplink.iot.robot.setting.base.RobotSettingsBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import pf0.f;
import yf0.a;

/* JADX INFO: compiled from: RobotBaseSettingsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0004 \u0001*\u00020\u00032\u00020\u0005B\u0015\u0012\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010%¢\u0006\u0004\b'\u0010(J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\u000b\u001a\u00020\nH'J\b\u0010\f\u001a\u00020\bH\u0015J\b\u0010\r\u001a\u00020\bH\u0015J\b\u0010\u000e\u001a\u00020\bH\u0015J\b\u0010\u000f\u001a\u00020\bH\u0014J\b\u0010\u0010\u001a\u00020\bH\u0014R\"\u0010\u0017\u001a\u00028\u00008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00028\u00018DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Landroidx/databinding/ViewDataBinding;", "VB", "Lcom/tplink/iot/robot/setting/base/RobotSettingsBaseViewModel;", "VM", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "", "getLayoutId", "initData", "initDataBinding", "initView", "subscribeToViewModel", "loadData", "a", "Landroidx/databinding/ViewDataBinding;", "eh", "()Landroidx/databinding/ViewDataBinding;", "hh", "(Landroidx/databinding/ViewDataBinding;)V", "binding", "", "b", "Ljava/lang/String;", "fh", "()Ljava/lang/String;", "setDeviceIdMD5", "(Ljava/lang/String;)V", "deviceIdMD5", "c", "Lpf0/f;", "gh", "()Lcom/tplink/iot/robot/setting/base/RobotSettingsBaseViewModel;", "viewModel", "Ljava/lang/Class;", "vmClz", "<init>", "(Ljava/lang/Class;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class RobotBaseSettingsActivity<VB extends ViewDataBinding, VM extends RobotSettingsBaseViewModel> extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    protected VB binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f viewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f47960d;

    public RobotBaseSettingsActivity(final Class<VM> vmClz) {
        j.h(vmClz, "vmClz");
        this.f47960d = new LinkedHashMap();
        this.deviceIdMD5 = "";
        this.viewModel = b.b(new a<VM>(this) { // from class: com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity$viewModel$2
            final /* synthetic */ RobotBaseSettingsActivity<VB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVM; */
            @Override // yf0.a
            public final RobotSettingsBaseViewModel invoke() {
                ComponentActivity componentActivity = this.this$0;
                RobotBaseSettingsActivity<VB, VM> robotBaseSettingsActivity = this.this$0;
                return (RobotSettingsBaseViewModel) new ViewModelProvider(componentActivity, new RobotViewModelFactory(robotBaseSettingsActivity, robotBaseSettingsActivity.getDeviceIdMD5())).get(vmClz);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final VB eh() {
        VB vb2 = this.binding;
        if (vb2 != null) {
            return vb2;
        }
        j.y("binding");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: fh, reason: from getter */
    public final String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    @LayoutRes
    public abstract int getLayoutId();

    protected final VM gh() {
        return (VM) this.viewModel.getValue();
    }

    protected final void hh(VB vb2) {
        j.h(vb2, "<set-?>");
        this.binding = vb2;
    }

    @CallSuper
    protected void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
    }

    @CallSuper
    protected void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, getLayoutId());
        contentView.setLifecycleOwner(this);
        j.g(contentView, "setContentView<VB>(this,…ettingsActivity\n        }");
        hh(contentView);
    }

    @CallSuper
    protected void initView() {
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.robot_common_bg_color));
        setToolbarTitle("");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initDataBinding();
        initView();
        subscribeToViewModel();
        loadData();
    }

    protected void loadData() {
    }

    protected void subscribeToViewModel() {
    }
}
