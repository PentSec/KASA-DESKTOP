package com.tplink.iot.view.ipcamera.preview.mode.kasa;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.Checkable;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.ActivityKasaModeNotificationBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeNotificationActivity;
import com.tplink.iot.viewmodel.ipcamera.play.kasa.KasaModeNotificationViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TimeScrollPickerDialog;
import com.tplinkra.common.date.DayOfWeek;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import zn.d;

/* JADX INFO: compiled from: KasaModeNotificationActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0011B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeNotificationActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaModeNotificationBinding;", "Lcom/tplink/libbaseui/base/widget/TimeScrollPickerDialog$a;", "Lpf0/j;", "Ah", "", "getLayoutId", "initData", "initView", "subscribeToViewModel", "loadData", "Lcom/tplink/libbaseui/base/widget/TimeScrollPickerDialog;", "view", "minutesOfDay", "x7", "Lcom/tplink/iot/viewmodel/ipcamera/play/kasa/KasaModeNotificationViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/play/kasa/KasaModeNotificationViewModel;", "viewModel", "b", "I", "mStartTime", "c", "mEndTime", "", "d", "Z", "mStartTimeReady", "e", "mEndTimeReady", "", "f", "Ljava/lang/String;", "deviceId", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaModeNotificationActivity extends IoTMVVMBaseActivity<ActivityKasaModeNotificationBinding> implements TimeScrollPickerDialog.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private KasaModeNotificationViewModel viewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mStartTimeReady;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mEndTimeReady;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String deviceId;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f53033g = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mStartTime = 540;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mEndTime = PointerIconCompat.TYPE_GRAB;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeNotificationActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaModeNotificationActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeNotificationActivity$a;", "", "Landroid/app/Activity;", "activity", "", "deviceIdMd5", "deviceId", "", "isHomeMode", "Lpf0/j;", "a", "", "DEFAULT_CUSTOM_END_TIME", "I", "DEFAULT_CUSTOM_START_TIME", "EXTRA_KEY_DEVICE_ID", "Ljava/lang/String;", "TAG_END_TIME", "TAG_START_TIME", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String deviceIdMd5, String deviceId, boolean z11) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(deviceIdMd5, "deviceIdMd5");
            kotlin.jvm.internal.j.h(deviceId, "deviceId");
            Intent intent = new Intent(activity, (Class<?>) KasaModeNotificationActivity.class);
            intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceId);
            intent.putExtra("device_id_md5", deviceIdMd5);
            intent.putExtra("detection_home_mode", z11);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KasaModeNotificationActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeNotificationActivity$b", "Lcom/tplink/hellotp/ui/i;", "Landroid/widget/Checkable;", "buttonView", "", "isChecked", "Lpf0/j;", "v9", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements com.tplink.hellotp.ui.i<Checkable> {
        b() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable buttonView, boolean z11) {
            kotlin.jvm.internal.j.h(buttonView, "buttonView");
            if (KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).Q.getSelectedDays().isEmpty()) {
                KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).Q.setDaySelected(buttonView, true, true);
            }
            KasaModeNotificationViewModel kasaModeNotificationViewModel = KasaModeNotificationActivity.this.viewModel;
            if (kasaModeNotificationViewModel == null) {
                kotlin.jvm.internal.j.y("viewModel");
                kasaModeNotificationViewModel = null;
            }
            kasaModeNotificationViewModel.f59595p.postValue(KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).Q.getSelectedDays());
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeNotificationActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: KasaModeNotificationActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeNotificationActivity$subscribeToViewModel$1", "Landroidx/lifecycle/Observer;", "", "t", "Lpf0/j;", "b", "(Ljava/lang/Boolean;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass1 implements Observer<Boolean> {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Boolean bool, com.tplink.libtpmediaother.database.model.d dVar) {
            dVar.R(bool.booleanValue());
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(final Boolean t11) {
            if (t11 != null) {
                KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27483s.setChecked(t11.booleanValue());
                String mDeviceIdMD5 = KasaModeNotificationActivity.this.getMDeviceIdMD5();
                KasaModeNotificationViewModel kasaModeNotificationViewModel = KasaModeNotificationActivity.this.viewModel;
                if (kasaModeNotificationViewModel == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                    kasaModeNotificationViewModel = null;
                }
                z70.o.G(mDeviceIdMD5, kasaModeNotificationViewModel.p(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.p0
                    @Override // h80.b
                    public final void a(Object obj) {
                        KasaModeNotificationActivity.AnonymousClass1.c(t11, (com.tplink.libtpmediaother.database.model.d) obj);
                    }
                });
                KasaModeNotificationActivity.this.Ah();
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeNotificationActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: KasaModeNotificationActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeNotificationActivity$subscribeToViewModel$2", "Landroidx/lifecycle/Observer;", "", "t", "Lpf0/j;", "b", "(Ljava/lang/Boolean;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass2 implements Observer<Boolean> {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Boolean bool, com.tplink.libtpmediaother.database.model.d dVar) {
            dVar.E(bool.booleanValue());
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(final Boolean t11) {
            if (t11 != null) {
                KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27473d.setChecked(t11.booleanValue());
                String mDeviceIdMD5 = KasaModeNotificationActivity.this.getMDeviceIdMD5();
                KasaModeNotificationViewModel kasaModeNotificationViewModel = KasaModeNotificationActivity.this.viewModel;
                if (kasaModeNotificationViewModel == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                    kasaModeNotificationViewModel = null;
                }
                z70.o.G(mDeviceIdMD5, kasaModeNotificationViewModel.p(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.q0
                    @Override // h80.b
                    public final void a(Object obj) {
                        KasaModeNotificationActivity.AnonymousClass2.c(t11, (com.tplink.libtpmediaother.database.model.d) obj);
                    }
                });
                KasaModeNotificationActivity.this.Ah();
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeNotificationActivity$subscribeToViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: KasaModeNotificationActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeNotificationActivity$subscribeToViewModel$3", "Landroidx/lifecycle/Observer;", "", "t", "Lpf0/j;", "b", "(Ljava/lang/Boolean;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass3 implements Observer<Boolean> {
        AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Boolean bool, com.tplink.libtpmediaother.database.model.d dVar) {
            dVar.H(bool.booleanValue());
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(final Boolean t11) {
            if (t11 != null) {
                KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27479o.setChecked(t11.booleanValue());
                String mDeviceIdMD5 = KasaModeNotificationActivity.this.getMDeviceIdMD5();
                KasaModeNotificationViewModel kasaModeNotificationViewModel = KasaModeNotificationActivity.this.viewModel;
                if (kasaModeNotificationViewModel == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                    kasaModeNotificationViewModel = null;
                }
                z70.o.G(mDeviceIdMD5, kasaModeNotificationViewModel.p(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.r0
                    @Override // h80.b
                    public final void a(Object obj) {
                        KasaModeNotificationActivity.AnonymousClass3.c(t11, (com.tplink.libtpmediaother.database.model.d) obj);
                    }
                });
                KasaModeNotificationActivity.this.Ah();
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeNotificationActivity$subscribeToViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: KasaModeNotificationActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeNotificationActivity$subscribeToViewModel$4", "Landroidx/lifecycle/Observer;", "", "t", "Lpf0/j;", "b", "(Ljava/lang/Boolean;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass4 implements Observer<Boolean> {
        AnonymousClass4() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Boolean bool, com.tplink.libtpmediaother.database.model.d dVar) {
            dVar.B(bool.booleanValue());
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(final Boolean t11) {
            if (t11 != null) {
                KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27470a.setChecked(t11.booleanValue());
                String mDeviceIdMD5 = KasaModeNotificationActivity.this.getMDeviceIdMD5();
                KasaModeNotificationViewModel kasaModeNotificationViewModel = KasaModeNotificationActivity.this.viewModel;
                if (kasaModeNotificationViewModel == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                    kasaModeNotificationViewModel = null;
                }
                z70.o.G(mDeviceIdMD5, kasaModeNotificationViewModel.p(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.s0
                    @Override // h80.b
                    public final void a(Object obj) {
                        KasaModeNotificationActivity.AnonymousClass4.c(t11, (com.tplink.libtpmediaother.database.model.d) obj);
                    }
                });
                KasaModeNotificationActivity.this.Ah();
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeNotificationActivity$subscribeToViewModel$5, reason: invalid class name */
    /* JADX INFO: compiled from: KasaModeNotificationActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeNotificationActivity$subscribeToViewModel$5", "Landroidx/lifecycle/Observer;", "", "t", "Lpf0/j;", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass5 implements Observer<String> {
        AnonymousClass5() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(String str, com.tplink.libtpmediaother.database.model.d dVar) {
            dVar.O(str);
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(final String str) {
            if (str != null) {
                if (kotlin.jvm.internal.j.c(str, KasaModeNotificationViewModel.f59583r)) {
                    KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27486x.setVisibility(8);
                    KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27484v.setVisibility(0);
                    KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27485w.setVisibility(8);
                } else if (kotlin.jvm.internal.j.c(str, KasaModeNotificationViewModel.f59584s)) {
                    KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27486x.setVisibility(0);
                    KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27484v.setVisibility(8);
                    KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27485w.setVisibility(0);
                }
                String mDeviceIdMD5 = KasaModeNotificationActivity.this.getMDeviceIdMD5();
                KasaModeNotificationViewModel kasaModeNotificationViewModel = KasaModeNotificationActivity.this.viewModel;
                if (kasaModeNotificationViewModel == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                    kasaModeNotificationViewModel = null;
                }
                z70.o.G(mDeviceIdMD5, kasaModeNotificationViewModel.p(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.t0
                    @Override // h80.b
                    public final void a(Object obj) {
                        KasaModeNotificationActivity.AnonymousClass5.c(str, (com.tplink.libtpmediaother.database.model.d) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeNotificationActivity$subscribeToViewModel$6, reason: invalid class name */
    /* JADX INFO: compiled from: KasaModeNotificationActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeNotificationActivity$subscribeToViewModel$6", "Landroidx/lifecycle/Observer;", "", "t", "Lpf0/j;", "b", "(Ljava/lang/Integer;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass6 implements Observer<Integer> {
        AnonymousClass6() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Integer num, com.tplink.libtpmediaother.database.model.d dVar) {
            dVar.P(num);
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(final Integer t11) {
            if (t11 != null) {
                String mDeviceIdMD5 = KasaModeNotificationActivity.this.getMDeviceIdMD5();
                KasaModeNotificationViewModel kasaModeNotificationViewModel = KasaModeNotificationActivity.this.viewModel;
                if (kasaModeNotificationViewModel == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                    kasaModeNotificationViewModel = null;
                }
                z70.o.G(mDeviceIdMD5, kasaModeNotificationViewModel.p(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.u0
                    @Override // h80.b
                    public final void a(Object obj) {
                        KasaModeNotificationActivity.AnonymousClass6.c(t11, (com.tplink.libtpmediaother.database.model.d) obj);
                    }
                });
                KasaModeNotificationActivity.this.mStartTime = t11.intValue();
                TextViewPlus textViewPlus = KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).L;
                KasaModeNotificationActivity kasaModeNotificationActivity = KasaModeNotificationActivity.this;
                textViewPlus.setText(com.tplink.libbaseui.base.utils.y.a(kasaModeNotificationActivity, kasaModeNotificationActivity.mStartTime));
                KasaModeNotificationActivity.this.mStartTimeReady = true;
                if (KasaModeNotificationActivity.this.mStartTimeReady && KasaModeNotificationActivity.this.mEndTimeReady) {
                    KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27482r.setVisibility(KasaModeNotificationActivity.this.mStartTime >= KasaModeNotificationActivity.this.mEndTime ? 0 : 8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeNotificationActivity$subscribeToViewModel$7, reason: invalid class name */
    /* JADX INFO: compiled from: KasaModeNotificationActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeNotificationActivity$subscribeToViewModel$7", "Landroidx/lifecycle/Observer;", "", "t", "Lpf0/j;", "b", "(Ljava/lang/Integer;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass7 implements Observer<Integer> {
        AnonymousClass7() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Integer num, com.tplink.libtpmediaother.database.model.d dVar) {
            dVar.N(num);
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(final Integer t11) {
            if (t11 != null) {
                String mDeviceIdMD5 = KasaModeNotificationActivity.this.getMDeviceIdMD5();
                KasaModeNotificationViewModel kasaModeNotificationViewModel = KasaModeNotificationActivity.this.viewModel;
                if (kasaModeNotificationViewModel == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                    kasaModeNotificationViewModel = null;
                }
                z70.o.G(mDeviceIdMD5, kasaModeNotificationViewModel.p(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.v0
                    @Override // h80.b
                    public final void a(Object obj) {
                        KasaModeNotificationActivity.AnonymousClass7.c(t11, (com.tplink.libtpmediaother.database.model.d) obj);
                    }
                });
                KasaModeNotificationActivity.this.mEndTime = t11.intValue();
                TextViewPlus textViewPlus = KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27481q;
                KasaModeNotificationActivity kasaModeNotificationActivity = KasaModeNotificationActivity.this;
                textViewPlus.setText(com.tplink.libbaseui.base.utils.y.a(kasaModeNotificationActivity, kasaModeNotificationActivity.mEndTime));
                KasaModeNotificationActivity.this.mEndTimeReady = true;
                if (KasaModeNotificationActivity.this.mStartTimeReady && KasaModeNotificationActivity.this.mEndTimeReady) {
                    KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27482r.setVisibility(KasaModeNotificationActivity.this.mStartTime >= KasaModeNotificationActivity.this.mEndTime ? 0 : 8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeNotificationActivity$subscribeToViewModel$9, reason: invalid class name */
    /* JADX INFO: compiled from: KasaModeNotificationActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaModeNotificationActivity$subscribeToViewModel$9", "Landroidx/lifecycle/Observer;", "", "t", "Lpf0/j;", "b", "(Ljava/lang/Boolean;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass9 implements Observer<Boolean> {
        AnonymousClass9() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Boolean bool, com.tplink.libtpmediaother.database.model.d dVar) {
            dVar.C(bool.booleanValue());
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(final Boolean t11) {
            if (t11 != null) {
                KasaModeNotificationActivity.ph(KasaModeNotificationActivity.this).f27472c.setChecked(t11.booleanValue());
                String mDeviceIdMD5 = KasaModeNotificationActivity.this.getMDeviceIdMD5();
                KasaModeNotificationViewModel kasaModeNotificationViewModel = KasaModeNotificationActivity.this.viewModel;
                if (kasaModeNotificationViewModel == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                    kasaModeNotificationViewModel = null;
                }
                z70.o.G(mDeviceIdMD5, kasaModeNotificationViewModel.p(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.w0
                    @Override // h80.b
                    public final void a(Object obj) {
                        KasaModeNotificationActivity.AnonymousClass9.c(t11, (com.tplink.libtpmediaother.database.model.d) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ah() {
        KasaModeNotificationViewModel kasaModeNotificationViewModel = this.viewModel;
        KasaModeNotificationViewModel kasaModeNotificationViewModel2 = null;
        if (kasaModeNotificationViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel = null;
        }
        if (g80.i.h(kasaModeNotificationViewModel.f59588d)) {
            KasaModeNotificationViewModel kasaModeNotificationViewModel3 = this.viewModel;
            if (kasaModeNotificationViewModel3 == null) {
                kotlin.jvm.internal.j.y("viewModel");
                kasaModeNotificationViewModel3 = null;
            }
            if (g80.i.h(kasaModeNotificationViewModel3.f59589e)) {
                KasaModeNotificationViewModel kasaModeNotificationViewModel4 = this.viewModel;
                if (kasaModeNotificationViewModel4 == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                    kasaModeNotificationViewModel4 = null;
                }
                if (g80.i.h(kasaModeNotificationViewModel4.f59590f)) {
                    KasaModeNotificationViewModel kasaModeNotificationViewModel5 = this.viewModel;
                    if (kasaModeNotificationViewModel5 == null) {
                        kotlin.jvm.internal.j.y("viewModel");
                    } else {
                        kasaModeNotificationViewModel2 = kasaModeNotificationViewModel5;
                    }
                    if (g80.i.h(kasaModeNotificationViewModel2.f59591g)) {
                        getMBinding().f27488z.setVisibility(8);
                        return;
                    }
                }
            }
        }
        getMBinding().f27488z.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(KasaModeNotificationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeNotificationViewModel kasaModeNotificationViewModel = this$0.viewModel;
        if (kasaModeNotificationViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel = null;
        }
        kasaModeNotificationViewModel.f59588d.postValue(Boolean.valueOf(!this$0.getMBinding().f27483s.isChecked()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(KasaModeNotificationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeNotificationViewModel kasaModeNotificationViewModel = this$0.viewModel;
        if (kasaModeNotificationViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel = null;
        }
        kasaModeNotificationViewModel.f59589e.postValue(Boolean.valueOf(!this$0.getMBinding().f27473d.isChecked()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(KasaModeNotificationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeNotificationViewModel kasaModeNotificationViewModel = this$0.viewModel;
        if (kasaModeNotificationViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel = null;
        }
        kasaModeNotificationViewModel.f59590f.postValue(Boolean.valueOf(!this$0.getMBinding().f27479o.isChecked()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(KasaModeNotificationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeNotificationViewModel kasaModeNotificationViewModel = this$0.viewModel;
        if (kasaModeNotificationViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel = null;
        }
        kasaModeNotificationViewModel.f59591g.postValue(Boolean.valueOf(!this$0.getMBinding().f27470a.isChecked()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(KasaModeNotificationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeNotificationViewModel kasaModeNotificationViewModel = this$0.viewModel;
        if (kasaModeNotificationViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel = null;
        }
        kasaModeNotificationViewModel.f59592i.postValue(KasaModeNotificationViewModel.f59583r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(KasaModeNotificationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeNotificationViewModel kasaModeNotificationViewModel = this$0.viewModel;
        if (kasaModeNotificationViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel = null;
        }
        kasaModeNotificationViewModel.f59592i.postValue(KasaModeNotificationViewModel.f59584s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(KasaModeNotificationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.x.b(this$0.getSupportFragmentManager(), this$0.mStartTime, true, false, this$0.mEndTime, false, this$0, "tag_start_time");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(KasaModeNotificationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.x.b(this$0.getSupportFragmentManager(), this$0.mEndTime, true, true, this$0.mStartTime, false, this$0, "tag_end_time");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(KasaModeNotificationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeNotificationViewModel kasaModeNotificationViewModel = this$0.viewModel;
        if (kasaModeNotificationViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel = null;
        }
        kasaModeNotificationViewModel.f59596q.postValue(Boolean.valueOf(!this$0.getMBinding().f27472c.isChecked()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(KasaModeNotificationActivity this$0, com.tplink.libtpmediaother.database.model.d dVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaModeNotificationViewModel kasaModeNotificationViewModel = this$0.viewModel;
        KasaModeNotificationViewModel kasaModeNotificationViewModel2 = null;
        if (kasaModeNotificationViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel = null;
        }
        kasaModeNotificationViewModel.f59588d.postValue(Boolean.valueOf(dVar.s()));
        KasaModeNotificationViewModel kasaModeNotificationViewModel3 = this$0.viewModel;
        if (kasaModeNotificationViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel3 = null;
        }
        kasaModeNotificationViewModel3.f59589e.postValue(Boolean.valueOf(dVar.f()));
        KasaModeNotificationViewModel kasaModeNotificationViewModel4 = this$0.viewModel;
        if (kasaModeNotificationViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel4 = null;
        }
        kasaModeNotificationViewModel4.f59590f.postValue(Boolean.valueOf(dVar.i()));
        KasaModeNotificationViewModel kasaModeNotificationViewModel5 = this$0.viewModel;
        if (kasaModeNotificationViewModel5 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel5 = null;
        }
        kasaModeNotificationViewModel5.f59591g.postValue(Boolean.valueOf(dVar.c()));
        KasaModeNotificationViewModel kasaModeNotificationViewModel6 = this$0.viewModel;
        if (kasaModeNotificationViewModel6 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel6 = null;
        }
        kasaModeNotificationViewModel6.f59592i.postValue(dVar.p());
        KasaModeNotificationViewModel kasaModeNotificationViewModel7 = this$0.viewModel;
        if (kasaModeNotificationViewModel7 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel7 = null;
        }
        kasaModeNotificationViewModel7.f59593k.postValue(dVar.q());
        KasaModeNotificationViewModel kasaModeNotificationViewModel8 = this$0.viewModel;
        if (kasaModeNotificationViewModel8 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel8 = null;
        }
        kasaModeNotificationViewModel8.f59594o.postValue(dVar.o());
        KasaModeNotificationViewModel kasaModeNotificationViewModel9 = this$0.viewModel;
        if (kasaModeNotificationViewModel9 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel9 = null;
        }
        kasaModeNotificationViewModel9.f59595p.postValue(z70.q.b(dVar.n()));
        KasaModeNotificationViewModel kasaModeNotificationViewModel10 = this$0.viewModel;
        if (kasaModeNotificationViewModel10 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            kasaModeNotificationViewModel2 = kasaModeNotificationViewModel10;
        }
        kasaModeNotificationViewModel2.f59596q.postValue(Boolean.valueOf(dVar.d()));
    }

    public static final /* synthetic */ ActivityKasaModeNotificationBinding ph(KasaModeNotificationActivity kasaModeNotificationActivity) {
        return kasaModeNotificationActivity.getMBinding();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f53033g.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53033g;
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
        return R.layout.activity_kasa_mode_notification;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        boolean booleanExtra = getIntent().getBooleanExtra("detection_home_mode", false);
        this.deviceId = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
        KasaModeNotificationViewModel kasaModeNotificationViewModel = (KasaModeNotificationViewModel) ViewModelProviders.of(this).get(KasaModeNotificationViewModel.class);
        this.viewModel = kasaModeNotificationViewModel;
        if (kasaModeNotificationViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel = null;
        }
        kasaModeNotificationViewModel.o(getMDeviceIdMD5(), booleanExtra);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.notifications);
        getMBinding().f27483s.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeNotificationActivity.Bh(this.f53079a, view);
            }
        });
        getMBinding().f27473d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeNotificationActivity.Ch(this.f53082a, view);
            }
        });
        getMBinding().f27479o.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeNotificationActivity.Dh(this.f53086a, view);
            }
        });
        getMBinding().f27470a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeNotificationActivity.Eh(this.f53096a, view);
            }
        });
        getMBinding().f27474e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeNotificationActivity.Fh(this.f53099a, view);
            }
        });
        getMBinding().f27475f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeNotificationActivity.Gh(this.f53102a, view);
            }
        });
        getMBinding().f27477i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeNotificationActivity.Hh(this.f53105a, view);
            }
        });
        getMBinding().f27476g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeNotificationActivity.Ih(this.f53107a, view);
            }
        });
        getMBinding().Q.setOnCheckedChangeListener(new b());
        getMBinding().f27472c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaModeNotificationActivity.Jh(this.f53109a, view);
            }
        });
        getMBinding().P.setText(zn.c.d(this, new d.b().d(Integer.valueOf(R.color.text_body_danger_highlight)).e("Roboto/Roboto-Medium.ttf").c(), getString(R.string.base_ui_kasa_home_away_limit_notification_tip, getString(R.string.base_ui_each_notification)), getString(R.string.base_ui_each_notification)));
        getMBinding().H.setVisibility(d.d(this.deviceId) ? 0 : 8);
        getMBinding().A.setVisibility(d.b(this.deviceId) ? 0 : 8);
        getMBinding().B.setVisibility(d.c(this.deviceId) ? 0 : 8);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        super.loadData();
        String mDeviceIdMD5 = getMDeviceIdMD5();
        KasaModeNotificationViewModel kasaModeNotificationViewModel = this.viewModel;
        if (kasaModeNotificationViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel = null;
        }
        z70.o.r(mDeviceIdMD5, kasaModeNotificationViewModel.p(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.o0
            @Override // h80.b
            public final void a(Object obj) {
                KasaModeNotificationActivity.Kh(this.f53111a, (com.tplink.libtpmediaother.database.model.d) obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        KasaModeNotificationViewModel kasaModeNotificationViewModel = this.viewModel;
        KasaModeNotificationViewModel kasaModeNotificationViewModel2 = null;
        if (kasaModeNotificationViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel = null;
        }
        kasaModeNotificationViewModel.f59588d.observe(this, new AnonymousClass1());
        KasaModeNotificationViewModel kasaModeNotificationViewModel3 = this.viewModel;
        if (kasaModeNotificationViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel3 = null;
        }
        kasaModeNotificationViewModel3.f59589e.observe(this, new AnonymousClass2());
        KasaModeNotificationViewModel kasaModeNotificationViewModel4 = this.viewModel;
        if (kasaModeNotificationViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel4 = null;
        }
        kasaModeNotificationViewModel4.f59590f.observe(this, new AnonymousClass3());
        KasaModeNotificationViewModel kasaModeNotificationViewModel5 = this.viewModel;
        if (kasaModeNotificationViewModel5 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel5 = null;
        }
        kasaModeNotificationViewModel5.f59591g.observe(this, new AnonymousClass4());
        KasaModeNotificationViewModel kasaModeNotificationViewModel6 = this.viewModel;
        if (kasaModeNotificationViewModel6 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel6 = null;
        }
        kasaModeNotificationViewModel6.f59592i.observe(this, new AnonymousClass5());
        KasaModeNotificationViewModel kasaModeNotificationViewModel7 = this.viewModel;
        if (kasaModeNotificationViewModel7 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel7 = null;
        }
        kasaModeNotificationViewModel7.f59593k.observe(this, new AnonymousClass6());
        KasaModeNotificationViewModel kasaModeNotificationViewModel8 = this.viewModel;
        if (kasaModeNotificationViewModel8 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel8 = null;
        }
        kasaModeNotificationViewModel8.f59594o.observe(this, new AnonymousClass7());
        KasaModeNotificationViewModel kasaModeNotificationViewModel9 = this.viewModel;
        if (kasaModeNotificationViewModel9 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            kasaModeNotificationViewModel9 = null;
        }
        kasaModeNotificationViewModel9.f59595p.observe(this, new Observer<List<? extends DayOfWeek>>() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeNotificationActivity.subscribeToViewModel.8
            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(List<? extends DayOfWeek> list) {
            }
        });
        KasaModeNotificationViewModel kasaModeNotificationViewModel10 = this.viewModel;
        if (kasaModeNotificationViewModel10 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            kasaModeNotificationViewModel2 = kasaModeNotificationViewModel10;
        }
        kasaModeNotificationViewModel2.f59596q.observe(this, new AnonymousClass9());
    }

    @Override // com.tplink.libbaseui.base.widget.TimeScrollPickerDialog.a
    public void x7(TimeScrollPickerDialog timeScrollPickerDialog, int i11) {
        KasaModeNotificationViewModel kasaModeNotificationViewModel = null;
        if (kotlin.jvm.internal.j.c("tag_start_time", timeScrollPickerDialog != null ? timeScrollPickerDialog.getTag() : null)) {
            KasaModeNotificationViewModel kasaModeNotificationViewModel2 = this.viewModel;
            if (kasaModeNotificationViewModel2 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                kasaModeNotificationViewModel = kasaModeNotificationViewModel2;
            }
            kasaModeNotificationViewModel.f59593k.postValue(Integer.valueOf(i11));
        } else {
            if (kotlin.jvm.internal.j.c("tag_end_time", timeScrollPickerDialog != null ? timeScrollPickerDialog.getTag() : null)) {
                KasaModeNotificationViewModel kasaModeNotificationViewModel3 = this.viewModel;
                if (kasaModeNotificationViewModel3 == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                } else {
                    kasaModeNotificationViewModel = kasaModeNotificationViewModel3;
                }
                kasaModeNotificationViewModel.f59594o.postValue(Integer.valueOf(i11));
            }
        }
        getMBinding().f27482r.setVisibility(this.mStartTime >= this.mEndTime ? 0 : 8);
    }
}
