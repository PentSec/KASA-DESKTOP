package com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.LinearLayout;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: SchedulePatrolActionView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0001\u000eB\u0013\b\u0016\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%B\u001d\b\u0016\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b$\u0010(B%\b\u0016\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b$\u0010+J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0014J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0017R$\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR$\u0010!\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u001d8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006-"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/SchedulePatrolActionView;", "Landroid/widget/LinearLayout;", "Lpf0/j;", "f", "Lcom/tplinkra/iot/devices/common/Action;", "action", "e", "onFinishInflate", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "d", "Lcom/tplink/hellotp/ui/CheckableImageView;", "a", "Lcom/tplink/hellotp/ui/CheckableImageView;", "radioTurnOff", "b", "radioTurnOn", "Lcom/tplink/hellotp/ui/c;", "c", "Lcom/tplink/hellotp/ui/c;", "checkableRadioGroup", "Lcom/tplinkra/iot/devices/DeviceContext;", "<set-?>", "Lcom/tplinkra/iot/devices/common/Action;", "getSelectedAction", "()Lcom/tplinkra/iot/devices/common/Action;", "selectedAction", "", "Ljava/lang/String;", "getActionForAnalytics", "()Ljava/lang/String;", "actionForAnalytics", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "i", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SchedulePatrolActionView extends LinearLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f15581k;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private CheckableImageView radioTurnOff;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private CheckableImageView radioTurnOn;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.ui.c checkableRadioGroup;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Action selectedAction;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String actionForAnalytics;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f15588g = new LinkedHashMap();

    /* JADX INFO: compiled from: SchedulePatrolActionView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15589a;

        static {
            int[] iArr = new int[Action.values().length];
            try {
                iArr[Action.PATROL_ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f15589a = iArr;
        }
    }

    static {
        String simpleName = SchedulePatrolActionView.class.getSimpleName();
        j.g(simpleName, "SchedulePatrolActionView::class.java.simpleName");
        f15581k = simpleName;
    }

    public SchedulePatrolActionView(Context context) {
        super(context);
        this.selectedAction = Action.PATROL_OFF;
        this.actionForAnalytics = "patrol_mode_off";
    }

    private final void e(Action action) {
        if (b.f15589a[action.ordinal()] == 1) {
            CheckableImageView checkableImageView = this.radioTurnOn;
            if (checkableImageView == null) {
                return;
            }
            checkableImageView.setChecked(true);
            return;
        }
        CheckableImageView checkableImageView2 = this.radioTurnOff;
        if (checkableImageView2 == null) {
            return;
        }
        checkableImageView2.setChecked(true);
    }

    private final void f() {
        ((TextViewPlus) c(i.tv_turn_on)).setText(getResources().getString(p.kc110_schedule_turn_patrol_on));
        ((TextViewPlus) c(i.tv_turn_off)).setText(getResources().getString(p.kc110_schedule_turn_patrol_off));
        this.checkableRadioGroup = new com.tplink.hellotp.ui.c(this, (CheckableImageView) c(i.checkbox_turn_off), (CheckableImageView) c(i.checkbox_turn_on));
        CheckableImageView checkableImageView = this.radioTurnOff;
        if (checkableImageView != null) {
            checkableImageView.setOnCheckedChangeListener(new com.tplink.hellotp.ui.i() { // from class: com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.a
                @Override // com.tplink.hellotp.ui.i
                public final void v9(Checkable checkable, boolean z11) {
                    SchedulePatrolActionView.g(this.f15600a, checkable, z11);
                }
            });
        }
        CheckableImageView checkableImageView2 = this.radioTurnOn;
        if (checkableImageView2 != null) {
            checkableImageView2.setOnCheckedChangeListener(new com.tplink.hellotp.ui.i() { // from class: com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.b
                @Override // com.tplink.hellotp.ui.i
                public final void v9(Checkable checkable, boolean z11) {
                    SchedulePatrolActionView.h(this.f15601a, checkable, z11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(SchedulePatrolActionView this$0, Checkable checkable, boolean z11) {
        j.h(this$0, "this$0");
        if (z11) {
            this$0.selectedAction = Action.PATROL_OFF;
            this$0.actionForAnalytics = "patrol_mode_off";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(SchedulePatrolActionView this$0, Checkable checkable, boolean z11) {
        j.h(this$0, "this$0");
        if (z11) {
            this$0.selectedAction = Action.PATROL_ON;
            this$0.actionForAnalytics = "patrol_mode_on";
        }
    }

    public View c(int i11) {
        Map<Integer, View> map = this.f15588g;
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

    public final void d(DeviceContext deviceContext, Schedule schedule) {
        pf0.j jVar;
        CheckableImageView checkableImageView;
        Action action;
        j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
        if (schedule == null || (action = schedule.getAction()) == null) {
            jVar = null;
        } else {
            this.selectedAction = action;
            e(action);
            jVar = pf0.j.f86523a;
        }
        if (jVar != null || (checkableImageView = this.radioTurnOff) == null) {
            return;
        }
        checkableImageView.setChecked(true);
    }

    public final String getActionForAnalytics() {
        return this.actionForAnalytics;
    }

    public final Action getSelectedAction() {
        return this.selectedAction;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.radioTurnOff = (CheckableImageView) c(i.checkbox_turn_off);
        this.radioTurnOn = (CheckableImageView) c(i.checkbox_turn_on);
        f();
    }

    public SchedulePatrolActionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.selectedAction = Action.PATROL_OFF;
        this.actionForAnalytics = "patrol_mode_off";
    }

    public SchedulePatrolActionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.selectedAction = Action.PATROL_OFF;
        this.actionForAnalytics = "patrol_mode_off";
    }
}
