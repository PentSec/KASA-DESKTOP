package com.tplink.iot.view.ipcamera.preview.mode.kasa;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.CompoundButton;
import com.tplink.iot.databinding.ActivityKasaModeTargetTrackBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaModeTargetTrackActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0014R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeTargetTrackActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaModeTargetTrackBinding;", "Lpf0/j;", "initData", "", "getLayoutId", "initView", "onResume", "", "a", "Ljava/lang/String;", "deviceIdMD5", "b", "deviceId", "", "c", "Z", "inHomeModel", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaModeTargetTrackActivity extends IoTMVVMBaseActivity<ActivityKasaModeTargetTrackBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String deviceId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean inHomeModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f53058d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeTargetTrackActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaModeTargetTrackActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeTargetTrackActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "deviceId", "", "isHomeMode", "Lpf0/j;", "a", "EXTRA_KEY_DEVICE_ID", "Ljava/lang/String;", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, String deviceId, boolean z11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(deviceId, "deviceId");
            Intent intent = new Intent(context, (Class<?>) KasaModeTargetTrackActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("KasaModeTargetTrackActivity.DEVICE_ID", deviceId);
            intent.putExtra("detection_home_mode", z11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(KasaModeTargetTrackActivity this$0, CompoundButton compoundButton, final boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String str = this$0.deviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        z70.o.G(str, this$0.inHomeModel, new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.k1
            @Override // h80.b
            public final void a(Object obj) {
                KasaModeTargetTrackActivity.jh(z11, (com.tplink.libtpmediaother.database.model.d) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(boolean z11, com.tplink.libtpmediaother.database.model.d dVar) {
        dVar.L(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(KasaModeTargetTrackActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMBinding().f27507a.setChecked(!this$0.getMBinding().f27507a.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(KasaModeTargetTrackActivity this$0, com.tplink.libtpmediaother.database.model.d entity) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(entity, "entity");
        this$0.getMBinding().f27507a.setChecked(entity.m());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f53058d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53058d;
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

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_kasa_mode_target_track;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KasaModeTargetTrackActivity.DEVICE_ID");
        this.deviceId = stringExtra2 != null ? stringExtra2 : "";
        this.inHomeModel = getIntent().getBooleanExtra("detection_home_mode", false);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.target_track_title);
        getMBinding().f27507a.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.i1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                KasaModeTargetTrackActivity.ih(this.f53097a, compoundButton, z11);
            }
        });
        getMBinding().f27507a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeTargetTrackActivity.kh(this.f53100a, view);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        String str = this.deviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        z70.o.r(str, this.inHomeModel, new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.h1
            @Override // h80.b
            public final void a(Object obj) {
                KasaModeTargetTrackActivity.lh(this.f53087a, (com.tplink.libtpmediaother.database.model.d) obj);
            }
        });
    }
}
