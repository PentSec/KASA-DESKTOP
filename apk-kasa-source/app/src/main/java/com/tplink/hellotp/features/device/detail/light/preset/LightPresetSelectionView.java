package com.tplink.hellotp.features.device.detail.light.preset;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.i;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionAdapter;
import com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView;
import com.tplink.hellotp.features.device.detail.light.preset.d;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import lo.a;
import u7.p;
import yn.c;

/* JADX INFO: compiled from: LightPresetSelectionView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 Z2 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00012\u00020\u00042\b\u0012\u0004\u0012\u00020\u00070\u0006:\u0001[B\u0011\b\u0016\u0012\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TB\u001b\b\u0016\u0012\u0006\u0010R\u001a\u00020Q\u0012\b\u0010V\u001a\u0004\u0018\u00010U¢\u0006\u0004\bS\u0010WB#\b\u0016\u0012\u0006\u0010R\u001a\u00020Q\u0012\b\u0010V\u001a\u0004\u0018\u00010U\u0012\u0006\u0010X\u001a\u00020\f¢\u0006\u0004\bS\u0010YJ\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\fH\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\u001a\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\fH\u0002J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0014J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0005H\u0016J\u0014\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u000eH\u0014J\u0016\u0010#\u001a\u00020\u000e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030!H\u0016J\u0012\u0010$\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J$\u0010)\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0012\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010*\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\fH\u0014J$\u0010,\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010%2\u0006\u0010\u0012\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010/\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-H\u0004J\b\u00100\u001a\u00020\u000eH\u0016J\u0006\u00101\u001a\u00020\nJ\u0016\u00102\u001a\u00020\u000e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030!H\u0016J\u0014\u00105\u001a\u00020\u000e2\n\u00104\u001a\u0006\u0012\u0002\b\u000303H\u0016J\u0018\u00106\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u00109\u001a\u00020\u000e2\u0006\u00108\u001a\u000207H\u0016J\u001a\u0010:\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\b\u00108\u001a\u0004\u0018\u000107H\u0016J\u0016\u0010<\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010;\u001a\u000207J\u0016\u0010=\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\nJ\u0012\u0010@\u001a\u00020\n2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010P\u001a\u00020K8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O¨\u0006\\"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView;", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionView;", "Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionViewHolder;", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "Lcom/tplink/hellotp/features/device/detail/light/preset/c;", "Lcom/tplink/hellotp/features/device/detail/light/preset/b;", "Llo/a;", "Lcom/tplink/hellotp/features/device/detail/light/preset/e;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "n1", "", FirebaseAnalytics.Param.INDEX, "Lpf0/j;", "P1", "show", "L1", "position", "L0", "y1", "g1", "C1", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "w1", "R1", "", "getListeners", "onFinishInflate", "U0", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", "K", "n0", "", "viewModels", "a0", "q1", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/view/View;", "v", "W9", "h1", "presetListView", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/hellotp/features/device/detail/light/preset/d;", NotificationCompat.CATEGORY_EVENT, "p1", "M", "j1", "u6", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "n", "o0", "Lcom/tplinkra/iot/devices/common/LightState;", "newPresetLightState", "wb", "ha", "newLightState", "e1", "Y0", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "p", "Llo/a;", "observableDelegate", "Lyn/c;", "q", "Lyn/c;", "snackbarPrompt", "r", "I", "autoWhitePresetPosition", "Lbd/c;", "s", "Lbd/c;", "getViewModelFactory", "()Lbd/c;", "viewModelFactory", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class LightPresetSelectionView extends AbstractPresetSelectionView<LightPresetSelectionViewHolder, LightPresetSelectionItemViewModel, com.tplink.hellotp.features.device.detail.light.preset.c, com.tplink.hellotp.features.device.detail.light.preset.b<com.tplink.hellotp.features.device.detail.light.preset.c>> implements com.tplink.hellotp.features.device.detail.light.preset.c, lo.a<com.tplink.hellotp.features.device.detail.light.preset.e> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f14322x = LightPresetSelectionView.class.getSimpleName();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final lo.a<com.tplink.hellotp.features.device.detail.light.preset.e> observableDelegate;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private yn.c snackbarPrompt;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int autoWhitePresetPosition;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final bd.c viewModelFactory;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f14327v;

    /* JADX INFO: compiled from: LightPresetSelectionView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationEnd", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f14329b;

        b(int i11) {
            this.f14329b = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationEnd(animation);
            LightPresetSelectionView.this.r0(this.f14329b);
            LightPresetSelectionView.this.i0(this.f14329b);
            LightPresetSelectionView lightPresetSelectionView = LightPresetSelectionView.this;
            if (lightPresetSelectionView.n1(lightPresetSelectionView.getDeviceContext())) {
                LightPresetSelectionView.this.C1(true, this.f14329b);
            } else {
                LightPresetSelectionView.this.L1(true);
                LightPresetSelectionView.this.P1(this.f14329b);
            }
        }
    }

    /* JADX INFO: compiled from: LightPresetSelectionView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView$c", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements c.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f14331b;

        c(int i11) {
            this.f14331b = i11;
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            LightPresetSelectionView.this.o0(true, this.f14331b);
            com.tplink.hellotp.features.device.detail.light.preset.b bVar = (com.tplink.hellotp.features.device.detail.light.preset.b) ((AbstractMvpConstraintLayout) LightPresetSelectionView.this).f22605a;
            if (bVar != null) {
                bVar.y(LightPresetSelectionView.this.getDeviceContext(), this.f14331b);
            }
            snackbarDialogStyle.f();
        }
    }

    /* JADX INFO: compiled from: LightPresetSelectionView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView$d", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements c.b {
        d() {
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            LightPresetSelectionView.this.M();
            snackbarDialogStyle.f();
        }
    }

    /* JADX INFO: compiled from: LightPresetSelectionView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView$e", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements c.b {
        e() {
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            LightPresetSelectionView.this.y1();
            snackbarDialogStyle.f();
        }
    }

    /* JADX INFO: compiled from: LightPresetSelectionView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView$f", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f implements c.b {
        f() {
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            LightPresetSelectionView.this.M();
            snackbarDialogStyle.f();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightPresetSelectionView(Context context) {
        super(context);
        j.h(context, "context");
        this.f14327v = new LinkedHashMap();
        this.observableDelegate = a.InterfaceC0601a.INSTANCE.a();
        this.autoWhitePresetPosition = 4;
        this.viewModelFactory = new bd.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C1(boolean z11, int i11) {
        if (!z11 || i11 < 0) {
            yn.c cVar = this.snackbarPrompt;
            if (cVar != null) {
                cVar.f();
                return;
            }
            return;
        }
        String string = getResources().getString(p.presets_delete_text);
        j.g(string, "resources.getString(R.string.presets_delete_text)");
        String string2 = getResources().getString(p.button_delete_uppercase);
        j.g(string2, "resources.getString(R.st….button_delete_uppercase)");
        yn.c cVarC = new yn.c(string, string2, getResources().getString(p.button_cancel_uppercase), u7.j.layout_snackbar_dialog_negative_style).i(new c(i11)).j(new d()).c(this);
        this.snackbarPrompt = cVarC;
        if (cVarC != null) {
            cVarC.g();
        }
    }

    static /* synthetic */ void I1(LightPresetSelectionView lightPresetSelectionView, boolean z11, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showDeletePresetPrompt");
        }
        if ((i12 & 2) != 0) {
            i11 = -1;
        }
        lightPresetSelectionView.C1(z11, i11);
    }

    private final void L0(int i11) {
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(getDeviceContext(), LightDeviceState.class);
        LightState lightState = lightDeviceState != null ? lightDeviceState.getLightState() : null;
        if (lightDeviceState == null || lightState == null) {
            return;
        }
        LightState lightState2 = new LightState();
        lightState2.merge(lightState);
        lightState2.setIndex(Integer.valueOf(i11));
        com.tplink.hellotp.features.device.detail.light.preset.b bVar = (com.tplink.hellotp.features.device.detail.light.preset.b) this.f22605a;
        if (bVar != null) {
            bVar.B(getDeviceContext(), lightState2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L1(boolean z11) {
        if (!z11) {
            yn.c cVar = this.snackbarPrompt;
            if (cVar != null) {
                cVar.f();
                return;
            }
            return;
        }
        String string = getResources().getString(p.presets_edit_text);
        j.g(string, "resources.getString(R.string.presets_edit_text)");
        String string2 = getResources().getString(p.button_save_uppercase);
        j.g(string2, "resources.getString(R.st…ng.button_save_uppercase)");
        yn.c cVarC = new yn.c(string, string2, getResources().getString(p.button_exit_uppercase), 0, 8, null).i(new e()).j(new f()).c(this);
        this.snackbarPrompt = cVarC;
        if (cVarC != null) {
            cVarC.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P1(int i11) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_preset_edit").c(FirebaseAnalytics.Param.INDEX, i11).g(AnalyticsUtil.a(getDeviceContext())).h());
    }

    private final void g1() {
        Snackbar.make(this, getResources().getString(p.text_something_went_wrong), 0).show();
        M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n1(DeviceContext deviceContext) {
        return td0.b.m(deviceContext, "traits.devices.PresetDelete");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y1() {
        List<LightPresetSelectionItemViewModel> listP;
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel;
        String id2;
        List<LightPresetSelectionItemViewModel> listP2;
        AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetSelectionViewHolder> adapter = getAdapter();
        boolean z11 = false;
        if (adapter != null && (listP2 = adapter.p()) != null && listP2.isEmpty()) {
            z11 = true;
        }
        if (z11) {
            g1();
            return;
        }
        AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetSelectionViewHolder> adapter2 = getAdapter();
        Integer numValueOf = (adapter2 == null || (listP = adapter2.p()) == null || (lightPresetSelectionItemViewModel = (LightPresetSelectionItemViewModel) CollectionsKt___CollectionsKt.L(listP)) == null || (id2 = lightPresetSelectionItemViewModel.getId()) == null) ? null : Integer.valueOf(Integer.parseInt(id2));
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetSelectionViewHolder> adapter3 = getAdapter();
            LightPresetSelectionItemViewModel item = adapter3 != null ? adapter3.getItem(iIntValue) : null;
            if (item != null) {
                ((com.tplink.hellotp.features.device.detail.light.preset.b) this.f22605a).B(getDeviceContext(), item.getEditLightState() == null ? item.getLightState() : item.getEditLightState());
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    public AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetSelectionViewHolder> K() {
        i iVarU = com.bumptech.glide.c.u(getContext());
        j.g(iVarU, "with(context)");
        LightPresetSelectionAdapter lightPresetSelectionAdapter = new LightPresetSelectionAdapter(getContext(), iVarU);
        lightPresetSelectionAdapter.setHasStableIds(true);
        return lightPresetSelectionAdapter;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M() {
        /*
            r3 = this;
            com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionAdapter r0 = r3.getAdapter()
            r1 = 0
            if (r0 == 0) goto Lf
            boolean r0 = r0.q()
            r2 = 1
            if (r0 != r2) goto Lf
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r2 == 0) goto L28
            super.M()
            com.tplinkra.iot.devices.DeviceContext r0 = r3.getDeviceContext()
            boolean r0 = r3.n1(r0)
            if (r0 == 0) goto L25
            r0 = 2
            r2 = 0
            I1(r3, r1, r1, r0, r2)
            goto L28
        L25:
            r3.L1(r1)
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionView.M():void");
    }

    @Override // lo.a
    /* JADX INFO: renamed from: R1, reason: merged with bridge method [inline-methods] */
    public void fc(com.tplink.hellotp.features.device.detail.light.preset.e listener) {
        j.h(listener, "listener");
        this.observableDelegate.fc(listener);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.light.preset.b<com.tplink.hellotp.features.device.detail.light.preset.c> td() {
        x7.i iVarU = x7.i.u();
        com.tplink.hellotp.domain.device.light.preset.b getLightPresetsInteractor = (com.tplink.hellotp.domain.device.light.preset.b) iVarU.h().get(com.tplink.hellotp.domain.device.light.preset.b.class);
        com.tplink.hellotp.domain.device.light.preset.a applyPresetInteractor = (com.tplink.hellotp.domain.device.light.preset.a) iVarU.h().get(com.tplink.hellotp.domain.device.light.preset.a.class);
        com.tplink.hellotp.domain.device.light.preset.c savePresetInteractor = (com.tplink.hellotp.domain.device.light.preset.c) iVarU.h().get(com.tplink.hellotp.domain.device.light.preset.c.class);
        com.tplink.hellotp.domain.device.light.b getLightStateInteractor = (com.tplink.hellotp.domain.device.light.b) iVarU.h().get(com.tplink.hellotp.domain.device.light.b.class);
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        AppManager appManagerC = iVarU.c();
        j.g(appManagerC, "tpApplication.appManager");
        j.g(getLightPresetsInteractor, "getLightPresetsInteractor");
        j.g(applyPresetInteractor, "applyPresetInteractor");
        j.g(savePresetInteractor, "savePresetInteractor");
        j.g(getLightStateInteractor, "getLightStateInteractor");
        return new LightPresetSelectionPresenter(aVarS, appManagerC, getLightPresetsInteractor, applyPresetInteractor, savePresetInteractor, getLightStateInteractor, getViewModelFactory());
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    public void W(RecyclerView recyclerView, int i11, View view) {
        super.W(recyclerView, i11, view);
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelO = O(i11);
        if (lightPresetSelectionItemViewModelO != null) {
            p1(new d.ApplyPreset(lightPresetSelectionItemViewModelO, i11));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView, en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        if (td0.b.s(getDeviceContext()) && i11 == this.autoWhitePresetPosition) {
            L1(false);
            super.W9(recyclerView, i11, view);
            return;
        }
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelO = O(i11);
        if (lightPresetSelectionItemViewModelO != null) {
            if (S() || P() || j1()) {
                return;
            }
            if (lightPresetSelectionItemViewModelO.n()) {
                h1(i11);
                return;
            } else {
                C1(false, i11);
                L1(false);
            }
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i12 = u7.i.image_preset_state_indicator;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            AbstractPresetSelectionView.B(this, i11, false, 0L, new b(i11), 4, null);
        } else {
            super.W9(recyclerView, i11, view);
        }
    }

    public final void Y0(DeviceContext deviceContext, boolean z11) {
        j.h(deviceContext, "deviceContext");
        if (td0.b.s(deviceContext)) {
            LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelO = O(this.autoWhitePresetPosition);
            if (ae.f.h(lightPresetSelectionItemViewModelO != null ? lightPresetSelectionItemViewModelO.getLightState() : null)) {
                if (z11 && !isSelected()) {
                    setItemSelected(this.autoWhitePresetPosition, true);
                } else {
                    if (z11 || !isSelected()) {
                        return;
                    }
                    setItemSelected(this.autoWhitePresetPosition, false);
                }
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    public void a0(List<LightPresetSelectionItemViewModel> viewModels) {
        j.h(viewModels, "viewModels");
        this.autoWhitePresetPosition = viewModels.size() - 1;
        super.a0(viewModels);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        boolean z11 = false;
        if (ev2 != null && ev2.getAction() == 4) {
            z11 = true;
        }
        if (z11) {
            M();
        }
        return super.dispatchTouchEvent(ev2);
    }

    public final void e1(DeviceContext deviceContext, LightState newLightState) {
        LightState lightState;
        String id2;
        j.h(deviceContext, "deviceContext");
        j.h(newLightState, "newLightState");
        if (P()) {
            AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetSelectionViewHolder> adapter = getAdapter();
            List<LightPresetSelectionItemViewModel> listP = adapter != null ? adapter.p() : null;
            LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel = listP != null ? (LightPresetSelectionItemViewModel) CollectionsKt___CollectionsKt.N(listP) : null;
            int i11 = (lightPresetSelectionItemViewModel == null || (id2 = lightPresetSelectionItemViewModel.getId()) == null) ? 0 : Integer.parseInt(id2);
            if (lightPresetSelectionItemViewModel != null ? lightPresetSelectionItemViewModel.getIsLoading() : false) {
                return;
            }
            LightState editLightState = lightPresetSelectionItemViewModel != null ? lightPresetSelectionItemViewModel.getEditLightState() : null;
            if (editLightState == null) {
                editLightState = new LightState();
                editLightState.setMode(LightMode.NORMAL);
                if (lightPresetSelectionItemViewModel != null && (lightState = lightPresetSelectionItemViewModel.getLightState()) != null) {
                    editLightState.merge(lightState);
                }
            }
            editLightState.merge(newLightState);
            editLightState.setIndex(Integer.valueOf(i11));
            if (ae.f.j(newLightState)) {
                editLightState.setColorTemperature(0);
            } else if (ae.f.p(newLightState)) {
                editLightState.setHue(0);
                editLightState.setSaturation(0);
            }
            if (lightPresetSelectionItemViewModel != null) {
                lightPresetSelectionItemViewModel.p(editLightState);
            }
            int iA = LightPresetSelectionItemViewModel.INSTANCE.a(deviceContext, editLightState);
            if (lightPresetSelectionItemViewModel != null) {
                lightPresetSelectionItemViewModel.o(Integer.valueOf(iA));
            }
            i0(i11);
        }
    }

    @Override // lo.a
    public Set<com.tplink.hellotp.features.device.detail.light.preset.e> getListeners() {
        return this.observableDelegate.getListeners();
    }

    protected bd.c getViewModelFactory() {
        return this.viewModelFactory;
    }

    protected void h1(int i11) {
        L0(i11);
        M();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.c
    public void ha(int i11, LightState lightState) {
        pf0.j jVar;
        if (lightState != null) {
            setItem(i11, getViewModelFactory().b(getDeviceContext(), i11, lightState));
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            setItem(i11, getViewModelFactory().a(i11));
        }
        setItemSelected(i11, false);
        M();
    }

    public final boolean j1() {
        return n1(getDeviceContext()) && P();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.c
    public void n(IOTResponse<?> iotResponse) {
        j.h(iotResponse, "iotResponse");
        Snackbar.make(this, getResources().getString(p.text_something_went_wrong), 0).show();
        M();
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    protected void n0() {
        super.n0();
        AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetSelectionViewHolder> adapter = getAdapter();
        LightPresetSelectionAdapter lightPresetSelectionAdapter = adapter instanceof LightPresetSelectionAdapter ? (LightPresetSelectionAdapter) adapter : null;
        if (lightPresetSelectionAdapter == null) {
            return;
        }
        lightPresetSelectionAdapter.A(this);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.c
    public void o0(boolean z11, int i11) {
        AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetSelectionViewHolder> adapter = getAdapter();
        LightPresetSelectionItemViewModel item = adapter != null ? adapter.getItem(i11) : null;
        if (item != null) {
            item.s(z11);
        }
        i0(i11);
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setPresenter(td());
    }

    protected final void p1(com.tplink.hellotp.features.device.detail.light.preset.d event) {
        j.h(event, "event");
        Iterator<com.tplink.hellotp.features.device.detail.light.preset.e> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(event);
        }
    }

    public void q1(DeviceContext deviceContext) {
        setDeviceContext(deviceContext);
        ((com.tplink.hellotp.features.device.detail.light.preset.b) this.f22605a).l(deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.c
    public void u6(List<LightPresetSelectionItemViewModel> viewModels) {
        j.h(viewModels, "viewModels");
        a0(viewModels);
    }

    @Override // lo.a
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public void Va(com.tplink.hellotp.features.device.detail.light.preset.e listener) {
        j.h(listener, "listener");
        this.observableDelegate.Va(listener);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.c
    public void wb(LightState newPresetLightState) {
        j.h(newPresetLightState, "newPresetLightState");
        Integer index = newPresetLightState.getIndex();
        j.g(index, "newPresetLightState.index");
        ha(index.intValue(), newPresetLightState);
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    public View y(int i11) {
        Map<Integer, View> map = this.f14327v;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightPresetSelectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f14327v = new LinkedHashMap();
        this.observableDelegate = a.InterfaceC0601a.INSTANCE.a();
        this.autoWhitePresetPosition = 4;
        this.viewModelFactory = new bd.b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightPresetSelectionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f14327v = new LinkedHashMap();
        this.observableDelegate = a.InterfaceC0601a.INSTANCE.a();
        this.autoWhitePresetPosition = 4;
        this.viewModelFactory = new bd.b();
    }
}
