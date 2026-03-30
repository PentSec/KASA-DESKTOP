package com.tplink.iot.view.ipcamera.setting.floodlight;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.play.playback.PlayBackEventType;
import com.tplink.iot.view.ipcamera.setting.detection.DetectionSettingActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoTriggerViewModel;
import com.tplink.iot.widget.BrightnessWhiteSeekBar;
import com.tplink.iot.widget.FloodLightDetectionRangeView;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.Switch;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloodLightAutoTriggerSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001!B\u0007¢\u0006\u0004\b/\u00100J\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J.\u0010\u0011\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\tH\u0016J\b\u0010\u0016\u001a\u00020\tH\u0016J\b\u0010\u0017\u001a\u00020\tH\u0016J\u0012\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\"\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010*\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010%R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00062"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/floodlight/FloodLightAutoTriggerSettingActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityFlAutoTriggerSettingBinding;", "Landroid/view/View$OnClickListener;", "Landroid/widget/ImageView;", "iconsImageView", "", "", "triggerIconIds", "Lpf0/j;", "th", "", "it", "Ljava/util/HashSet;", "Lcom/tplink/iot/widget/FloodLightDetectionRangeView$PirArea;", "Lkotlin/collections/HashSet;", "pirAreaSet", "sh", "getLayoutId", "initData", "initView", "setupDataBinding", "subscribeToViewModel", "loadData", "Landroid/view/View;", "v", "onClick", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightAutoTriggerViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightAutoTriggerViewModel;", "mFlAutoTriggerViewModel", "b", "I", "LEFT_AREA", "c", "FRONT_AREA", "d", "RIGHT_AREA", "Lg80/k;", "e", "Lg80/k;", "mPHelper", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightAutoTriggerSettingActivity extends IoTMVVMBaseActivity<ActivityFlAutoTriggerSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private FloodLightAutoTriggerViewModel mFlAutoTriggerViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int LEFT_AREA;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private g80.k mPHelper;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f54261f = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int FRONT_AREA = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int RIGHT_AREA = 2;

    /* JADX INFO: compiled from: FloodLightAutoTriggerSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/ipcamera/setting/floodlight/FloodLightAutoTriggerSettingActivity$c", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "Lpf0/j;", "onTabSelected", "onTabUnselected", "onTabReselected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TabLayout.OnTabSelectedListener {
        c() {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
            kotlin.jvm.internal.j.h(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            kotlin.jvm.internal.j.h(tab, "tab");
            if (tab.getPosition() == 0) {
                FloodLightAutoTriggerSettingActivity.lh(FloodLightAutoTriggerSettingActivity.this).f26797r.setVisibility(0);
                FloodLightAutoTriggerSettingActivity.lh(FloodLightAutoTriggerSettingActivity.this).f26784a.setVisibility(8);
            } else {
                FloodLightAutoTriggerSettingActivity.lh(FloodLightAutoTriggerSettingActivity.this).f26797r.setVisibility(8);
                FloodLightAutoTriggerSettingActivity.lh(FloodLightAutoTriggerSettingActivity.this).f26784a.setVisibility(0);
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
            kotlin.jvm.internal.j.h(tab, "tab");
        }
    }

    public static final /* synthetic */ ActivityFlAutoTriggerSettingBinding lh(FloodLightAutoTriggerSettingActivity floodLightAutoTriggerSettingActivity) {
        return floodLightAutoTriggerSettingActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(FloodLightAutoTriggerSettingActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMBinding().f26786c.setYellowArcIsVisibility(z11);
        if (z12) {
            FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel = this$0.mFlAutoTriggerViewModel;
            if (floodLightAutoTriggerViewModel == null) {
                kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
                floodLightAutoTriggerViewModel = null;
            }
            floodLightAutoTriggerViewModel.X((z11 ? Switch.ON : Switch.OFF).getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(FloodLightAutoTriggerSettingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        DetectionSettingActivity.th(this$0, this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sh(List<String> list, HashSet<FloodLightDetectionRangeView.PirArea> hashSet) {
        if (list.size() == 3) {
            String str = list.get(0);
            Switch r22 = Switch.ON;
            if (kotlin.jvm.internal.j.c(str, r22.getValue())) {
                getMBinding().f26789f.setVisibility(0);
                getMBinding().f26789f.setImageResource(2131232122);
                getMBinding().f26803z.setBackgroundResource(R.drawable.bg_item_round_18corner_blue);
                hashSet.add(FloodLightDetectionRangeView.PirArea.LEFT);
            } else {
                getMBinding().f26789f.setImageResource(2131232123);
                getMBinding().f26803z.setBackgroundResource(R.drawable.bg_item_round_18corner_grey);
            }
            if (kotlin.jvm.internal.j.c(list.get(1), r22.getValue())) {
                getMBinding().f26788e.setVisibility(0);
                getMBinding().f26788e.setImageResource(2131232122);
                getMBinding().f26802y.setBackgroundResource(R.drawable.bg_item_round_18corner_blue);
                hashSet.add(FloodLightDetectionRangeView.PirArea.FRONT);
            } else {
                getMBinding().f26788e.setImageResource(2131232123);
                getMBinding().f26802y.setBackgroundResource(R.drawable.bg_item_round_18corner_grey);
            }
            if (kotlin.jvm.internal.j.c(list.get(2), r22.getValue())) {
                getMBinding().f26790g.setVisibility(0);
                getMBinding().f26790g.setImageResource(2131232122);
                getMBinding().A.setBackgroundResource(R.drawable.bg_item_round_18corner_blue);
                hashSet.add(FloodLightDetectionRangeView.PirArea.RIGHT);
            } else {
                getMBinding().f26790g.setImageResource(2131232123);
                getMBinding().A.setBackgroundResource(R.drawable.bg_item_round_18corner_grey);
            }
            getMBinding().f26786c.setSelectedArea(hashSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void th(ImageView imageView, List<Integer> list) {
        imageView.setVisibility(0);
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof fy.a) {
            ((fy.a) drawable).d(list);
            return;
        }
        Context context = imageView.getContext();
        kotlin.jvm.internal.j.g(context, "iconsImageView.context");
        new fy.a(context, list).a(imageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f54261f.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f54261f;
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

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_fl_auto_trigger_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        this.mPHelper = g80.k.a();
        this.mFlAutoTriggerViewModel = (FloodLightAutoTriggerViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(FloodLightAutoTriggerViewModel.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0081  */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            r5 = this;
            r0 = 2131952385(0x7f130301, float:1.9541211E38)
            java.lang.String r0 = r5.getString(r0)
            r5.setToolbarTitle(r0)
            androidx.databinding.ViewDataBinding r0 = r5.getMBinding()
            com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding r0 = (com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding) r0
            android.widget.RelativeLayout r0 = r0.f26803z
            r0.setOnClickListener(r5)
            androidx.databinding.ViewDataBinding r0 = r5.getMBinding()
            com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding r0 = (com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding) r0
            android.widget.RelativeLayout r0 = r0.f26802y
            r0.setOnClickListener(r5)
            androidx.databinding.ViewDataBinding r0 = r5.getMBinding()
            com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding r0 = (com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding) r0
            android.widget.RelativeLayout r0 = r0.A
            r0.setOnClickListener(r5)
            androidx.databinding.ViewDataBinding r0 = r5.getMBinding()
            com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding r0 = (com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding) r0
            com.tplink.iot.widget.FloodLightDetectionRangeView r0 = r0.f26786c
            androidx.databinding.ViewDataBinding r1 = r5.getMBinding()
            com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding r1 = (com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding) r1
            com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat r1 = r1.f26798s
            boolean r1 = r1.isChecked()
            r0.setYellowArcIsVisibility(r1)
            androidx.databinding.ViewDataBinding r0 = r5.getMBinding()
            com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding r0 = (com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding) r0
            com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat r0 = r0.f26798s
            com.tplink.iot.view.ipcamera.setting.floodlight.p r1 = new com.tplink.iot.view.ipcamera.setting.floodlight.p
            r1.<init>()
            r0.setOnSwitchCheckedChangeListener(r1)
            androidx.databinding.ViewDataBinding r0 = r5.getMBinding()
            com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding r0 = (com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f26785b
            com.tplink.iot.view.ipcamera.setting.floodlight.q r1 = new com.tplink.iot.view.ipcamera.setting.floodlight.q
            r1.<init>()
            r0.setOnClickListener(r1)
            androidx.databinding.ViewDataBinding r0 = r5.getMBinding()
            com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding r0 = (com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding) r0
            com.tplink.iot.widget.BrightnessWhiteSeekBar r0 = r0.f26796q
            com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoTriggerSettingActivity$b r1 = new com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoTriggerSettingActivity$b
            r1.<init>()
            r0.setOnSeekbarChangeListener(r1)
            g80.k r0 = r5.mPHelper
            java.lang.String r1 = "first_enter_auto_on_help_page"
            r2 = 0
            if (r0 == 0) goto L81
            r3 = 1
            boolean r0 = r0.e(r1, r3)
            if (r0 != r3) goto L81
            goto L82
        L81:
            r3 = r2
        L82:
            if (r3 == 0) goto L98
            com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoOnSettingHelpFragment r0 = new com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoOnSettingHelpFragment
            r0.<init>()
            androidx.fragment.app.FragmentManager r3 = r5.getSupportFragmentManager()
            r4 = 0
            r0.show(r3, r4)
            g80.k r0 = r5.mPHelper
            if (r0 == 0) goto L98
            r0.h(r1, r2)
        L98:
            androidx.databinding.ViewDataBinding r0 = r5.getMBinding()
            com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding r0 = (com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding) r0
            com.google.android.material.tabs.TabLayout r0 = r0.f26799v
            com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoTriggerSettingActivity$c r1 = new com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoTriggerSettingActivity$c
            r1.<init>()
            r0.addOnTabSelectedListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoTriggerSettingActivity.initView():void");
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        super.loadData();
        FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel = this.mFlAutoTriggerViewModel;
        if (floodLightAutoTriggerViewModel == null) {
            kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
            floodLightAutoTriggerViewModel = null;
        }
        floodLightAutoTriggerViewModel.P();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 12580) {
            FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel = this.mFlAutoTriggerViewModel;
            if (floodLightAutoTriggerViewModel == null) {
                kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
                floodLightAutoTriggerViewModel = null;
            }
            floodLightAutoTriggerViewModel.H().postValue(Boolean.TRUE);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.trigger_left_area) {
            FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel2 = this.mFlAutoTriggerViewModel;
            if (floodLightAutoTriggerViewModel2 == null) {
                kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
                floodLightAutoTriggerViewModel2 = null;
            }
            String str = floodLightAutoTriggerViewModel2.L().getChannel_enabled().get(0);
            Switch r62 = Switch.ON;
            if (kotlin.jvm.internal.j.c(str, r62.getValue())) {
                getMBinding().f26786c.b(FloodLightDetectionRangeView.PirArea.LEFT);
                getMBinding().f26803z.setBackgroundResource(R.drawable.bg_item_round_18corner_grey);
                FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel3 = this.mFlAutoTriggerViewModel;
                if (floodLightAutoTriggerViewModel3 == null) {
                    kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
                } else {
                    floodLightAutoTriggerViewModel = floodLightAutoTriggerViewModel3;
                }
                floodLightAutoTriggerViewModel.c0(this.LEFT_AREA, Switch.OFF.getValue());
                getMBinding().f26789f.setImageResource(2131232123);
                return;
            }
            getMBinding().f26786c.a(FloodLightDetectionRangeView.PirArea.LEFT);
            getMBinding().f26803z.setBackgroundResource(R.drawable.bg_item_round_18corner_blue);
            FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel4 = this.mFlAutoTriggerViewModel;
            if (floodLightAutoTriggerViewModel4 == null) {
                kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
            } else {
                floodLightAutoTriggerViewModel = floodLightAutoTriggerViewModel4;
            }
            floodLightAutoTriggerViewModel.c0(this.LEFT_AREA, r62.getValue());
            getMBinding().f26789f.setImageResource(2131232122);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.trigger_front_area) {
            FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel5 = this.mFlAutoTriggerViewModel;
            if (floodLightAutoTriggerViewModel5 == null) {
                kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
                floodLightAutoTriggerViewModel5 = null;
            }
            String str2 = floodLightAutoTriggerViewModel5.L().getChannel_enabled().get(1);
            Switch r63 = Switch.ON;
            if (kotlin.jvm.internal.j.c(str2, r63.getValue())) {
                getMBinding().f26786c.b(FloodLightDetectionRangeView.PirArea.FRONT);
                getMBinding().f26802y.setBackgroundResource(R.drawable.bg_item_round_18corner_grey);
                FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel6 = this.mFlAutoTriggerViewModel;
                if (floodLightAutoTriggerViewModel6 == null) {
                    kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
                } else {
                    floodLightAutoTriggerViewModel = floodLightAutoTriggerViewModel6;
                }
                floodLightAutoTriggerViewModel.c0(this.FRONT_AREA, Switch.OFF.getValue());
                getMBinding().f26788e.setImageResource(2131232123);
                return;
            }
            getMBinding().f26786c.a(FloodLightDetectionRangeView.PirArea.FRONT);
            getMBinding().f26802y.setBackgroundResource(R.drawable.bg_item_round_18corner_blue);
            FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel7 = this.mFlAutoTriggerViewModel;
            if (floodLightAutoTriggerViewModel7 == null) {
                kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
            } else {
                floodLightAutoTriggerViewModel = floodLightAutoTriggerViewModel7;
            }
            floodLightAutoTriggerViewModel.c0(this.FRONT_AREA, r63.getValue());
            getMBinding().f26788e.setImageResource(2131232122);
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.trigger_right_area) {
            if (numValueOf != null && numValueOf.intValue() == R.id.img_auto_on_help) {
                new FloodLightAutoOnSettingHelpFragment().show(getSupportFragmentManager(), (String) null);
                return;
            }
            return;
        }
        FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel8 = this.mFlAutoTriggerViewModel;
        if (floodLightAutoTriggerViewModel8 == null) {
            kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
            floodLightAutoTriggerViewModel8 = null;
        }
        String str3 = floodLightAutoTriggerViewModel8.L().getChannel_enabled().get(2);
        Switch r64 = Switch.ON;
        if (kotlin.jvm.internal.j.c(str3, r64.getValue())) {
            getMBinding().f26786c.b(FloodLightDetectionRangeView.PirArea.RIGHT);
            getMBinding().A.setBackgroundResource(R.drawable.bg_item_round_18corner_grey);
            FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel9 = this.mFlAutoTriggerViewModel;
            if (floodLightAutoTriggerViewModel9 == null) {
                kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
            } else {
                floodLightAutoTriggerViewModel = floodLightAutoTriggerViewModel9;
            }
            floodLightAutoTriggerViewModel.c0(this.RIGHT_AREA, Switch.OFF.getValue());
            getMBinding().f26790g.setImageResource(2131232123);
            return;
        }
        getMBinding().f26786c.a(FloodLightDetectionRangeView.PirArea.RIGHT);
        getMBinding().A.setBackgroundResource(R.drawable.bg_item_round_18corner_blue);
        FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel10 = this.mFlAutoTriggerViewModel;
        if (floodLightAutoTriggerViewModel10 == null) {
            kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
        } else {
            floodLightAutoTriggerViewModel = floodLightAutoTriggerViewModel10;
        }
        floodLightAutoTriggerViewModel.c0(this.RIGHT_AREA, r64.getValue());
        getMBinding().f26790g.setImageResource(2131232122);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityFlAutoTriggerSettingBinding mBinding = getMBinding();
        FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel = this.mFlAutoTriggerViewModel;
        if (floodLightAutoTriggerViewModel == null) {
            kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
            floodLightAutoTriggerViewModel = null;
        }
        mBinding.e(floodLightAutoTriggerViewModel);
        getMBinding().d(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel = this.mFlAutoTriggerViewModel;
        if (floodLightAutoTriggerViewModel == null) {
            kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
            floodLightAutoTriggerViewModel = null;
        }
        MutableLiveData<String> mutableLiveDataI = floodLightAutoTriggerViewModel.I();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoTriggerSettingActivity$subscribeToViewModel$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String s11) {
                kotlin.jvm.internal.j.h(s11, "s");
                TSnackbar.y(this.this$0, s11, -1).O();
            }
        };
        mutableLiveDataI.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightAutoTriggerSettingActivity.uh(lVar, obj);
            }
        });
        MutableLiveData<Integer> mutableLiveDataM = floodLightAutoTriggerViewModel.M();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoTriggerSettingActivity$subscribeToViewModel$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                BrightnessWhiteSeekBar brightnessWhiteSeekBar = FloodLightAutoTriggerSettingActivity.lh(this.this$0).f26796q;
                kotlin.jvm.internal.j.g(it, "it");
                brightnessWhiteSeekBar.setMax(it.intValue());
            }
        };
        mutableLiveDataM.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightAutoTriggerSettingActivity.vh(lVar2, obj);
            }
        });
        MutableLiveData<Integer> mutableLiveDataN = floodLightAutoTriggerViewModel.N();
        final yf0.l<Integer, pf0.j> lVar3 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoTriggerSettingActivity$subscribeToViewModel$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                BrightnessWhiteSeekBar brightnessWhiteSeekBar = FloodLightAutoTriggerSettingActivity.lh(this.this$0).f26796q;
                kotlin.jvm.internal.j.g(it, "it");
                brightnessWhiteSeekBar.setProgress(it.intValue());
                FloodLightAutoTriggerSettingActivity.lh(this.this$0).f26786c.setSensitivityLevel(it.intValue());
            }
        };
        mutableLiveDataN.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightAutoTriggerSettingActivity.wh(lVar3, obj);
            }
        });
        MutableLiveData<List<String>> mutableLiveDataG = floodLightAutoTriggerViewModel.G();
        final yf0.l<List<? extends String>, pf0.j> lVar4 = new yf0.l<List<? extends String>, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoTriggerSettingActivity$subscribeToViewModel$1$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends String> list) {
                invoke2((List<String>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<String> it) {
                HashSet hashSet = new HashSet();
                FloodLightAutoTriggerSettingActivity floodLightAutoTriggerSettingActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                floodLightAutoTriggerSettingActivity.sh(it, hashSet);
            }
        };
        mutableLiveDataG.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightAutoTriggerSettingActivity.xh(lVar4, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataH = floodLightAutoTriggerViewModel.H();
        final yf0.l<Boolean, pf0.j> lVar5 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoTriggerSettingActivity$subscribeToViewModel$1$5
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
                if (it.booleanValue()) {
                    ArrayList arrayList = new ArrayList();
                    for (PlayBackEventType playBackEventType : PlayBackEventType.values()) {
                        ComponentType componentTypeFromValue = PlayBackEventType.getComponentTypeFromValue(playBackEventType.getValue());
                        if (componentTypeFromValue != null && componentTypeFromValue != ComponentType.UNKNOWN && com.tplink.iot.Utils.iot.m.D(this.this$0.getMDeviceIdMD5(), componentTypeFromValue) && com.tplink.iot.Utils.iot.m.O(this.this$0.getMDeviceIdMD5(), componentTypeFromValue)) {
                            arrayList.add(Integer.valueOf(com.tplink.iot.Utils.iot.m.s(this.this$0.getMDeviceIdMD5(), componentTypeFromValue)));
                        }
                    }
                    FloodLightAutoTriggerSettingActivity floodLightAutoTriggerSettingActivity = this.this$0;
                    ImageView imageView = FloodLightAutoTriggerSettingActivity.lh(floodLightAutoTriggerSettingActivity).f26794p;
                    kotlin.jvm.internal.j.g(imageView, "mBinding.llDetectionsIcon");
                    floodLightAutoTriggerSettingActivity.th(imageView, arrayList);
                }
            }
        };
        mutableLiveDataH.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightAutoTriggerSettingActivity.yh(lVar5, obj);
            }
        });
    }

    /* JADX INFO: compiled from: FloodLightAutoTriggerSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/view/ipcamera/setting/floodlight/FloodLightAutoTriggerSettingActivity$b", "Lcom/tplink/iot/widget/BrightnessWhiteSeekBar$b;", "", "fromUser", "Lpf0/j;", "a", "Landroid/widget/SeekBar;", "seekBar", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements BrightnessWhiteSeekBar.b {
        b() {
        }

        @Override // com.tplink.iot.widget.BrightnessWhiteSeekBar.b
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (seekBar != null) {
                int progress = seekBar.getProgress();
                FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel = FloodLightAutoTriggerSettingActivity.this.mFlAutoTriggerViewModel;
                if (floodLightAutoTriggerViewModel == null) {
                    kotlin.jvm.internal.j.y("mFlAutoTriggerViewModel");
                    floodLightAutoTriggerViewModel = null;
                }
                floodLightAutoTriggerViewModel.h0(kotlin.collections.r.e(String.valueOf(progress), String.valueOf(progress), String.valueOf(progress)));
            }
        }

        @Override // com.tplink.iot.widget.BrightnessWhiteSeekBar.b
        public void a(boolean z11) {
        }

        @Override // com.tplink.iot.widget.BrightnessWhiteSeekBar.b
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
