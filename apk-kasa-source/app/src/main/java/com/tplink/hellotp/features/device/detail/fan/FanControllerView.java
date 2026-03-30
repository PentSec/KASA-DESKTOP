package com.tplink.hellotp.features.device.detail.fan;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.detail.fan.FanLevelControllerView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: FanControllerView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\fB\u001d\b\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0014J\u000e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016R\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/fan/FanControllerView;", "Landroid/widget/LinearLayout;", "Lcom/tplink/hellotp/features/device/detail/fan/FanLevelControllerView$a;", "Lpf0/j;", "onFinishInflate", "Lcom/tplink/hellotp/features/device/detail/fan/FanControllerView$a;", "fanModeOrLevelChangeListener", "setFanModeOrLevelChangeListener", "", FirebaseAnalytics.Param.LEVEL, "setFanLevel", "process", "a", "b", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "tvSpeedLevel", "Lcom/tplink/hellotp/features/device/detail/fan/FanLevelControllerView;", "Lcom/tplink/hellotp/features/device/detail/fan/FanLevelControllerView;", "mFanSpeedLevelControllerView", "c", "Lcom/tplink/hellotp/features/device/detail/fan/FanControllerView$a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FanControllerView extends LinearLayout implements FanLevelControllerView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TextView tvSpeedLevel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private FanLevelControllerView mFanSpeedLevelControllerView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a fanModeOrLevelChangeListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f13808d;

    /* JADX INFO: compiled from: FanControllerView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/fan/FanControllerView$a;", "", "", FirebaseAnalytics.Param.LEVEL, "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FanControllerView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        j.h(context, "context");
    }

    @Override // com.tplink.hellotp.features.device.detail.fan.FanLevelControllerView.a
    public void a(int i11) {
        TextView textView = this.tvSpeedLevel;
        if (textView == null) {
            j.y("tvSpeedLevel");
            textView = null;
        }
        textView.setText(getContext().getString(p.speed_level, Integer.valueOf(i11)));
    }

    @Override // com.tplink.hellotp.features.device.detail.fan.FanLevelControllerView.a
    public void b(int i11) {
        TextView textView = this.tvSpeedLevel;
        if (textView == null) {
            j.y("tvSpeedLevel");
            textView = null;
        }
        textView.setText(getContext().getString(p.speed_level, Integer.valueOf(i11)));
        a aVar = this.fanModeOrLevelChangeListener;
        if (aVar != null) {
            aVar.a(i11);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(i.tv_speed_level);
        j.g(viewFindViewById, "findViewById(R.id.tv_speed_level)");
        this.tvSpeedLevel = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(i.view_device_fan_control);
        j.g(viewFindViewById2, "findViewById(R.id.view_device_fan_control)");
        FanLevelControllerView fanLevelControllerView = (FanLevelControllerView) viewFindViewById2;
        this.mFanSpeedLevelControllerView = fanLevelControllerView;
        if (fanLevelControllerView == null) {
            j.y("mFanSpeedLevelControllerView");
            fanLevelControllerView = null;
        }
        fanLevelControllerView.setFanLevelChange(this);
    }

    public final void setFanLevel(int i11) {
        TextView textView = this.tvSpeedLevel;
        FanLevelControllerView fanLevelControllerView = null;
        if (textView == null) {
            j.y("tvSpeedLevel");
            textView = null;
        }
        textView.setText(getContext().getString(p.speed_level, Integer.valueOf(i11)));
        FanLevelControllerView fanLevelControllerView2 = this.mFanSpeedLevelControllerView;
        if (fanLevelControllerView2 == null) {
            j.y("mFanSpeedLevelControllerView");
        } else {
            fanLevelControllerView = fanLevelControllerView2;
        }
        fanLevelControllerView.setFanLevel(i11);
    }

    public final void setFanModeOrLevelChangeListener(a fanModeOrLevelChangeListener) {
        j.h(fanModeOrLevelChangeListener, "fanModeOrLevelChangeListener");
        this.fanModeOrLevelChangeListener = fanModeOrLevelChangeListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FanControllerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f13808d = new LinkedHashMap();
    }

    public /* synthetic */ FanControllerView(Context context, AttributeSet attributeSet, int i11, f fVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
