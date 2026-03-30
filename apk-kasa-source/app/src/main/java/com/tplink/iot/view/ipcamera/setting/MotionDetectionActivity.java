package com.tplink.iot.view.ipcamera.setting;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.databinding.ActivityMotionDetectionBinding;
import com.tplink.iot.view.ipcamera.play.VideoPlayActivity;
import com.tplink.iot.view.ipcamera.widget.ChangeableAreaView;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.MotionDetectionViewModel;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameraapi.repo.LiveVideoRepository;
import com.tplink.libtapocameranetwork.model.VideoRatio;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MotionDetectionActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001!B\u0007¢\u0006\u0004\bB\u0010<J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0003J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0018\u0010\f\u001a\u00020\u00032\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002J\u0012\u0010\u001b\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001c\u001a\u00020\u0003H\u0014J\u0012\u0010\u001f\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u00100\u001a\u0012\u0012\u0004\u0012\u00020\r0,j\b\u0012\u0004\u0012\u00020\r`-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010=\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b:\u00102\u0012\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006D"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/MotionDetectionActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initView", "initData", "Bh", "Kh", "Rh", "", "Ln20/e;", "regions", "zh", "Lcom/tplink/iot/view/ipcamera/widget/ChangeableAreaView;", "areaView", AuthenticationConstants.FACET_REGION, "yh", "Nh", "xh", "Ph", "wh", "", "position", "allSteps", "Oh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onRestart", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/viewmodel/ipcamera/setting/MotionDetectionViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/MotionDetectionViewModel;", "viewModel", "", "b", "Ljava/lang/String;", "deviceIdMD5", "", "c", "Z", "hasPreview", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "areaViews", "e", "I", "containerWidth", "f", "containerHeight", "Lcom/tplink/libtapocameranetwork/model/VideoRatio;", "g", "Lcom/tplink/libtapocameranetwork/model/VideoRatio;", "videoRatio", "i", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "Lcom/tplink/iot/databinding/ActivityMotionDetectionBinding;", "k", "Lcom/tplink/iot/databinding/ActivityMotionDetectionBinding;", "binding", "<init>", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MotionDetectionActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private MotionDetectionViewModel viewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean hasPreview;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int containerWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int containerHeight;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ActivityMotionDetectionBinding binding;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f53492o = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<ChangeableAreaView> areaViews = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private VideoRatio videoRatio = VideoRatio.WIDTH_HEIGHT_16_9;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.MotionDetectionActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MotionDetectionActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/MotionDetectionActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) MotionDetectionActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("detection_home_mode", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MotionDetectionActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/setting/MotionDetectionActivity$b", "Lcom/tplink/iot/widget/SmoothSeekbar$b;", "", "visibleProgress", "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SmoothSeekbar.b {
        b() {
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void a(int i11) {
            MotionDetectionActivity.this.Oh(i11, 10);
            ActivityMotionDetectionBinding activityMotionDetectionBinding = MotionDetectionActivity.this.binding;
            if (activityMotionDetectionBinding == null) {
                kotlin.jvm.internal.j.y("binding");
                activityMotionDetectionBinding = null;
            }
            TextView textView = activityMotionDetectionBinding.I;
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            textView.setText(str);
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        @SuppressLint({"CheckResult"})
        public void b(int i11) {
            MotionDetectionViewModel motionDetectionViewModel = MotionDetectionActivity.this.viewModel;
            if (motionDetectionViewModel == null) {
                kotlin.jvm.internal.j.y("viewModel");
                motionDetectionViewModel = null;
            }
            motionDetectionViewModel.p0((i11 * 100) / 10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(MotionDetectionActivity this$0, SeekBar seekBar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        MotionDetectionViewModel motionDetectionViewModel = this$0.viewModel;
        if (motionDetectionViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            motionDetectionViewModel = null;
        }
        motionDetectionViewModel.o0(seekBar.getProgress());
    }

    private final void Bh() {
        MotionDetectionViewModel motionDetectionViewModel = this.viewModel;
        MotionDetectionViewModel motionDetectionViewModel2 = null;
        if (motionDetectionViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            motionDetectionViewModel = null;
        }
        MutableLiveData<Integer> mutableLiveData = motionDetectionViewModel.f60134e;
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.MotionDetectionActivity$initObserver$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                if (num != null) {
                    ActivityMotionDetectionBinding activityMotionDetectionBinding = this.this$0.binding;
                    ActivityMotionDetectionBinding activityMotionDetectionBinding2 = null;
                    if (activityMotionDetectionBinding == null) {
                        kotlin.jvm.internal.j.y("binding");
                        activityMotionDetectionBinding = null;
                    }
                    activityMotionDetectionBinding.f28340q.setVisibleProgress((num.intValue() * 10) / 100);
                    this.this$0.Oh((num.intValue() * 10) / 100, 10);
                    ActivityMotionDetectionBinding activityMotionDetectionBinding3 = this.this$0.binding;
                    if (activityMotionDetectionBinding3 == null) {
                        kotlin.jvm.internal.j.y("binding");
                    } else {
                        activityMotionDetectionBinding2 = activityMotionDetectionBinding3;
                    }
                    TextView textView = activityMotionDetectionBinding2.I;
                    kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                    String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf((num.intValue() * 10) / 100)}, 1));
                    kotlin.jvm.internal.j.g(str, "format(format, *args)");
                    textView.setText(str);
                }
            }
        };
        mutableLiveData.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.f7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MotionDetectionActivity.Ch(lVar, obj);
            }
        });
        MotionDetectionViewModel motionDetectionViewModel3 = this.viewModel;
        if (motionDetectionViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            motionDetectionViewModel3 = null;
        }
        motionDetectionViewModel3.f60130a.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.j7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MotionDetectionActivity.Dh(this.f54432a, (Boolean) obj);
            }
        });
        MotionDetectionViewModel motionDetectionViewModel4 = this.viewModel;
        if (motionDetectionViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            motionDetectionViewModel4 = null;
        }
        MutableLiveData<Boolean> mutableLiveData2 = motionDetectionViewModel4.f60131b;
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.MotionDetectionActivity$initObserver$3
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
                    MotionDetectionActivity motionDetectionActivity = this.this$0;
                    String str = motionDetectionActivity.deviceIdMD5;
                    if (str == null) {
                        kotlin.jvm.internal.j.y("deviceIdMD5");
                        str = null;
                    }
                    com.tplink.iot.Utils.iot.d.j(motionDetectionActivity, str);
                }
            }
        };
        mutableLiveData2.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.k7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MotionDetectionActivity.Eh(lVar2, obj);
            }
        });
        MotionDetectionViewModel motionDetectionViewModel5 = this.viewModel;
        if (motionDetectionViewModel5 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            motionDetectionViewModel5 = null;
        }
        motionDetectionViewModel5.f60135f.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.l7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MotionDetectionActivity.Fh(this.f54458a, (Boolean) obj);
            }
        });
        MotionDetectionViewModel motionDetectionViewModel6 = this.viewModel;
        if (motionDetectionViewModel6 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            motionDetectionViewModel6 = null;
        }
        motionDetectionViewModel6.f60136g.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.m7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MotionDetectionActivity.Gh(this.f54473a, (Boolean) obj);
            }
        });
        MotionDetectionViewModel motionDetectionViewModel7 = this.viewModel;
        if (motionDetectionViewModel7 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            motionDetectionViewModel2 = motionDetectionViewModel7;
        }
        motionDetectionViewModel2.f60137i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.n7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MotionDetectionActivity.Hh(this.f54486a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(MotionDetectionActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CheckBox checkBox = (CheckBox) this$0._$_findCachedViewById(oo.a.video_motion_switch);
        kotlin.jvm.internal.j.g(it, "it");
        checkBox.setChecked(it.booleanValue());
        ((ConstraintLayout) this$0._$_findCachedViewById(oo.a.layout_motion_content)).setVisibility(it.booleanValue() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(MotionDetectionActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(this$0);
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(MotionDetectionActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            TSnackbar.y(this$0, this$0.getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(MotionDetectionActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            this$0.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(MotionDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(MotionDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        MotionDetectionViewModel motionDetectionViewModel = this$0.viewModel;
        if (motionDetectionViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            motionDetectionViewModel = null;
        }
        motionDetectionViewModel.m0(((CheckBox) this$0._$_findCachedViewById(oo.a.video_motion_switch)).isChecked());
    }

    private final void Kh() {
        String str = this.deviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        z70.o.p(str, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.h7
            @Override // h80.b
            public final void a(Object obj) {
                MotionDetectionActivity.Lh(this.f54359a, (com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(MotionDetectionActivity this$0, com.tplink.libtpmediaother.database.model.c cVar) {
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
        this$0.Rh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(MotionDetectionActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Kh();
    }

    private final void Nh() {
        for (ChangeableAreaView changeableAreaView : this.areaViews) {
            if (changeableAreaView != null) {
                ((FrameLayout) _$_findCachedViewById(oo.a.setting_area_container)).removeView(changeableAreaView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Oh(int i11, int i12) {
        ActivityMotionDetectionBinding activityMotionDetectionBinding = this.binding;
        ActivityMotionDetectionBinding activityMotionDetectionBinding2 = null;
        if (activityMotionDetectionBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityMotionDetectionBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = activityMotionDetectionBinding.I.getLayoutParams();
        kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        layoutParams2.setMarginStart(com.tplink.iot.Utils.j.a(this, 20.0f) + (((displayMetrics.widthPixels - com.tplink.iot.Utils.j.a(this, 48.0f)) * (i11 - 1)) / (i12 - 1)));
        ActivityMotionDetectionBinding activityMotionDetectionBinding3 = this.binding;
        if (activityMotionDetectionBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityMotionDetectionBinding2 = activityMotionDetectionBinding3;
        }
        activityMotionDetectionBinding2.I.setLayoutParams(layoutParams2);
    }

    private final void Ph() {
        new UniversalDialog.a().r(getString(R.string.no_preview_image_alert)).t(getString(R.string.action_no)).v(getString(R.string.go_to_live_action)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.r7
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                MotionDetectionActivity.Qh(this.f54631a);
            }
        }).m().show(getSupportFragmentManager(), "SETTING");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(MotionDetectionActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.wh();
    }

    private final void Rh() {
        MotionDetectionViewModel motionDetectionViewModel = this.viewModel;
        if (motionDetectionViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            motionDetectionViewModel = null;
        }
        motionDetectionViewModel.f60132c.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.i7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MotionDetectionActivity.Sh(this.f54418a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(MotionDetectionActivity this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (list == null || !this$0.hasPreview) {
            return;
        }
        this$0.Nh();
        this$0.zh(list);
    }

    @SuppressLint({"CheckResult"})
    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        VideoRatio videoRatioR = ((LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(stringExtra, LiveVideoRepository.class)).R();
        kotlin.jvm.internal.j.g(videoRatioR, "liveVideoRepository.videoRatio");
        this.videoRatio = videoRatioR;
        xh();
        this.homeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.deviceIdMD5;
        MotionDetectionViewModel motionDetectionViewModel = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        this.viewModel = (MotionDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(MotionDetectionViewModel.class);
        ActivityMotionDetectionBinding activityMotionDetectionBinding = this.binding;
        if (activityMotionDetectionBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityMotionDetectionBinding = null;
        }
        MotionDetectionViewModel motionDetectionViewModel2 = this.viewModel;
        if (motionDetectionViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            motionDetectionViewModel2 = null;
        }
        activityMotionDetectionBinding.e(motionDetectionViewModel2);
        ActivityMotionDetectionBinding activityMotionDetectionBinding2 = this.binding;
        if (activityMotionDetectionBinding2 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityMotionDetectionBinding2 = null;
        }
        activityMotionDetectionBinding2.d(new SeekBarBindingAdapter.OnStopTrackingTouch() { // from class: com.tplink.iot.view.ipcamera.setting.q7
            @Override // androidx.databinding.adapters.SeekBarBindingAdapter.OnStopTrackingTouch
            public final void onStopTrackingTouch(SeekBar seekBar) {
                MotionDetectionActivity.Ah(this.f54617a, seekBar);
            }
        });
        ActivityMotionDetectionBinding activityMotionDetectionBinding3 = this.binding;
        if (activityMotionDetectionBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityMotionDetectionBinding3 = null;
        }
        activityMotionDetectionBinding3.f28340q.setAllGears(10);
        MotionDetectionViewModel motionDetectionViewModel3 = this.viewModel;
        if (motionDetectionViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            motionDetectionViewModel = motionDetectionViewModel3;
        }
        motionDetectionViewModel.K(this.homeAwayStatus);
        Kh();
    }

    private final void initView() {
        int i11 = oo.a.mtb;
        setSupportActionBar((Toolbar) _$_findCachedViewById(i11));
        ((Toolbar) _$_findCachedViewById(i11)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.o7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MotionDetectionActivity.Ih(this.f54500a, view);
            }
        });
        ((CheckBox) _$_findCachedViewById(oo.a.video_motion_switch)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.p7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MotionDetectionActivity.Jh(this.f54514a, view);
            }
        });
        ((LinearLayout) _$_findCachedViewById(oo.a.ll_region_edit)).setOnClickListener(this);
        ((ImageView) _$_findCachedViewById(oo.a.setting_cover_iv)).setOnClickListener(this);
        ((TextView) _$_findCachedViewById(oo.a.sensitivity_low_btn)).setOnClickListener(this);
        ((TextView) _$_findCachedViewById(oo.a.sensitivity_normal_btn)).setOnClickListener(this);
        ((TextView) _$_findCachedViewById(oo.a.sensitivity_high_btn)).setOnClickListener(this);
        ActivityMotionDetectionBinding activityMotionDetectionBinding = this.binding;
        if (activityMotionDetectionBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityMotionDetectionBinding = null;
        }
        activityMotionDetectionBinding.f28340q.setVisibleProgressListener(new b());
    }

    private final void wh() {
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

    private final void xh() {
        int i11 = oo.a.setting_area_container;
        ViewGroup.LayoutParams layoutParams = ((FrameLayout) _$_findCachedViewById(i11)).getLayoutParams();
        kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        int i12 = a30.d.c(this)[0];
        this.containerWidth = i12;
        int iA = this.videoRatio == VideoRatio.WIDTH_HEIGHT_4_3 ? ag0.c.a((((double) i12) * 3.0d) / ((double) 4)) : ag0.c.a((((double) i12) * 9.0d) / ((double) 16));
        this.containerHeight = iA;
        layoutParams2.width = this.containerWidth;
        layoutParams2.height = iA;
        ((FrameLayout) _$_findCachedViewById(i11)).setLayoutParams(layoutParams2);
    }

    private final void yh(ChangeableAreaView changeableAreaView, n20.e eVar) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        double d11 = 10000;
        layoutParams.leftMargin = ag0.c.a(((((double) eVar.c()) * 1.0d) / d11) * ((double) this.containerWidth));
        layoutParams.topMargin = ag0.c.a(((((double) eVar.d()) * 1.0d) / d11) * ((double) this.containerHeight));
        layoutParams.width = ag0.c.a(((((double) eVar.b()) * 1.0d) / d11) * ((double) this.containerWidth));
        layoutParams.height = ag0.c.a(((((double) eVar.a()) * 1.0d) / d11) * ((double) this.containerHeight));
        changeableAreaView.setLayoutParams(layoutParams);
    }

    private final void zh(List<? extends n20.e> list) {
        if (list == null) {
            return;
        }
        this.areaViews.clear();
        int size = list.size();
        int i11 = 0;
        while (i11 < size) {
            ChangeableAreaView changeableAreaView = new ChangeableAreaView(this);
            yh(changeableAreaView, list.get(i11));
            changeableAreaView.i(false);
            changeableAreaView.setCanBeEdit(false);
            this.areaViews.add(changeableAreaView);
            i11++;
            ((FrameLayout) _$_findCachedViewById(oo.a.setting_area_container)).addView(changeableAreaView, i11);
        }
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53492o;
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
    public void onClick(View view) {
        MotionDetectionViewModel motionDetectionViewModel = null;
        String str = null;
        MotionDetectionViewModel motionDetectionViewModel2 = null;
        MotionDetectionViewModel motionDetectionViewModel3 = null;
        if (kotlin.jvm.internal.j.c(view, (ImageView) _$_findCachedViewById(oo.a.setting_cover_iv)) ? true : kotlin.jvm.internal.j.c(view, (LinearLayout) _$_findCachedViewById(oo.a.ll_region_edit))) {
            if (!this.hasPreview) {
                Ph();
                return;
            }
            String str2 = this.deviceIdMD5;
            if (str2 == null) {
                kotlin.jvm.internal.j.y("deviceIdMD5");
            } else {
                str = str2;
            }
            MotionRegionSettingActivity.Jh(this, str, this.homeAwayStatus);
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (TextView) _$_findCachedViewById(oo.a.sensitivity_low_btn))) {
            MotionDetectionViewModel motionDetectionViewModel4 = this.viewModel;
            if (motionDetectionViewModel4 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                motionDetectionViewModel2 = motionDetectionViewModel4;
            }
            motionDetectionViewModel2.o0(0);
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (TextView) _$_findCachedViewById(oo.a.sensitivity_normal_btn))) {
            MotionDetectionViewModel motionDetectionViewModel5 = this.viewModel;
            if (motionDetectionViewModel5 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                motionDetectionViewModel3 = motionDetectionViewModel5;
            }
            motionDetectionViewModel3.o0(30);
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (TextView) _$_findCachedViewById(oo.a.sensitivity_high_btn))) {
            MotionDetectionViewModel motionDetectionViewModel6 = this.viewModel;
            if (motionDetectionViewModel6 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                motionDetectionViewModel = motionDetectionViewModel6;
            }
            motionDetectionViewModel.o0(60);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_motion_detection);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ctivity_motion_detection)");
        this.binding = (ActivityMotionDetectionBinding) contentView;
        initView();
        initData();
        Bh();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        if (!this.hasPreview) {
            this.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.g7
                @Override // java.lang.Runnable
                public final void run() {
                    MotionDetectionActivity.Mh(this.f54346a);
                }
            }, 1500L);
        }
        MotionDetectionViewModel motionDetectionViewModel = null;
        if (this.homeAwayStatus == 3) {
            MotionDetectionViewModel motionDetectionViewModel2 = this.viewModel;
            if (motionDetectionViewModel2 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                motionDetectionViewModel = motionDetectionViewModel2;
            }
            motionDetectionViewModel.c0();
            return;
        }
        MotionDetectionViewModel motionDetectionViewModel3 = this.viewModel;
        if (motionDetectionViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            motionDetectionViewModel = motionDetectionViewModel3;
        }
        motionDetectionViewModel.d0();
    }
}
