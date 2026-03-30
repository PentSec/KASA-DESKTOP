package com.tplink.iot.robot.setting.view;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotLanguageBinding;
import com.tplink.iot.robot.setting.adapter.RobotLanguageAdapter;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.view.RobotLanguageActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VoiceDownloadState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VoicePackage;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VoicePackages;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotLanguageActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 )2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001*B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0014J\b\u0010\n\u001a\u00020\u0004H\u0014J\b\u0010\u000b\u001a\u00020\u0004H\u0014J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J\u001a\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotLanguageActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotLanguageBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotGeneralSettingViewModel;", "Lpf0/j;", "Ah", "xh", "", "getLayoutId", "initView", "loadData", "subscribeToViewModel", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "Lcom/tplink/iot/robot/setting/adapter/RobotLanguageAdapter;", "e", "Lcom/tplink/iot/robot/setting/adapter/RobotLanguageAdapter;", "languageAdapter", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoicePackage;", "f", "Ljava/util/List;", "voicePackageList", "g", "I", "selectedPosition", "", "i", "Ljava/lang/String;", "currentLanguage", "k", "Z", "startDownload", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotLanguageActivity extends RobotBaseSettingsActivity<ActivityRobotLanguageBinding, RobotGeneralSettingViewModel> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private RobotLanguageAdapter languageAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<VoicePackage> voicePackageList;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int selectedPosition;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String currentLanguage;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean startDownload;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f48065o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotLanguageActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotLanguageActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotLanguageActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotLanguageActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotLanguageActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: RobotLanguageActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoiceDownloadState;", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoiceDownloadState;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<VoiceDownloadState, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(RobotLanguageActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            RobotLanguageActivity.qh(this$0).e0();
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(VoiceDownloadState voiceDownloadState) {
            invoke2(voiceDownloadState);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(VoiceDownloadState voiceDownloadState) {
            int status = voiceDownloadState.getStatus();
            if (status == 0) {
                RobotLanguageActivity.mh(RobotLanguageActivity.this).f29205b.a();
                RobotLanguageActivity.mh(RobotLanguageActivity.this).f29204a.setRightEnabled(false);
                return;
            }
            if (status != 1 && status != 2) {
                if (status != 3) {
                    RobotLanguageActivity.mh(RobotLanguageActivity.this).f29205b.a();
                    if (RobotLanguageActivity.this.startDownload) {
                        com.tplink.libbaseui.base.utils.f0.B(RobotLanguageActivity.this, R.string.general_failed, null);
                        return;
                    }
                    return;
                }
                RobotLanguageActivity.mh(RobotLanguageActivity.this).f29205b.a();
                if (RobotLanguageActivity.this.startDownload) {
                    com.tplink.iot.Utils.extension.l.o(RobotLanguageActivity.this, null, 1, null);
                }
                RobotLanguageActivity.mh(RobotLanguageActivity.this).f29204a.setRightEnabled(false);
                return;
            }
            RobotLanguageActivity.this.startDownload = true;
            CameraLoadingView cameraLoadingView = RobotLanguageActivity.mh(RobotLanguageActivity.this).f29205b;
            RobotLanguageActivity robotLanguageActivity = RobotLanguageActivity.this;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(voiceDownloadState.getDownloadProgress());
            sb2.append('%');
            cameraLoadingView.setMessageAutoAdjust(robotLanguageActivity.getString(R.string.fw_downloading_prefix, sb2.toString()));
            RobotLanguageActivity.mh(RobotLanguageActivity.this).f29205b.b();
            com.tplink.libbaseui.base.core.r rVar = ((BaseActivity) RobotLanguageActivity.this).mHandler;
            final RobotLanguageActivity robotLanguageActivity2 = RobotLanguageActivity.this;
            rVar.postDelayed(new Runnable() { // from class: com.tplink.iot.robot.setting.view.z0
                @Override // java.lang.Runnable
                public final void run() {
                    RobotLanguageActivity.AnonymousClass1.b(robotLanguageActivity2);
                }
            }, 1000L);
        }
    }

    public RobotLanguageActivity() {
        super(RobotGeneralSettingViewModel.class);
        this.voicePackageList = new ArrayList();
        this.selectedPosition = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ah() {
        Iterator<VoicePackage> it = this.voicePackageList.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else {
                if (this.currentLanguage != null && kotlin.jvm.internal.j.c(it.next().getName(), this.currentLanguage)) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        Integer numValueOf = Integer.valueOf(i11);
        RobotLanguageAdapter robotLanguageAdapter = null;
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            RobotLanguageAdapter robotLanguageAdapter2 = this.languageAdapter;
            if (robotLanguageAdapter2 == null) {
                kotlin.jvm.internal.j.y("languageAdapter");
            } else {
                robotLanguageAdapter = robotLanguageAdapter2;
            }
            robotLanguageAdapter.u(iIntValue);
        }
    }

    public static final /* synthetic */ ActivityRobotLanguageBinding mh(RobotLanguageActivity robotLanguageActivity) {
        return robotLanguageActivity.eh();
    }

    public static final /* synthetic */ RobotGeneralSettingViewModel qh(RobotLanguageActivity robotLanguageActivity) {
        return robotLanguageActivity.gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(RobotLanguageActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int size = this$0.voicePackageList.size();
        int i11 = this$0.selectedPosition;
        boolean z11 = false;
        if (i11 >= 0 && i11 < size) {
            z11 = true;
        }
        if (z11) {
            VoicePackage voicePackage = this$0.voicePackageList.get(i11);
            this$0.gh().C0(voicePackage.getId(), voicePackage.getName());
            this$0.startDownload = true;
            this$0.eh().f29205b.b();
        }
    }

    private final void xh() {
        String str = this.currentLanguage;
        if (str == null || kotlin.jvm.internal.j.c(str, gh().R().getValue())) {
            finish();
        } else {
            RobotUtils.x(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotLanguageActivity$setBack$1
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
        }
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
        return R.layout.activity_robot_language;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        ToolBar toolBar = eh().f29204a;
        toolBar.setRightEnabled(false);
        toolBar.setOnRightClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotLanguageActivity.wh(this.f48354a, view);
            }
        });
        RobotLanguageAdapter robotLanguageAdapter = new RobotLanguageAdapter();
        robotLanguageAdapter.t(new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotLanguageActivity$initView$2$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                this.this$0.selectedPosition = i11;
                RobotLanguageActivity.mh(this.this$0).f29204a.setRightEnabled(true);
            }
        });
        robotLanguageAdapter.s(this.voicePackageList);
        eh().f29206c.setAdapter(robotLanguageAdapter);
        this.languageAdapter = robotLanguageAdapter;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        super.loadData();
        gh().g0();
        gh().P();
        gh().e0();
        eh().f29205b.b();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        xh();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        xh();
        return true;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<VoiceDownloadState> liveDataF0 = gh().f0();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        liveDataF0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.w0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotLanguageActivity.yh(anonymousClass1, obj);
            }
        });
        LiveData<VoicePackages> liveDataY = gh().Y();
        final yf0.l<VoicePackages, pf0.j> lVar = new yf0.l<VoicePackages, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotLanguageActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(VoicePackages voicePackages) {
                invoke2(voicePackages);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(VoicePackages voicePackages) {
                List<VoicePackage> data = voicePackages.getData();
                if (data == null || data.isEmpty()) {
                    return;
                }
                RobotLanguageActivity.this.voicePackageList.clear();
                List list = RobotLanguageActivity.this.voicePackageList;
                List<VoicePackage> data2 = voicePackages.getData();
                kotlin.jvm.internal.j.e(data2);
                list.addAll(data2);
                RobotLanguageAdapter robotLanguageAdapter = RobotLanguageActivity.this.languageAdapter;
                if (robotLanguageAdapter == null) {
                    kotlin.jvm.internal.j.y("languageAdapter");
                    robotLanguageAdapter = null;
                }
                robotLanguageAdapter.s(RobotLanguageActivity.this.voicePackageList);
                RobotLanguageActivity.this.Ah();
                RobotLanguageActivity.mh(RobotLanguageActivity.this).f29205b.a();
            }
        };
        liveDataY.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.x0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotLanguageActivity.subscribeToViewModel$lambda$5(lVar, obj);
            }
        });
        LiveData<String> liveDataR = gh().R();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotLanguageActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                RobotLanguageActivity.this.currentLanguage = str;
                RobotLanguageActivity.this.Ah();
            }
        };
        liveDataR.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.y0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotLanguageActivity.zh(lVar2, obj);
            }
        });
    }
}
