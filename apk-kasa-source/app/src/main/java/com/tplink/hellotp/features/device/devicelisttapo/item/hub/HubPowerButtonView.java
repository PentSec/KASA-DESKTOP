package com.tplink.hellotp.features.device.devicelisttapo.item.hub;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import u7.i;

/* JADX INFO: compiled from: HubPowerButtonView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 )2\u00020\u0001:\u0001\u0005B'\b\u0007\u0012\u0006\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0014J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u000e\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0007R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0016\u0010 \u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006*"}, d2 = {"Lcom/tplink/hellotp/features/device/devicelisttapo/item/hub/HubPowerButtonView;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "c", "b", "a", "onFinishInflate", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "setEnabled", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "showProgress", "d", "ringing", "e", "Lcom/github/rahatarmanahmed/cpv/CircularProgressView;", "Lcom/github/rahatarmanahmed/cpv/CircularProgressView;", "mSwitchProgressView", "Landroid/widget/FrameLayout;", "mRingButtonLayout", "Lcom/tplink/hellotp/ui/CheckableImageView;", "Lcom/tplink/hellotp/ui/CheckableImageView;", "mRingButton", "Lorg/libpag/PAGView;", "Lorg/libpag/PAGView;", "mRingingPagView", "Landroid/view/View$OnClickListener;", "mOnClickListener", "f", "Z", "mIsPagInit", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "i", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubPowerButtonView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private CircularProgressView mSwitchProgressView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private FrameLayout mRingButtonLayout;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private CheckableImageView mRingButton;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private PAGView mRingingPagView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private View.OnClickListener mOnClickListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsPagInit;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f15202g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HubPowerButtonView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void a() {
        if (this.mIsPagInit) {
            return;
        }
        this.mIsPagInit = true;
        PAGFile pAGFileLoad = PAGFile.Load(getContext().getAssets(), "hub/kasa_hub_ring_on.pag");
        PAGView pAGView = this.mRingingPagView;
        if (pAGView == null) {
            return;
        }
        pAGView.setComposition(pAGFileLoad);
    }

    private final void b() {
        CheckableImageView checkableImageView = this.mRingButton;
        if (checkableImageView != null) {
            checkableImageView.setChecked(false);
        }
        PAGView pAGView = this.mRingingPagView;
        if (pAGView != null) {
            pAGView.setVisibility(8);
            pAGView.stop();
        }
    }

    private final void c() {
        a();
        CheckableImageView checkableImageView = this.mRingButton;
        if (checkableImageView != null) {
            checkableImageView.setChecked(true);
        }
        PAGView pAGView = this.mRingingPagView;
        if (pAGView != null) {
            pAGView.setVisibility(0);
            pAGView.setRepeatCount(0);
            pAGView.play();
        }
    }

    public final void d(boolean z11) {
        PAGView pAGView;
        CircularProgressView circularProgressView = this.mSwitchProgressView;
        if (circularProgressView != null) {
            circularProgressView.setVisibility(z11 ^ true ? 4 : 0);
        }
        FrameLayout frameLayout = this.mRingButtonLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(z11 ? 4 : 0);
        }
        if (!z11 || (pAGView = this.mRingingPagView) == null) {
            return;
        }
        pAGView.stop();
    }

    public final void e(boolean z11) {
        if (z11) {
            c();
        } else {
            b();
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        FrameLayout frameLayout;
        super.onFinishInflate();
        this.mSwitchProgressView = (CircularProgressView) findViewById(i.switch_progress);
        this.mRingButtonLayout = (FrameLayout) findViewById(i.fl_button);
        this.mRingButton = (CheckableImageView) findViewById(i.device_switch);
        this.mRingingPagView = (PAGView) findViewById(i.pag_ringing);
        View.OnClickListener onClickListener = this.mOnClickListener;
        if (onClickListener == null || (frameLayout = this.mRingButtonLayout) == null) {
            return;
        }
        frameLayout.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        CheckableImageView checkableImageView = this.mRingButton;
        if (checkableImageView == null) {
            return;
        }
        checkableImageView.setEnabled(z11);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
        FrameLayout frameLayout = this.mRingButtonLayout;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(onClickListener);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HubPowerButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubPowerButtonView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f15202g = new LinkedHashMap();
    }

    public /* synthetic */ HubPowerButtonView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
