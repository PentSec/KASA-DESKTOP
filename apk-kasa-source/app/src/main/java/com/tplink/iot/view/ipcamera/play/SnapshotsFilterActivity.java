package com.tplink.iot.view.ipcamera.play;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotsFilterActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00192\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014R\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/view/ipcamera/play/SnapshotsFilterActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initData", "initView", "mh", "vh", "", "place", "wh", "yh", "xh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "Landroid/widget/CompoundButton;", "a", "[Landroid/widget/CompoundButton;", "cbs", "b", "I", "snapshotsFilter", "<init>", "()V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SnapshotsFilterActivity extends BaseActivity {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private CompoundButton[] cbs;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int snapshotsFilter;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f52393c = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.play.SnapshotsFilterActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SnapshotsFilterActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/view/ipcamera/play/SnapshotsFilterActivity$a;", "", "Landroid/content/Context;", "context", "", "snapshotsFilter", "Lpf0/j;", "a", "", "ARG_RESULT", "Ljava/lang/String;", "ARG_SNAPSHOTS_FILTER", "DEFAULT_FILTER", "I", "REQUEST_CODE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            if (context instanceof Activity) {
                Intent intent = new Intent(context, (Class<?>) SnapshotsFilterActivity.class);
                intent.putExtra("arg_snapshots_filter", i11);
                ((Activity) context).startActivityForResult(intent, 100);
            }
        }

        private Companion() {
        }
    }

    private final void initData() {
        Intent intent = getIntent();
        if (intent != null) {
            this.snapshotsFilter = intent.getIntExtra("arg_snapshots_filter", 0);
        }
    }

    private final void initView() {
        CheckBox cb_motion = (CheckBox) _$_findCachedViewById(oo.a.cb_motion);
        kotlin.jvm.internal.j.g(cb_motion, "cb_motion");
        CheckBox cb_human_move = (CheckBox) _$_findCachedViewById(oo.a.cb_human_move);
        kotlin.jvm.internal.j.g(cb_human_move, "cb_human_move");
        RadioButton cb_baby_cry = (RadioButton) _$_findCachedViewById(oo.a.cb_baby_cry);
        kotlin.jvm.internal.j.g(cb_baby_cry, "cb_baby_cry");
        RadioButton cb_area_intrusion = (RadioButton) _$_findCachedViewById(oo.a.cb_area_intrusion);
        kotlin.jvm.internal.j.g(cb_area_intrusion, "cb_area_intrusion");
        RadioButton cb_line_crossing = (RadioButton) _$_findCachedViewById(oo.a.cb_line_crossing);
        kotlin.jvm.internal.j.g(cb_line_crossing, "cb_line_crossing");
        RadioButton cb_camera_tamper = (RadioButton) _$_findCachedViewById(oo.a.cb_camera_tamper);
        kotlin.jvm.internal.j.g(cb_camera_tamper, "cb_camera_tamper");
        CompoundButton[] compoundButtonArr = {cb_motion, cb_human_move, cb_baby_cry, cb_area_intrusion, cb_line_crossing, cb_camera_tamper};
        this.cbs = compoundButtonArr;
        compoundButtonArr[0].setChecked((this.snapshotsFilter & 1) == 1);
        CompoundButton[] compoundButtonArr2 = this.cbs;
        CompoundButton[] compoundButtonArr3 = null;
        if (compoundButtonArr2 == null) {
            kotlin.jvm.internal.j.y("cbs");
            compoundButtonArr2 = null;
        }
        compoundButtonArr2[1].setChecked((this.snapshotsFilter & 2) == 2);
        CompoundButton[] compoundButtonArr4 = this.cbs;
        if (compoundButtonArr4 == null) {
            kotlin.jvm.internal.j.y("cbs");
            compoundButtonArr4 = null;
        }
        compoundButtonArr4[2].setChecked((this.snapshotsFilter & 4) == 4);
        CompoundButton[] compoundButtonArr5 = this.cbs;
        if (compoundButtonArr5 == null) {
            kotlin.jvm.internal.j.y("cbs");
            compoundButtonArr5 = null;
        }
        compoundButtonArr5[3].setChecked((this.snapshotsFilter & 8) == 8);
        CompoundButton[] compoundButtonArr6 = this.cbs;
        if (compoundButtonArr6 == null) {
            kotlin.jvm.internal.j.y("cbs");
            compoundButtonArr6 = null;
        }
        compoundButtonArr6[4].setChecked((this.snapshotsFilter & 16) == 16);
        CompoundButton[] compoundButtonArr7 = this.cbs;
        if (compoundButtonArr7 == null) {
            kotlin.jvm.internal.j.y("cbs");
        } else {
            compoundButtonArr3 = compoundButtonArr7;
        }
        compoundButtonArr3[5].setChecked((this.snapshotsFilter & 32) == 32);
        yh();
    }

    private final void mh() {
        ((RelativeLayout) _$_findCachedViewById(oo.a.rl_baby_cry)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.h4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SnapshotsFilterActivity.nh(this.f52642a, view);
            }
        });
        ((RelativeLayout) _$_findCachedViewById(oo.a.rl_human_move)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.i4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SnapshotsFilterActivity.oh(this.f52651a, view);
            }
        });
        ((RelativeLayout) _$_findCachedViewById(oo.a.rl_motion)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.j4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SnapshotsFilterActivity.ph(this.f52660a, view);
            }
        });
        ((RelativeLayout) _$_findCachedViewById(oo.a.rl_area_intrusion)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.k4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SnapshotsFilterActivity.qh(this.f52669a, view);
            }
        });
        ((RelativeLayout) _$_findCachedViewById(oo.a.rl_line_crossing)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.l4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SnapshotsFilterActivity.rh(this.f52677a, view);
            }
        });
        ((RelativeLayout) _$_findCachedViewById(oo.a.rl_camera_tamper)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.m4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SnapshotsFilterActivity.sh(this.f52685a, view);
            }
        });
        ((TextView) _$_findCachedViewById(oo.a.tv_apply)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.n4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SnapshotsFilterActivity.th(this.f52692a, view);
            }
        });
        ((TextView) _$_findCachedViewById(oo.a.tv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.o4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SnapshotsFilterActivity.uh(this.f52698a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(SnapshotsFilterActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.wh(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(SnapshotsFilterActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.wh(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(SnapshotsFilterActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.wh(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(SnapshotsFilterActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.wh(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(SnapshotsFilterActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.wh(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(SnapshotsFilterActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.wh(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(SnapshotsFilterActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.xh();
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(SnapshotsFilterActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    private final void wh(int i11) {
        CompoundButton[] compoundButtonArr = this.cbs;
        CompoundButton[] compoundButtonArr2 = null;
        if (compoundButtonArr == null) {
            kotlin.jvm.internal.j.y("cbs");
            compoundButtonArr = null;
        }
        CompoundButton compoundButton = compoundButtonArr[i11];
        CompoundButton[] compoundButtonArr3 = this.cbs;
        if (compoundButtonArr3 == null) {
            kotlin.jvm.internal.j.y("cbs");
        } else {
            compoundButtonArr2 = compoundButtonArr3;
        }
        compoundButton.setChecked(!compoundButtonArr2[i11].isChecked());
        yh();
    }

    private final void xh() {
        CompoundButton[] compoundButtonArr = this.cbs;
        if (compoundButtonArr == null) {
            kotlin.jvm.internal.j.y("cbs");
            compoundButtonArr = null;
        }
        int length = compoundButtonArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            CompoundButton[] compoundButtonArr2 = this.cbs;
            if (compoundButtonArr2 == null) {
                kotlin.jvm.internal.j.y("cbs");
                compoundButtonArr2 = null;
            }
            if (compoundButtonArr2[i12].isChecked()) {
                i11 += 1 << i12;
            }
        }
        Intent intent = new Intent();
        intent.putExtra("arg_result", i11);
        setResult(-1, intent);
    }

    private final void yh() {
        CompoundButton[] compoundButtonArr = this.cbs;
        if (compoundButtonArr == null) {
            kotlin.jvm.internal.j.y("cbs");
            compoundButtonArr = null;
        }
        int i11 = 0;
        for (CompoundButton compoundButton : compoundButtonArr) {
            if (compoundButton.isChecked()) {
                i11++;
            }
        }
        int i12 = oo.a.tv_apply;
        ((TextView) _$_findCachedViewById(i12)).setEnabled(i11 != 0);
        ((TextView) _$_findCachedViewById(i12)).setTextColor(((TextView) _$_findCachedViewById(i12)).isEnabled() ? ContextCompat.getColor(this, R.color.color_333333) : ContextCompat.getColor(this, R.color.color_cc333333));
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f52393c;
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

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_snapshots_filter);
        initData();
        initView();
        mh();
        vh();
    }

    private final void vh() {
    }
}
