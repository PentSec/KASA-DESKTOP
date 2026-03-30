package com.tplink.iot.devicecommon.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.view.ComponentActivity;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.databinding.ActivityBaseIotDeviceDetailBinding;
import com.tplink.iot.databinding.ActivityBaseIotDeviceDetailBottomBinding;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceUserListActivity;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.view.feedback.HelpAndFeedbackActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.yinglan.scrolllayout.ScrollLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: IoTDetailBaseActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\n\b\u0002\u0010\u0005 \u0001*\u00020\u00042\u00020\u00062\u00020\u0007B\u0015\u0012\f\u0010m\u001a\b\u0012\u0004\u0012\u00028\u000205¢\u0006\u0004\bn\u0010oJ\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\bH\u0002J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0018\u0010\u0013\u001a\u00020\b2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011H\u0002J\b\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010\u0015\u001a\u00020\bH\u0002J\u0012\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0015J\b\u0010\u0019\u001a\u00020\bH\u0015J\b\u0010\u001a\u001a\u00020\bH\u0015J\b\u0010\u001b\u001a\u00020\bH\u0017J\b\u0010\u001c\u001a\u00020\bH\u0017J\b\u0010\u001d\u001a\u00020\bH\u0017J\b\u0010\u001e\u001a\u00020\bH\u0016J\u0012\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0017J\b\u0010\"\u001a\u00020\bH\u0014J\u001a\u0010&\u001a\u00020\b2\u0010\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#H\u0014J\u0010\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000eH\u0014J\u0006\u0010)\u001a\u00020\bJ\b\u0010+\u001a\u00020*H'J\b\u0010,\u001a\u00020*H'J\b\u0010.\u001a\u00020-H&J\b\u0010/\u001a\u00020-H&J\u0010\u00103\u001a\u0002022\u0006\u00101\u001a\u000200H&J\b\u00104\u001a\u00020*H&J\u0010\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020605H&R\"\u0010>\u001a\u00028\u00008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010B\u001a\u00028\u00018\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b?\u00109\u001a\u0004\b@\u0010;\"\u0004\bA\u0010=R\"\u0010J\u001a\u00020C8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001b\u0010P\u001a\u00020K8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\"\u0010W\u001a\u00020-8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001b\u0010[\u001a\u00028\u00028DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bX\u0010M\u001a\u0004\bY\u0010ZR$\u0010b\u001a\u0004\u0018\u0001008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010M\u001a\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010M\u001a\u0004\bj\u0010k¨\u0006p"}, d2 = {"Lcom/tplink/iot/devicecommon/view/IoTDetailBaseActivity;", "Landroidx/databinding/ViewDataBinding;", "ContentExtVDB", "BottomExtVDB", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "VM", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initDataBinding", "Lh", "Sh", "Oh", "Ph", "", "cloudConnected", "Th", "Lp20/a;", NotificationCompat.CATEGORY_EVENT, "Bh", "Eh", "Ah", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "onPause", "initData", "initView", "subscribeToViewModel", "loadData", "Landroid/view/View;", "v", "onClick", "Jh", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "dataWrapper", "Dh", "isLocalOnly", "Ch", "Nh", "", "nh", "lh", "", "ph", "qh", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lcom/tplink/iot/view/feedback/EnumFeedbackCategory;", "rh", "mh", "Ljava/lang/Class;", "Landroidx/appcompat/app/AppCompatActivity;", "oh", "a", "Landroidx/databinding/ViewDataBinding;", "xh", "()Landroidx/databinding/ViewDataBinding;", "Ih", "(Landroidx/databinding/ViewDataBinding;)V", "mContentExtBinding", "b", "wh", "Hh", "mBottomExtBinding", "Lcom/tplink/iot/databinding/ActivityBaseIotDeviceDetailBinding;", "c", "Lcom/tplink/iot/databinding/ActivityBaseIotDeviceDetailBinding;", "uh", "()Lcom/tplink/iot/databinding/ActivityBaseIotDeviceDetailBinding;", "Gh", "(Lcom/tplink/iot/databinding/ActivityBaseIotDeviceDetailBinding;)V", "mBinding", "Lcom/tplink/iot/databinding/ActivityBaseIotDeviceDetailBottomBinding;", "d", "Lpf0/f;", "vh", "()Lcom/tplink/iot/databinding/ActivityBaseIotDeviceDetailBottomBinding;", "mBottomBinding", "e", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "f", "yh", "()Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "mViewModel", "g", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "th", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Fh", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "mBaseALIoTDevice", "Landroid/widget/ImageView;", "i", "sh", "()Landroid/widget/ImageView;", "ivPullUpDown", "Lcom/yinglan/scrolllayout/ScrollLayout;", "k", "zh", "()Lcom/yinglan/scrolllayout/ScrollLayout;", "scrollDownLayout", "vmClz", "<init>", "(Ljava/lang/Class;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class IoTDetailBaseActivity<ContentExtVDB extends ViewDataBinding, BottomExtVDB extends ViewDataBinding, VM extends IoTDetailBaseViewModel> extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    protected ContentExtVDB mContentExtBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    protected BottomExtVDB mBottomExtBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    protected ActivityBaseIotDeviceDetailBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBottomBinding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f ivPullUpDown;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f scrollDownLayout;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f39147o;

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.view.IoTDetailBaseActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: IoTDetailBaseActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements yf0.l<zy.n<CloudConnectStateResult>, pf0.j> {
        AnonymousClass2(Object obj) {
            super(1, obj, IoTDetailBaseActivity.class, "parseCloudConnectStateResult", "parseCloudConnectStateResult(Lcom/tplink/iot/viewmodel/quicksetup/TMPDataWrapper;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<CloudConnectStateResult> nVar) {
            invoke2(nVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(zy.n<CloudConnectStateResult> nVar) {
            ((IoTDetailBaseActivity) this.receiver).Dh(nVar);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.view.IoTDetailBaseActivity$subscribeToViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: IoTDetailBaseActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass3(Object obj) {
            super(1, obj, IoTDetailBaseActivity.class, "handleCloudConnectSuccessEvent", "handleCloudConnectSuccessEvent(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Boolean> aVar) {
            ((IoTDetailBaseActivity) this.receiver).Bh(aVar);
        }
    }

    public IoTDetailBaseActivity(final Class<VM> vmClz) {
        kotlin.jvm.internal.j.h(vmClz, "vmClz");
        this.f39147o = new LinkedHashMap();
        this.mBottomBinding = kotlin.b.b(new yf0.a<ActivityBaseIotDeviceDetailBottomBinding>(this) { // from class: com.tplink.iot.devicecommon.view.IoTDetailBaseActivity$mBottomBinding$2
            final /* synthetic */ IoTDetailBaseActivity<ContentExtVDB, BottomExtVDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ActivityBaseIotDeviceDetailBottomBinding invoke() {
                ActivityBaseIotDeviceDetailBottomBinding activityBaseIotDeviceDetailBottomBinding = this.this$0.uh().f25734f;
                kotlin.jvm.internal.j.g(activityBaseIotDeviceDetailBottomBinding, "mBinding.detailBottom");
                return activityBaseIotDeviceDetailBottomBinding;
            }
        });
        this.mDeviceIdMD5 = "";
        this.mViewModel = kotlin.b.b(new yf0.a<VM>(this) { // from class: com.tplink.iot.devicecommon.view.IoTDetailBaseActivity$mViewModel$2
            final /* synthetic */ IoTDetailBaseActivity<ContentExtVDB, BottomExtVDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVM; */
            @Override // yf0.a
            public final IoTDetailBaseViewModel invoke() {
                ComponentActivity componentActivity = this.this$0;
                IoTDetailBaseActivity<ContentExtVDB, BottomExtVDB, VM> ioTDetailBaseActivity = this.this$0;
                return (IoTDetailBaseViewModel) new ViewModelProvider(componentActivity, new IoTViewModelFactory(ioTDetailBaseActivity, ioTDetailBaseActivity.getMDeviceIdMD5())).get(vmClz);
            }
        });
        this.ivPullUpDown = kotlin.b.b(new yf0.a<ImageView>(this) { // from class: com.tplink.iot.devicecommon.view.IoTDetailBaseActivity$ivPullUpDown$2
            final /* synthetic */ IoTDetailBaseActivity<ContentExtVDB, BottomExtVDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ImageView invoke() {
                return this.this$0.uh().f25734f.f25755i;
            }
        });
        this.scrollDownLayout = kotlin.b.b(new yf0.a<ScrollLayout>(this) { // from class: com.tplink.iot.devicecommon.view.IoTDetailBaseActivity$scrollDownLayout$2
            final /* synthetic */ IoTDetailBaseActivity<ContentExtVDB, BottomExtVDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ScrollLayout invoke() {
                return this.this$0.uh().f25746y;
            }
        });
    }

    private final void Ah() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice == null) {
            return;
        }
        HelpAndFeedbackActivity.kh(this, com.tplink.libbaseui.base.core.i.a() + ph() + kt.d.a(), qh(), baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceModel(), rh(baseALIoTDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bh(p20.a<Boolean> aVar) {
        Boolean boolA;
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        Th(boolA.booleanValue());
    }

    private final void Eh() {
        CardView cardView = uh().f25731c;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            Ph();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(IoTDetailBaseActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            this$0.yh().F(z11);
            uo.i.G(this$0.mDeviceIdMD5, z11);
            if (z11) {
                return;
            }
            this$0.Nh();
        }
    }

    private final void Lh() {
        int iA = com.tplink.libbaseui.base.utils.e.a(this, 50.0f) + com.tplink.iot.view.quicksetup.base.j.E(this);
        View view = vh().f25759q;
        kotlin.jvm.internal.j.g(view, "mBottomBinding.viewWhiteStub");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = iA;
        view.setLayoutParams(layoutParams);
        final ScrollLayout scrollLayoutZh = zh();
        scrollLayoutZh.setMinOffset(iA);
        sh().post(new Runnable() { // from class: com.tplink.iot.devicecommon.view.e
            @Override // java.lang.Runnable
            public final void run() {
                IoTDetailBaseActivity.Mh(this.f39190a, scrollLayoutZh);
            }
        });
        scrollLayoutZh.setOnScrollChangedListener(new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(IoTDetailBaseActivity this$0, ScrollLayout this_run) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        int measuredHeight = this$0.uh().getRoot().getMeasuredHeight() - this$0.zh().getScreenHeight();
        int measuredHeight2 = this$0.sh().getMeasuredHeight();
        int iMh = this$0.mh();
        if (measuredHeight2 > 0 && iMh > 0) {
            this_run.setMaxOffset((measuredHeight2 + iMh) - measuredHeight);
            this_run.setToOpen();
        }
        int i11 = measuredHeight2 + iMh;
        ViewGroup.LayoutParams layoutParams = this$0.uh().f25745x.getLayoutParams();
        kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        if (((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin < i11) {
            ViewGroup.LayoutParams layoutParams2 = this$0.uh().f25745x.getLayoutParams();
            kotlin.jvm.internal.j.f(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = i11;
            this$0.uh().f25745x.requestLayout();
        }
    }

    private final void Oh() {
        if (yh().getIsUserRoleTypeDevice()) {
            uh().f25732d.setVisibility(0);
        } else {
            uh().f25732d.setVisibility(8);
            Ph();
        }
        qb0.a.b("IoTDetail showLocalOnlyOrUserDeviceTips isUserRoleTypeDevice: " + yh().getIsUserRoleTypeDevice());
    }

    private final void Ph() {
        boolean zP0 = yh().p0();
        ImageView imageView = uh().f25739p;
        kotlin.jvm.internal.j.g(imageView, "mBinding.imgMoreLocal");
        imageView.setVisibility(zP0 ? 0 : 8);
        if (zP0 && yh().j0()) {
            yh().G();
        } else {
            uh().f25731c.setVisibility(8);
            Ch(false);
        }
        qb0.a.b("IoTDetail showLocalView isNoCloud: " + yh().j0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Sh() {
        ScrollLayout scrollLayoutZh = zh();
        if (scrollLayoutZh.getCurrentStatus() == ScrollLayout.Status.OPENED) {
            scrollLayoutZh.m();
        } else if (scrollLayoutZh.getCurrentStatus() == ScrollLayout.Status.CLOSED) {
            scrollLayoutZh.o();
        }
    }

    private final void Th(boolean z11) {
        if (!z11) {
            boolean zJ0 = yh().j0();
            CardView cardView = uh().f25731c;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
            cardView.setVisibility(zJ0 ? 0 : 8);
            Ch(zJ0);
            return;
        }
        if (!kotlin.jvm.internal.j.c(yh().q0().getValue(), Boolean.TRUE)) {
            CardView cardView2 = uh().f25731c;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.cardLocalOnly");
            cardView2.setVisibility(8);
            Ch(false);
            return;
        }
        boolean zK0 = yh().k0();
        CardView cardView3 = uh().f25731c;
        kotlin.jvm.internal.j.g(cardView3, "mBinding.cardLocalOnly");
        cardView3.setVisibility(zK0 ? 0 : 8);
        Ch(zK0);
    }

    private final void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_base_iot_device_detail);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…y_base_iot_device_detail)");
        Gh((ActivityBaseIotDeviceDetailBinding) contentView);
        ActivityBaseIotDeviceDetailBinding activityBaseIotDeviceDetailBindingUh = uh();
        activityBaseIotDeviceDetailBindingUh.d(yh());
        activityBaseIotDeviceDetailBindingUh.e(this);
        activityBaseIotDeviceDetailBindingUh.setLifecycleOwner(this);
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), nh(), uh().f25735g, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater, …nding.flContentExt, true)");
        Ih(viewDataBindingInflate);
        ViewDataBinding viewDataBindingXh = xh();
        viewDataBindingXh.setVariable(35, yh());
        viewDataBindingXh.setVariable(BR.onClickListener, this);
        viewDataBindingXh.setLifecycleOwner(this);
        ViewDataBinding viewDataBindingInflate2 = DataBindingUtil.inflate(getLayoutInflater(), lh(), vh().f25752e, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate2, "inflate(layoutInflater, …inding.flBottomExt, true)");
        Hh(viewDataBindingInflate2);
        ViewDataBinding viewDataBindingWh = wh();
        viewDataBindingWh.setVariable(35, yh());
        viewDataBindingWh.setVariable(BR.onClickListener, this);
        viewDataBindingWh.setLifecycleOwner(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView sh() {
        return (ImageView) this.ivPullUpDown.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ScrollLayout zh() {
        return (ScrollLayout) this.scrollDownLayout.getValue();
    }

    protected void Dh(zy.n<CloudConnectStateResult> nVar) {
        if (nVar == null) {
            return;
        }
        CloudConnectStateResult cloudConnectStateResultA = nVar.a();
        boolean z11 = false;
        if (cloudConnectStateResultA != null && cloudConnectStateResultA.getStatus() == 0) {
            z11 = true;
        }
        Th(z11);
    }

    protected final void Fh(BaseALIoTDevice baseALIoTDevice) {
        this.mBaseALIoTDevice = baseALIoTDevice;
    }

    protected final void Gh(ActivityBaseIotDeviceDetailBinding activityBaseIotDeviceDetailBinding) {
        kotlin.jvm.internal.j.h(activityBaseIotDeviceDetailBinding, "<set-?>");
        this.mBinding = activityBaseIotDeviceDetailBinding;
    }

    protected final void Hh(BottomExtVDB bottomextvdb) {
        kotlin.jvm.internal.j.h(bottomextvdb, "<set-?>");
        this.mBottomExtBinding = bottomextvdb;
    }

    protected final void Ih(ContentExtVDB contentextvdb) {
        kotlin.jvm.internal.j.h(contentextvdb, "<set-?>");
        this.mContentExtBinding = contentextvdb;
    }

    protected void Jh() {
        uh().f25734f.f25751d.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devicecommon.view.d
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                IoTDetailBaseActivity.Kh(this.f39189a, compoundButton, z11, z12);
            }
        });
    }

    public final void Nh() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = u10.a.g();
        String cloudUserName = (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) ? null : tCAccountBeanE.getCloudUserName();
        if (cloudUserName == null) {
            cloudUserName = "";
        }
        com.tplink.iot.viewmodel.home.m.s(this, cloudUserName);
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

    @CallSuper
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, uh().f25744w);
        Lh();
        Jh();
        Oh();
        TPSmartRefreshLayout tPSmartRefreshLayout = uh().f25745x;
        tPSmartRefreshLayout.H(false);
        tPSmartRefreshLayout.F(false);
    }

    @LayoutRes
    public abstract int lh();

    public abstract int mh();

    @LayoutRes
    public abstract int nh();

    public abstract Class<? extends AppCompatActivity> oh();

    @Override // android.view.View.OnClickListener
    @CallSuper
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_pull_up_down) {
            Sh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.fl_setting) {
            gotoActivityByDeviceIdMD5(oh(), this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.card_local_only) {
            if (yh().p0()) {
                CloudConnectGetStateActivity.qh(this, this.mDeviceIdMD5);
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_device_share) {
            ShareDeviceUserListActivity.uh(this, this.mDeviceIdMD5);
            uo.i.T();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_faq_feedback) {
            Ah();
            uo.i.F();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @CallSuper
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initDataBinding();
        initView();
        subscribeToViewModel();
        loadData();
        uo.i.z();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    @CallSuper
    protected void onPause() {
        yh().A0();
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    @CallSuper
    protected void onResume() {
        super.onResume();
        yh().y0();
        Eh();
    }

    public abstract String ph();

    public abstract String qh();

    public abstract EnumFeedbackCategory rh(BaseALIoTDevice device);

    @CallSuper
    public void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataM = yh().M();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>(this) { // from class: com.tplink.iot.devicecommon.view.IoTDetailBaseActivity.subscribeToViewModel.1
            final /* synthetic */ IoTDetailBaseActivity<ContentExtVDB, BottomExtVDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                this.this$0.Fh(baseALIoTDevice);
            }
        };
        liveDataM.observe(this, new Observer() { // from class: com.tplink.iot.devicecommon.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTDetailBaseActivity.Qh(lVar, obj);
            }
        });
        LiveData<zy.n<CloudConnectStateResult>> liveDataN = yh().N();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.devicecommon.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTDetailBaseActivity.subscribeToViewModel$lambda$5(anonymousClass2, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataO = yh().O();
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3(this);
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.devicecommon.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTDetailBaseActivity.Rh(anonymousClass3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: th, reason: from getter */
    public final BaseALIoTDevice getMBaseALIoTDevice() {
        return this.mBaseALIoTDevice;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ActivityBaseIotDeviceDetailBinding uh() {
        ActivityBaseIotDeviceDetailBinding activityBaseIotDeviceDetailBinding = this.mBinding;
        if (activityBaseIotDeviceDetailBinding != null) {
            return activityBaseIotDeviceDetailBinding;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    protected final ActivityBaseIotDeviceDetailBottomBinding vh() {
        return (ActivityBaseIotDeviceDetailBottomBinding) this.mBottomBinding.getValue();
    }

    protected final BottomExtVDB wh() {
        BottomExtVDB bottomextvdb = this.mBottomExtBinding;
        if (bottomextvdb != null) {
            return bottomextvdb;
        }
        kotlin.jvm.internal.j.y("mBottomExtBinding");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ContentExtVDB xh() {
        ContentExtVDB contentextvdb = this.mContentExtBinding;
        if (contentextvdb != null) {
            return contentextvdb;
        }
        kotlin.jvm.internal.j.y("mContentExtBinding");
        return null;
    }

    protected final VM yh() {
        return (VM) this.mViewModel.getValue();
    }

    /* JADX INFO: compiled from: IoTDetailBaseActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/devicecommon/view/IoTDetailBaseActivity$a", "Lcom/yinglan/scrolllayout/ScrollLayout$f;", "", "currentProgress", "Lpf0/j;", "b", "Lcom/yinglan/scrolllayout/ScrollLayout$Status;", "currentStatus", "a", "", "top", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements ScrollLayout.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IoTDetailBaseActivity<ContentExtVDB, BottomExtVDB, VM> f39148a;

        /* JADX WARN: Multi-variable type inference failed */
        a(IoTDetailBaseActivity<ContentExtVDB, BottomExtVDB, ? extends VM> ioTDetailBaseActivity) {
            this.f39148a = ioTDetailBaseActivity;
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void a(ScrollLayout.Status currentStatus) {
            kotlin.jvm.internal.j.h(currentStatus, "currentStatus");
            if (currentStatus == ScrollLayout.Status.OPENED) {
                this.f39148a.sh().setImageResource(R.mipmap.ic_pull_up);
            } else if (currentStatus == ScrollLayout.Status.CLOSED) {
                this.f39148a.sh().setImageResource(R.mipmap.ic_pull_down);
            }
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void b(float f11) {
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void c(int i11) {
        }
    }

    protected void Ch(boolean z11) {
    }

    public void loadData() {
    }
}
