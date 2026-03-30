package com.tplink.iot.view.ipcamera.setting.privacymask;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.databinding.ActivityPrivacyMaskZonesBinding;
import com.tplink.iot.view.ipcamera.widget.ChangeableAreaView;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskZonesViewModel;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.model.VideoRatio;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import uo.z;
import z70.o;
import z70.t;

/* JADX INFO: compiled from: PrivacyMaskZonesActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 X2\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\bV\u0010WJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\tH\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\u0016\u0010\u0015\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0003H\u0002J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0013H\u0003J\b\u0010\"\u001a\u00020\u0003H\u0002J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u001dH\u0002J\b\u0010'\u001a\u00020\tH\u0002J\u0012\u0010*\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010(H\u0014J\b\u0010+\u001a\u00020\u0003H\u0016J\b\u0010,\u001a\u00020\u0003H\u0014J\u0010\u0010/\u001a\u00020\u00032\u0006\u0010.\u001a\u00020-H\u0016J\u0012\u00102\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u000100H\u0016J\u0010\u00105\u001a\u00020\t2\u0006\u00104\u001a\u000203H\u0016J\u0010\u00106\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u001dH\u0016J\u0012\u00107\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u00108\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u001dH\u0016R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0018\u0010A\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010;R\u0016\u0010I\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010;R\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006Y"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/privacymask/PrivacyMaskZonesActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/view/ipcamera/widget/ChangeableAreaView$a;", "Lpf0/j;", "initData", "initView", "Ch", "Eh", "zh", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "oh", "Landroid/app/Activity;", "activity", "fitsSysWindow", "Bh", "qh", "Ah", "", "Ln20/e;", "regions", "th", "lh", "uh", "xh", "Landroid/view/View;", "v", "onClick", "jh", "Lcom/tplink/iot/view/ipcamera/widget/ChangeableAreaView;", "areaView", "Gh", AuthenticationConstants.FACET_REGION, "ph", "Fh", "nh", "mh", "view", "kh", "wh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onBackPressed", "onPostResume", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "H4", "Zc", "ce", "", "a", "I", "TOUCH_THRESHOLD", "b", "viewCount", "c", "Lcom/tplink/iot/view/ipcamera/widget/ChangeableAreaView;", "selectedAreaView", "", "d", "Ljava/util/List;", "areaViews", "e", "containerWidth", "f", "containerHeight", "", "g", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/databinding/ActivityPrivacyMaskZonesBinding;", "i", "Lcom/tplink/iot/databinding/ActivityPrivacyMaskZonesBinding;", "binding", "Lcom/tplink/iot/viewmodel/ipcamera/setting/privacymask/PrivacyMaskZonesViewModel;", "k", "Lcom/tplink/iot/viewmodel/ipcamera/setting/privacymask/PrivacyMaskZonesViewModel;", "viewModel", "<init>", "()V", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PrivacyMaskZonesActivity extends BaseActivity implements ChangeableAreaView.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f54587q = PrivacyMaskZonesActivity.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int viewCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ChangeableAreaView selectedAreaView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int containerWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int containerHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ActivityPrivacyMaskZonesBinding binding;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private PrivacyMaskZonesViewModel viewModel;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f54597o = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int TOUCH_THRESHOLD = a30.d.a(32, AppContext.f64084c);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<ChangeableAreaView> areaViews = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.privacymask.PrivacyMaskZonesActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PrivacyMaskZonesActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u001c\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/privacymask/PrivacyMaskZonesActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String str) {
            kotlin.jvm.internal.j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) PrivacyMaskZonesActivity.class);
            intent.putExtra("device_id_md5", str);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void Ah() {
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel = this.viewModel;
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel2 = null;
        if (privacyMaskZonesViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            privacyMaskZonesViewModel = null;
        }
        List<n20.e> value = privacyMaskZonesViewModel.C().getValue();
        if (value != null) {
            lh();
            th(value);
            PrivacyMaskZonesViewModel privacyMaskZonesViewModel3 = this.viewModel;
            if (privacyMaskZonesViewModel3 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                privacyMaskZonesViewModel2 = privacyMaskZonesViewModel3;
            }
            privacyMaskZonesViewModel2.f58900b.set(!value.isEmpty());
        }
    }

    private final void Bh(Activity activity, boolean z11) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt instanceof ViewGroup) {
                childAt.setFitsSystemWindows(z11);
                ((ViewGroup) childAt).setClipToPadding(z11);
            }
        }
    }

    private final void Ch() {
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding = this.binding;
        if (activityPrivacyMaskZonesBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityPrivacyMaskZonesBinding = null;
        }
        Toolbar toolbar = activityPrivacyMaskZonesBinding.I;
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.privacymask.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PrivacyMaskZonesActivity.Dh(this.f54608a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(PrivacyMaskZonesActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    private final void Eh() {
        float f11;
        float f12;
        float f13;
        float f14;
        String str = this.mDeviceIdMD5;
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        String strA = m.A(str);
        if (!wh()) {
            View decorView = getWindow().getDecorView();
            kotlin.jvm.internal.j.g(decorView, "window.decorView");
            decorView.setSystemUiVisibility(0);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags &= -1025;
            getWindow().setAttributes(attributes);
            getWindow().clearFlags(512);
            ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding2 = this.binding;
            if (activityPrivacyMaskZonesBinding2 == null) {
                kotlin.jvm.internal.j.y("binding");
            } else {
                activityPrivacyMaskZonesBinding = activityPrivacyMaskZonesBinding2;
            }
            ViewGroup.LayoutParams layoutParams = activityPrivacyMaskZonesBinding.f28878y.getLayoutParams();
            kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            marginLayoutParams.width = displayMetrics.widthPixels;
            int iA = t.a(this, 216.0f);
            int iA2 = t.a(this, 30.0f);
            if (kotlin.jvm.internal.j.c(strA, VideoRatio.WIDTH_HEIGHT_4_3.getValue())) {
                f13 = displayMetrics.widthPixels - iA2;
                f14 = 1.3333334f;
            } else {
                f13 = displayMetrics.widthPixels - iA2;
                f14 = 1.7777778f;
            }
            int i11 = ((int) (f13 / f14)) + iA2;
            if (iA < i11) {
                iA = i11;
            }
            marginLayoutParams.height = iA;
            return;
        }
        View decorView2 = getWindow().getDecorView();
        kotlin.jvm.internal.j.g(decorView2, "window.decorView");
        decorView2.setSystemUiVisibility(4102);
        WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
        attributes2.flags &= -1025;
        getWindow().setAttributes(attributes2);
        getWindow().clearFlags(512);
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding3 = this.binding;
        if (activityPrivacyMaskZonesBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityPrivacyMaskZonesBinding = activityPrivacyMaskZonesBinding3;
        }
        ViewGroup.LayoutParams layoutParams2 = activityPrivacyMaskZonesBinding.f28878y.getLayoutParams();
        kotlin.jvm.internal.j.f(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics2);
        marginLayoutParams2.topMargin = t.a(this, 8.0f);
        marginLayoutParams2.bottomMargin = t.a(this, 8.0f);
        int iA3 = t.a(this, 56.5f);
        qb0.a.d(f54587q, displayMetrics2.heightPixels + "  " + displayMetrics2.widthPixels);
        marginLayoutParams2.height = displayMetrics2.heightPixels - iA3;
        if (kotlin.jvm.internal.j.c(strA, VideoRatio.WIDTH_HEIGHT_4_3.getValue())) {
            f11 = displayMetrics2.heightPixels - iA3;
            f12 = 0.75f;
        } else {
            f11 = displayMetrics2.heightPixels - iA3;
            f12 = 0.5625f;
        }
        marginLayoutParams2.width = (int) (f11 / f12);
    }

    private final void Fh() {
        int i11 = this.viewCount;
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel = null;
        if (i11 >= 0 && i11 < 4) {
            PrivacyMaskZonesViewModel privacyMaskZonesViewModel2 = this.viewModel;
            if (privacyMaskZonesViewModel2 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                privacyMaskZonesViewModel = privacyMaskZonesViewModel2;
            }
            privacyMaskZonesViewModel.f58899a.set(true);
            return;
        }
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel3 = this.viewModel;
        if (privacyMaskZonesViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            privacyMaskZonesViewModel = privacyMaskZonesViewModel3;
        }
        privacyMaskZonesViewModel.f58899a.set(false);
    }

    private final void Gh(ChangeableAreaView changeableAreaView) {
        ChangeableAreaView changeableAreaView2 = this.selectedAreaView;
        if (changeableAreaView2 != null) {
            kotlin.jvm.internal.j.e(changeableAreaView2);
            changeableAreaView2.i(false);
        }
        this.selectedAreaView = changeableAreaView;
        kotlin.jvm.internal.j.e(changeableAreaView);
        changeableAreaView.i(true);
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
        String str = this.mDeviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        this.viewModel = (PrivacyMaskZonesViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(PrivacyMaskZonesViewModel.class);
    }

    private final void initView() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, com.tplink.kasa_android.R.layout.activity_privacy_mask_zones);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ivity_privacy_mask_zones)");
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding = (ActivityPrivacyMaskZonesBinding) contentView;
        this.binding = activityPrivacyMaskZonesBinding;
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding2 = null;
        if (activityPrivacyMaskZonesBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityPrivacyMaskZonesBinding = null;
        }
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel = this.viewModel;
        if (privacyMaskZonesViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            privacyMaskZonesViewModel = null;
        }
        activityPrivacyMaskZonesBinding.e(privacyMaskZonesViewModel);
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding3 = this.binding;
        if (activityPrivacyMaskZonesBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityPrivacyMaskZonesBinding2 = activityPrivacyMaskZonesBinding3;
        }
        activityPrivacyMaskZonesBinding2.d(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.privacymask.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrivacyMaskZonesActivity.sh(this.f54606a, view);
            }
        });
        oh(wh());
        Eh();
        Ch();
        uh();
        xh();
    }

    private final void jh() {
        int i11 = this.viewCount;
        if (i11 >= 4) {
            Fh();
            return;
        }
        this.viewCount = i11 + 1;
        ChangeableAreaView changeableAreaView = new ChangeableAreaView(this);
        changeableAreaView.setAreaViewListener(this);
        int i12 = this.containerWidth;
        int i13 = this.containerHeight;
        ph(changeableAreaView, new n20.e(2500, (int) ((((double) i12) * 2500.0d) / ((double) i13)), 3750, (10000 - ((int) ((((double) i12) * 2500.0d) / ((double) i13)))) / 2));
        this.areaViews.add(changeableAreaView);
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding = this.binding;
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel = null;
        if (activityPrivacyMaskZonesBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityPrivacyMaskZonesBinding = null;
        }
        activityPrivacyMaskZonesBinding.f28878y.addView(changeableAreaView);
        Gh(changeableAreaView);
        Fh();
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel2 = this.viewModel;
        if (privacyMaskZonesViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            privacyMaskZonesViewModel = privacyMaskZonesViewModel2;
        }
        privacyMaskZonesViewModel.f58900b.set(true);
    }

    private final void kh(ChangeableAreaView changeableAreaView) {
        n20.e eVarMh = mh(changeableAreaView);
        this.areaViews.remove(changeableAreaView);
        this.areaViews.add(changeableAreaView);
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding = this.binding;
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding2 = null;
        if (activityPrivacyMaskZonesBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityPrivacyMaskZonesBinding = null;
        }
        activityPrivacyMaskZonesBinding.f28878y.removeView(changeableAreaView);
        ph(changeableAreaView, eVarMh);
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding3 = this.binding;
        if (activityPrivacyMaskZonesBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityPrivacyMaskZonesBinding2 = activityPrivacyMaskZonesBinding3;
        }
        activityPrivacyMaskZonesBinding2.f28878y.addView(changeableAreaView, this.areaViews.size());
    }

    private final void lh() {
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel = this.viewModel;
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel2 = null;
        if (privacyMaskZonesViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            privacyMaskZonesViewModel = null;
        }
        privacyMaskZonesViewModel.f58899a.set(true);
        for (ChangeableAreaView changeableAreaView : this.areaViews) {
            if (changeableAreaView != null) {
                ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding = this.binding;
                if (activityPrivacyMaskZonesBinding == null) {
                    kotlin.jvm.internal.j.y("binding");
                    activityPrivacyMaskZonesBinding = null;
                }
                activityPrivacyMaskZonesBinding.f28878y.removeView(changeableAreaView);
            }
        }
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel3 = this.viewModel;
        if (privacyMaskZonesViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            privacyMaskZonesViewModel3 = null;
        }
        privacyMaskZonesViewModel3.f58900b.set(false);
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel4 = this.viewModel;
        if (privacyMaskZonesViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            privacyMaskZonesViewModel2 = privacyMaskZonesViewModel4;
        }
        privacyMaskZonesViewModel2.f58901c.set(false);
        this.areaViews.clear();
        this.viewCount = 0;
    }

    private final n20.e mh(ChangeableAreaView areaView) {
        n20.e eVar = new n20.e();
        eVar.g((int) ((((double) (areaView.getLeft() * 10000)) * 1.0d) / ((double) (this.containerWidth - this.TOUCH_THRESHOLD))));
        eVar.h((int) ((((double) (areaView.getTop() * 10000)) * 1.0d) / ((double) (this.containerHeight - this.TOUCH_THRESHOLD))));
        int width = areaView.getWidth();
        int i11 = this.TOUCH_THRESHOLD;
        eVar.f((int) ((((double) ((width - i11) * 10000)) * 1.0d) / ((double) (this.containerWidth - i11))));
        int height = areaView.getHeight();
        int i12 = this.TOUCH_THRESHOLD;
        eVar.e((int) ((((double) ((height - i12) * 10000)) * 1.0d) / ((double) (this.containerHeight - i12))));
        return eVar;
    }

    private final List<n20.e> nh() {
        ArrayList arrayList = new ArrayList();
        for (ChangeableAreaView changeableAreaView : this.areaViews) {
            if (changeableAreaView != null) {
                arrayList.add(mh(changeableAreaView));
            }
        }
        qb0.a.d(f54587q, "stash region size" + arrayList.size());
        return arrayList;
    }

    private final void oh(boolean z11) {
        if (z11) {
            Bh(this, false);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 1024;
            getWindow().setAttributes(attributes);
            return;
        }
        Bh(this, true);
        WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
        attributes2.flags &= -1025;
        getWindow().setAttributes(attributes2);
    }

    private final void onClick(View view) {
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel = null;
        switch (view.getId()) {
            case com.tplink.kasa_android.R.id.add_region /* 2131362025 */:
            case com.tplink.kasa_android.R.id.add_region_lan /* 2131362026 */:
                jh();
                break;
            case com.tplink.kasa_android.R.id.change_orientation /* 2131362958 */:
                PrivacyMaskZonesViewModel privacyMaskZonesViewModel2 = this.viewModel;
                if (privacyMaskZonesViewModel2 == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                } else {
                    privacyMaskZonesViewModel = privacyMaskZonesViewModel2;
                }
                privacyMaskZonesViewModel.I(nh());
                setRequestedOrientation(0);
                break;
            case com.tplink.kasa_android.R.id.change_orientation_lan /* 2131362960 */:
                PrivacyMaskZonesViewModel privacyMaskZonesViewModel3 = this.viewModel;
                if (privacyMaskZonesViewModel3 == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                } else {
                    privacyMaskZonesViewModel = privacyMaskZonesViewModel3;
                }
                privacyMaskZonesViewModel.I(nh());
                setRequestedOrientation(1);
                break;
            case com.tplink.kasa_android.R.id.close_lan /* 2131363118 */:
                onBackPressed();
                break;
            case com.tplink.kasa_android.R.id.delete_region /* 2131363467 */:
            case com.tplink.kasa_android.R.id.delete_region_lan /* 2131363468 */:
                lh();
                break;
            case com.tplink.kasa_android.R.id.done_lan /* 2131363746 */:
                zh();
                break;
            case com.tplink.kasa_android.R.id.ok_btn /* 2131366772 */:
                zh();
                break;
        }
    }

    @SuppressLint({"RtlHardcoded"})
    private final void ph(ChangeableAreaView changeableAreaView, n20.e eVar) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        double d11 = 10000;
        layoutParams.leftMargin = (int) (((((double) eVar.c()) * 1.0d) / d11) * ((double) (this.containerWidth - this.TOUCH_THRESHOLD)));
        layoutParams.topMargin = (int) (((((double) eVar.d()) * 1.0d) / d11) * ((double) (this.containerHeight - this.TOUCH_THRESHOLD)));
        double dB = (((double) eVar.b()) * 1.0d) / d11;
        int i11 = this.containerWidth;
        int i12 = this.TOUCH_THRESHOLD;
        layoutParams.width = (int) ((dB * ((double) (i11 - i12))) + ((double) i12));
        double dA = (((double) eVar.a()) * 1.0d) / d11;
        int i13 = this.containerHeight;
        int i14 = this.TOUCH_THRESHOLD;
        layoutParams.height = (int) ((dA * ((double) (i13 - i14))) + ((double) i14));
        changeableAreaView.setLayoutParams(layoutParams);
    }

    private final void qh() {
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel = this.viewModel;
        if (privacyMaskZonesViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            privacyMaskZonesViewModel = null;
        }
        g80.i.d(privacyMaskZonesViewModel.D(), this, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.privacymask.h
            @Override // h80.b
            public final void a(Object obj) {
                PrivacyMaskZonesActivity.rh(this.f54605a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(PrivacyMaskZonesActivity this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TSnackbar.y(this$0, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(PrivacyMaskZonesActivity this$0, View v11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(v11, "v");
        this$0.onClick(v11);
    }

    private final void th(List<? extends n20.e> list) {
        this.areaViews.clear();
        this.viewCount = list.size();
        Fh();
        qb0.a.d(f54587q, "load region size = " + list.size());
        int size = list.size();
        int i11 = 0;
        while (i11 < size) {
            ChangeableAreaView changeableAreaView = new ChangeableAreaView(this);
            changeableAreaView.setAreaInnerColor(getResources().getColor(com.tplink.kasa_android.R.color.black_60, getTheme()));
            this.areaViews.add(changeableAreaView);
            changeableAreaView.setAreaViewListener(this);
            ph(changeableAreaView, list.get(i11));
            ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding = this.binding;
            PrivacyMaskZonesViewModel privacyMaskZonesViewModel = null;
            if (activityPrivacyMaskZonesBinding == null) {
                kotlin.jvm.internal.j.y("binding");
                activityPrivacyMaskZonesBinding = null;
            }
            int i12 = i11 + 1;
            activityPrivacyMaskZonesBinding.f28878y.addView(changeableAreaView, i12);
            if (i11 == list.size() - 1) {
                Gh(changeableAreaView);
            }
            n20.e eVar = list.get(i11);
            if (eVar.c() == 0 && eVar.d() == 0 && eVar.a() == 10000 && eVar.b() == 10000) {
                PrivacyMaskZonesViewModel privacyMaskZonesViewModel2 = this.viewModel;
                if (privacyMaskZonesViewModel2 == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                } else {
                    privacyMaskZonesViewModel = privacyMaskZonesViewModel2;
                }
                privacyMaskZonesViewModel.f58901c.set(true);
            }
            i11 = i12;
        }
    }

    private final void uh() {
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding = this.binding;
        if (activityPrivacyMaskZonesBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityPrivacyMaskZonesBinding = null;
        }
        activityPrivacyMaskZonesBinding.getRoot().post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.privacymask.g
            @Override // java.lang.Runnable
            public final void run() {
                PrivacyMaskZonesActivity.vh(this.f54604a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(PrivacyMaskZonesActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding = this$0.binding;
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding2 = null;
        if (activityPrivacyMaskZonesBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityPrivacyMaskZonesBinding = null;
        }
        this$0.containerWidth = activityPrivacyMaskZonesBinding.f28878y.getWidth();
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding3 = this$0.binding;
        if (activityPrivacyMaskZonesBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityPrivacyMaskZonesBinding2 = activityPrivacyMaskZonesBinding3;
        }
        this$0.containerHeight = activityPrivacyMaskZonesBinding2.f28878y.getHeight();
        this$0.Ah();
    }

    private final boolean wh() {
        return getResources().getConfiguration().orientation == 2;
    }

    private final void xh() {
        String str = this.mDeviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        o.p(str, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.privacymask.j
            @Override // h80.b
            public final void a(Object obj) {
                PrivacyMaskZonesActivity.yh(this.f54607a, (com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(PrivacyMaskZonesActivity this$0, com.tplink.libtpmediaother.database.model.c cVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (cVar == null || TextUtils.isEmpty(cVar.j())) {
            return;
        }
        com.bumptech.glide.h<Drawable> hVarV = com.bumptech.glide.c.u(this$0.getApplication()).v(vv.d.a(cVar.j()));
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding = this$0.binding;
        if (activityPrivacyMaskZonesBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityPrivacyMaskZonesBinding = null;
        }
        hVarV.I0(activityPrivacyMaskZonesBinding.A);
        this$0.Ah();
    }

    private final void zh() {
        List<n20.e> listNh = nh();
        int size = listNh.size();
        String str = this.mDeviceIdMD5;
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        z.g(str, size > 0, size);
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel2 = this.viewModel;
        if (privacyMaskZonesViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            privacyMaskZonesViewModel = privacyMaskZonesViewModel2;
        }
        privacyMaskZonesViewModel.F(listNh, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.privacymask.PrivacyMaskZonesActivity$onEditDone$1
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.finish();
            }
        });
    }

    @Override // com.tplink.iot.view.ipcamera.widget.ChangeableAreaView.a
    public void H4(ChangeableAreaView view) {
        kotlin.jvm.internal.j.h(view, "view");
        if (this.selectedAreaView != view) {
            kh(view);
        }
        Gh(view);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.ChangeableAreaView.a
    public void Zc(ChangeableAreaView changeableAreaView) {
        this.areaViews.remove(changeableAreaView);
        ActivityPrivacyMaskZonesBinding activityPrivacyMaskZonesBinding = this.binding;
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel = null;
        if (activityPrivacyMaskZonesBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityPrivacyMaskZonesBinding = null;
        }
        activityPrivacyMaskZonesBinding.f28878y.removeView(changeableAreaView);
        if (!this.areaViews.isEmpty()) {
            ChangeableAreaView changeableAreaView2 = (ChangeableAreaView) CollectionsKt___CollectionsKt.V(this.areaViews);
            this.selectedAreaView = changeableAreaView2;
            kotlin.jvm.internal.j.e(changeableAreaView2);
            changeableAreaView2.i(true);
        }
        this.viewCount--;
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel2 = this.viewModel;
        if (privacyMaskZonesViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            privacyMaskZonesViewModel2 = null;
        }
        privacyMaskZonesViewModel2.f58899a.set(true);
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel3 = this.viewModel;
        if (privacyMaskZonesViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            privacyMaskZonesViewModel3 = null;
        }
        privacyMaskZonesViewModel3.f58900b.set(this.viewCount != 0);
        if (changeableAreaView != null) {
            n20.e eVarMh = mh(changeableAreaView);
            if (eVarMh.c() == 0 && eVarMh.d() == 0 && eVarMh.a() == 10000 && eVarMh.b() == 10000) {
                PrivacyMaskZonesViewModel privacyMaskZonesViewModel4 = this.viewModel;
                if (privacyMaskZonesViewModel4 == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                } else {
                    privacyMaskZonesViewModel = privacyMaskZonesViewModel4;
                }
                privacyMaskZonesViewModel.f58901c.set(false);
            }
        }
    }

    @Override // com.tplink.iot.view.ipcamera.widget.ChangeableAreaView.a
    public void ce(ChangeableAreaView changeableAreaView) {
        PrivacyMaskZonesViewModel privacyMaskZonesViewModel = this.viewModel;
        if (privacyMaskZonesViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            privacyMaskZonesViewModel = null;
        }
        privacyMaskZonesViewModel.v(nh());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (wh()) {
            setRequestedOrientation(1);
        } else {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.j.h(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        List<n20.e> listNh = nh();
        setContentView(com.tplink.kasa_android.R.layout.activity_motion_region_setting);
        uh();
        oh(wh());
        lh();
        th(listNh);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        qh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == com.tplink.kasa_android.R.id.action_edit_done) {
            zh();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        Fh();
    }
}
