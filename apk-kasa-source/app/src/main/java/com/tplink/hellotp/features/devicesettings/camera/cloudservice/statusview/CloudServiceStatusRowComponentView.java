package com.tplink.hellotp.features.devicesettings.camera.cloudservice.statusview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.google.android.material.snackbar.Snackbar;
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

/* JADX INFO: compiled from: CloudServiceStatusRowComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002B\u0013\b\u0016\u0012\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103B\u001d\b\u0016\u0012\b\u00101\u001a\u0004\u0018\u000100\u0012\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b2\u00106B%\b\u0016\u0012\b\u00101\u001a\u0004\u0018\u000100\u0012\b\u00105\u001a\u0004\u0018\u000104\u0012\u0006\u00107\u001a\u00020\b¢\u0006\u0004\b2\u00108J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0015J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011J\b\u0010\u0014\u001a\u00020\u0003H\u0017J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\nH\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00069"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/statusview/CloudServiceStatusRowComponentView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFrameLayout;", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/statusview/b;", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/statusview/a;", "Landroid/view/View$OnClickListener;", "onRowClickListener", "Lpf0/j;", "setupCloudServiceView", "", "int", "", "p", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "v", "onFinishInflate", "setOnRowClickListener", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "w", "k", "X0", "errorMsg", "a", "Lgh/a;", "e", "Lgh/a;", "getCloudServiceRowViewDelegate", "()Lgh/a;", "setCloudServiceRowViewDelegate", "(Lgh/a;)V", "cloudServiceRowViewDelegate", "Landroid/widget/TextView;", "f", "Landroid/widget/TextView;", "getValueView", "()Landroid/widget/TextView;", "setValueView", "(Landroid/widget/TextView;)V", "valueView", "Lcom/github/rahatarmanahmed/cpv/CircularProgressView;", "g", "Lcom/github/rahatarmanahmed/cpv/CircularProgressView;", "getProgressView", "()Lcom/github/rahatarmanahmed/cpv/CircularProgressView;", "setProgressView", "(Lcom/github/rahatarmanahmed/cpv/CircularProgressView;)V", "progressView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CloudServiceStatusRowComponentView extends AbstractMvpFrameLayout<b, a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public gh.a cloudServiceRowViewDelegate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public TextView valueView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public CircularProgressView progressView;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f16284i = new LinkedHashMap();

    public CloudServiceStatusRowComponentView(Context context) {
        super(context);
    }

    private final String p(int i11) {
        String string = getContext().getString(i11);
        j.g(string, "context.getString(int)");
        return string;
    }

    private final void setupCloudServiceView(View.OnClickListener onClickListener) {
        setCloudServiceRowViewDelegate(new gh.a(f(i.view_cloud_service)));
        b.C0502b c0502bT = new b.C0502b().o(p(p.kc_camera_cloud_services_title)).t(p(p.kc_camera_cloud_services_subtitle));
        if (onClickListener != null) {
            c0502bT.p(onClickListener);
        }
        getCloudServiceRowViewDelegate().a(c0502bT.n());
    }

    private final void v(boolean z11) {
        if (z11) {
            getProgressView().setVisibility(0);
            getValueView().setVisibility(4);
        } else {
            getProgressView().setVisibility(4);
            getValueView().setVisibility(0);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cloudservice.statusview.b
    public void X0(boolean z11) {
        v(false);
        AbstractMvpFrameLayout.a aVar = this.f22615d;
        if (aVar != null) {
            aVar.a(z11);
        }
        getValueView().setVisibility(0);
        getValueView().setText(p(z11 ? p.device_on : p.device_off));
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cloudservice.statusview.b
    public void a(String errorMsg) {
        j.h(errorMsg, "errorMsg");
        v(false);
        Snackbar.make(this, errorMsg, -1).show();
    }

    public View f(int i11) {
        Map<Integer, View> map = this.f16284i;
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

    public final gh.a getCloudServiceRowViewDelegate() {
        gh.a aVar = this.cloudServiceRowViewDelegate;
        if (aVar != null) {
            return aVar;
        }
        j.y("cloudServiceRowViewDelegate");
        return null;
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
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a i1() {
        x7.i iVarU = x7.i.u();
        zd0.a appConfig = zd0.a.t(iVarU);
        com.tplink.hellotp.domain.cameracloudservice.a queryCameraCloudServiceInteractor = (com.tplink.hellotp.domain.cameracloudservice.a) iVarU.h().get(com.tplink.hellotp.domain.cameracloudservice.a.class);
        j.g(appConfig, "appConfig");
        j.g(queryCameraCloudServiceInteractor, "queryCameraCloudServiceInteractor");
        return new CloudServiceStatusPresenter(appConfig, queryCameraCloudServiceInteractor);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setupCloudServiceView(null);
        TextViewPlus text_control_value = (TextViewPlus) f(i.text_control_value);
        j.g(text_control_value, "text_control_value");
        setValueView(text_control_value);
        CircularProgressView progress_control_view = (CircularProgressView) f(i.progress_control_view);
        j.g(progress_control_view, "progress_control_view");
        setProgressView(progress_control_view);
        setPresenter(td());
    }

    public final void setCloudServiceRowViewDelegate(gh.a aVar) {
        j.h(aVar, "<set-?>");
        this.cloudServiceRowViewDelegate = aVar;
    }

    public final void setOnRowClickListener(View.OnClickListener onRowClickListener) {
        j.h(onRowClickListener, "onRowClickListener");
        setupCloudServiceView(onRowClickListener);
    }

    public final void setProgressView(CircularProgressView circularProgressView) {
        j.h(circularProgressView, "<set-?>");
        this.progressView = circularProgressView;
    }

    public final void setValueView(TextView textView) {
        j.h(textView, "<set-?>");
        this.valueView = textView;
    }

    public final void w(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        v(this.f22615d == null);
        a aVar = (a) this.f22612a;
        if (aVar != null) {
            aVar.R(deviceContext);
        }
    }

    public CloudServiceStatusRowComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CloudServiceStatusRowComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
