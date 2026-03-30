package com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.schedule.list.DeviceScheduleActivity;
import com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.DoNotDisturbScheduleAdapter;
import com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.DoNotDisturbScheduleEditActivity;
import com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.DoNotDisturbScheduleListActivity;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.events.EventConstants;
import gh.a;
import gh.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import ng.DoNotDisturbScheduleViewModel;
import ng.l;
import ng.m;
import ng.n;
import u7.p;
import x7.i;
import yn.c;

/* JADX INFO: compiled from: DoNotDisturbScheduleListActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 M2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001NB\u0007¢\u0006\u0004\bK\u0010LJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\bH\u0016J\u0016\u0010\u0019\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016J\"\u0010!\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010AR\u0016\u0010F\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010AR\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006O"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleListActivity;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpActivity;", "Lng/m;", "Lng/l;", "Lpf0/j;", "Dh", "initView", "Hh", "", PreviewAudio.AUDIO_ENABLE, "Ih", "Ch", "", "position", "Jh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "t", "Bh", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Q7", "", "Lcom/tplinkra/iot/devices/common/Schedule;", "scheduleList", "i4", "t1", "T8", "Ab", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplinkra/iot/devices/DeviceContext;", "k", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "o", "Ljava/lang/String;", "deviceId", "Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleAdapter;", "p", "Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleAdapter;", "dndScheduleAdapter", "", "Lng/o;", "q", "Ljava/util/List;", "viewModels", "Landroid/view/View;", "r", "Landroid/view/View;", "rootView", "Landroidx/recyclerview/widget/RecyclerView;", "s", "Landroidx/recyclerview/widget/RecyclerView;", "rvDndSchedule", "Lgh/a;", "v", "Lgh/a;", "dndSwitchViewDelegate", "Landroid/widget/TextView;", "w", "Landroid/widget/TextView;", "btnAddSchedule", "x", "btnAddScheduleDisable", "y", "tvScheduleTips", "Lyn/c;", "z", "Lyn/c;", "snackbarPrompt", "<init>", "()V", "B", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DoNotDisturbScheduleListActivity extends AbstractMvpActivity<m, l> implements m {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String H;
    private static final String I;
    private static final String L;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String deviceId;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private DoNotDisturbScheduleAdapter dndScheduleAdapter;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private View rootView;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private RecyclerView rvDndSchedule;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private a dndSwitchViewDelegate;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private TextView btnAddSchedule;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private TextView btnAddScheduleDisable;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private TextView tvScheduleTips;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private yn.c snackbarPrompt;
    public Map<Integer, View> A = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private List<DoNotDisturbScheduleViewModel> viewModels = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.DoNotDisturbScheduleListActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DoNotDisturbScheduleListActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleListActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", "a", "", "EXTRA_KEY_DEVICE_ID", "Ljava/lang/String;", "EXTRA_KEY_DND_ENABLE", "TAG_DELETE_CHECK_DIALOG", "TAG_PROGRESS_DIALOG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Activity activity, DeviceContext deviceContext, boolean z11) {
            j.h(deviceContext, "deviceContext");
            Intent intent = new Intent(activity, (Class<?>) DoNotDisturbScheduleListActivity.class);
            intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            intent.putExtra("EXTRA_KEY_DND_ENABLE", z11);
            if (activity != null) {
                activity.startActivity(intent);
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DoNotDisturbScheduleListActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleListActivity$b", "Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleAdapter$b;", "", "position", "Lpf0/j;", "a", "c", "", PreviewAudio.AUDIO_ENABLE, "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements DoNotDisturbScheduleAdapter.b {
        b() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.DoNotDisturbScheduleAdapter.b
        public void a(int i11) {
            yn.c cVar = DoNotDisturbScheduleListActivity.this.snackbarPrompt;
            if (cVar != null) {
                cVar.f();
            }
            DoNotDisturbScheduleEditActivity.Companion companion = DoNotDisturbScheduleEditActivity.INSTANCE;
            DoNotDisturbScheduleListActivity doNotDisturbScheduleListActivity = DoNotDisturbScheduleListActivity.this;
            companion.b(doNotDisturbScheduleListActivity, ((DoNotDisturbScheduleViewModel) doNotDisturbScheduleListActivity.viewModels.get(i11)).getSchedule());
        }

        @Override // com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.DoNotDisturbScheduleAdapter.b
        public void b(int i11, boolean z11) {
            DeviceContext deviceContext = DoNotDisturbScheduleListActivity.this.deviceContext;
            if (deviceContext != null) {
                DoNotDisturbScheduleListActivity doNotDisturbScheduleListActivity = DoNotDisturbScheduleListActivity.this;
                ((l) ((AbstractMvpActivity) doNotDisturbScheduleListActivity).f22603g).T(deviceContext, ((DoNotDisturbScheduleViewModel) doNotDisturbScheduleListActivity.viewModels.get(i11)).getSchedule(), i11, z11);
            }
        }

        @Override // com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.DoNotDisturbScheduleAdapter.b
        public void c(int i11) {
            DoNotDisturbScheduleListActivity.this.Jh(i11);
        }
    }

    /* JADX INFO: compiled from: DoNotDisturbScheduleListActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleListActivity$c", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements c.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceContext f17008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f17009c;

        c(DeviceContext deviceContext, int i11) {
            this.f17008b = deviceContext;
            this.f17009c = i11;
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            l lVar = (l) ((AbstractMvpActivity) DoNotDisturbScheduleListActivity.this).f22603g;
            if (lVar != null) {
                lVar.z7(this.f17008b, ((DoNotDisturbScheduleViewModel) DoNotDisturbScheduleListActivity.this.viewModels.get(this.f17009c)).getSchedule());
            }
            snackbarDialogStyle.f();
        }
    }

    /* JADX INFO: compiled from: DoNotDisturbScheduleListActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleListActivity$d", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements c.b {
        d() {
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            snackbarDialogStyle.f();
        }
    }

    static {
        String simpleName = DeviceScheduleActivity.class.getSimpleName();
        j.g(simpleName, "DeviceScheduleActivity::class.java.simpleName");
        H = simpleName;
        I = simpleName + "._PROGRESS_DIALOG";
        L = simpleName + "._DELETE_CHECK_DIALOG";
    }

    private final void Ch() {
        View view = this.rootView;
        if (view == null) {
            j.y("rootView");
            view = null;
        }
        Snackbar.make(view, p.dnd_schedule_limits, 0).show();
    }

    private final void Dh() {
        if (getIntent() != null) {
            this.deviceId = String.valueOf(getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID"));
            AppManager appManagerC = i.u().c();
            DeviceContext deviceContextZ = null;
            String str = null;
            if (appManagerC != null) {
                String str2 = this.deviceId;
                if (str2 == null) {
                    j.y("deviceId");
                } else {
                    str = str2;
                }
                deviceContextZ = appManagerC.z(str);
            }
            this.deviceContext = deviceContextZ;
        }
        if (this.deviceContext == null) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(DoNotDisturbScheduleListActivity this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        this$0.Ih(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(DoNotDisturbScheduleListActivity this$0, View view) {
        j.h(this$0, "this$0");
        DoNotDisturbScheduleEditActivity.INSTANCE.a(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(DoNotDisturbScheduleListActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Ch();
    }

    private final void Hh() {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            ((l) this.f22603g).q(deviceContext);
        }
    }

    private final void Ih(boolean z11) {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            ((l) this.f22603g).O2(deviceContext, z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Jh(int i11) {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            String string = getResources().getString(p.event_delete_schedule);
            j.g(string, "resources.getString(R.st…ng.event_delete_schedule)");
            String string2 = getResources().getString(p.button_delete);
            j.g(string2, "resources.getString(R.string.button_delete)");
            yn.c cVarJ = new yn.c(string, string2, getResources().getString(p.button_cancel), u7.j.layout_snackbar_dialog_negative_style).i(new c(deviceContext, i11)).j(new d());
            View view = this.rootView;
            if (view == null) {
                j.y("rootView");
                view = null;
            }
            yn.c cVarC = cVarJ.c(view);
            this.snackbarPrompt = cVarC;
            if (cVarC != null) {
                cVarC.g();
            }
        }
    }

    private final void initView() {
        View viewFindViewById = findViewById(u7.i.root_view);
        j.g(viewFindViewById, "findViewById(R.id.root_view)");
        this.rootView = viewFindViewById;
        a aVar = new a(findViewById(u7.i.view_dnd_switch));
        this.dndSwitchViewDelegate = aVar;
        aVar.a(new b.C0502b().o(getString(p.kd110_ftt_do_not_disturb_title)).u(new CompoundButton.OnCheckedChangeListener() { // from class: ng.i
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                DoNotDisturbScheduleListActivity.Eh(this.f83480a, compoundButton, z11);
            }
        }).n());
        Intent intent = getIntent();
        TextView textView = null;
        if (intent != null) {
            a aVar2 = this.dndSwitchViewDelegate;
            if (aVar2 == null) {
                j.y("dndSwitchViewDelegate");
                aVar2 = null;
            }
            aVar2.s(intent.getBooleanExtra("EXTRA_KEY_DND_ENABLE", false));
        }
        View viewFindViewById2 = findViewById(u7.i.rv_schedule_list);
        j.g(viewFindViewById2, "findViewById(R.id.rv_schedule_list)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.rvDndSchedule = recyclerView;
        if (recyclerView == null) {
            j.y("rvDndSchedule");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.dndScheduleAdapter = new DoNotDisturbScheduleAdapter(new b(), new ArrayList());
        RecyclerView recyclerView2 = this.rvDndSchedule;
        if (recyclerView2 == null) {
            j.y("rvDndSchedule");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(this.dndScheduleAdapter);
        View viewFindViewById3 = findViewById(u7.i.tv_add_schedule);
        j.g(viewFindViewById3, "findViewById(R.id.tv_add_schedule)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.btnAddSchedule = textView2;
        if (textView2 == null) {
            j.y("btnAddSchedule");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: ng.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DoNotDisturbScheduleListActivity.Fh(this.f83481a, view);
            }
        });
        View viewFindViewById4 = findViewById(u7.i.tv_add_schedule_disable);
        j.g(viewFindViewById4, "findViewById(R.id.tv_add_schedule_disable)");
        TextView textView3 = (TextView) viewFindViewById4;
        this.btnAddScheduleDisable = textView3;
        if (textView3 == null) {
            j.y("btnAddScheduleDisable");
        } else {
            textView = textView3;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: ng.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DoNotDisturbScheduleListActivity.Gh(this.f83482a, view);
            }
        });
        View viewFindViewById5 = findViewById(u7.i.tv_schedule_tips);
        j.g(viewFindViewById5, "findViewById(R.id.tv_schedule_tips)");
        this.tvScheduleTips = (TextView) viewFindViewById5;
        ((TextView) findViewById(u7.i.switch_tips_text)).setText(getString(nb.c.c(this.deviceContext, "2.3.16") ? p.dnd_switch_tips : p.dnd_switch_tips_new));
    }

    @Override // ng.m
    public void Ab() {
        fh(I);
        View view = this.rootView;
        if (view == null) {
            j.y("rootView");
            view = null;
        }
        Snackbar.make(view, p.view_text_macro_msg_rule_conflict_common, 0).show();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    /* JADX INFO: renamed from: Bh, reason: merged with bridge method [inline-methods] */
    public l i1() {
        zd0.a aVarR = zd0.a.r();
        j.g(aVarR, "getAppConfig()");
        return new n(aVarR);
    }

    @Override // ng.m
    public void Q7(boolean z11) {
        fh(I);
        a aVar = this.dndSwitchViewDelegate;
        if (aVar == null) {
            j.y("dndSwitchViewDelegate");
            aVar = null;
        }
        aVar.t(z11, true);
    }

    @Override // ng.m
    public void T8() {
        fh(I);
        View view = this.rootView;
        if (view == null) {
            j.y("rootView");
            view = null;
        }
        Snackbar.make(view, p.msg_failed_auto, 0).show();
    }

    @Override // ng.m
    public void i4(List<? extends Schedule> scheduleList) {
        j.h(scheduleList, "scheduleList");
        fh(I);
        this.viewModels.clear();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            Iterator<? extends Schedule> it = scheduleList.iterator();
            while (it.hasNext()) {
                this.viewModels.add(new DoNotDisturbScheduleViewModel(it.next(), deviceContext));
            }
        }
        DoNotDisturbScheduleAdapter doNotDisturbScheduleAdapter = this.dndScheduleAdapter;
        if (doNotDisturbScheduleAdapter != null) {
            doNotDisturbScheduleAdapter.o(this.viewModels);
        }
        TextView textView = null;
        if (this.viewModels.size() < 5) {
            TextView textView2 = this.btnAddSchedule;
            if (textView2 == null) {
                j.y("btnAddSchedule");
                textView2 = null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.btnAddScheduleDisable;
            if (textView3 == null) {
                j.y("btnAddScheduleDisable");
                textView3 = null;
            }
            textView3.setVisibility(8);
        } else {
            TextView textView4 = this.btnAddSchedule;
            if (textView4 == null) {
                j.y("btnAddSchedule");
                textView4 = null;
            }
            textView4.setVisibility(8);
            TextView textView5 = this.btnAddScheduleDisable;
            if (textView5 == null) {
                j.y("btnAddScheduleDisable");
                textView5 = null;
            }
            textView5.setVisibility(0);
        }
        TextView textView6 = this.tvScheduleTips;
        if (textView6 == null) {
            j.y("tvScheduleTips");
        } else {
            textView = textView6;
        }
        textView.setText(this.viewModels.isEmpty() ? p.dnd_schedule_empty_tips : p.dnd_schedule_exists_tips);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        Serializable serializableExtra;
        DeviceContext deviceContext;
        Serializable serializableExtra2;
        Serializable serializableExtra3;
        super.onActivityResult(i11, i12, intent);
        if (i12 != -1) {
            return;
        }
        t();
        if (intent != null && (serializableExtra3 = intent.getSerializableExtra("EXTRA_KEY_ADD_SCHEDULE")) != null) {
            DeviceContext deviceContext2 = this.deviceContext;
            if (deviceContext2 != null) {
                ((l) this.f22603g).u8(deviceContext2, (Schedule) serializableExtra3);
                return;
            }
            return;
        }
        if (intent != null && (serializableExtra2 = intent.getSerializableExtra("EXTRA_KEY_EDIT_SCHEDULE")) != null) {
            DeviceContext deviceContext3 = this.deviceContext;
            if (deviceContext3 != null) {
                ((l) this.f22603g).e8(deviceContext3, (Schedule) serializableExtra2);
                return;
            }
            return;
        }
        if (intent == null || (serializableExtra = intent.getSerializableExtra("EXTRA_KEY_DELETE_SCHEDULE")) == null || (deviceContext = this.deviceContext) == null) {
            return;
        }
        ((l) this.f22603g).z7(deviceContext, (Schedule) serializableExtra);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_dnd_schedule_list);
        Dh();
        initView();
        Hh();
    }

    @Override // ng.m
    public void t() {
        nh(getString(p.toast_waiting), I);
    }

    @Override // ng.m
    public void t1(int i11, boolean z11) {
        fh(I);
        this.viewModels.get(i11).getSchedule().setEnabled(Boolean.valueOf(z11));
        DoNotDisturbScheduleAdapter doNotDisturbScheduleAdapter = this.dndScheduleAdapter;
        if (doNotDisturbScheduleAdapter != null) {
            doNotDisturbScheduleAdapter.o(this.viewModels);
        }
    }
}
