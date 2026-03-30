package com.tplink.iot.devices.lightstrip.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.databinding.ActivityBaseIotDeviceDetailBinding;
import com.tplink.iot.databinding.LayoutLightStripDetailBottomExtBinding;
import com.tplink.iot.databinding.LayoutLightStripDetailContentExtBinding;
import com.tplink.iot.databinding.LayoutLightStripGuidePageBinding;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.iot.devicecommon.view.DeviceLocationCheckFragment;
import com.tplink.iot.devicecommon.view.IoTDetailBaseActivity;
import com.tplink.iot.devices.lightstrip.adapter.PredefinedEffectsAdapter;
import com.tplink.iot.devices.lightstrip.lightingeffect.LightingEffectFactory;
import com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel;
import com.tplink.iot.devices.lightstrip.widget.CircleEffectImageView;
import com.tplink.iot.devices.lightstrip.widget.ColorEffectPlateView;
import com.tplink.iot.devices.lightstrip.widget.ColorPaintingRingView;
import com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout;
import com.tplink.iot.musicphonerhythm.activitys.MusicPhoneRhythmActivity;
import com.tplink.iot.view.feature.AwayModeActivity;
import com.tplink.iot.view.feature.ScheduleListActivity;
import com.tplink.iot.view.feature.TimerActivity;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog;
import com.tplink.libbaseui.base.widget.LightingEffectBaseView;
import com.tplink.libbaseui.base.widget.SelectableColorPointView;
import com.tplink.libbaseui.base.widget.WaveView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;
import com.tplink.libbaseui.base.widget.lightstrip.LightStripControllerLayout;
import com.tplink.libbaseui.base.widget.lightstrip.LightStripDetailBgLayout;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.EditPresetRule;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.yinglan.scrolllayout.ScrollLayout;
import hr.ColorPaintingItem;
import hr.CustomizedEffectsItem;
import hr.NormalColorItem;
import hr.PredefinedEffectsItem;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import vt.b;

/* JADX INFO: compiled from: LightStripDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ´\u00012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0002µ\u0001B\t¢\u0006\u0006\b²\u0001\u0010³\u0001J\b\u0010\f\u001a\u00020\u000bH\u0002J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0003J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\u0018\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u000bH\u0002J\"\u0010!\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001fH\u0002J&\u0010%\u001a\u00020\u000b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0014H\u0002J\u0016\u0010'\u001a\u00020\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160\rH\u0002J\b\u0010(\u001a\u00020\u000bH\u0002J\b\u0010)\u001a\u00020\u000bH\u0002J\u0010\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u001fH\u0002J\u0010\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,H\u0002J\u001a\u00102\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u00142\b\u00101\u001a\u0004\u0018\u000100H\u0002J\b\u00103\u001a\u00020\u001fH\u0002J\b\u00104\u001a\u00020\u001fH\u0002J\b\u00105\u001a\u00020\u000bH\u0002J\u0010\u00106\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0014\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001407H\u0002J\b\u00109\u001a\u00020\u000bH\u0002J\b\u0010:\u001a\u00020\u000bH\u0002J \u0010=\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0003J\u0018\u0010>\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u0014H\u0002J\b\u0010?\u001a\u00020\u000bH\u0016J\b\u0010@\u001a\u00020\u000bH\u0016J\b\u0010A\u001a\u00020\u000bH\u0016J\b\u0010B\u001a\u00020\u000bH\u0014J\u0010\u0010D\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u0014H\u0016J\u0010\u0010F\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020\u001fH\u0016J\u0018\u0010H\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010G\u001a\u00020\u001fH\u0016J\u0010\u0010I\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u0014H\u0016J\b\u0010J\u001a\u00020\u000bH\u0016J\b\u0010K\u001a\u00020\u000bH\u0016J\b\u0010L\u001a\u00020\u000bH\u0016J\u0012\u0010N\u001a\u00020\u000b2\b\u0010M\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010P\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010O\u001a\u00020\u0014H\u0016J\u0012\u0010Q\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010R\u001a\u00020\u0014H\u0016J\b\u0010S\u001a\u00020\u0014H\u0016J\b\u0010T\u001a\u00020\u0011H\u0016J\b\u0010U\u001a\u00020\u0011H\u0016J\u0010\u0010Y\u001a\u00020X2\u0006\u0010W\u001a\u00020VH\u0016J\b\u0010Z\u001a\u00020\u0014H\u0016J\u0010\u0010]\u001a\n\u0012\u0006\b\u0001\u0012\u00020\\0[H\u0016J\u001a\u0010a\u001a\u00020\u000b2\u0010\u0010`\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010_\u0018\u00010^H\u0014R\u001b\u0010g\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010d\u001a\u0004\bj\u0010kR\u0016\u0010o\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010r\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010u\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001e\u0010x\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010z\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010nR\u001b\u0010\u007f\u001a\u00020{8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b|\u0010d\u001a\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001f\u0010\u0087\u0001\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0001\u0010d\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R3\u0010\u008f\u0001\u001a\u00020\u001f2\u0007\u0010\u0088\u0001\u001a\u00020\u001f8B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\u0096\u0001\u001a\u00030\u0094\u00018\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bn\u0010\u0095\u0001R\u001a\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001a\u0010\u009c\u0001\u001a\u00030\u0097\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0099\u0001R\u0019\u0010\u009f\u0001\u001a\u00030\u009d\u00018\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bJ\u0010\u009e\u0001R\u001a\u0010£\u0001\u001a\u00030 \u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001a\u0010§\u0001\u001a\u00030¤\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001a\u0010«\u0001\u001a\u00030¨\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0018\u0010\u00ad\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¬\u0001\u0010nR\u0017\u0010®\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010FR\u001b\u0010±\u0001\u001a\u00020\u0014*\u00020\u00148BX\u0082\u0004¢\u0006\b\u001a\u0006\b¯\u0001\u0010°\u0001¨\u0006¶\u0001"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripDetailActivity;", "Lcom/tplink/iot/devicecommon/view/IoTDetailBaseActivity;", "Lcom/tplink/iot/databinding/LayoutLightStripDetailContentExtBinding;", "Lcom/tplink/iot/databinding/LayoutLightStripDetailBottomExtBinding;", "Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripDetailViewModel;", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripControllerLayout$a;", "Lcom/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment$b;", "Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetLayout$a;", "Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment$b;", "Lcom/tplink/libbaseui/base/view/colorbulb/EditAutoDialog$a;", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$e;", "Lpf0/j;", "Bi", "", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$c;", "qi", "Gi", "", "vi", "Mi", "", FirebaseAnalytics.Param.INDEX, "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightState", "ui", "Lir/a;", "data", "pi", "hj", AppMeasurementSdk.ConditionalUserProperty.NAME, "textColor", "", "visible", "Zi", "colors", DefaultStatesBean.KEY_BRIGHTNESS, "colorTemp", "Yi", "presets", "Ji", "si", "gj", "stopByUser", "aj", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/IoTLightStripDevice;", "lightStrip", "Ui", "originColorTemp", "", "colorTempRange", "oi", "Ci", "Di", "Ti", "fj", "Lkotlin/Pair;", "ri", "Ri", "ti", "marginLeft", "marginTop", "Ni", "Ki", "initView", "subscribeToViewModel", "loadData", "onResume", "identifier", "r7", "isChecked", "Z", "isUp", "i0", "j1", "P", "O5", "C1", "autoMode", "c9", "pos", "Fe", "C2", "nh", "lh", "ph", "qh", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lcom/tplink/iot/view/feedback/EnumFeedbackCategory;", "rh", "mh", "Ljava/lang/Class;", "Landroidx/appcompat/app/AppCompatActivity;", "oh", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "dataWrapper", "Dh", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripDetailBgLayout;", "p", "Lpf0/f;", "xi", "()Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripDetailBgLayout;", "mBackground", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripControllerLayout;", "q", "zi", "()Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripControllerLayout;", "mLightStripController", "r", "I", "mEditPresetIndex", "s", "Ljava/lang/String;", "mSelectedPresetId", "v", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/IoTLightStripDevice;", "mLightStripDevice", "w", "Ljava/util/List;", "mPresetList", "x", "retryMusicRhythmTimes", "Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment;", "y", "Ai", "()Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment;", "mLocationCheckFragment", "Lcom/tplink/libbaseui/base/view/colorbulb/EditAutoDialog;", "z", "Lcom/tplink/libbaseui/base/view/colorbulb/EditAutoDialog;", "mEditAutoLightDialog", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "yi", "()I", "mColorBlack", "<set-?>", "B", "Lbg0/e;", "getMIsSupportLightingEffectObservable", "()Z", "Li", "(Z)V", "mIsSupportLightingEffectObservable", "Lcom/tplink/iot/databinding/LayoutLightStripGuidePageBinding;", "H", "Lcom/tplink/iot/databinding/LayoutLightStripGuidePageBinding;", "mPresetGuideBinding", "Landroid/view/ViewGroup;", "Landroid/view/ViewGroup;", "contentView", "Landroid/view/View;", "L", "Landroid/view/View;", "guideView", "M", "rlTop", "Lcom/tplink/libbaseui/base/widget/WaveView;", "Lcom/tplink/libbaseui/base/widget/WaveView;", "waveView", "Lcom/tplink/libbaseui/base/widget/LightingEffectBaseView;", "Q", "Lcom/tplink/libbaseui/base/widget/LightingEffectBaseView;", "mPresetExampleView", "Landroid/widget/TextView;", ExifInterface.LONGITUDE_WEST, "Landroid/widget/TextView;", "tvGuideTips", "Landroid/widget/RelativeLayout$LayoutParams;", "X", "Landroid/widget/RelativeLayout$LayoutParams;", "lp", "Y", "colorPointClickCount", "mIsPresetGuideShown", "wi", "(I)I", "dp", "<init>", "()V", "b1", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripDetailActivity extends IoTDetailBaseActivity<LayoutLightStripDetailContentExtBinding, LayoutLightStripDetailBottomExtBinding, LightStripDetailViewModel> implements LightStripControllerLayout.a, LightStripLightSettingsFragment.b, LightingEffectPresetLayout.a, DeviceLocationCheckFragment.b, EditAutoDialog.a, MultiFeaturesGridView.e {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final pf0.f mColorBlack;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final bg0.e mIsSupportLightingEffectObservable;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private LayoutLightStripGuidePageBinding mPresetGuideBinding;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private ViewGroup contentView;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private View guideView;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private View rlTop;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private WaveView waveView;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private LightingEffectBaseView mPresetExampleView;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private TextView tvGuideTips;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private RelativeLayout.LayoutParams lp;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private int colorPointClickCount;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private boolean mIsPresetGuideShown;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBackground;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Map<Integer, View> f40217p0 = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mLightStripController;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mEditPresetIndex;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String mSelectedPresetId;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private IoTLightStripDevice mLightStripDevice;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private List<? extends LightStateBean> mPresetList;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int retryMusicRhythmTimes;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mLocationCheckFragment;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private EditAutoDialog mEditAutoLightDialog;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f40215i1 = {kotlin.jvm.internal.m.e(new MutablePropertyReference1Impl(LightStripDetailActivity.class, "mIsSupportLightingEffectObservable", "getMIsSupportLightingEffectObservable()Z", 0))};

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.view.LightStripDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightStripDetailActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "", "FEATURE_AWAY_MODE", "I", "FEATURE_LIGHTING_EFFECT", "FEATURE_MUSIC_RHYTHM", "FEATURE_SCHEDULE", "FEATURE_TIMER", "TAG_LIGHT_SETTING_DIALOG_FRAGMENT", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) LightStripDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/tplink/iot/devices/lightstrip/view/LightStripDetailActivity$b", "Lbg0/c;", "Lfg0/j;", "property", "oldValue", "newValue", "Lpf0/j;", "b", "(Lfg0/j;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class b extends bg0.c<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LightStripDetailActivity f40226b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, LightStripDetailActivity lightStripDetailActivity) {
            super(obj);
            this.f40226b = lightStripDetailActivity;
        }

        @Override // bg0.c
        protected void b(fg0.j<?> property, Boolean oldValue, Boolean newValue) {
            kotlin.jvm.internal.j.h(property, "property");
            if (newValue.booleanValue() != oldValue.booleanValue()) {
                this.f40226b.Bi();
            }
        }
    }

    public LightStripDetailActivity() {
        super(LightStripDetailViewModel.class);
        this.mBackground = kotlin.b.b(new yf0.a<LightStripDetailBgLayout>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripDetailActivity$mBackground$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LightStripDetailBgLayout invoke() {
                return new LightStripDetailBgLayout(this.this$0, null, 0, 6, null);
            }
        });
        this.mLightStripController = kotlin.b.b(new yf0.a<LightStripControllerLayout>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripDetailActivity$mLightStripController$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LightStripControllerLayout invoke() {
                return this.this$0.xh().f37452a;
            }
        });
        this.mEditPresetIndex = -1;
        this.mLocationCheckFragment = kotlin.b.b(new yf0.a<DeviceLocationCheckFragment>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripDetailActivity$mLocationCheckFragment$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final DeviceLocationCheckFragment invoke() {
                return DeviceLocationCheckFragment.INSTANCE.a(this.this$0);
            }
        });
        this.mColorBlack = kotlin.b.a(LazyThreadSafetyMode.NONE, new yf0.a<Integer>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripDetailActivity$mColorBlack$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf(this.this$0.getResources().getColor(R.color.common_iot_dark_black));
            }
        });
        bg0.a aVar = bg0.a.f1272a;
        this.mIsSupportLightingEffectObservable = new b(Boolean.TRUE, this);
    }

    private final DeviceLocationCheckFragment Ai() {
        return (DeviceLocationCheckFragment) this.mLocationCheckFragment.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bi() {
        List<MultiFeaturesGridView.FeatureData> listQi = qi();
        int i11 = listQi.size() != 4 ? 3 : 4;
        MultiFeaturesGridView multiFeaturesGridView = wh().f37443a;
        multiFeaturesGridView.f(i11);
        multiFeaturesGridView.setFeatureData(listQi);
        multiFeaturesGridView.setOnFeatureItemClickListener(this);
    }

    private final boolean Ci() {
        IoTLightStripDevice ioTLightStripDevice = this.mLightStripDevice;
        return ioTLightStripDevice != null && ioTLightStripDevice.isLightingEffectEnabled();
    }

    private final boolean Di() {
        if (!yh().p1() || yh().l1()) {
            return false;
        }
        IoTLightStripDevice ioTLightStripDevice = this.mLightStripDevice;
        return ioTLightStripDevice != null ? kotlin.jvm.internal.j.c(ioTLightStripDevice.isMusicRhythmEnable(), Boolean.TRUE) : false;
    }

    public static final void Ei(Context context, String str) {
        INSTANCE.a(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fi(LightStripDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Pair<Integer, Integer> pairRi = this$0.ri();
        this$0.Ki(pairRi.component1().intValue(), pairRi.component2().intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public final void Gi() {
        f0.y(this, getString(R.string.common_waiting));
        BaseALIoTDevice baseALIoTDeviceTh = getMBaseALIoTDevice();
        boolean z11 = false;
        if (baseALIoTDeviceTh != null && baseALIoTDeviceTh.isUserRoleTypeDevice()) {
            z11 = true;
        }
        if (z11) {
            LightStripDetailViewModel lightStripDetailViewModelYh = yh();
            BaseALIoTDevice baseALIoTDeviceTh2 = getMBaseALIoTDevice();
            String deviceIdMD5 = baseALIoTDeviceTh2 != null ? baseALIoTDeviceTh2.getDeviceIdMD5() : null;
            if (deviceIdMD5 == null) {
                deviceIdMD5 = "";
            }
            if (!lightStripDetailViewModelYh.q1(deviceIdMD5)) {
                f0.j();
                vt.b.o(this);
                return;
            }
        }
        ze0.q<TDPIoTDevice> qVarO0 = yh().v1(getMBaseALIoTDevice()).o0(bf0.a.a());
        final yf0.l<TDPIoTDevice, pf0.j> lVar = new yf0.l<TDPIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripDetailActivity$performMusicRhythmFeatureClick$1

            /* JADX INFO: compiled from: LightStripDetailActivity.kt */
            @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/devices/lightstrip/view/LightStripDetailActivity$performMusicRhythmFeatureClick$1$a", "Lvt/b$o;", "Lpf0/j;", "a", AbstractAuthentication.cancel, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a implements b.o {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ LightStripDetailActivity f40227a;

                a(LightStripDetailActivity lightStripDetailActivity) {
                    this.f40227a = lightStripDetailActivity;
                }

                @Override // vt.b.o
                public void a() {
                    this.f40227a.Gi();
                    this.f40227a.retryMusicRhythmTimes++;
                }

                @Override // vt.b.o
                public void cancel() {
                    this.f40227a.retryMusicRhythmTimes = 0;
                }
            }

            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TDPIoTDevice tDPIoTDevice) {
                invoke2(tDPIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TDPIoTDevice tDPIoTDevice) {
                f0.j();
                String ip2 = tDPIoTDevice.getIp();
                boolean z12 = false;
                if (ip2 == null || ip2.length() == 0) {
                    LightStripDetailActivity lightStripDetailActivity = this.this$0;
                    vt.b.h(lightStripDetailActivity, lightStripDetailActivity.retryMusicRhythmTimes, new a(this.this$0));
                    return;
                }
                BaseALIoTDevice mBaseALIoTDevice = this.this$0.getMBaseALIoTDevice();
                if (mBaseALIoTDevice != null && mBaseALIoTDevice.isUserRoleTypeDevice()) {
                    z12 = true;
                }
                if (z12) {
                    MusicPhoneRhythmActivity.eh(this.this$0, tDPIoTDevice.getDeviceIdMd5(), tDPIoTDevice.getIp());
                } else {
                    MusicPhoneRhythmActivity.eh(this.this$0, tDPIoTDevice.getDeviceIdMd5(), null);
                }
            }
        };
        df0.g<? super TDPIoTDevice> gVar = new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.h
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripDetailActivity.Hi(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripDetailActivity$performMusicRhythmFeatureClick$2

            /* JADX INFO: compiled from: LightStripDetailActivity.kt */
            @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/devices/lightstrip/view/LightStripDetailActivity$performMusicRhythmFeatureClick$2$a", "Lvt/b$o;", "Lpf0/j;", "a", AbstractAuthentication.cancel, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a implements b.o {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ LightStripDetailActivity f40228a;

                a(LightStripDetailActivity lightStripDetailActivity) {
                    this.f40228a = lightStripDetailActivity;
                }

                @Override // vt.b.o
                public void a() {
                    this.f40228a.Gi();
                    this.f40228a.retryMusicRhythmTimes++;
                }

                @Override // vt.b.o
                public void cancel() {
                    this.f40228a.retryMusicRhythmTimes = 0;
                }
            }

            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                f0.j();
                LightStripDetailActivity lightStripDetailActivity = this.this$0;
                vt.b.h(lightStripDetailActivity, lightStripDetailActivity.retryMusicRhythmTimes, new a(this.this$0));
            }
        };
        qVarO0.N0(gVar, new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.i
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripDetailActivity.Ii(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ii(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Ji(List<? extends LightStateBean> list) {
        xh().f37453b.o(LightingEffectFactory.f40185a.f(list));
        if (Di()) {
            return;
        }
        Ri();
    }

    private final void Ki(int i11, int i12) {
        if (this.mIsPresetGuideShown) {
            RelativeLayout.LayoutParams layoutParams = this.lp;
            View view = null;
            if (layoutParams == null) {
                kotlin.jvm.internal.j.y("lp");
                layoutParams = null;
            }
            layoutParams.leftMargin = i11;
            RelativeLayout.LayoutParams layoutParams2 = this.lp;
            if (layoutParams2 == null) {
                kotlin.jvm.internal.j.y("lp");
                layoutParams2 = null;
            }
            layoutParams2.topMargin = i12;
            ViewGroup viewGroup = this.contentView;
            if (viewGroup == null) {
                kotlin.jvm.internal.j.y("contentView");
                viewGroup = null;
            }
            View view2 = this.guideView;
            if (view2 == null) {
                kotlin.jvm.internal.j.y("guideView");
                view2 = null;
            }
            viewGroup.removeView(view2);
            ViewGroup viewGroup2 = this.contentView;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.j.y("contentView");
                viewGroup2 = null;
            }
            View view3 = this.guideView;
            if (view3 == null) {
                kotlin.jvm.internal.j.y("guideView");
            } else {
                view = view3;
            }
            viewGroup2.addView(view);
        }
    }

    private final void Li(boolean z11) {
        this.mIsSupportLightingEffectObservable.a(this, f40215i1[0], Boolean.valueOf(z11));
    }

    private final void Mi() {
        if (getSupportFragmentManager().findFragmentByTag("EditAutoDialog") != null) {
            return;
        }
        EditAutoDialog editAutoDialogTc = EditAutoDialog.Tc(vi());
        editAutoDialogTc.Vc(this);
        editAutoDialogTc.show(getSupportFragmentManager(), "EditAutoDialog");
        this.mEditAutoLightDialog = editAutoDialogTc;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void Ni(int i11, int i12, LightStateBean lightStateBean) {
        if (this.mIsPresetGuideShown) {
            return;
        }
        View viewFindViewById = findViewById(android.R.id.content);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(android.R.id.content)");
        this.contentView = (ViewGroup) viewFindViewById;
        LightingEffectBaseView lightingEffectBaseView = null;
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_light_strip_guide_page, null, false);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater, …_guide_page, null, false)");
        LayoutLightStripGuidePageBinding layoutLightStripGuidePageBinding = (LayoutLightStripGuidePageBinding) viewDataBindingInflate;
        this.mPresetGuideBinding = layoutLightStripGuidePageBinding;
        if (layoutLightStripGuidePageBinding == null) {
            kotlin.jvm.internal.j.y("mPresetGuideBinding");
            layoutLightStripGuidePageBinding = null;
        }
        View root = layoutLightStripGuidePageBinding.getRoot();
        kotlin.jvm.internal.j.g(root, "mPresetGuideBinding.root");
        this.guideView = root;
        LayoutLightStripGuidePageBinding layoutLightStripGuidePageBinding2 = this.mPresetGuideBinding;
        if (layoutLightStripGuidePageBinding2 == null) {
            kotlin.jvm.internal.j.y("mPresetGuideBinding");
            layoutLightStripGuidePageBinding2 = null;
        }
        WaveView waveView = layoutLightStripGuidePageBinding2.f37474k;
        kotlin.jvm.internal.j.g(waveView, "mPresetGuideBinding.waveView");
        this.waveView = waveView;
        if (waveView == null) {
            kotlin.jvm.internal.j.y("waveView");
            waveView = null;
        }
        waveView.setColor(getResources().getColor(R.color.white));
        LayoutLightStripGuidePageBinding layoutLightStripGuidePageBinding3 = this.mPresetGuideBinding;
        if (layoutLightStripGuidePageBinding3 == null) {
            kotlin.jvm.internal.j.y("mPresetGuideBinding");
            layoutLightStripGuidePageBinding3 = null;
        }
        RelativeLayout relativeLayout = layoutLightStripGuidePageBinding3.f37470e;
        kotlin.jvm.internal.j.g(relativeLayout, "mPresetGuideBinding.rlTop");
        this.rlTop = relativeLayout;
        LayoutLightStripGuidePageBinding layoutLightStripGuidePageBinding4 = this.mPresetGuideBinding;
        if (layoutLightStripGuidePageBinding4 == null) {
            kotlin.jvm.internal.j.y("mPresetGuideBinding");
            layoutLightStripGuidePageBinding4 = null;
        }
        TextView textView = layoutLightStripGuidePageBinding4.f37473i;
        kotlin.jvm.internal.j.g(textView, "mPresetGuideBinding.tvGuideTips");
        this.tvGuideTips = textView;
        ViewGroup viewGroup = this.contentView;
        if (viewGroup == null) {
            kotlin.jvm.internal.j.y("contentView");
            viewGroup = null;
        }
        View view = this.guideView;
        if (view == null) {
            kotlin.jvm.internal.j.y("guideView");
            view = null;
        }
        viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
        View view2 = this.rlTop;
        if (view2 == null) {
            kotlin.jvm.internal.j.y("rlTop");
            view2 = null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        this.lp = layoutParams2;
        if (layoutParams2 == null) {
            kotlin.jvm.internal.j.y("lp");
            layoutParams2 = null;
        }
        layoutParams2.leftMargin = i11;
        RelativeLayout.LayoutParams layoutParams3 = this.lp;
        if (layoutParams3 == null) {
            kotlin.jvm.internal.j.y("lp");
            layoutParams3 = null;
        }
        layoutParams3.topMargin = i12;
        WaveView waveView2 = this.waveView;
        if (waveView2 == null) {
            kotlin.jvm.internal.j.y("waveView");
            waveView2 = null;
        }
        waveView2.setDuration(1800L);
        WaveView waveView3 = this.waveView;
        if (waveView3 == null) {
            kotlin.jvm.internal.j.y("waveView");
            waveView3 = null;
        }
        waveView3.j();
        View view3 = this.guideView;
        if (view3 == null) {
            kotlin.jvm.internal.j.y("guideView");
            view3 = null;
        }
        view3.setOnTouchListener(new View.OnTouchListener() { // from class: com.tplink.iot.devices.lightstrip.view.n
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view4, MotionEvent motionEvent) {
                return LightStripDetailActivity.Oi(view4, motionEvent);
            }
        });
        LightingEffectData lightingEffectData = lightStateBean.getLightingEffectData();
        if (lightingEffectData != null) {
            List<Integer> listV = cr.d.v(lightingEffectData);
            if (cr.d.r(lightingEffectData)) {
                Pair<List<Integer>, List<Integer>> pairG = LightingEffectFactory.f40185a.g(listV);
                List<Integer> listComponent1 = pairG.component1();
                List<Integer> listComponent2 = pairG.component2();
                LayoutLightStripGuidePageBinding layoutLightStripGuidePageBinding5 = this.mPresetGuideBinding;
                if (layoutLightStripGuidePageBinding5 == null) {
                    kotlin.jvm.internal.j.y("mPresetGuideBinding");
                    layoutLightStripGuidePageBinding5 = null;
                }
                ColorPaintingRingView colorPaintingRingView = layoutLightStripGuidePageBinding5.f37469d;
                colorPaintingRingView.k(listComponent1, listComponent2);
                kotlin.jvm.internal.j.g(colorPaintingRingView, "this");
                this.mPresetExampleView = colorPaintingRingView;
            } else {
                PredefinedEffectsItem predefinedEffectsItemB = PredefinedEffectsAdapter.INSTANCE.b(lightingEffectData.name);
                Integer num = lightingEffectData.custom;
                if (num == null || num.intValue() != 0 || predefinedEffectsItemB == null) {
                    LayoutLightStripGuidePageBinding layoutLightStripGuidePageBinding6 = this.mPresetGuideBinding;
                    if (layoutLightStripGuidePageBinding6 == null) {
                        kotlin.jvm.internal.j.y("mPresetGuideBinding");
                        layoutLightStripGuidePageBinding6 = null;
                    }
                    ColorEffectPlateView colorEffectPlateView = layoutLightStripGuidePageBinding6.f37468c;
                    colorEffectPlateView.k(listV);
                    kotlin.jvm.internal.j.g(colorEffectPlateView, "this");
                    this.mPresetExampleView = colorEffectPlateView;
                } else {
                    LayoutLightStripGuidePageBinding layoutLightStripGuidePageBinding7 = this.mPresetGuideBinding;
                    if (layoutLightStripGuidePageBinding7 == null) {
                        kotlin.jvm.internal.j.y("mPresetGuideBinding");
                        layoutLightStripGuidePageBinding7 = null;
                    }
                    CircleEffectImageView circleEffectImageView = layoutLightStripGuidePageBinding7.f37467b;
                    circleEffectImageView.setImageResource(predefinedEffectsItemB.getImgId());
                    kotlin.jvm.internal.j.g(circleEffectImageView, "this");
                    this.mPresetExampleView = circleEffectImageView;
                }
            }
        } else {
            LayoutLightStripGuidePageBinding layoutLightStripGuidePageBinding8 = this.mPresetGuideBinding;
            if (layoutLightStripGuidePageBinding8 == null) {
                kotlin.jvm.internal.j.y("mPresetGuideBinding");
                layoutLightStripGuidePageBinding8 = null;
            }
            SelectableColorPointView selectableColorPointView = layoutLightStripGuidePageBinding8.f37472g;
            selectableColorPointView.setColor(cr.d.y(lightStateBean, null, 1, null));
            kotlin.jvm.internal.j.g(selectableColorPointView, "this");
            this.mPresetExampleView = selectableColorPointView;
        }
        LightingEffectBaseView lightingEffectBaseView2 = this.mPresetExampleView;
        if (lightingEffectBaseView2 == null) {
            kotlin.jvm.internal.j.y("mPresetExampleView");
            lightingEffectBaseView2 = null;
        }
        lightingEffectBaseView2.setVisibility(0);
        LayoutLightStripGuidePageBinding layoutLightStripGuidePageBinding9 = this.mPresetGuideBinding;
        if (layoutLightStripGuidePageBinding9 == null) {
            kotlin.jvm.internal.j.y("mPresetGuideBinding");
            layoutLightStripGuidePageBinding9 = null;
        }
        layoutLightStripGuidePageBinding9.f37466a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                LightStripDetailActivity.Pi(this.f40274a, view4);
            }
        });
        LightingEffectBaseView lightingEffectBaseView3 = this.mPresetExampleView;
        if (lightingEffectBaseView3 == null) {
            kotlin.jvm.internal.j.y("mPresetExampleView");
        } else {
            lightingEffectBaseView = lightingEffectBaseView3;
        }
        lightingEffectBaseView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                LightStripDetailActivity.Qi(this.f40276a, view4);
            }
        });
        this.mIsPresetGuideShown = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Oi(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pi(LightStripDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        LightingEffectBaseView lightingEffectBaseView = this$0.mPresetExampleView;
        LightingEffectBaseView lightingEffectBaseView2 = null;
        if (lightingEffectBaseView == null) {
            kotlin.jvm.internal.j.y("mPresetExampleView");
            lightingEffectBaseView = null;
        }
        if (lightingEffectBaseView.isSelected()) {
            this$0.ti();
            return;
        }
        LayoutLightStripGuidePageBinding layoutLightStripGuidePageBinding = this$0.mPresetGuideBinding;
        if (layoutLightStripGuidePageBinding == null) {
            kotlin.jvm.internal.j.y("mPresetGuideBinding");
            layoutLightStripGuidePageBinding = null;
        }
        layoutLightStripGuidePageBinding.f37466a.setText(R.string.action_got_it);
        TextView textView = this$0.tvGuideTips;
        if (textView == null) {
            kotlin.jvm.internal.j.y("tvGuideTips");
            textView = null;
        }
        textView.setText(R.string.detail_page_guide_preset_tips2);
        LightingEffectBaseView lightingEffectBaseView3 = this$0.mPresetExampleView;
        if (lightingEffectBaseView3 == null) {
            kotlin.jvm.internal.j.y("mPresetExampleView");
            lightingEffectBaseView3 = null;
        }
        lightingEffectBaseView3.setSelected(true, true);
        LightingEffectBaseView lightingEffectBaseView4 = this$0.mPresetExampleView;
        if (lightingEffectBaseView4 == null) {
            kotlin.jvm.internal.j.y("mPresetExampleView");
        } else {
            lightingEffectBaseView2 = lightingEffectBaseView4;
        }
        lightingEffectBaseView2.d(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qi(LightStripDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.colorPointClickCount != 0) {
            this$0.ti();
            this$0.xh().f37453b.e(1);
            return;
        }
        LayoutLightStripGuidePageBinding layoutLightStripGuidePageBinding = this$0.mPresetGuideBinding;
        TextView textView = null;
        if (layoutLightStripGuidePageBinding == null) {
            kotlin.jvm.internal.j.y("mPresetGuideBinding");
            layoutLightStripGuidePageBinding = null;
        }
        layoutLightStripGuidePageBinding.f37466a.setText(R.string.action_got_it);
        LightingEffectBaseView lightingEffectBaseView = this$0.mPresetExampleView;
        if (lightingEffectBaseView == null) {
            kotlin.jvm.internal.j.y("mPresetExampleView");
            lightingEffectBaseView = null;
        }
        lightingEffectBaseView.setSelected(true, true);
        LightingEffectBaseView lightingEffectBaseView2 = this$0.mPresetExampleView;
        if (lightingEffectBaseView2 == null) {
            kotlin.jvm.internal.j.y("mPresetExampleView");
            lightingEffectBaseView2 = null;
        }
        lightingEffectBaseView2.d(true);
        TextView textView2 = this$0.tvGuideTips;
        if (textView2 == null) {
            kotlin.jvm.internal.j.y("tvGuideTips");
        } else {
            textView = textView2;
        }
        textView.setText(R.string.detail_page_guide_preset_tips2);
        this$0.xh().f37453b.e(1);
        this$0.colorPointClickCount++;
    }

    private final void Ri() {
        List<? extends LightStateBean> list;
        if (this.mIsPresetGuideShown || (list = this.mPresetList) == null) {
            return;
        }
        boolean z11 = false;
        boolean z12 = uh().f25746y.getCurrentStatus() == ScrollLayout.Status.CLOSED;
        if (r10.d.H0().n0() || z12) {
            return;
        }
        BaseALIoTDevice baseALIoTDeviceTh = getMBaseALIoTDevice();
        if (baseALIoTDeviceTh != null && baseALIoTDeviceTh.isDeviceOn()) {
            z11 = true;
        }
        if (!z11 || list.size() < 2) {
            return;
        }
        r10.d.H0().Q1(true);
        final LightStateBean lightStateBean = list.get(1);
        xh().f37453b.post(new Runnable() { // from class: com.tplink.iot.devices.lightstrip.view.l
            @Override // java.lang.Runnable
            public final void run() {
                LightStripDetailActivity.Si(this.f40469a, lightStateBean);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Si(LightStripDetailActivity this$0, LightStateBean lightStateBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(lightStateBean, "$lightStateBean");
        Pair<Integer, Integer> pairRi = this$0.ri();
        this$0.Ni(pairRi.component1().intValue(), pairRi.component2().intValue(), lightStateBean);
    }

    private final void Ti() {
        int color = getResources().getColor(R.color.white);
        ActivityBaseIotDeviceDetailBinding activityBaseIotDeviceDetailBindingUh = uh();
        activityBaseIotDeviceDetailBindingUh.f25740q.setImageResource(2131234076);
        activityBaseIotDeviceDetailBindingUh.f25743v.setImageResource(R.mipmap.ic_setting_white);
        activityBaseIotDeviceDetailBindingUh.B.setTextColor(color);
        activityBaseIotDeviceDetailBindingUh.f25747z.setTextColor(color);
        activityBaseIotDeviceDetailBindingUh.f25747z.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_gray, null), (Drawable) null, (Drawable) null, (Drawable) null);
        zi().setStatusAndBrightness(false, 0, 0);
        xi().setStatusAndBrightness(false, 0);
        Zi(null, color, false);
    }

    private final void Ui(IoTLightStripDevice ioTLightStripDevice) {
        int iYi = yi();
        ActivityBaseIotDeviceDetailBinding activityBaseIotDeviceDetailBindingUh = uh();
        activityBaseIotDeviceDetailBindingUh.f25740q.setImageResource(2131233293);
        activityBaseIotDeviceDetailBindingUh.f25743v.setImageResource(R.mipmap.ic_setting_black);
        activityBaseIotDeviceDetailBindingUh.B.setTextColor(iYi);
        activityBaseIotDeviceDetailBindingUh.f25747z.setTextColor(iYi);
        activityBaseIotDeviceDetailBindingUh.f25747z.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_black, null), (Drawable) null, (Drawable) null, (Drawable) null);
        if (Ci()) {
            hj();
            return;
        }
        int iX = cr.d.x(new LightStateBean(ioTLightStripDevice.getHue(), ioTLightStripDevice.getSaturation(), ioTLightStripDevice.getColorTemp(), ioTLightStripDevice.getBrightness()), getMDeviceIdMD5());
        Zi(null, iYi, false);
        Yi(kotlin.collections.q.d(Integer.valueOf(iX)), ioTLightStripDevice.getBrightness(), oi(ioTLightStripDevice.getColorTemp(), ioTLightStripDevice.getColorTempRange()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vi(LightStripDetailActivity this$0, IoTLightStripDevice ioTLightStripDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("IoTLightStripDevice LightStripBriefInfo: ");
        sb2.append(ioTLightStripDevice != null ? g80.l.c(ioTLightStripDevice) : null);
        qb0.a.q("LightStrip", sb2.toString());
        this$0.mLightStripDevice = ioTLightStripDevice;
        this$0.gj();
        this$0.aj(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wi(LightStripDetailActivity this$0, ThingUsage thingUsage) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (thingUsage != null) {
            ThingUsageView thingUsageView = this$0.wh().f37445c;
            kotlin.jvm.internal.j.g(thingUsageView, "mBottomExtBinding.thingUsageView");
            thingUsageView.o(thingUsage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xi(LightStripDetailActivity this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mPresetList = list;
        if (list != null) {
            this$0.Ji(list);
        }
    }

    private final void Yi(List<Integer> list, int i11, int i12) {
        zi().n(list);
        xi().f(list);
        zi().setStatusAndBrightness(true, i11, i12);
        xi().setStatusAndBrightness(true, i11);
    }

    private final void Zi(String str, int i11, boolean z11) {
        TextView updateEffectNameTv$lambda$19 = xh().f37458g;
        kotlin.jvm.internal.j.g(updateEffectNameTv$lambda$19, "updateEffectNameTv$lambda$19");
        updateEffectNameTv$lambda$19.setVisibility(z11 ^ true ? 4 : 0);
        if (str == null) {
            str = "";
        }
        updateEffectNameTv$lambda$19.setText(str);
        updateEffectNameTv$lambda$19.setTextColor(i11);
    }

    private final void aj(boolean z11) {
        IoTLightStripDevice ioTLightStripDevice = this.mLightStripDevice;
        if (!Di() || z11) {
            uh().B.setVisibility(0);
            uh().A.setVisibility(8);
            ImageView imageView = uh().f25741r;
            kotlin.jvm.internal.j.g(imageView, "mBinding.ivBg");
            imageView.setVisibility(8);
            uh().B.setText(yh().Y().getValue());
            xh().f37456e.setVisibility(0);
            xh().f37457f.setVisibility(8);
            if (yh().p1()) {
                wh().f37443a.setFeatureIconAlpha(4, 1.0f);
                return;
            }
            return;
        }
        uh().B.setVisibility(8);
        uh().A.setVisibility(0);
        uh().A.setText(vt.b.e(ioTLightStripDevice != null ? ioTLightStripDevice.getMusicRhythmMode() : null));
        ImageView imageView2 = uh().f25741r;
        kotlin.jvm.internal.j.g(imageView2, "mBinding.ivBg");
        imageView2.setVisibility(0);
        xh().f37456e.setVisibility(8);
        xh().f37457f.setVisibility(0);
        wh().f37443a.setFeatureIconAlpha(4, 0.4f);
        uh().f25741r.setBackgroundResource(R.mipmap.music_rhythm_main_bg);
        vt.b.p(xh().f37454c, ioTLightStripDevice != null ? ioTLightStripDevice.getMusicRhythmMode() : null);
        xh().f37455d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LightStripDetailActivity.bj(this.f40467a, view);
            }
        });
        Ti();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bj(final LightStripDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        vt.b.n(this$0, new b.q() { // from class: com.tplink.iot.devices.lightstrip.view.m
            @Override // vt.b.q
            public final void a() {
                LightStripDetailActivity.cj(this.f40471a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cj(final LightStripDetailActivity this$0) {
        ze0.q<Boolean> qVarG;
        ze0.q<Boolean> qVarE;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.aj(true);
        ze0.q<Boolean> qVarJ1 = this$0.yh().J1();
        if (qVarJ1 == null || (qVarG = qVarJ1.G(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.d
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripDetailActivity.dj(this.f40278a, (Boolean) obj);
            }
        })) == null || (qVarE = qVarG.E(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.e
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripDetailActivity.ej(this.f40280a, (Throwable) obj);
            }
        })) == null) {
            return;
        }
        qVarE.L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dj(LightStripDetailActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.yh().u1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ej(LightStripDetailActivity this$0, Throwable th2) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.yh().u1();
    }

    private final void fj(boolean z11) {
        LightingEffectPresetLayout lightingEffectPresetLayout = xh().f37453b;
        kotlin.jvm.internal.j.g(lightingEffectPresetLayout, "mContentExtBinding.lightingEffectPreset");
        lightingEffectPresetLayout.setVisibility(0);
        if (z11) {
            return;
        }
        si();
    }

    private final void gj() {
        IoTLightStripDevice ioTLightStripDevice = this.mLightStripDevice;
        if (!(ioTLightStripDevice != null && ioTLightStripDevice.isDeviceOn())) {
            Ti();
            fj(false);
            ti();
        } else {
            Ui(ioTLightStripDevice);
            fj(true);
            if (Di()) {
                return;
            }
            Ri();
        }
    }

    private final void hj() {
        PredefinedEffectsItem predefinedEffectsItemB;
        String title;
        IoTLightStripDevice ioTLightStripDevice = this.mLightStripDevice;
        LightingEffectData lightingEffectData = ioTLightStripDevice != null ? ioTLightStripDevice.getLightingEffectData() : null;
        if (lightingEffectData == null) {
            Yi(kotlin.collections.r.i(), 100, 0);
            Zi(null, yi(), false);
            return;
        }
        if (!kotlin.jvm.internal.j.c(lightingEffectData.f67957id, this.mSelectedPresetId)) {
            si();
        }
        Yi(cr.d.w(lightingEffectData), cr.d.q(lightingEffectData), 0);
        String str = lightingEffectData.name;
        Integer num = lightingEffectData.custom;
        if (num != null && num.intValue() == 0 && str != null && (predefinedEffectsItemB = PredefinedEffectsAdapter.INSTANCE.b(str)) != null && (title = predefinedEffectsItemB.getTitle()) != null) {
            str = title;
        }
        Zi(str, yi(), true);
    }

    private final int oi(int originColorTemp, int[] colorTempRange) {
        if (originColorTemp == 0 || !jr.b.l(colorTempRange, yh().n1())) {
            return originColorTemp;
        }
        Zi(getString(R.string.color_temperature_daylight), yi(), true);
        return 0;
    }

    private final void pi(ir.a aVar) {
        if (aVar instanceof NormalColorItem) {
            yh().F1(((NormalColorItem) aVar).getLightStateBean());
            return;
        }
        if (aVar instanceof ColorPaintingItem) {
            LightingEffectData presetLightingEffectData = ((ColorPaintingItem) aVar).getPresetLightingEffectData();
            if (presetLightingEffectData != null) {
                yh().G1(presetLightingEffectData);
                return;
            }
            return;
        }
        if (aVar instanceof CustomizedEffectsItem) {
            LightingEffectData presetLightingEffectData2 = ((CustomizedEffectsItem) aVar).getPresetLightingEffectData();
            if (presetLightingEffectData2 != null) {
                yh().G1(presetLightingEffectData2);
                return;
            }
            return;
        }
        if (aVar instanceof PredefinedEffectsItem) {
            PredefinedEffectsItem predefinedEffectsItem = (PredefinedEffectsItem) aVar;
            if (predefinedEffectsItem.getIsDaylight()) {
                LightStateBean daylightState = predefinedEffectsItem.getDaylightState();
                if (daylightState != null) {
                    yh().F1(daylightState);
                    return;
                }
                return;
            }
            LightingEffectData presetLightingEffectData3 = predefinedEffectsItem.getPresetLightingEffectData();
            if (presetLightingEffectData3 != null) {
                yh().G1(presetLightingEffectData3);
            }
        }
    }

    private final List<MultiFeaturesGridView.FeatureData> qi() {
        List<MultiFeaturesGridView.FeatureData> listN = kotlin.collections.r.n(new MultiFeaturesGridView.FeatureData(R.mipmap.plug_ic_schedule, R.string.plug_schedule, 0, null, 8, null), new MultiFeaturesGridView.FeatureData(R.mipmap.plug_ic_away, R.string.plug_mode_away, 1, null, 8, null), new MultiFeaturesGridView.FeatureData(R.mipmap.plug_ic_timer, R.string.plug_timer, 2, null, 8, null));
        if (yh().o1()) {
            listN.add(0, new MultiFeaturesGridView.FeatureData(2131234309, R.string.light_strip_effects, 3, null, 8, null));
        }
        if (yh().p1()) {
            listN.add(0, new MultiFeaturesGridView.FeatureData(R.mipmap.music_rhythm, R.string.music_rhythm, 4, null, 8, null));
        }
        return listN;
    }

    private final Pair<Integer, Integer> ri() {
        Rect rect = new Rect();
        xh().f37453b.getGlobalVisibleRect(rect);
        return pf0.h.a(Integer.valueOf((rect.left + wi(yh().m1() ? 124 : 66)) - wi(12)), Integer.valueOf(rect.top - wi(12)));
    }

    private final void si() {
        this.mSelectedPresetId = null;
        xh().f37453b.g();
    }

    private final void ti() {
        if (this.mIsPresetGuideShown) {
            this.mIsPresetGuideShown = false;
            WaveView waveView = this.waveView;
            View view = null;
            if (waveView == null) {
                kotlin.jvm.internal.j.y("waveView");
                waveView = null;
            }
            waveView.k();
            ViewGroup viewGroup = this.contentView;
            if (viewGroup == null) {
                kotlin.jvm.internal.j.y("contentView");
                viewGroup = null;
            }
            View view2 = this.guideView;
            if (view2 == null) {
                kotlin.jvm.internal.j.y("guideView");
            } else {
                view = view2;
            }
            viewGroup.removeView(view);
        }
    }

    private final void ui(int i11, LightStateBean lightStateBean) {
        EditPresetRule editPresetRule = new EditPresetRule();
        editPresetRule.setIndex(i11);
        editPresetRule.setState(lightStateBean);
        yh().V0(editPresetRule);
    }

    private final String vi() {
        IoTLightStripDevice ioTLightStripDevice = this.mLightStripDevice;
        String autoMode = ioTLightStripDevice != null ? ioTLightStripDevice.getAutoMode() : null;
        return autoMode == null ? AutoLightBean.MODE_LIGHT_TRACK : autoMode;
    }

    private final int wi(int i11) {
        return (int) TypedValue.applyDimension(1, i11, getResources().getDisplayMetrics());
    }

    private final LightStripDetailBgLayout xi() {
        return (LightStripDetailBgLayout) this.mBackground.getValue();
    }

    private final int yi() {
        return ((Number) this.mColorBlack.getValue()).intValue();
    }

    private final LightStripControllerLayout zi() {
        return (LightStripControllerLayout) this.mLightStripController.getValue();
    }

    @Override // com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment.b
    public void Bf(LightStateBean lightStateBean) {
        LightStripLightSettingsFragment.b.a.a(this, lightStateBean);
    }

    @Override // com.tplink.iot.devicecommon.view.DeviceLocationCheckFragment.b
    public void C1() {
        xh().f37453b.j();
        yh().z1(new AutoLightBean(true, vi()));
        Mi();
    }

    @Override // com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment.b
    public void C2(LightStateBean lightStateBean) {
        int i11 = this.mEditPresetIndex;
        if (i11 == -1 || lightStateBean == null) {
            return;
        }
        ui(i11, lightStateBean);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    protected void Dh(zy.n<CloudConnectStateResult> nVar) {
        super.Dh(nVar);
        uh().f25731c.post(new Runnable() { // from class: com.tplink.iot.devices.lightstrip.view.k
            @Override // java.lang.Runnable
            public final void run() {
                LightStripDetailActivity.Fi(this.f40468a);
            }
        });
    }

    @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout.a
    public void Fe(ir.a data, int i11) {
        kotlin.jvm.internal.j.h(data, "data");
        this.mSelectedPresetId = ir.b.a(data);
        if (!data.getIsSelected()) {
            if (i11 != xh().f37453b.getSelectedPresetEffectPos()) {
                pi(data);
            }
            xh().f37453b.k(i11);
        } else {
            if (getSupportFragmentManager().findFragmentByTag("LightSettingDialogFragment") != null) {
                return;
            }
            this.mEditPresetIndex = i11;
            List<LightStateBean> value = yh().c1().getValue();
            LightStripLightSettingsFragment lightStripLightSettingsFragmentA = LightStripLightSettingsFragment.INSTANCE.a(getMDeviceIdMD5(), 1, value != null ? (LightStateBean) CollectionsKt___CollectionsKt.O(value, i11) : null);
            lightStripLightSettingsFragmentA.de(this);
            lightStripLightSettingsFragmentA.show(getSupportFragmentManager(), "LightSettingDialogFragment");
        }
    }

    @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout.a
    public void O5() {
        Mi();
    }

    @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout.a
    public void P() {
        Ai().Vc(getMDeviceIdMD5());
    }

    @Override // com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment.b
    public void Q6(LightStateBean lightStateBean) {
        LightStripLightSettingsFragment.b.a.d(this, lightStateBean);
    }

    @Override // com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment.b
    public void Sf(String str) {
        LightStripLightSettingsFragment.b.a.b(this, str);
    }

    @Override // com.tplink.libbaseui.base.widget.lightstrip.LightStripControllerLayout.a
    public void Z(boolean z11) {
        yh().C1(z11);
        uo.i.e(getMDeviceIdMD5(), z11);
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog.a
    public void c9(String str) {
        if (str != null) {
            yh().z1(new AutoLightBean(true, str));
        }
    }

    @Override // com.tplink.libbaseui.base.widget.lightstrip.LightStripControllerLayout.a
    public void i0(int i11, boolean z11) {
        if (Ci()) {
            yh().H1(i11, z11);
        } else {
            yh().B1(i11, z11);
        }
        if (z11) {
            uo.i.U(getMDeviceIdMD5(), i11);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void initView() {
        super.initView();
        NextEventFeature.INSTANCE.a(this, wh().f37444b).l(yh().getNextEventFeatureHelper());
        ImageView imageView = uh().f25741r;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivBg");
        imageView.setVisibility(8);
        uh().f25736i.addView(xi(), 0, new ViewGroup.LayoutParams(-1, -1));
        LightingEffectPresetLayout lightingEffectPresetLayout = xh().f37453b;
        lightingEffectPresetLayout.setAutoLightViewVisible(yh().m1());
        lightingEffectPresetLayout.setPresetCallback(this);
        lightingEffectPresetLayout.setDeviceIdMD5(getMDeviceIdMD5());
        Bi();
        zi().setControllerStateListener(this);
        Ai().pd(this);
    }

    @Override // com.tplink.libbaseui.base.widget.lightstrip.LightStripControllerLayout.a
    public void j1(int i11) {
        xi().setStatusAndBrightness(true, i11);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int lh() {
        return R.layout.layout_light_strip_detail_bottom_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void loadData() {
        if (yh().o1()) {
            yh().s1();
            yh().t1();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int mh() {
        return wh().f37443a.getFirstRowHeight();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int nh() {
        return R.layout.layout_light_strip_detail_content_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public Class<? extends AppCompatActivity> oh() {
        return LightStripSettingsActivity.class;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        yh().Z0();
        Li(yh().o1());
        if (yh().r1()) {
            yh().j1();
        }
        boolean zM1 = yh().m1();
        xh().f37453b.setAutoLightViewVisible(zM1);
        if (zM1) {
            yh().W0();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String ph() {
        String string = getString(R.string.bulb_param);
        kotlin.jvm.internal.j.g(string, "getString(R.string.bulb_param)");
        return string;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String qh() {
        String string = getString(R.string.iot_light_strips);
        kotlin.jvm.internal.j.g(string, "getString(R.string.iot_light_strips)");
        return string;
    }

    @Override // com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment.b
    public void r6(String str) {
        LightStripLightSettingsFragment.b.a.c(this, str);
    }

    @Override // com.tplink.iot.widget.viewgroup.MultiFeaturesGridView.e
    public void r7(int i11) {
        if (i11 == 0) {
            ScheduleListActivity.nh(this, getMDeviceIdMD5(), true);
            return;
        }
        if (i11 == 1) {
            gotoActivityByDeviceIdMD5(AwayModeActivity.class, getMDeviceIdMD5());
            return;
        }
        if (i11 == 2) {
            gotoActivityByDeviceIdMD5(TimerActivity.class, getMDeviceIdMD5());
            return;
        }
        if (i11 == 3) {
            gotoActivityByDeviceIdMD5(LightStripEffectsActivity.class, getMDeviceIdMD5());
        } else {
            if (i11 != 4) {
                return;
            }
            if (Di()) {
                vt.b.m(this);
            } else {
                Gi();
            }
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public EnumFeedbackCategory rh(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        return EnumFeedbackCategory.LIGHT_STRIP;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        yh().X0().observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightStripDetailActivity.Vi(this.f40272a, (IoTLightStripDevice) obj);
            }
        });
        yh().a1().observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightStripDetailActivity.Wi(this.f40463a, (ThingUsage) obj);
            }
        });
        yh().c1().observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightStripDetailActivity.Xi(this.f40464a, (List) obj);
            }
        });
    }
}
