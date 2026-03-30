package com.tplink.iot.view.ipcamera.setting.privacymask;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityPrivacyMaskBinding;
import com.tplink.iot.view.ipcamera.play.VideoPlayActivity;
import com.tplink.iot.view.ipcamera.setting.privacymask.PrivacyMaskZonesActivity;
import com.tplink.iot.view.ipcamera.widget.ChangeableAreaView;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameraapi.repo.LiveVideoRepository;
import com.tplink.libtapocameranetwork.model.VideoRatio;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import z70.o;

/* JADX INFO: compiled from: PrivacyMaskActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b5\u00106J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0017\u001a\u00020\u0003H\u0014J\b\u0010\u0018\u001a\u00020\u0003H\u0014J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0016R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/privacymask/PrivacyMaskActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "initView", "Landroid/view/View;", "zonesContainer", "ph", "qh", "vh", "oh", "Lcom/tplink/iot/view/ipcamera/widget/ChangeableAreaView;", "areaView", "Ln20/e;", AuthenticationConstants.FACET_REGION, "mh", "th", "kh", "lh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onRestart", "onStart", "v", "onClick", "", "a", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/viewmodel/ipcamera/setting/privacymask/PrivacyMaskViewModel;", "b", "Lcom/tplink/iot/viewmodel/ipcamera/setting/privacymask/PrivacyMaskViewModel;", "mViewModel", "", "c", "I", "mZonesContainerWidth", "d", "mZonesContainerHeight", "Lcom/tplink/libtapocameranetwork/model/VideoRatio;", "e", "Lcom/tplink/libtapocameranetwork/model/VideoRatio;", "videoRatio", "Lcom/tplink/iot/databinding/ActivityPrivacyMaskBinding;", "f", "Lcom/tplink/iot/databinding/ActivityPrivacyMaskBinding;", "binding", "Ljava/util/LinkedList;", "g", "Ljava/util/LinkedList;", "areaViews", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PrivacyMaskActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private PrivacyMaskViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mZonesContainerWidth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mZonesContainerHeight;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ActivityPrivacyMaskBinding binding;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f54585i = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private VideoRatio videoRatio = VideoRatio.WIDTH_HEIGHT_16_9;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LinkedList<ChangeableAreaView> areaViews = new LinkedList<>();

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
        String str = this.mDeviceIdMD5;
        String str2 = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        PrivacyMaskViewModel privacyMaskViewModel = (PrivacyMaskViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(PrivacyMaskViewModel.class);
        this.mViewModel = privacyMaskViewModel;
        if (privacyMaskViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            privacyMaskViewModel = null;
        }
        privacyMaskViewModel.L(this);
        String str3 = this.mDeviceIdMD5;
        if (str3 == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
        } else {
            str2 = str3;
        }
        VideoRatio videoRatioR = ((LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str2, LiveVideoRepository.class)).R();
        kotlin.jvm.internal.j.g(videoRatioR, "liveVideoRepository.videoRatio");
        this.videoRatio = videoRatioR;
    }

    private final void initView() {
        ActivityPrivacyMaskBinding activityPrivacyMaskBinding = (ActivityPrivacyMaskBinding) DataBindingUtil.setContentView(this, R.layout.activity_privacy_mask);
        kotlin.jvm.internal.j.g(activityPrivacyMaskBinding, "this");
        this.binding = activityPrivacyMaskBinding;
        activityPrivacyMaskBinding.setLifecycleOwner(this);
        PrivacyMaskViewModel privacyMaskViewModel = this.mViewModel;
        if (privacyMaskViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            privacyMaskViewModel = null;
        }
        activityPrivacyMaskBinding.e(privacyMaskViewModel);
        activityPrivacyMaskBinding.f28848e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.ipcamera.setting.privacymask.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                PrivacyMaskActivity.nh(this.f54601a, compoundButton, z11);
            }
        });
        activityPrivacyMaskBinding.d(this);
        FrameLayout frameLayout = activityPrivacyMaskBinding.f28846c;
        kotlin.jvm.internal.j.g(frameLayout, "this.privacyMaskContainer");
        ph(frameLayout);
        qh();
        setTitle(R.string.setting_privacy_mask);
    }

    private final void kh() {
        Intent intent = new Intent();
        intent.setClass(this, VideoPlayActivity.class);
        String str = this.mDeviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        intent.putExtra("device_id_md5", str);
        intent.putExtra("capture_flag", true);
        startActivity(intent);
    }

    private final void lh() {
        PrivacyMaskViewModel privacyMaskViewModel = this.mViewModel;
        String str = null;
        if (privacyMaskViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            privacyMaskViewModel = null;
        }
        if (!privacyMaskViewModel.J()) {
            TSnackbar.x(this, R.string.general_failed, -1);
            return;
        }
        PrivacyMaskZonesActivity.Companion companion = PrivacyMaskZonesActivity.INSTANCE;
        String str2 = this.mDeviceIdMD5;
        if (str2 == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
        } else {
            str = str2;
        }
        companion.a(this, str);
    }

    private final void mh(ChangeableAreaView changeableAreaView, n20.e eVar) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        double d11 = 10000;
        layoutParams.leftMargin = (int) (((((double) eVar.c()) * 1.0d) / d11) * ((double) this.mZonesContainerWidth));
        layoutParams.topMargin = (int) (((((double) eVar.d()) * 1.0d) / d11) * ((double) this.mZonesContainerHeight));
        layoutParams.width = (int) (((((double) eVar.b()) * 1.0d) / d11) * ((double) this.mZonesContainerWidth));
        layoutParams.height = (int) (((((double) eVar.a()) * 1.0d) / d11) * ((double) this.mZonesContainerHeight));
        changeableAreaView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(PrivacyMaskActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        PrivacyMaskViewModel privacyMaskViewModel = this$0.mViewModel;
        PrivacyMaskViewModel privacyMaskViewModel2 = null;
        if (privacyMaskViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            privacyMaskViewModel = null;
        }
        if (z11 == kotlin.jvm.internal.j.c(privacyMaskViewModel.E().getValue(), Boolean.TRUE) || !compoundButton.isPressed()) {
            return;
        }
        PrivacyMaskViewModel privacyMaskViewModel3 = this$0.mViewModel;
        if (privacyMaskViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            privacyMaskViewModel2 = privacyMaskViewModel3;
        }
        privacyMaskViewModel2.N(z11);
    }

    private final void oh() {
        Iterator<ChangeableAreaView> it = this.areaViews.iterator();
        while (true) {
            ActivityPrivacyMaskBinding activityPrivacyMaskBinding = null;
            if (!it.hasNext()) {
                break;
            }
            ChangeableAreaView next = it.next();
            if (next != null) {
                ActivityPrivacyMaskBinding activityPrivacyMaskBinding2 = this.binding;
                if (activityPrivacyMaskBinding2 == null) {
                    kotlin.jvm.internal.j.y("binding");
                } else {
                    activityPrivacyMaskBinding = activityPrivacyMaskBinding2;
                }
                activityPrivacyMaskBinding.f28846c.removeView(next);
            }
        }
        PrivacyMaskViewModel privacyMaskViewModel = this.mViewModel;
        if (privacyMaskViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            privacyMaskViewModel = null;
        }
        if (kotlin.jvm.internal.j.c(privacyMaskViewModel.D().getValue(), Boolean.TRUE)) {
            PrivacyMaskViewModel privacyMaskViewModel2 = this.mViewModel;
            if (privacyMaskViewModel2 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
                privacyMaskViewModel2 = null;
            }
            Object objF = g80.i.f(privacyMaskViewModel2.F(), new LinkedList());
            kotlin.jvm.internal.j.g(objF, "getValue(mViewModel.priv…yMaskZones, LinkedList())");
            List<n20.e> list = (List) objF;
            if (list.isEmpty()) {
                return;
            }
            this.areaViews.clear();
            int i11 = 0;
            for (n20.e eVar : list) {
                i11++;
                ChangeableAreaView changeableAreaView = new ChangeableAreaView(this);
                changeableAreaView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                changeableAreaView.setBorderColor(ViewCompat.MEASURED_STATE_MASK);
                mh(changeableAreaView, eVar);
                changeableAreaView.i(false);
                changeableAreaView.setCanBeEdit(false);
                this.areaViews.add(changeableAreaView);
                ActivityPrivacyMaskBinding activityPrivacyMaskBinding3 = this.binding;
                if (activityPrivacyMaskBinding3 == null) {
                    kotlin.jvm.internal.j.y("binding");
                    activityPrivacyMaskBinding3 = null;
                }
                activityPrivacyMaskBinding3.f28846c.addView(changeableAreaView, i11);
            }
        }
    }

    private final void ph(View view) {
        double d11;
        int i11;
        if (view.getLayoutParams() instanceof LinearLayout.LayoutParams) {
            int i12 = a30.d.c(this)[0];
            this.mZonesContainerWidth = i12;
            if (this.videoRatio == VideoRatio.WIDTH_HEIGHT_4_3) {
                d11 = ((double) i12) * 3.0d;
                i11 = 4;
            } else {
                d11 = ((double) i12) * 9.0d;
                i11 = 16;
            }
            this.mZonesContainerHeight = (int) (d11 / ((double) i11));
            view.getLayoutParams().width = this.mZonesContainerWidth;
            view.getLayoutParams().height = this.mZonesContainerHeight;
        }
    }

    private final void qh() {
        String str = this.mDeviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        o.p(str, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.privacymask.f
            @Override // h80.b
            public final void a(Object obj) {
                PrivacyMaskActivity.rh(this.f54603a, (com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(PrivacyMaskActivity this$0, com.tplink.libtpmediaother.database.model.c cVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        PrivacyMaskViewModel privacyMaskViewModel = null;
        ActivityPrivacyMaskBinding activityPrivacyMaskBinding = null;
        if (cVar == null || TextUtils.isEmpty(cVar.j())) {
            PrivacyMaskViewModel privacyMaskViewModel2 = this$0.mViewModel;
            if (privacyMaskViewModel2 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
            } else {
                privacyMaskViewModel = privacyMaskViewModel2;
            }
            privacyMaskViewModel.D().setValue(Boolean.FALSE);
            return;
        }
        String strA = vv.d.a(cVar.j());
        PrivacyMaskViewModel privacyMaskViewModel3 = this$0.mViewModel;
        if (privacyMaskViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            privacyMaskViewModel3 = null;
        }
        privacyMaskViewModel3.D().setValue(Boolean.TRUE);
        com.bumptech.glide.h<Drawable> hVarV = com.bumptech.glide.c.u(this$0.getApplication()).v(strA);
        ActivityPrivacyMaskBinding activityPrivacyMaskBinding2 = this$0.binding;
        if (activityPrivacyMaskBinding2 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityPrivacyMaskBinding = activityPrivacyMaskBinding2;
        }
        hVarV.I0(activityPrivacyMaskBinding.f28847d);
        this$0.oh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(PrivacyMaskActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.qh();
    }

    private final void th() {
        new UniversalDialog.a().r(getString(R.string.no_preview_image_alert)).t(getString(R.string.action_no)).v(getString(R.string.go_to_live_action)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.privacymask.e
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                PrivacyMaskActivity.uh(this.f54602a);
            }
        }).m().show(getSupportFragmentManager(), "PREVIEW");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(PrivacyMaskActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.kh();
    }

    private final void vh() {
        PrivacyMaskViewModel privacyMaskViewModel = this.mViewModel;
        PrivacyMaskViewModel privacyMaskViewModel2 = null;
        if (privacyMaskViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            privacyMaskViewModel = null;
        }
        g80.i.d(privacyMaskViewModel.H(), this, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.privacymask.b
            @Override // h80.b
            public final void a(Object obj) {
                PrivacyMaskActivity.wh(this.f54599a, (String) obj);
            }
        });
        PrivacyMaskViewModel privacyMaskViewModel3 = this.mViewModel;
        if (privacyMaskViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            privacyMaskViewModel2 = privacyMaskViewModel3;
        }
        privacyMaskViewModel2.F().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.privacymask.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PrivacyMaskActivity.xh(this.f54600a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(PrivacyMaskActivity this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TSnackbar.y(this$0, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(PrivacyMaskActivity this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.oh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PrivacyMaskViewModel privacyMaskViewModel = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z11 = true;
        if ((numValueOf == null || numValueOf.intValue() != R.id.privacy_mask_zones_item) && (numValueOf == null || numValueOf.intValue() != R.id.privacy_mask_container_iv)) {
            z11 = false;
        }
        if (z11) {
            PrivacyMaskViewModel privacyMaskViewModel2 = this.mViewModel;
            if (privacyMaskViewModel2 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
            } else {
                privacyMaskViewModel = privacyMaskViewModel2;
            }
            if (kotlin.jvm.internal.j.c(privacyMaskViewModel.D().getValue(), Boolean.TRUE)) {
                lh();
            } else {
                th();
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        vh();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.privacymask.a
            @Override // java.lang.Runnable
            public final void run() {
                PrivacyMaskActivity.sh(this.f54598a);
            }
        }, 1500L);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        PrivacyMaskViewModel privacyMaskViewModel = this.mViewModel;
        if (privacyMaskViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            privacyMaskViewModel = null;
        }
        privacyMaskViewModel.C();
    }
}
