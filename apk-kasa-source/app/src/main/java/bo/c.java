package bo;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanel;
import com.tplinkra.iot.devices.common.Schedule;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.q;

/* JADX INFO: compiled from: TPTimePicker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\b\u000fB\u0019\b\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lbo/c;", "Landroid/app/Dialog;", "Lpf0/j;", "f", "Lbo/c$a;", "builder", "c", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanel;", "a", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanel;", "timePickerSlidingPanel", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;Lbo/c$a;)V", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TimePickerSlidingPanel timePickerSlidingPanel;

    /* JADX INFO: compiled from: TPTimePicker.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b \u0010!J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0006\u0010\f\u001a\u00020\u000bR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0010\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lbo/c$a;", "", "", "cancelable", "e", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "g", "Lbo/c$b;", "onButtonClickListener", "f", "Lbo/c;", "a", "Landroid/content/Context;", "Landroid/content/Context;", "context", "b", "Lcom/tplinkra/iot/devices/common/Schedule;", "d", "()Lcom/tplinkra/iot/devices/common/Schedule;", "setSchedule", "(Lcom/tplinkra/iot/devices/common/Schedule;)V", "c", "Lbo/c$b;", "()Lbo/c$b;", "setButtonClickListener", "(Lbo/c$b;)V", "buttonClickListener", "Z", "()Z", "setCancelable", "(Z)V", "<init>", "(Landroid/content/Context;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private Schedule schedule;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private b buttonClickListener;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean cancelable;

        public a(Context context) {
            j.h(context, "context");
            this.context = context;
        }

        public final c a() {
            return new c(this.context, this, null);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getButtonClickListener() {
            return this.buttonClickListener;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getCancelable() {
            return this.cancelable;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Schedule getSchedule() {
            return this.schedule;
        }

        public final a e(boolean cancelable) {
            this.cancelable = cancelable;
            return this;
        }

        public final a f(b onButtonClickListener) {
            this.buttonClickListener = onButtonClickListener;
            return this;
        }

        public final a g(Schedule schedule) {
            this.schedule = schedule;
            return this;
        }
    }

    /* JADX INFO: compiled from: TPTimePicker.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\u0007"}, d2 = {"Lbo/c$b;", "", "Lpf0/j;", "onCancel", "", "timeInMin", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(int i11);

        void onCancel();
    }

    public /* synthetic */ c(Context context, a aVar, f fVar) {
        this(context, aVar);
    }

    private final void c(final a aVar) {
        findViewById(i.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: bo.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.d(aVar, this, view);
            }
        });
        findViewById(i.tv_done).setOnClickListener(new View.OnClickListener() { // from class: bo.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.e(aVar, this, view);
            }
        });
        View viewFindViewById = findViewById(i.time_picker_panel);
        j.g(viewFindViewById, "findViewById(R.id.time_picker_panel)");
        TimePickerSlidingPanel timePickerSlidingPanel = (TimePickerSlidingPanel) viewFindViewById;
        this.timePickerSlidingPanel = timePickerSlidingPanel;
        if (timePickerSlidingPanel == null) {
            j.y("timePickerSlidingPanel");
            timePickerSlidingPanel = null;
        }
        timePickerSlidingPanel.c(false, false, aVar.getSchedule(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(a builder, c this$0, View view) {
        j.h(builder, "$builder");
        j.h(this$0, "this$0");
        b buttonClickListener = builder.getButtonClickListener();
        if (buttonClickListener != null) {
            buttonClickListener.onCancel();
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(a builder, c this$0, View view) {
        j.h(builder, "$builder");
        j.h(this$0, "this$0");
        b buttonClickListener = builder.getButtonClickListener();
        if (buttonClickListener != null) {
            TimePickerSlidingPanel timePickerSlidingPanel = this$0.timePickerSlidingPanel;
            if (timePickerSlidingPanel == null) {
                j.y("timePickerSlidingPanel");
                timePickerSlidingPanel = null;
            }
            buttonClickListener.a(timePickerSlidingPanel.getMinutes());
        }
        this$0.dismiss();
    }

    private final void f() {
        Window window = getWindow();
        j.e(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setGravity(80);
        window.setWindowAnimations(q.DlgAnimationBottom);
        window.setAttributes(attributes);
    }

    private c(Context context, a aVar) {
        super(context, q.TPLoadingDialog);
        setContentView(u7.j.picker_date);
        f();
        setCancelable(aVar.getCancelable());
        setCanceledOnTouchOutside(aVar.getCancelable());
        c(aVar);
    }
}
