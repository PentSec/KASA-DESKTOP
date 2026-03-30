package com.tplink.iot.robot.setting.view;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.widget.SeekBar;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotVolumeBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotVolumeActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0014J\b\u0010\t\u001a\u00020\u0004H\u0014J\b\u0010\n\u001a\u00020\u0004H\u0014J\b\u0010\u000b\u001a\u00020\u0004H\u0014J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J\u001a\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016R\u0016\u0010\u0016\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006 "}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotVolumeActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotVolumeBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotGeneralSettingViewModel;", "Lpf0/j;", "wh", "", "getLayoutId", "loadData", "initDataBinding", "initView", "subscribeToViewModel", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "e", "Z", EventConstants.ClientConnection.NAME_CHANGED, "f", "I", "currentVolume", "g", "originalVolume", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotVolumeActivity extends RobotBaseSettingsActivity<ActivityRobotVolumeBinding, RobotGeneralSettingViewModel> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean changed;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int currentVolume;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int originalVolume;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f48124i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotVolumeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotVolumeActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotVolumeActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotVolumeActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotVolumeActivity() {
        super(RobotGeneralSettingViewModel.class);
    }

    public static final /* synthetic */ ActivityRobotVolumeBinding nh(RobotVolumeActivity robotVolumeActivity) {
        return robotVolumeActivity.eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(RobotVolumeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.eh().f29504d.setMessageAutoAdjust(null);
        this$0.gh().G0(this$0.currentVolume);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(RobotVolumeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.eh().f29504d.setMessageAutoAdjust(this$0.getString(R.string.robot_testing_volume));
        this$0.gh().t0();
    }

    private final void wh() {
        if (this.changed) {
            RobotUtils.x(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotVolumeActivity$setBack$1
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.finish();
                }
            });
        } else {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_volume;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        eh().d(gh());
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        eh().f29505e.setProgress(this.originalVolume);
        eh().f29502b.setRightEnabled(false);
        eh().f29502b.setOnRightClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.b3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotVolumeActivity.uh(this.f48135a, view);
            }
        });
        eh().f29505e.setOnSeekBarChangeListener(new b());
        eh().f29501a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.c3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotVolumeActivity.vh(this.f48141a, view);
            }
        });
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        super.loadData();
        gh().h0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        wh();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        wh();
        return true;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<Integer> liveDataK0 = gh().k0();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotVolumeActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer volume) {
                if (volume != null && volume.intValue() == -1) {
                    return;
                }
                int i11 = RobotVolumeActivity.this.originalVolume;
                if (volume != null && i11 == volume.intValue()) {
                    return;
                }
                RobotVolumeActivity robotVolumeActivity = RobotVolumeActivity.this;
                kotlin.jvm.internal.j.g(volume, "volume");
                robotVolumeActivity.originalVolume = volume.intValue();
                RobotVolumeActivity.nh(RobotVolumeActivity.this).f29506f.setText(String.valueOf(volume));
                RobotVolumeActivity.nh(RobotVolumeActivity.this).f29505e.setProgress(volume.intValue());
                RobotVolumeActivity.nh(RobotVolumeActivity.this).f29502b.setRightEnabled(false);
            }
        };
        liveDataK0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.y2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotVolumeActivity.xh(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataA0 = gh().a0();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotVolumeActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool.booleanValue()) {
                    RobotVolumeActivity.this.finish();
                } else {
                    com.tplink.libbaseui.base.utils.f0.A(RobotVolumeActivity.this, R.string.general_failed);
                }
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.z2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotVolumeActivity.yh(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataD0 = gh().d0();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotVolumeActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool.booleanValue()) {
                    return;
                }
                com.tplink.libbaseui.base.utils.f0.A(RobotVolumeActivity.this, R.string.general_failed);
            }
        };
        liveDataD0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.a3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotVolumeActivity.zh(lVar3, obj);
            }
        });
    }

    /* JADX INFO: compiled from: RobotVolumeActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/robot/setting/view/RobotVolumeActivity$b", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "seekBar", "", NotificationCompat.CATEGORY_PROGRESS, "", "fromUser", "Lpf0/j;", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SeekBar.OnSeekBarChangeListener {
        b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            RobotVolumeActivity.nh(RobotVolumeActivity.this).f29506f.setText(String.valueOf(i11));
            RobotVolumeActivity.this.currentVolume = i11;
            RobotVolumeActivity robotVolumeActivity = RobotVolumeActivity.this;
            robotVolumeActivity.changed = robotVolumeActivity.originalVolume != RobotVolumeActivity.this.currentVolume;
            RobotVolumeActivity.nh(RobotVolumeActivity.this).f29502b.setRightEnabled(RobotVolumeActivity.this.changed);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
