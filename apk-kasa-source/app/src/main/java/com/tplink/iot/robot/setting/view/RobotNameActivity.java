package com.tplink.iot.robot.setting.view;

import android.app.Activity;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotNameBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotNameActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\b\u0010\u0006\u001a\u00020\u0004H\u0014J\b\u0010\u0007\u001a\u00020\u0004H\u0014J\b\u0010\b\u001a\u00020\u0004H\u0014J\b\u0010\t\u001a\u00020\u0004H\u0014J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotNameActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotNameBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "Lpf0/j;", "initData", "initView", "initDataBinding", "subscribeToViewModel", "onDestroy", "", "getLayoutId", "", "e", "Ljava/lang/String;", "originalName", "Landroidx/databinding/ObservableField;", "f", "Landroidx/databinding/ObservableField;", "robotNameField", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotNameActivity extends RobotBaseSettingsActivity<ActivityRobotNameBinding, RobotSettingViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String originalName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ObservableField<String> robotNameField;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f48086g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotNameActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotNameActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotNameActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "robotName", "Lpf0/j;", "a", "KEY_DEVICE_NAME", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity context, String deviceIdMD5, String str) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotNameActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("device_name", str);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotNameActivity() {
        super(RobotSettingViewModel.class);
        this.originalName = "";
    }

    public static final /* synthetic */ ActivityRobotNameBinding lh(RobotNameActivity robotNameActivity) {
        return robotNameActivity.eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(RobotNameActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.eh().f29301a.setText((CharSequence) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(RobotNameActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        RobotSettingViewModel robotSettingViewModelGh = this$0.gh();
        ObservableField<String> observableField = this$0.robotNameField;
        if (observableField == null) {
            kotlin.jvm.internal.j.y("robotNameField");
            observableField = null;
        }
        String str = observableField.get();
        if (str == null) {
            str = "";
        }
        robotSettingViewModelGh.e1(str);
        com.tplink.libbaseui.base.utils.f0.w(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_name;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initData() {
        super.initData();
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_name") : null;
        if (stringExtra == null) {
            stringExtra = this.originalName;
        }
        this.originalName = stringExtra;
        this.robotNameField = new ObservableField<>(stringExtra);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        ActivityRobotNameBinding activityRobotNameBindingEh = eh();
        ObservableField<String> observableField = this.robotNameField;
        if (observableField == null) {
            kotlin.jvm.internal.j.y("robotNameField");
            observableField = null;
        }
        activityRobotNameBindingEh.d(observableField);
        eh().e(new b());
        eh().f29302b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.l1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotNameActivity.nh(this.f48176a, view);
            }
        });
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        eh().f29303c.setOnRightClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotNameActivity.oh(this.f48180a, view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.tplink.iot.view.quicksetup.base.j.O(this);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<Integer> liveDataV0 = gh().v0();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotNameActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                com.tplink.libbaseui.base.utils.f0.j();
                if (num != null && num.intValue() == 0) {
                    RobotNameActivity.this.finish();
                } else if (num != null && num.intValue() == -1012) {
                    com.tplink.iot.Utils.n0.f();
                } else {
                    com.tplink.libbaseui.base.utils.f0.A(RobotNameActivity.this, R.string.operation_failed_try_again);
                }
            }
        };
        liveDataV0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.k1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotNameActivity.ph(lVar, obj);
            }
        });
    }

    /* JADX INFO: compiled from: RobotNameActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/robot/setting/view/RobotNameActivity$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ToolBar toolBar = RobotNameActivity.lh(RobotNameActivity.this).f29303c;
            boolean z11 = false;
            if (editable != null) {
                if ((editable.length() > 0) && !kotlin.jvm.internal.j.c(editable.toString(), RobotNameActivity.this.originalName)) {
                    z11 = true;
                }
            }
            toolBar.setRightEnabled(z11);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
