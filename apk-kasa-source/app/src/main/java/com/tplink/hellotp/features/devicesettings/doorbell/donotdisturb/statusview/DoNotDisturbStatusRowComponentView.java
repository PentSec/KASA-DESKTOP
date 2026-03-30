package com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.statusview;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: DoNotDisturbStatusRowComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002B\u0013\b\u0016\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012B\u001d\b\u0016\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0011\u0010\u0015B%\b\u0016\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0011\u0010\u0018J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007R\u0016\u0010\u000e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/statusview/DoNotDisturbStatusRowComponentView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpLinearLayout;", "", "Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/statusview/a;", "Lpf0/j;", "onFinishInflate", "k", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "w", "v", "p", "e", "Z", PreviewAudio.AUDIO_ENABLE, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DoNotDisturbStatusRowComponentView extends AbstractMvpLinearLayout<Object, a> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean enable;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f17011f = new LinkedHashMap();

    public DoNotDisturbStatusRowComponentView(Context context) {
        super(context);
    }

    public View f(int i11) {
        Map<Integer, View> map = this.f17011f;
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

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public a td() {
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        return new b(aVarS);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        setPresenter(td());
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    public final void v(boolean z11) {
        ((CircularProgressView) f(i.progress_control_view)).setVisibility(z11 ? 0 : 4);
        ((TextViewPlus) f(i.text_control_value)).setVisibility(z11 ? 4 : 0);
        setClickable(!z11);
    }

    public void w(boolean z11) {
        Resources resources;
        int i11;
        v(false);
        int i12 = i.text_control_value;
        TextViewPlus textViewPlus = (TextViewPlus) f(i12);
        if (textViewPlus != null) {
            textViewPlus.setVisibility(0);
        }
        this.enable = z11;
        TextViewPlus textViewPlus2 = (TextViewPlus) f(i12);
        if (textViewPlus2 == null) {
            return;
        }
        if (z11) {
            resources = getResources();
            i11 = p.device_on;
        } else {
            resources = getResources();
            i11 = p.device_off;
        }
        textViewPlus2.setText(resources.getString(i11));
    }

    public DoNotDisturbStatusRowComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DoNotDisturbStatusRowComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
