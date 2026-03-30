package com.tplink.hellotp.features.device.detail.light.common;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.features.appsettings.location.SyncLocationDialogFragment;
import com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment;
import com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectionActivity;
import com.tplink.hellotp.features.device.detail.light.common.e;
import com.tplink.hellotp.features.device.detail.light.common.f;
import com.tplink.hellotp.features.device.detail.light.pager.LightControlPagerAdapter;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionView;
import com.tplink.hellotp.features.device.schedule.list.DeviceScheduleActivity;
import com.tplink.hellotp.features.devicesettings.base.DeviceSettingActivity;
import com.tplink.hellotp.features.featuretutorial.appfeature.AppFeatureTutorialActivity;
import com.tplink.hellotp.features.powerstats.light.SBPowerUsageActivity;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.NonSwipeableViewPager;
import com.tplink.hellotp.ui.SpotlightView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.adapter.ViewLayoutPagerAdapter;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout;
import com.tplink.hellotp.util.y;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.libbaseui.viewmodel.KasaDataMigrationViewModel;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import en.a;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;
import u7.p;
import u7.q;
import vm.i;
import wc.b;

/* JADX INFO: compiled from: AbstractLightCommonDetailFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \u008f\u0001*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u00062\u00020\u00012\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0002\u0090\u0001B\t¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\b\u0010\f\u001a\u00020\u000bH\u0002J\"\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002J\u0012\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0018\u001a\u00020\u000bH\u0002J\b\u0010\u0019\u001a\u00020\u000bH\u0002J\b\u0010\u001a\u001a\u00020\u000bH\u0002J\b\u0010\u001b\u001a\u00020\u000bH\u0002J\b\u0010\u001c\u001a\u00020\u000bH\u0002J\b\u0010\u001d\u001a\u00020\u000bH\u0002J\b\u0010\u001e\u001a\u00020\u000bH\u0002J\b\u0010\u001f\u001a\u00020\u000bH\u0002J\b\u0010 \u001a\u00020\u000bH\u0002J\u0010\u0010!\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\"\u0010%\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0011H\u0002J\u001a\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010)\u001a\u00020\u000fH$J\u0012\u0010,\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016J&\u00102\u001a\u0004\u0018\u0001012\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016J\u0012\u00103\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016J\u001a\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u0002012\b\u0010+\u001a\u0004\u0018\u00010*H\u0016J\b\u00106\u001a\u00020\u000bH\u0016J\b\u00107\u001a\u00020\u000bH\u0016J\b\u00108\u001a\u00020\u000bH\u0016J\u0012\u0010:\u001a\u00020\u000b2\b\u00109\u001a\u0004\u0018\u000101H\u0016J$\u0010=\u001a\u00020\u000b2\b\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u00109\u001a\u0004\u0018\u000101H\u0016J\b\u0010>\u001a\u00020\u000bH\u0014J\b\u0010?\u001a\u00020\u000bH\u0016J\u0012\u0010A\u001a\u00020\u000b2\b\u0010@\u001a\u0004\u0018\u00010&H\u0016J\u001a\u0010B\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010#\u001a\u00020\u0011H\u0016J(\u0010D\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010C\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0011H\u0016J \u0010E\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010C\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011H\u0016J\u0016\u0010H\u001a\u00020\u000b2\f\u0010G\u001a\b\u0012\u0002\b\u0003\u0018\u00010FH\u0016J\u0018\u0010J\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u0011H\u0016J\u0012\u0010M\u001a\u00020\u000b2\b\u0010L\u001a\u0004\u0018\u00010KH\u0016J\u0012\u0010N\u001a\u00020\u000b2\b\u0010L\u001a\u0004\u0018\u00010KH\u0016J\u0012\u0010O\u001a\u00020\u000b2\b\u0010L\u001a\u0004\u0018\u00010KH\u0016J\u0010\u0010P\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u0011H\u0016J\u0012\u0010Q\u001a\u0004\u0018\u00010\u00142\u0006\u0010'\u001a\u00020&H\u0004J\b\u0010R\u001a\u00020\u000bH\u0014J\b\u0010S\u001a\u00020\u000bH\u0014R\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010Z\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010YR\u0018\u0010a\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010YR\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010i\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR\"\u0010u\u001a\u00020n8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010}\u001a\u00020v8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u001c\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bB\u0010\u0080\u0001R\u001a\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0017\u0010\u008c\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010\u008b\u0001¨\u0006\u0091\u0001"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/common/AbstractLightCommonDetailFragment;", "Lcom/tplink/hellotp/features/device/detail/light/common/f;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/hellotp/features/device/detail/light/common/e;", "P", "Lcom/tplink/hellotp/features/device/detail/base/AbstractDetailFragment;", "Lrb/f;", "Landroid/view/View$OnClickListener;", "Lwc/b$b;", "Len/a$d;", "Lcom/tplink/hellotp/ui/tab/impl/CustomizableTabLayout$c;", "Lpf0/j;", "If", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "viewModel", "", "position", "", "needResponse", "pe", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "Ye", "Ff", "Lf", "Vf", "fe", "wf", "tf", "Bf", "Fe", "xe", "Pf", "Ve", "isOn", "isReachable", "animate", "jf", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "je", "le", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "onActivityCreated", "view", "onViewCreated", "onResume", "onPause", "onDestroy", "v", "onClick", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "W9", "ve", "X", "updatedDeviceContext", "E1", "I", "inProgress", "Z2", "K1", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "l", "lastFromUser", "x4", "Lcom/tplink/hellotp/ui/tab/impl/CustomizableTabLayout$e;", "tab", "G6", "n7", "U9", "J0", "Le", "Od", "Ld", "Lcom/tplink/hellotp/ui/SpotlightView;", "r", "Lcom/tplink/hellotp/ui/SpotlightView;", "spotLightView", "s", "Landroid/view/View;", "lightEffectsButton", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "lightEffectsButtonText", "w", "deviceScheduleButton", "x", "deviceUsageButton", "Landroidx/viewpager/widget/ViewPager;", "y", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "Lcom/tplink/hellotp/ui/adapter/ViewLayoutPagerAdapter;", "z", "Lcom/tplink/hellotp/ui/adapter/ViewLayoutPagerAdapter;", "pagerAdapter", "Lcom/tplink/hellotp/ui/tab/SlidingSelectorTabLayout;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/hellotp/ui/tab/SlidingSelectorTabLayout;", "tabLayout", "Lwc/b;", "B", "Lwc/b;", "me", "()Lwc/b;", "ff", "(Lwc/b;)V", "lightControlOverallPicker", "Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView;", "H", "Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView;", "ne", "()Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView;", "qf", "(Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView;)V", "presetsView", "", "", "Ljava/util/List;", "supportedTraitsList", "Lcd/b;", "L", "Lcd/b;", "lightRecentRepository", "Lcom/tplink/libbaseui/viewmodel/KasaDataMigrationViewModel;", "M", "Lcom/tplink/libbaseui/viewmodel/KasaDataMigrationViewModel;", "kasaDataMigrationViewModel", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "refreshRunnable", "<init>", "()V", ExifInterface.LONGITUDE_WEST, "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractLightCommonDetailFragment<V extends f, P extends e<V>> extends AbstractDetailFragment<V, P> implements f, b.InterfaceC0783b, a.d, CustomizableTabLayout.c {
    private static final String X;
    private static final String Y;
    private static final String Z;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private SlidingSelectorTabLayout tabLayout;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    protected wc.b lightControlOverallPicker;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    protected LightPresetSelectionView presetsView;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private cd.b lightRecentRepository;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private KasaDataMigrationViewModel kasaDataMigrationViewModel;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private SpotlightView spotLightView;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private View lightEffectsButton;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private TextView lightEffectsButtonText;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private View deviceScheduleButton;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private View deviceUsageButton;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private ViewPager viewPager;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private ViewLayoutPagerAdapter pagerAdapter;
    public Map<Integer, View> Q = new LinkedHashMap();

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final List<String> supportedTraitsList = new ArrayList();

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final Runnable refreshRunnable = new Runnable() { // from class: com.tplink.hellotp.features.device.detail.light.common.c
        @Override // java.lang.Runnable
        public final void run() {
            AbstractLightCommonDetailFragment.Ke(this.f13920a);
        }
    };

    static {
        String simpleName = AbstractLightCommonDetailFragment.class.getSimpleName();
        X = simpleName;
        Y = simpleName + "_ERROR_DIALOG";
        Z = simpleName + "_SYNC_LOCATION_DIALOG";
    }

    private final void Bf() {
        SlidingSelectorTabLayout slidingSelectorTabLayout = this.tabLayout;
        SlidingSelectorTabLayout slidingSelectorTabLayout2 = null;
        if (slidingSelectorTabLayout == null) {
            j.y("tabLayout");
            slidingSelectorTabLayout = null;
        }
        ViewPager viewPager = this.viewPager;
        if (viewPager == null) {
            j.y("viewPager");
            viewPager = null;
        }
        slidingSelectorTabLayout.setupWithViewPager(viewPager);
        SlidingSelectorTabLayout slidingSelectorTabLayout3 = this.tabLayout;
        if (slidingSelectorTabLayout3 == null) {
            j.y("tabLayout");
        } else {
            slidingSelectorTabLayout2 = slidingSelectorTabLayout3;
        }
        slidingSelectorTabLayout2.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(AbstractLightCommonDetailFragment this$0) {
        j.h(this$0, "this$0");
        DeviceContext deviceContext = this$0.f12739i;
        j.g(deviceContext, "deviceContext");
        LightState lightStateLe = this$0.Le(deviceContext);
        if (lightStateLe != null) {
            this$0.me().h(lightStateLe);
            LightPresetSelectionView lightPresetSelectionViewNe = this$0.ne();
            DeviceContext deviceContext2 = this$0.f12739i;
            j.g(deviceContext2, "deviceContext");
            lightPresetSelectionViewNe.Y0(deviceContext2, ae.f.h(lightStateLe));
            nf(this$0, Utils.J(lightStateLe.getRelayState(), 0) > 0, false, false, 2, null);
        }
    }

    private final void Fe() {
        ne().q1(this.f12739i);
    }

    private final boolean Ff(LightState lightState) {
        return !i.c(this.f21517a.i().a().g()) && ae.f.h(lightState);
    }

    private final void If() {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(this.f12739i);
        j.g(deviceTypeFrom, "getDeviceTypeFrom(deviceContext)");
        boolean zM = td0.b.m(this.f12739i, "traits.devices.PresetDelete");
        if (deviceTypeFrom != DeviceType.SMART_BULB || zM) {
            return;
        }
        jh.a aVar = (jh.a) this.f21517a.h().get(jh.a.class);
        if (aVar.c("LIGHT_PRESETS").booleanValue()) {
            return;
        }
        AppFeatureTutorialActivity.Hh(getActivity(), this.f12739i, "LIGHT_PRESETS");
        aVar.d("LIGHT_PRESETS");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ke(AbstractLightCommonDetailFragment this$0) {
        j.h(this$0, "this$0");
        this$0.Vf();
        this$0.ve();
    }

    private final void Lf() {
        FragmentActivity activity = getActivity();
        FragmentManager supportFragmentManager = activity != null ? activity.getSupportFragmentManager() : null;
        Fragment fragmentFindFragmentByTag = supportFragmentManager != null ? supportFragmentManager.findFragmentByTag(Z) : null;
        if ((fragmentFindFragmentByTag instanceof SyncLocationDialogFragment ? (SyncLocationDialogFragment) fragmentFindFragmentByTag : null) == null) {
            String string = getString(p.location_required_title);
            j.g(string, "getString(R.string.location_required_title)");
            String string2 = getString(p.location_required_text_circadian);
            j.g(string2, "getString(R.string.locat…_required_text_circadian)");
            SyncLocationDialogFragment.cd(string, string2).jd(getActivity(), Z);
        }
    }

    private final void Pf() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            String str = Y;
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            Fragment fragment = fragmentFindFragmentByTag;
            if (fragmentFindFragmentByTag == null) {
                AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getActivity());
                String string = getResources().getString(p.alert_device_unreachable_title);
                j.g(string, "resources.getString(R.st…device_unreachable_title)");
                String string2 = getResources().getString(p.alert_device_unreachable_message);
                j.g(string2, "resources.getString(R.st…vice_unreachable_message)");
                builderTc.setPositiveButton(p.button_ok_uppercase, new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.light.common.b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        AbstractLightCommonDetailFragment.Sf(dialogInterface, i11);
                    }
                });
                AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderTc);
                alertStyleDialogFragmentGd.setCancelable(false);
                fragment = alertStyleDialogFragmentGd;
            }
            if (!this.f21519c || fragment.isVisible() || fragment.isAdded()) {
                return;
            }
            j.f(fragment, "null cannot be cast to non-null type com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment");
            ((AlertStyleDialogFragment) fragment).sd(getActivity(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sf(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }

    private final void Ve(LightState lightState) {
        DeviceContext deviceContext = this.f12739i;
        j.g(deviceContext, "deviceContext");
        LightState lightStateLe = Le(deviceContext);
        boolean z11 = false;
        if (lightStateLe != null && ae.d.e(lightStateLe)) {
            z11 = true;
        }
        if (z11 || lightStateLe == null) {
            return;
        }
        LightState lightState2 = new LightState();
        lightState2.merge(lightStateLe);
        lightState2.merge(lightState);
        cd.b bVar = null;
        if (lightState.getColorTemperature() == null && lightState.getHue() == null && lightState.getSaturation() == null) {
            cd.b bVar2 = this.lightRecentRepository;
            if (bVar2 == null) {
                j.y("lightRecentRepository");
            } else {
                bVar = bVar2;
            }
            bVar.d(this.f12739i, lightState2);
            return;
        }
        if (ae.f.j(lightState)) {
            lightState2.setColorTemperature(0);
        } else {
            lightState2.setHue(0);
            lightState2.setSaturation(0);
        }
        cd.b bVar3 = this.lightRecentRepository;
        if (bVar3 == null) {
            j.y("lightRecentRepository");
        } else {
            bVar = bVar3;
        }
        bVar.d(this.f12739i, lightState2);
    }

    private final void Vf() {
        View view = getView();
        if (view != null) {
            view.removeCallbacks(this.refreshRunnable);
            view.postDelayed(this.refreshRunnable, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
        }
    }

    private final void Ye(LightState lightState) {
        DeviceContext deviceContext = this.f12739i;
        j.g(deviceContext, "deviceContext");
        Integer numValueOf = Integer.valueOf(je(deviceContext, lightState));
        SlidingSelectorTabLayout slidingSelectorTabLayout = null;
        if (!(numValueOf.intValue() >= 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            SlidingSelectorTabLayout slidingSelectorTabLayout2 = this.tabLayout;
            if (slidingSelectorTabLayout2 == null) {
                j.y("tabLayout");
            } else {
                slidingSelectorTabLayout = slidingSelectorTabLayout2;
            }
            slidingSelectorTabLayout.R(iIntValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ze(AbstractLightCommonDetailFragment this$0) {
        j.h(this$0, "this$0");
        this$0.f12743q.setActivated(this$0.me().f());
    }

    private final void fe() {
        View view = getView();
        if (view != null) {
            view.removeCallbacks(this.refreshRunnable);
        }
    }

    private final int je(DeviceContext deviceContext, LightState lightState) {
        boolean z11 = false;
        if (lightState != null && ae.d.e(lightState)) {
            z11 = true;
        }
        if (z11 || ae.f.h(lightState)) {
            return -1;
        }
        return ae.f.f(deviceContext) ? this.supportedTraitsList.indexOf("traits.devices.Brightness") : ae.f.j(lightState) ? this.supportedTraitsList.indexOf("traits.devices.ColorSpectrum") : this.supportedTraitsList.indexOf("traits.devices.ColorTemperature");
    }

    private final void jf(boolean z11, boolean z12, boolean z13) {
        if (z13 && z12) {
            SpotlightView spotlightView = this.spotLightView;
            if (spotlightView != null) {
                spotlightView.b(z11, 2.0f);
            }
        } else {
            SpotlightView spotlightView2 = this.spotLightView;
            if (spotlightView2 != null) {
                spotlightView2.setFullScreenLight(z11, 2.0f);
            }
        }
        ViewPager viewPager = null;
        if (z11 && z12) {
            SlidingSelectorTabLayout slidingSelectorTabLayout = this.tabLayout;
            if (slidingSelectorTabLayout == null) {
                j.y("tabLayout");
                slidingSelectorTabLayout = null;
            }
            slidingSelectorTabLayout.setVisibility(0);
        } else {
            SlidingSelectorTabLayout slidingSelectorTabLayout2 = this.tabLayout;
            if (slidingSelectorTabLayout2 == null) {
                j.y("tabLayout");
                slidingSelectorTabLayout2 = null;
            }
            slidingSelectorTabLayout2.setVisibility(4);
        }
        if (z11 && z12) {
            return;
        }
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            j.y("viewPager");
        } else {
            viewPager = viewPager2;
        }
        viewPager.setCurrentItem(0);
    }

    static /* synthetic */ void nf(AbstractLightCommonDetailFragment abstractLightCommonDetailFragment, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setOverallPowerStateView");
        }
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        abstractLightCommonDetailFragment.jf(z11, z12, z13);
    }

    private final void pe(LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel, int i11, boolean z11) {
        Vf();
        LightState lightState = lightPresetSelectionItemViewModel.getLightState();
        if (ae.f.h(lightPresetSelectionItemViewModel.getLightState()) && !lightPresetSelectionItemViewModel.getIsSelected()) {
            lightState = new LightState();
            lightState.merge(lightPresetSelectionItemViewModel.getLightState());
            lightState.setMode(LightMode.NORMAL);
        }
        I(lightState, true);
        if (ne().P()) {
            ne().M();
        }
        if (Ff(lightPresetSelectionItemViewModel.getLightState())) {
            Lf();
            return;
        }
        Ye(lightPresetSelectionItemViewModel.getLightState());
        String str = ae.f.h(lightPresetSelectionItemViewModel.getLightState()) ? "" : "device_detail_preset";
        if (lightState != null) {
            Ve(lightState);
            ((com.tplink.hellotp.features.device.detail.light.preset.b) ne().getPresenter()).g8(this.f12739i, lightState, str, z11);
        }
    }

    static /* synthetic */ void re(AbstractLightCommonDetailFragment abstractLightCommonDetailFragment, LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel, int i11, boolean z11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleItemClicked");
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        abstractLightCommonDetailFragment.pe(lightPresetSelectionItemViewModel, i11, z11);
    }

    private final void tf() {
        Pair<List<Integer>, List<String>> pairA = new vc.a().a(this.f12739i);
        List<Integer> first = pairA.getFirst();
        List<String> second = pairA.getSecond();
        this.supportedTraitsList.clear();
        this.supportedTraitsList.addAll(second);
        ViewPager viewPager = this.viewPager;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            j.y("viewPager");
            viewPager = null;
        }
        Context context = viewPager.getContext();
        j.g(context, "viewPager.context");
        wc.b bVarMe = me();
        DeviceContext deviceContext = this.f12739i;
        j.g(deviceContext, "deviceContext");
        this.pagerAdapter = new LightControlPagerAdapter(context, first, bVarMe, deviceContext);
        ViewPager viewPager3 = this.viewPager;
        if (viewPager3 == null) {
            j.y("viewPager");
            viewPager3 = null;
        }
        ViewLayoutPagerAdapter viewLayoutPagerAdapter = this.pagerAdapter;
        if (viewLayoutPagerAdapter == null) {
            j.y("pagerAdapter");
            viewLayoutPagerAdapter = null;
        }
        viewPager3.setAdapter(viewLayoutPagerAdapter);
        ViewPager viewPager4 = this.viewPager;
        if (viewPager4 == null) {
            j.y("viewPager");
        } else {
            viewPager2 = viewPager4;
        }
        viewPager2.setOffscreenPageLimit(4);
    }

    private final void wf() {
        ne().setExternalItemClickListener(this);
    }

    private final void xe() {
        getPresenter().H2(this.f12739i);
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, rb.d
    public void E1(DeviceContext deviceContext) {
        super.E1(deviceContext);
        if (ne().V()) {
            return;
        }
        Fe();
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void G6(CustomizableTabLayout.e eVar) {
        if (ne().j1()) {
            ne().M();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.f
    public void I(LightState lightState, boolean z11) {
        if (lightState != null) {
            Integer relayState = lightState.getRelayState();
            if (relayState != null) {
                j.g(relayState, "relayState");
                if (relayState.intValue() > 0 && !me().f()) {
                    Z2(true, false, true, false);
                }
            }
            LightPresetSelectionView lightPresetSelectionViewNe = ne();
            DeviceContext deviceContext = this.f12739i;
            j.g(deviceContext, "deviceContext");
            lightPresetSelectionViewNe.Y0(deviceContext, ae.f.h(lightState));
            me().h(lightState);
        }
    }

    @Override // wc.b.InterfaceC0783b
    public void J0(boolean z11) {
        me().k(z11, true, true);
        getPresenter().p(this.f12739i, z11);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.f
    public void K1(boolean z11, boolean z12, boolean z13) {
        Z2(z11, z12, z13, false);
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment
    protected void Ld() {
        super.Ld();
        xe();
    }

    protected final LightState Le(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        return ae.f.s(deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment
    protected void Od() {
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: com.tplink.hellotp.features.device.detail.light.common.a
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractLightCommonDetailFragment.Ze(this.f13919a);
                }
            });
        }
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelO = ne().O(i11);
        LightState lightState = lightPresetSelectionItemViewModelO != null ? lightPresetSelectionItemViewModelO.getLightState() : null;
        if (lightPresetSelectionItemViewModelO == null || lightState == null) {
            return;
        }
        re(this, lightPresetSelectionItemViewModelO, i11, false, 4, null);
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, on.b
    public void X() {
        super.X();
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: com.tplink.hellotp.features.device.detail.light.common.d
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractLightCommonDetailFragment.De(this.f13921a);
                }
            });
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.f
    public void Z2(boolean z11, boolean z12, boolean z13, boolean z14) {
        me().k(z11, z12, z13);
        jf(z11, z13, z14);
        this.f12743q.setActivated(z11);
        if (z11) {
            return;
        }
        ne().M();
    }

    public void _$_clearFindViewByIdCache() {
        this.Q.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.Q;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    protected final void ff(wc.b bVar) {
        j.h(bVar, "<set-?>");
        this.lightControlOverallPicker = bVar;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.f
    public void l(IOTResponse<?> iOTResponse) {
        Pf();
    }

    protected abstract int le();

    protected final wc.b me() {
        wc.b bVar = this.lightControlOverallPicker;
        if (bVar != null) {
            return bVar;
        }
        j.y("lightControlOverallPicker");
        return null;
    }

    protected final LightPresetSelectionView ne() {
        LightPresetSelectionView lightPresetSelectionView = this.presetsView;
        if (lightPresetSelectionView != null) {
            return lightPresetSelectionView;
        }
        j.y("presetsView");
        return null;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        y.e(getActivity(), true);
        y.a(getActivity(), u7.i.title_bar_view);
        KasaDataMigrationViewModel kasaDataMigrationViewModel = (KasaDataMigrationViewModel) new ViewModelProvider(this).get(KasaDataMigrationViewModel.class);
        this.kasaDataMigrationViewModel = kasaDataMigrationViewModel;
        if (kasaDataMigrationViewModel == null) {
            j.y("kasaDataMigrationViewModel");
            kasaDataMigrationViewModel = null;
        }
        kasaDataMigrationViewModel.B(MigrationParams.Trait.LIGHTING_EFFECT);
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = u7.i.button_presets;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            PresetSelectionActivity.ph(getActivity(), this.f12739i);
        } else {
            int i12 = u7.i.button_schedule;
            if (numValueOf != null && numValueOf.intValue() == i12) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    DeviceScheduleActivity.Companion companion = DeviceScheduleActivity.INSTANCE;
                    DeviceContext deviceContext = this.f12739i;
                    j.g(deviceContext, "deviceContext");
                    companion.a(activity, deviceContext);
                }
            } else {
                int i13 = u7.i.button_runtime;
                if (numValueOf != null && numValueOf.intValue() == i13) {
                    FragmentActivity activity2 = getActivity();
                    DeviceContext deviceContext2 = this.f12739i;
                    Intent intentPh = SBPowerUsageActivity.ph(activity2, deviceContext2 != null ? deviceContext2.getDeviceId() : null);
                    FragmentActivity activity3 = getActivity();
                    if (activity3 != null) {
                        activity3.startActivity(intentPh);
                    }
                } else {
                    int i14 = u7.i.image_nav_action_icon;
                    if (numValueOf != null && numValueOf.intValue() == i14) {
                        DeviceSettingActivity.Ah(getActivity(), this.f12739i, q.AppTheme2);
                    } else {
                        super.onClick(view);
                    }
                }
            }
        }
        if (ne().j1()) {
            ne().M();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Object obj = this.f21517a.h().get(cd.b.class);
        j.g(obj, "app.injector.get(LightRe…ntRepository::class.java)");
        this.lightRecentRepository = (cd.b) obj;
        DeviceContext deviceContext = this.f12739i;
        j.g(deviceContext, "deviceContext");
        ff(new wc.b(deviceContext));
        me().i(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(le(), container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        fe();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ne().M();
        fe();
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Vf();
        Fe();
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        view.setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(u7.i.button_presets);
        this.lightEffectsButton = linearLayout;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(this);
        }
        this.lightEffectsButtonText = (TextViewPlus) _$_findCachedViewById(u7.i.button_effects_text);
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(u7.i.button_schedule);
        this.deviceScheduleButton = linearLayout2;
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(this);
        }
        View view2 = this.deviceScheduleButton;
        if (view2 != null) {
            view2.setContentDescription(getString(p.talkback_set_schedule));
        }
        LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(u7.i.button_runtime);
        this.deviceUsageButton = linearLayout3;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(this);
        }
        NonSwipeableViewPager view_pager = (NonSwipeableViewPager) _$_findCachedViewById(u7.i.view_pager);
        j.g(view_pager, "view_pager");
        this.viewPager = view_pager;
        SlidingSelectorTabLayout layout_sliding_selector_tab = (SlidingSelectorTabLayout) _$_findCachedViewById(u7.i.layout_sliding_selector_tab);
        j.g(layout_sliding_selector_tab, "layout_sliding_selector_tab");
        this.tabLayout = layout_sliding_selector_tab;
        this.spotLightView = (SpotlightView) _$_findCachedViewById(u7.i.view_spotlight);
        LightPresetSelectionView layout_preset_view = (LightPresetSelectionView) _$_findCachedViewById(u7.i.layout_preset_view);
        j.g(layout_preset_view, "layout_preset_view");
        qf(layout_preset_view);
        wf();
        tf();
        Bf();
        If();
    }

    protected final void qf(LightPresetSelectionView lightPresetSelectionView) {
        j.h(lightPresetSelectionView, "<set-?>");
        this.presetsView = lightPresetSelectionView;
    }

    protected void ve() {
        getPresenter().P1(this.f12739i);
        xe();
    }

    @Override // wc.b.InterfaceC0783b
    public void x4(LightState lightState, boolean z11) {
        j.h(lightState, "lightState");
        Vf();
        if (me().f()) {
            if (!ne().P() || ne().j1()) {
                ne().M();
            } else {
                LightPresetSelectionView lightPresetSelectionViewNe = ne();
                DeviceContext deviceContext = this.f12739i;
                j.g(deviceContext, "deviceContext");
                lightPresetSelectionViewNe.e1(deviceContext, lightState);
            }
            if (z11) {
                Ve(lightState);
            }
            getPresenter().f(this.f12739i, lightState, z11);
        }
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void U9(CustomizableTabLayout.e eVar) {
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void n7(CustomizableTabLayout.e eVar) {
    }
}
