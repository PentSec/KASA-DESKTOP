package com.tplink.iot.widget.viewgroup;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.devices.lightstrip.lightingeffect.LightingEffectFactory;
import com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment;
import com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog;
import com.tplink.libbaseui.base.widget.lightstrip.LightingEffectPointView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.events.EventConstants;
import hr.NormalColorItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: SmartLightingEffectPresetStatusView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 x2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002@DB'\b\u0007\u0012\u0006\u0010r\u001a\u00020q\u0012\n\b\u0002\u0010t\u001a\u0004\u0018\u00010s\u0012\b\b\u0002\u0010u\u001a\u00020\u0010¢\u0006\u0004\bv\u0010wJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0010H\u0002J\u0012\u0010\u0015\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u0016\u001a\u00020\u0004H\u0002J\b\u0010\u0017\u001a\u00020\u0004H\u0002J\b\u0010\u0018\u001a\u00020\u0004H\u0003J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0019J\u0016\u0010!\u001a\u00020\u00042\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eJ\u000e\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"J\u000e\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%J\u000e\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0019J\u000e\u0010*\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+J\u0006\u0010/\u001a\u00020.J\u0010\u00101\u001a\u00020\u00042\b\u00100\u001a\u0004\u0018\u00010.J\u0006\u00102\u001a\u00020\u0010J\u000e\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u0010J\u0006\u00105\u001a\u00020\u0004J\u0010\u00107\u001a\u00020\u00042\b\u00106\u001a\u0004\u0018\u00010%J\u0016\u00108\u001a\u00020\u00042\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001eJ\u0012\u00109\u001a\u00020\u00042\b\u00106\u001a\u0004\u0018\u00010%H\u0016J\u0018\u0010<\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:2\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010=\u001a\u00020\u0004H\u0016J\b\u0010>\u001a\u00020\u0004H\u0016R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010U\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010TR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010TR\u0014\u0010W\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010TR\u0016\u0010Y\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\\R\u0016\u0010_\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010^R\u0016\u0010`\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010XR\u0018\u0010c\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010dR\u0016\u0010g\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010^R\u0016\u0010j\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010l\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010iR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u001f0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010o¨\u0006y"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/SmartLightingEffectPresetStatusView;", "Landroid/widget/FrameLayout;", "Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetLayout$a;", "Lcom/tplink/libbaseui/base/view/colorbulb/EditAutoDialog$a;", "Lpf0/j;", "p", "o", "q", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightState", "g", "f", "j", "l", "i", "h", "", "actualIndex", "m", "pos", "n", "t", "v", "r", "s", "", "visible", "setSetLightingTextViewVisible", "can", "setCanEditStatus", "", "Lcom/tplinkra/iot/devices/common/LightState;", "presets", "setKasaLightStripPresets", "Landroidx/fragment/app/FragmentManager;", "fm", "setFragmentManager", "", "deviceIdMD5", "setDeviceIdMD5", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "setViewEnabled", "setAutoLightViewVisible", "Lcom/tplink/iot/widget/viewgroup/SmartLightingEffectPresetStatusView$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnPresetStatusChangedListener", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/bulb/DesiredStatesBean;", "getDesiredStates", "desiredStates", "setDesiredStates", "getPickedKasaPresetIndex", FirebaseAnalytics.Param.INDEX, "setKasaPickedPresetActualIndex", "k", "autoMode", "setAutoLightMode", "u", "c9", "Lir/a;", "data", "Fe", "P", "O5", "Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetLayout;", "a", "Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetLayout;", "mLightingEffectPresetLayout", "Landroid/widget/RelativeLayout;", "b", "Landroid/widget/RelativeLayout;", "mStatusLayout", "Landroid/widget/LinearLayout;", "c", "Landroid/widget/LinearLayout;", "mStatusInfoLayout", "Landroid/view/View;", "d", "Landroid/view/View;", "mMaskView", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightingEffectPointView;", "e", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightingEffectPointView;", "mLightingEffectPointView", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mBrightnessTv", "mAutoModeTv", "mSetLightingTv", "Ljava/lang/String;", "mDeviceIdMD5", "Landroidx/fragment/app/FragmentManager;", "mFragmentManager", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "mPickedLightState", "Z", "mIsAutoLight", "mAutoLightMode", "Lcom/tplink/libbaseui/base/view/colorbulb/EditAutoDialog;", "Lcom/tplink/libbaseui/base/view/colorbulb/EditAutoDialog;", "mEditAutoLightDialog", "Lcom/tplink/iot/widget/viewgroup/SmartLightingEffectPresetStatusView$b;", "mStatusChangedListener", "w", "mCanEditStatus", "x", "I", "mPickedKasaPresetIndex", "y", "mPendingPickedKasaPresetActualIndex", "", "z", "Ljava/util/List;", "mKasaLightStripPresets", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "B", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartLightingEffectPresetStatusView extends FrameLayout implements LightingEffectPresetLayout.a, EditAutoDialog.a {
    public Map<Integer, View> A;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LightingEffectPresetLayout mLightingEffectPresetLayout;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final RelativeLayout mStatusLayout;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LinearLayout mStatusInfoLayout;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final View mMaskView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LightingEffectPointView mLightingEffectPointView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final TextView mBrightnessTv;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final TextView mAutoModeTv;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final TextView mSetLightingTv;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private FragmentManager mFragmentManager;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private LightStateBean mPickedLightState;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mIsAutoLight;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private String mAutoLightMode;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private EditAutoDialog mEditAutoLightDialog;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private b mStatusChangedListener;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean mCanEditStatus;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int mPickedKasaPresetIndex;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int mPendingPickedKasaPresetActualIndex;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final List<LightState> mKasaLightStripPresets;

    /* JADX INFO: compiled from: SmartLightingEffectPresetStatusView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/SmartLightingEffectPresetStatusView$b;", "", "Lpf0/j;", "a", "P", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void P();

        void a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SmartLightingEffectPresetStatusView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(SmartLightingEffectPresetStatusView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.p();
    }

    private final void f() {
        this.mLightingEffectPresetLayout.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(LightStateBean lightStateBean) {
        qb0.a.q("LightStrip", "LightingEffectPresetStatusView setLightState: " + xc0.b.k(lightStateBean));
        this.mIsAutoLight = false;
        f();
        if (lightStateBean != null) {
            t(lightStateBean);
        } else {
            i();
        }
    }

    private final void h() {
        this.mPickedKasaPresetIndex = 0;
        this.mLightingEffectPresetLayout.k(0);
        ir.a aVarH = this.mLightingEffectPresetLayout.h(0);
        t(aVarH != null ? ir.b.c(aVarH) : null);
    }

    private final void i() {
        if (this.mPickedLightState == null) {
            h();
        }
    }

    private final void j() {
        if (this.mPickedKasaPresetIndex != -1) {
            return;
        }
        i();
    }

    private final void l(LightStateBean lightStateBean) {
        if (lightStateBean == null) {
            return;
        }
        String strC = null;
        if (lightStateBean.getLightingEffectData() != null) {
            LightingEffectData lightingEffectData = lightStateBean.getLightingEffectData();
            if (lightingEffectData != null) {
                strC = lightingEffectData.f67957id;
            }
        } else {
            strC = new NormalColorItem(cr.d.y(lightStateBean, null, 1, null), lightStateBean).c();
        }
        this.mLightingEffectPresetLayout.l(strC);
    }

    private final void m(int i11) {
        if (i11 == -1) {
            return;
        }
        Iterator<LightState> it = this.mKasaLightStripPresets.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i12 = -1;
                break;
            }
            Integer index = it.next().getIndex();
            if (index != null && i11 == index.intValue()) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 != -1) {
            n(i12);
        }
    }

    private final void n(int i11) {
        if (i11 == -1 || i11 >= this.mLightingEffectPresetLayout.getPresetCount()) {
            return;
        }
        this.mPickedKasaPresetIndex = i11;
        this.mLightingEffectPresetLayout.k(i11);
        ir.a aVarH = this.mLightingEffectPresetLayout.h(i11);
        t(aVarH != null ? ir.b.c(aVarH) : null);
    }

    private final void o() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null && fragmentManager.findFragmentByTag("EditAutoDialog") == null) {
            EditAutoDialog editAutoDialogTc = EditAutoDialog.Tc(this.mAutoLightMode);
            editAutoDialogTc.Vc(this);
            editAutoDialogTc.show(fragmentManager, "EditAutoDialog");
            this.mEditAutoLightDialog = editAutoDialogTc;
        }
    }

    private final void p() {
        if (this.mCanEditStatus) {
            if (this.mIsAutoLight) {
                o();
            } else {
                q();
            }
        }
    }

    private final void q() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null && fragmentManager.findFragmentByTag("LightSettingsFragment") == null) {
            LightStripLightSettingsFragment lightStripLightSettingsFragmentA = LightStripLightSettingsFragment.INSTANCE.a(this.mDeviceIdMD5, 1, this.mPickedLightState);
            lightStripLightSettingsFragmentA.Wd(false);
            lightStripLightSettingsFragmentA.ce(new SmartLightingEffectPresetStatusView$showLightSettingsDialog$1$1(this));
            lightStripLightSettingsFragmentA.show(fragmentManager, "LightSettingsFragment");
        }
    }

    private final void r() {
        this.mAutoModeTv.setText(kotlin.jvm.internal.j.c(this.mAutoLightMode, AutoLightBean.MODE_LIGHT_COMPENSATE) ? R.string.light_compensate : R.string.light_track);
    }

    @SuppressLint({"SetTextI18n"})
    private final void s() {
        LightStateBean lightStateBean = this.mPickedLightState;
        if (lightStateBean != null) {
            if (lightStateBean.getLightingEffectData() != null) {
                this.mLightingEffectPointView.h(1);
                this.mBrightnessTv.setText("");
                return;
            }
            this.mLightingEffectPointView.setColorAndUpdateContent(cr.d.y(lightStateBean, null, 1, null));
            this.mBrightnessTv.setText(lightStateBean.getBrightness() + '%' + com.tplink.libbaseui.base.utils.b.e(lightStateBean.getColorTemp()));
        }
    }

    private final void t(LightStateBean lightStateBean) {
        this.mPickedLightState = lightStateBean;
        v();
        b bVar = this.mStatusChangedListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    private final void v() {
        this.mAutoModeTv.setVisibility(this.mIsAutoLight ? 0 : 8);
        this.mStatusInfoLayout.setVisibility(this.mIsAutoLight ^ true ? 0 : 8);
        if (this.mIsAutoLight) {
            r();
        } else {
            s();
        }
    }

    @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout.a
    public void Fe(ir.a data, int i11) {
        kotlin.jvm.internal.j.h(data, "data");
        this.mIsAutoLight = false;
        this.mPickedKasaPresetIndex = i11;
        this.mLightingEffectPresetLayout.k(i11);
        t(ir.b.c(data));
    }

    @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout.a
    public void O5() {
        o();
    }

    @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout.a
    public void P() {
        v();
        b bVar = this.mStatusChangedListener;
        if (bVar != null) {
            bVar.P();
        }
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog.a
    public void c9(String str) {
        if (!(str == null || str.length() == 0)) {
            this.mIsAutoLight = true;
            this.mAutoLightMode = str;
        }
        v();
        b bVar = this.mStatusChangedListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final DesiredStatesBean getDesiredStates() {
        DesiredStatesBean desiredStatesBean = new DesiredStatesBean();
        desiredStatesBean.setOn(true);
        if (this.mIsAutoLight) {
            desiredStatesBean.setAuto(true);
            desiredStatesBean.setAutoMode(this.mAutoLightMode);
        } else {
            LightStateBean lightStateBean = this.mPickedLightState;
            if (lightStateBean != null) {
                if (lightStateBean.getLightingEffectData() != null) {
                    desiredStatesBean.setLightingEffectData(lightStateBean.getLightingEffectData());
                } else {
                    desiredStatesBean.setHue(lightStateBean.getHue());
                    desiredStatesBean.setSaturation(lightStateBean.getSaturation());
                    desiredStatesBean.setBrightness(lightStateBean.getBrightness());
                    desiredStatesBean.setColorTemp(lightStateBean.getColorTemp());
                }
            }
        }
        qb0.a.q("LightStrip", "LightingEffectPresetStatusView getDesiredStates: " + xc0.b.k(desiredStatesBean));
        return desiredStatesBean;
    }

    public final int getPickedKasaPresetIndex() {
        LightState lightState = (LightState) CollectionsKt___CollectionsKt.O(this.mKasaLightStripPresets, this.mPickedKasaPresetIndex);
        Integer index = lightState != null ? lightState.getIndex() : null;
        if (index == null) {
            return 0;
        }
        return index.intValue();
    }

    public final void k() {
        this.mIsAutoLight = true;
        this.mLightingEffectPresetLayout.j();
        v();
        b bVar = this.mStatusChangedListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final void setAutoLightMode(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        this.mAutoLightMode = str;
    }

    public final void setAutoLightViewVisible(boolean z11) {
        this.mLightingEffectPresetLayout.setAutoLightViewVisible(z11);
    }

    public final void setCanEditStatus(boolean z11) {
        this.mCanEditStatus = z11;
        if (z11) {
            return;
        }
        this.mStatusLayout.setVisibility(8);
    }

    public final void setDesiredStates(DesiredStatesBean desiredStatesBean) {
        if (desiredStatesBean == null) {
            this.mIsAutoLight = false;
            j();
            return;
        }
        boolean zIsAuto = desiredStatesBean.isAuto();
        this.mIsAutoLight = zIsAuto;
        if (zIsAuto) {
            setAutoLightMode(desiredStatesBean.getAutoMode());
            k();
            return;
        }
        LightStateBean lightStateBean = new LightStateBean();
        lightStateBean.setLightingEffectData(desiredStatesBean.getLightingEffectData());
        lightStateBean.setHue(desiredStatesBean.getHue());
        lightStateBean.setSaturation(desiredStatesBean.getSaturation());
        lightStateBean.setColorTemp(desiredStatesBean.getColorTemp());
        lightStateBean.setBrightness(desiredStatesBean.getBrightness());
        f();
        t(lightStateBean);
        l(lightStateBean);
    }

    public final void setDeviceIdMD5(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
    }

    public final void setFragmentManager(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        this.mFragmentManager = fm2;
    }

    public final void setKasaLightStripPresets(List<? extends LightState> list) {
        List<? extends LightState> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        this.mKasaLightStripPresets.clear();
        this.mKasaLightStripPresets.addAll(list2);
        m(this.mPendingPickedKasaPresetActualIndex);
    }

    public final void setKasaPickedPresetActualIndex(int i11) {
        this.mPendingPickedKasaPresetActualIndex = i11;
        m(i11);
    }

    public final void setOnPresetStatusChangedListener(b listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mStatusChangedListener = listener;
    }

    public final void setSetLightingTextViewVisible(boolean z11) {
        this.mSetLightingTv.setVisibility(z11 ? 0 : 8);
    }

    public final void setViewEnabled(boolean z11) {
        this.mMaskView.setVisibility(z11 ^ true ? 0 : 8);
    }

    public final void u(List<? extends LightStateBean> list) {
        if (list == null) {
            return;
        }
        this.mLightingEffectPresetLayout.o(LightingEffectFactory.f40185a.f(list));
        int i11 = this.mPendingPickedKasaPresetActualIndex;
        if (i11 != -1) {
            m(i11);
            return;
        }
        LightStateBean lightStateBean = this.mPickedLightState;
        if (lightStateBean == null && !this.mIsAutoLight) {
            h();
        } else {
            if (this.mIsAutoLight) {
                return;
            }
            l(lightStateBean);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SmartLightingEffectPresetStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartLightingEffectPresetStatusView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.A = new LinkedHashMap();
        this.mDeviceIdMD5 = "";
        this.mAutoLightMode = AutoLightBean.MODE_LIGHT_TRACK;
        this.mPickedKasaPresetIndex = -1;
        this.mPendingPickedKasaPresetActualIndex = -1;
        this.mKasaLightStripPresets = new ArrayList();
        LayoutInflater.from(context).inflate(R.layout.view_lighting_effect_preset_status, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.lighting_effect_preset);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.lighting_effect_preset)");
        LightingEffectPresetLayout lightingEffectPresetLayout = (LightingEffectPresetLayout) viewFindViewById;
        this.mLightingEffectPresetLayout = lightingEffectPresetLayout;
        View viewFindViewById2 = findViewById(R.id.rl_status);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.rl_status)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById2;
        this.mStatusLayout = relativeLayout;
        View viewFindViewById3 = findViewById(R.id.ll_status_info);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.ll_status_info)");
        this.mStatusInfoLayout = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.view_mask);
        kotlin.jvm.internal.j.g(viewFindViewById4, "findViewById(R.id.view_mask)");
        this.mMaskView = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.lighting_effect_point_view);
        kotlin.jvm.internal.j.g(viewFindViewById5, "findViewById(R.id.lighting_effect_point_view)");
        LightingEffectPointView lightingEffectPointView = (LightingEffectPointView) viewFindViewById5;
        this.mLightingEffectPointView = lightingEffectPointView;
        View viewFindViewById6 = findViewById(R.id.tv_brightness);
        kotlin.jvm.internal.j.g(viewFindViewById6, "findViewById(R.id.tv_brightness)");
        this.mBrightnessTv = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.tv_auto_mode);
        kotlin.jvm.internal.j.g(viewFindViewById7, "findViewById(R.id.tv_auto_mode)");
        this.mAutoModeTv = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.tv_set_lighting);
        kotlin.jvm.internal.j.g(viewFindViewById8, "findViewById(R.id.tv_set_lighting)");
        this.mSetLightingTv = (TextView) viewFindViewById8;
        lightingEffectPresetLayout.setShowItemCenterEditIcon(false);
        lightingEffectPresetLayout.setPresetCallback(this);
        lightingEffectPointView.setOutlineColor(536870912);
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.viewgroup.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartLightingEffectPresetStatusView.c(this.f64061a, view);
            }
        });
        viewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.viewgroup.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartLightingEffectPresetStatusView.d(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(View view) {
    }

    public /* synthetic */ SmartLightingEffectPresetStatusView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
