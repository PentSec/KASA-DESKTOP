package com.tplink.iot.devicecommon.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: IoTMVVMBaseActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\t\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0015J\b\u0010\t\u001a\u00020\u0004H\u0017J\b\u0010\u000b\u001a\u00020\nH'J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H&J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016R\"\u0010\u0010\u001a\u00028\u00008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initDataBinding", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initData", "", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "loadData", "mBinding", "Landroidx/databinding/ViewDataBinding;", "getMBinding", "()Landroidx/databinding/ViewDataBinding;", "setMBinding", "(Landroidx/databinding/ViewDataBinding;)V", "", "mDeviceIdMD5", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class IoTMVVMBaseActivity<VDB extends ViewDataBinding> extends BaseActivity {
    protected VDB mBinding;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private String mDeviceIdMD5 = "";

    private final void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, getLayoutId());
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, getLayoutId())");
        setMBinding(contentView);
        getMBinding().setLifecycleOwner(this);
        setupDataBinding();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @LayoutRes
    public abstract int getLayoutId();

    protected final VDB getMBinding() {
        VDB vdb = this.mBinding;
        if (vdb != null) {
            return vdb;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    @CallSuper
    public void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
    }

    public abstract void initView();

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @CallSuper
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initDataBinding();
        initView();
        subscribeToViewModel();
        loadData();
    }

    protected final void setMBinding(VDB vdb) {
        kotlin.jvm.internal.j.h(vdb, "<set-?>");
        this.mBinding = vdb;
    }

    protected final void setMDeviceIdMD5(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.mDeviceIdMD5 = str;
    }

    public void loadData() {
    }

    public void setupDataBinding() {
    }

    public void subscribeToViewModel() {
    }
}
