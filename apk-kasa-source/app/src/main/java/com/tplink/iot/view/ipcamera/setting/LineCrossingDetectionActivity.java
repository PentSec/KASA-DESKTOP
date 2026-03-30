package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.view.ipcamera.play.VideoPlayActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.LineCrossingViewModel;
import com.tplink.iot.widget.FlexibleLine;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionRegion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LineCrossingDetectionActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 52\u00020\u00012\u00020\u0002:\u0001\u0019B\u0007¢\u0006\u0004\b4\u00102J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0018\u0010\f\u001a\u00020\u00032\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0014\u001a\u00020\u0003H\u0014J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010)\u001a\u0012\u0012\u0004\u0012\u00020%0$j\b\u0012\u0004\u0012\u00020%`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u001c\u00103\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b0\u0010,\u0012\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/LineCrossingDetectionActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initView", "initData", "th", "Ah", "Gh", "", "Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionRegion;", "lines", "sh", "Dh", "rh", "Eh", "qh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onRestart", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/viewmodel/ipcamera/setting/LineCrossingViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/LineCrossingViewModel;", "viewModel", "", "b", "Ljava/lang/String;", "deviceIdMD5", "", "c", "Z", "hasPreview", "Ljava/util/ArrayList;", "Lcom/tplink/iot/widget/FlexibleLine;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "lineViews", "", "e", "I", "containerWidth", "f", "containerHeight", "g", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "<init>", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LineCrossingDetectionActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private LineCrossingViewModel viewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean hasPreview;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int containerWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int containerHeight;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f53431i = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<FlexibleLine> lineViews = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.LineCrossingDetectionActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LineCrossingDetectionActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/LineCrossingDetectionActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) LineCrossingDetectionActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("detection_home_mode", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void Ah() {
        String str = this.deviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        z70.o.p(str, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.h6
            @Override // h80.b
            public final void a(Object obj) {
                LineCrossingDetectionActivity.Bh(this.f54358a, (com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(LineCrossingDetectionActivity this$0, com.tplink.libtpmediaother.database.model.c cVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (cVar == null || TextUtils.isEmpty(cVar.j())) {
            this$0.hasPreview = false;
            ((TextView) this$0._$_findCachedViewById(oo.a.no_preview_note)).setVisibility(0);
            return;
        }
        this$0.hasPreview = true;
        String strA = vv.d.a(cVar.j());
        ((TextView) this$0._$_findCachedViewById(oo.a.no_preview_note)).setVisibility(4);
        com.bumptech.glide.c.u(this$0.getApplication()).v(strA).I0((ImageView) this$0._$_findCachedViewById(oo.a.setting_cover_iv));
        this$0.Gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(LineCrossingDetectionActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ah();
    }

    private final void Dh() {
        Iterator<FlexibleLine> it = this.lineViews.iterator();
        while (it.hasNext()) {
            ((FrameLayout) _$_findCachedViewById(oo.a.setting_area_container)).removeView(it.next());
        }
    }

    private final void Eh() {
        new UniversalDialog.a().r(getString(R.string.no_preview_image_alert)).t(getString(R.string.action_no)).v(getString(R.string.go_to_live_action)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.k6
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                LineCrossingDetectionActivity.Fh(this.f54444a);
            }
        }).m().show(getSupportFragmentManager(), "SETTING");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(LineCrossingDetectionActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.qh();
    }

    private final void Gh() {
        LineCrossingViewModel lineCrossingViewModel = this.viewModel;
        if (lineCrossingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            lineCrossingViewModel = null;
        }
        lineCrossingViewModel.L().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.p6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LineCrossingDetectionActivity.Hh(this.f54513a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(LineCrossingDetectionActivity this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (list == null || !this$0.hasPreview) {
            return;
        }
        this$0.Dh();
        this$0.sh(list);
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        this.homeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.deviceIdMD5;
        LineCrossingViewModel lineCrossingViewModel = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        LineCrossingViewModel lineCrossingViewModel2 = (LineCrossingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(LineCrossingViewModel.class);
        this.viewModel = lineCrossingViewModel2;
        if (lineCrossingViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            lineCrossingViewModel = lineCrossingViewModel2;
        }
        lineCrossingViewModel.M(this.homeAwayStatus);
        Ah();
    }

    private final void initView() {
        setContentView(R.layout.activity_line_crossing_detection);
        int i11 = oo.a.mtb;
        setSupportActionBar((Toolbar) _$_findCachedViewById(i11));
        rh();
        ((Toolbar) _$_findCachedViewById(i11)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.i6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LineCrossingDetectionActivity.yh(this.f54417a, view);
            }
        });
        ((CheckBox) _$_findCachedViewById(oo.a.line_crossing_switch)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.j6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LineCrossingDetectionActivity.zh(this.f54431a, view);
            }
        });
        ((LinearLayout) _$_findCachedViewById(oo.a.ll_region_edit)).setOnClickListener(this);
        ((ImageView) _$_findCachedViewById(oo.a.setting_cover_iv)).setOnClickListener(this);
        ((LinearLayout) _$_findCachedViewById(oo.a.ll_schedule)).setOnClickListener(this);
    }

    private final void qh() {
        Intent intent = new Intent();
        intent.setClass(this, VideoPlayActivity.class);
        String str = this.deviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        intent.putExtra("device_id_md5", str);
        intent.putExtra("capture_flag", true);
        startActivity(intent);
    }

    private final void rh() {
        int i11 = oo.a.setting_area_container;
        ViewGroup.LayoutParams layoutParams = ((FrameLayout) _$_findCachedViewById(i11)).getLayoutParams();
        kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        int i12 = a30.d.c(this)[0];
        this.containerWidth = i12;
        int iA = ag0.c.a((((double) i12) * 9.0d) / ((double) 16));
        this.containerHeight = iA;
        layoutParams2.width = this.containerWidth;
        layoutParams2.height = iA;
        ((FrameLayout) _$_findCachedViewById(i11)).setLayoutParams(layoutParams2);
    }

    private final void sh(List<LineCrossingDetectionRegion> list) {
        int i11;
        if (list == null) {
            return;
        }
        this.lineViews.clear();
        int size = list.size();
        int i12 = 0;
        while (i12 < size) {
            LineCrossingDetectionRegion lineCrossingDetectionRegion = list.get(i12);
            FlexibleLine flexibleLine = new FlexibleLine(this);
            flexibleLine.setPositionFromDevice(Integer.parseInt(lineCrossingDetectionRegion.getPoint1X()), Integer.parseInt(lineCrossingDetectionRegion.getPoint1Y()), Integer.parseInt(lineCrossingDetectionRegion.getPoint2X()), Integer.parseInt(lineCrossingDetectionRegion.getPoint2Y()), this.containerWidth, this.containerHeight);
            flexibleLine.setEditable(false);
            String direction = lineCrossingDetectionRegion.getDirection();
            int iHashCode = direction.hashCode();
            if (iHashCode != 2051398) {
                if (iHashCode != 2081188) {
                    if (iHashCode == 3029889 && direction.equals("both")) {
                        i11 = 2;
                    }
                } else if (direction.equals("BtoA")) {
                    i11 = 1;
                }
                flexibleLine.setArrowDirection(i11);
                this.lineViews.add(flexibleLine);
                i12++;
                ((FrameLayout) _$_findCachedViewById(oo.a.setting_area_container)).addView(flexibleLine, i12);
            } else {
                direction.equals("AtoB");
            }
            i11 = 0;
            flexibleLine.setArrowDirection(i11);
            this.lineViews.add(flexibleLine);
            i12++;
            ((FrameLayout) _$_findCachedViewById(oo.a.setting_area_container)).addView(flexibleLine, i12);
        }
    }

    private final void th() {
        LineCrossingViewModel lineCrossingViewModel = this.viewModel;
        LineCrossingViewModel lineCrossingViewModel2 = null;
        if (lineCrossingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            lineCrossingViewModel = null;
        }
        lineCrossingViewModel.J().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.l6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LineCrossingDetectionActivity.uh(this.f54457a, (Boolean) obj);
            }
        });
        LineCrossingViewModel lineCrossingViewModel3 = this.viewModel;
        if (lineCrossingViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            lineCrossingViewModel3 = null;
        }
        lineCrossingViewModel3.K().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.m6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LineCrossingDetectionActivity.vh(this.f54472a, (Boolean) obj);
            }
        });
        LineCrossingViewModel lineCrossingViewModel4 = this.viewModel;
        if (lineCrossingViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            lineCrossingViewModel4 = null;
        }
        lineCrossingViewModel4.H().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.n6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LineCrossingDetectionActivity.wh(this.f54485a, (Boolean) obj);
            }
        });
        LineCrossingViewModel lineCrossingViewModel5 = this.viewModel;
        if (lineCrossingViewModel5 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            lineCrossingViewModel2 = lineCrossingViewModel5;
        }
        MutableLiveData<Boolean> mutableLiveData = lineCrossingViewModel2.f60113f;
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.LineCrossingDetectionActivity$initObserver$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue() && this.this$0.homeAwayStatus == 3) {
                    LineCrossingDetectionActivity lineCrossingDetectionActivity = this.this$0;
                    String str = lineCrossingDetectionActivity.deviceIdMD5;
                    if (str == null) {
                        kotlin.jvm.internal.j.y("deviceIdMD5");
                        str = null;
                    }
                    com.tplink.iot.Utils.iot.d.j(lineCrossingDetectionActivity, str);
                }
            }
        };
        mutableLiveData.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.o6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LineCrossingDetectionActivity.xh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(LineCrossingDetectionActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CheckBox checkBox = (CheckBox) this$0._$_findCachedViewById(oo.a.line_crossing_switch);
        kotlin.jvm.internal.j.g(it, "it");
        checkBox.setChecked(it.booleanValue());
        ((LinearLayout) this$0._$_findCachedViewById(oo.a.ll_line_crossing_content)).setVisibility(it.booleanValue() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(LineCrossingDetectionActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(this$0);
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(LineCrossingDetectionActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            TSnackbar.y(this$0, this$0.getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(LineCrossingDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(LineCrossingDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        LineCrossingViewModel lineCrossingViewModel = this$0.viewModel;
        if (lineCrossingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            lineCrossingViewModel = null;
        }
        lineCrossingViewModel.h0(((CheckBox) this$0._$_findCachedViewById(oo.a.line_crossing_switch)).isChecked());
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53431i;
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

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        String str = null;
        if (!(kotlin.jvm.internal.j.c(v11, (ImageView) _$_findCachedViewById(oo.a.setting_cover_iv)) ? true : kotlin.jvm.internal.j.c(v11, (LinearLayout) _$_findCachedViewById(oo.a.ll_region_edit)))) {
            if (kotlin.jvm.internal.j.c(v11, (LinearLayout) _$_findCachedViewById(oo.a.ll_schedule))) {
                String str2 = this.deviceIdMD5;
                if (str2 == null) {
                    kotlin.jvm.internal.j.y("deviceIdMD5");
                } else {
                    str = str2;
                }
                LineCrossingScheduleSettingActivity.mh(this, str, this.homeAwayStatus);
                return;
            }
            return;
        }
        if (!this.hasPreview) {
            Eh();
            return;
        }
        String str3 = this.deviceIdMD5;
        if (str3 == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
        } else {
            str = str3;
        }
        LineCrossingRegionSettingActivity.Hh(this, str, this.homeAwayStatus);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initData();
        th();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        if (!this.hasPreview) {
            this.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.g6
                @Override // java.lang.Runnable
                public final void run() {
                    LineCrossingDetectionActivity.Ch(this.f54345a);
                }
            }, 1500L);
        }
        LineCrossingViewModel lineCrossingViewModel = null;
        if (this.homeAwayStatus == 3) {
            LineCrossingViewModel lineCrossingViewModel2 = this.viewModel;
            if (lineCrossingViewModel2 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                lineCrossingViewModel = lineCrossingViewModel2;
            }
            lineCrossingViewModel.d0();
            return;
        }
        LineCrossingViewModel lineCrossingViewModel3 = this.viewModel;
        if (lineCrossingViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            lineCrossingViewModel = lineCrossingViewModel3;
        }
        lineCrossingViewModel.c0();
    }
}
