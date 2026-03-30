package com.tplink.hellotp.features.devicesettings.camera.cvrsettings.statusview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: CVRSettingStatusRowComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002B\u0013\b\u0016\u0012\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)B\u001d\b\u0016\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b(\u0010,B%\b\u0016\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\u0006\u0010-\u001a\u00020\b¢\u0006\u0004\b(\u0010.J\u0014\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0014J\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006/"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/statusview/CVRSettingStatusRowComponentView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFrameLayout;", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/statusview/b;", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/statusview/a;", "Landroid/view/View$OnClickListener;", "onRowClickListener", "Lpf0/j;", "setupView", "", "resId", "", "p", "k", "onFinishInflate", "setOnRowClickListener", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "w", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "w6", "v", "Lcom/github/rahatarmanahmed/cpv/CircularProgressView;", "e", "Lcom/github/rahatarmanahmed/cpv/CircularProgressView;", "getProgressView", "()Lcom/github/rahatarmanahmed/cpv/CircularProgressView;", "setProgressView", "(Lcom/github/rahatarmanahmed/cpv/CircularProgressView;)V", "progressView", "Landroid/widget/TextView;", "f", "Landroid/widget/TextView;", "getValueView", "()Landroid/widget/TextView;", "setValueView", "(Landroid/widget/TextView;)V", "valueView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVRSettingStatusRowComponentView extends AbstractMvpFrameLayout<b, a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public CircularProgressView progressView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public TextView valueView;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f16335g = new LinkedHashMap();

    public CVRSettingStatusRowComponentView(Context context) {
        super(context);
    }

    private final String p(int resId) {
        String string = getContext().getString(resId);
        j.g(string, "context.getString(resId)");
        return string;
    }

    private final void setupView(View.OnClickListener onClickListener) {
        gh.a aVar = new gh.a(f(i.view_cvr_setting));
        b.C0502b c0502bT = new b.C0502b().o(p(p.camera_cvr_title)).t(p(p.camera_cvr_subtitle));
        if (onClickListener != null) {
            c0502bT.p(onClickListener);
        }
        aVar.a(c0502bT.n());
    }

    static /* synthetic */ void x(CVRSettingStatusRowComponentView cVRSettingStatusRowComponentView, View.OnClickListener onClickListener, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            onClickListener = null;
        }
        cVRSettingStatusRowComponentView.setupView(onClickListener);
    }

    public View f(int i11) {
        Map<Integer, View> map = this.f16335g;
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

    public final CircularProgressView getProgressView() {
        CircularProgressView circularProgressView = this.progressView;
        if (circularProgressView != null) {
            return circularProgressView;
        }
        j.y("progressView");
        return null;
    }

    public final TextView getValueView() {
        TextView textView = this.valueView;
        if (textView != null) {
            return textView;
        }
        j.y("valueView");
        return null;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public a i1() {
        com.tplink.hellotp.data.cvr.cvrstatus.a repository = (com.tplink.hellotp.data.cvr.cvrstatus.a) x7.i.u().h().get(com.tplink.hellotp.data.cvr.cvrstatus.a.class);
        j.g(repository, "repository");
        return new CVRSettingStatusPresenter(repository);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        x(this, null, 1, null);
        setPresenter(i1());
        CircularProgressView progress_control_view = (CircularProgressView) f(i.progress_control_view);
        j.g(progress_control_view, "progress_control_view");
        setProgressView(progress_control_view);
        TextViewPlus text_control_value = (TextViewPlus) f(i.text_control_value);
        j.g(text_control_value, "text_control_value");
        setValueView(text_control_value);
    }

    public final void setOnRowClickListener(View.OnClickListener onRowClickListener) {
        j.h(onRowClickListener, "onRowClickListener");
        setupView(onRowClickListener);
    }

    public final void setProgressView(CircularProgressView circularProgressView) {
        j.h(circularProgressView, "<set-?>");
        this.progressView = circularProgressView;
    }

    public final void setValueView(TextView textView) {
        j.h(textView, "<set-?>");
        this.valueView = textView;
    }

    public final void v(boolean z11) {
        if (z11) {
            getProgressView().setVisibility(0);
            getValueView().setVisibility(4);
        } else {
            getProgressView().setVisibility(4);
            getValueView().setVisibility(0);
        }
    }

    public final void w(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        v(this.f22615d == null);
        a aVar = (a) this.f22612a;
        if (aVar != null) {
            aVar.s3(deviceContext);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cvrsettings.statusview.b
    public void w6(boolean z11) {
        v(false);
        TextView textView = (TextView) f(i.view_cvr_setting).findViewById(i.text_control_value);
        AbstractMvpFrameLayout.a aVar = this.f22615d;
        if (aVar != null) {
            aVar.a(z11);
        }
        textView.setVisibility(0);
        textView.setText(p(z11 ? p.device_on : p.device_off));
    }

    public CVRSettingStatusRowComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CVRSettingStatusRowComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
