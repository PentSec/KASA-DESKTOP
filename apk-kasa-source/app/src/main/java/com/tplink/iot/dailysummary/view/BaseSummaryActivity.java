package com.tplink.iot.dailysummary.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.dailysummary.viewmodel.BaseSummaryViewModel;
import com.tplink.iot.dailysummary.viewmodel.SummaryViewModelFactory;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BaseSummaryActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0015\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b!\u0010\"J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014J\b\u0010\b\u001a\u00020\u0006H\u0015J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00028\u0000H&¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\u0006H&J\b\u0010\r\u001a\u00020\u0006H&J\b\u0010\u000e\u001a\u00020\u0006H&J\b\u0010\u000f\u001a\u00020\u0006H&R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00028\u00008DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/tplink/iot/dailysummary/view/BaseSummaryActivity;", "Lcom/tplink/iot/dailysummary/viewmodel/BaseSummaryViewModel;", "VM", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "initData", "viewModel", "jh", "(Lcom/tplink/iot/dailysummary/viewmodel/BaseSummaryViewModel;)V", "initDataBinding", "initView", "hh", "ih", "Ljava/lang/Class;", "a", "Ljava/lang/Class;", "vmClz", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "b", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "fh", "()Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "kh", "(Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;)V", "mCameraDevice", "c", "Lpf0/f;", "gh", "()Lcom/tplink/iot/dailysummary/viewmodel/BaseSummaryViewModel;", "mViewModel", "<init>", "(Ljava/lang/Class;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class BaseSummaryActivity<VM extends BaseSummaryViewModel> extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Class<VM> vmClz;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    protected ALCameraDevice mCameraDevice;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f24952d;

    public BaseSummaryActivity(Class<VM> vmClz) {
        kotlin.jvm.internal.j.h(vmClz, "vmClz");
        this.f24952d = new LinkedHashMap();
        this.vmClz = vmClz;
        this.mViewModel = kotlin.b.b(new yf0.a<VM>(this) { // from class: com.tplink.iot.dailysummary.view.BaseSummaryActivity$mViewModel$2
            final /* synthetic */ BaseSummaryActivity<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVM; */
            @Override // yf0.a
            public final BaseSummaryViewModel invoke() {
                BaseSummaryActivity<VM> baseSummaryActivity = this.this$0;
                BaseSummaryActivity<VM> baseSummaryActivity2 = this.this$0;
                return (BaseSummaryViewModel) new ViewModelProvider(baseSummaryActivity, new SummaryViewModelFactory(baseSummaryActivity2, baseSummaryActivity2.fh())).get(((BaseSummaryActivity) this.this$0).vmClz);
            }
        });
    }

    protected final ALCameraDevice fh() {
        ALCameraDevice aLCameraDevice = this.mCameraDevice;
        if (aLCameraDevice != null) {
            return aLCameraDevice;
        }
        kotlin.jvm.internal.j.y("mCameraDevice");
        return null;
    }

    protected final VM gh() {
        return (VM) this.mViewModel.getValue();
    }

    public abstract void hh();

    public abstract void ih();

    @CallSuper
    protected void initData() {
        Serializable serializableExtra = getIntent().getSerializableExtra("cloud_video_device");
        boolean z11 = false;
        if (serializableExtra != null && (serializableExtra instanceof ALCameraDevice)) {
            kh((ALCameraDevice) serializableExtra);
            z11 = true;
        }
        if (z11) {
            return;
        }
        finish();
    }

    public abstract void initDataBinding();

    public abstract void initView();

    public abstract void jh(VM viewModel);

    protected final void kh(ALCameraDevice aLCameraDevice) {
        kotlin.jvm.internal.j.h(aLCameraDevice, "<set-?>");
        this.mCameraDevice = aLCameraDevice;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        jh(gh());
        initDataBinding();
        initView();
        hh();
        ih();
    }
}
