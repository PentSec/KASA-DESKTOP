package com.tplink.iot.kasadevices.kasatrv.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.databinding.ActivityKasaTrvSetFrostProtectionBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetFrostProtectionActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.BottomScrollPickerFragment2;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: KasaTRVSetFrostProtectionActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0017B\u0007¢\u0006\u0004\b8\u00109J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u0012\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\r048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006;"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSetFrostProtectionActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvSetFrostProtectionBinding;", "Landroid/view/View$OnClickListener;", "", "Eh", "Lpf0/j;", "Mh", "Gh", "Kh", "Lh", "Ph", "Fh", "", "getLayoutId", "setupDataBinding", "initView", "initData", "subscribeToViewModel", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "Bh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "", "b", "Ljava/lang/String;", "mGroupId", "Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "c", "zh", "()Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "mGroupSettingViewModel", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "mSaveActionTv", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "mOriginInfo", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "f", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "g", "I", "mMinTemperature", "", "Ah", "()Ljava/util/List;", "mTempRange", "<init>", "()V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSetFrostProtectionActivity extends IoTMVVMBaseActivity<ActivityKasaTrvSetFrostProtectionBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final List<Integer> f43396o = CollectionsKt___CollectionsKt.o0(new eg0.d(5, 15));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final List<Integer> f43397p = CollectionsKt___CollectionsKt.o0(new eg0.d(41, 59));

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TextView mSaveActionTv;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private FrostProtectionBean mOriginInfo;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f43405i = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetFrostProtectionActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVSetFrostProtectionActivity kasaTRVSetFrostProtectionActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVSetFrostProtectionActivity, new IoTViewModelFactory(kasaTRVSetFrostProtectionActivity, kasaTRVSetFrostProtectionActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGroupSettingViewModel = kotlin.b.b(new yf0.a<GroupSettingViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetFrostProtectionActivity$mGroupSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupSettingViewModel invoke() {
            return (GroupSettingViewModel) new ViewModelProvider(this.this$0).get(GroupSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mMinTemperature = ((Number) CollectionsKt___CollectionsKt.L(Ah())).intValue();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetFrostProtectionActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVSetFrostProtectionActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSetFrostProtectionActivity$a;", "", "Landroid/app/Activity;", "activity", "", "groupId", "Lpf0/j;", "a", "", "", "mDefaultCelsiusTempRange", "Ljava/util/List;", "mDefaultFahrenheitTempRange", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String groupId) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(groupId, "groupId");
            Intent intent = new Intent(activity, (Class<?>) KasaTRVSetFrostProtectionActivity.class);
            intent.putExtra("GROUP_ID", groupId);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KasaTRVSetFrostProtectionActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43406a;

        static {
            int[] iArr = new int[EnumTemperatureUnit.values().length];
            try {
                iArr[EnumTemperatureUnit.CELSIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumTemperatureUnit.FAHRENHEIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f43406a = iArr;
        }
    }

    /* JADX INFO: compiled from: KasaTRVSetFrostProtectionActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/KasaTRVSetFrostProtectionActivity$c", "Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2$b;", "", "value", "Lpf0/j;", "g", "", "d", "e", "", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends BottomScrollPickerFragment2.b {
        c() {
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public String d() {
            return KasaTRVSetFrostProtectionActivity.this.mTempUnit.getUnitText();
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public int e() {
            return ((Number) CollectionsKt___CollectionsKt.L(KasaTRVSetFrostProtectionActivity.this.Ah())).intValue();
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public List<Integer> f() {
            return KasaTRVSetFrostProtectionActivity.this.Ah();
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public void g(int i11) {
            KasaTRVSetFrostProtectionActivity.this.mMinTemperature = i11;
            KasaTRVSetFrostProtectionActivity.this.Ph();
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetFrostProtectionActivity$subscribeToViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: KasaTRVSetFrostProtectionActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "", "syncFailedDeviceIds", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass3 extends Lambda implements yf0.l<List<String>, pf0.j> {
        AnonymousClass3() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(KasaTRVSetFrostProtectionActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.finish();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(KasaTRVSetFrostProtectionActivity this$0, List list, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            com.tplink.libbaseui.base.utils.f0.w(this$0);
            this$0.zh().c0(list, this$0.mMinTemperature, this$0.mTempUnit.getValue());
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<String> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final List<String> list) {
            com.tplink.libbaseui.base.utils.f0.j();
            if (list.size() != 0) {
                final KasaTRVSetFrostProtectionActivity kasaTRVSetFrostProtectionActivity = KasaTRVSetFrostProtectionActivity.this;
                com.tplink.iot.Utils.iot.t.k(kasaTRVSetFrostProtectionActivity, list, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.b6
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        KasaTRVSetFrostProtectionActivity.AnonymousClass3.d(kasaTRVSetFrostProtectionActivity, list, dialogInterface, i11);
                    }
                });
            } else {
                TSnackbar.x(KasaTRVSetFrostProtectionActivity.this, R.string.settings_sync_to_group_device_success, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
                com.tplink.libbaseui.base.core.r rVar = ((BaseActivity) KasaTRVSetFrostProtectionActivity.this).mHandler;
                final KasaTRVSetFrostProtectionActivity kasaTRVSetFrostProtectionActivity2 = KasaTRVSetFrostProtectionActivity.this;
                rVar.postDelayed(new Runnable() { // from class: com.tplink.iot.kasadevices.kasatrv.view.a6
                    @Override // java.lang.Runnable
                    public final void run() {
                        KasaTRVSetFrostProtectionActivity.AnonymousClass3.c(kasaTRVSetFrostProtectionActivity2);
                    }
                }, 2000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Integer> Ah() {
        int i11 = b.f43406a[this.mTempUnit.ordinal()];
        if (i11 == 1) {
            return f43396o;
        }
        if (i11 == 2) {
            return f43397p;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final TRVSettingsViewModel Bh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(KasaTRVSetFrostProtectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Mh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Eh() {
        return !(this.mGroupId.length() == 0);
    }

    private final void Fh() {
        FrostProtectionBean frostProtectionBean = this.mOriginInfo;
        boolean z11 = frostProtectionBean == null || frostProtectionBean.getMinTemp() != this.mMinTemperature;
        TextView textView = this.mSaveActionTv;
        if (textView != null) {
            textView.setEnabled(z11);
            textView.setAlpha(z11 ? 1.0f : 0.5f);
        }
    }

    private final void Gh() {
        ze0.a aVarU = Bh().H2(this.mMinTemperature, this.mTempUnit).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetFrostProtectionActivity$saveFrostProtectionInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.s5
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSetFrostProtectionActivity.Hh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.t5
            @Override // df0.a
            public final void run() {
                KasaTRVSetFrostProtectionActivity.Ih(this.f44078a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetFrostProtectionActivity$saveFrostProtectionInfo$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.u5
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSetFrostProtectionActivity.Jh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(KasaTRVSetFrostProtectionActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.j();
        this$0.finish();
        f00.g.m(this$0.getMDeviceIdMD5(), this$0.mMinTemperature, this$0.mTempUnit.getUnitText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Kh() {
        com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
        zh().b0(this.mGroupId, this.mMinTemperature, this.mTempUnit.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lh() {
        ItemSettingLayout2 itemSettingLayout2 = getMBinding().f27788a;
        itemSettingLayout2.setRightAnnotationColor(ContextCompat.getColor(this, R.color.color_4F4F4F));
        itemSettingLayout2.setRightAnnotationTv(tr.a.f(this.mTempUnit));
    }

    private final void Mh() {
        BottomScrollPickerFragment2 bottomScrollPickerFragment2A = BottomScrollPickerFragment2.INSTANCE.a(new c(), Integer.valueOf(this.mMinTemperature));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        bottomScrollPickerFragment2A.jd(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(KasaTRVSetFrostProtectionActivity this$0, FrostProtectionBean frostProtectionBean) {
        pf0.j jVar;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.Eh()) {
            return;
        }
        this$0.mOriginInfo = frostProtectionBean;
        if (frostProtectionBean != null) {
            this$0.mMinTemperature = frostProtectionBean.getMinTemp();
            this$0.mTempUnit = EnumTemperatureUnit.INSTANCE.a(frostProtectionBean.getTempUnit());
            this$0.Ph();
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            this$0.Lh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ph() {
        Fh();
        ItemSettingLayout2 itemSettingLayout2 = getMBinding().f27788a;
        itemSettingLayout2.setRightAnnotationColor(ContextCompat.getColor(this, R.color.color_4F4F4F));
        itemSettingLayout2.setRightAnnotationTv(tr.a.d(this.mMinTemperature, this.mTempUnit));
    }

    public static final /* synthetic */ ActivityKasaTrvSetFrostProtectionBinding mh(KasaTRVSetFrostProtectionActivity kasaTRVSetFrostProtectionActivity) {
        return kasaTRVSetFrostProtectionActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupSettingViewModel zh() {
        return (GroupSettingViewModel) this.mGroupSettingViewModel.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43405i.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43405i;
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
        return R.layout.activity_kasa_trv_set_frost_protection;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("GROUP_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mGroupId = stringExtra;
        if (Eh()) {
            zh().Y(this.mGroupId);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        TextView textView = (TextView) findViewById(R.id.text_nav_action);
        this.mSaveActionTv = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        Fh();
        getMBinding().f27788a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.y5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVSetFrostProtectionActivity.Ch(this.f44133a, view);
            }
        });
        LiveData<BaseALIoTDevice> liveDataJ = Bh().J();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetFrostProtectionActivity.initView.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                if (es.g.c(baseALIoTDevice)) {
                    KasaTRVSetFrostProtectionActivity.mh(KasaTRVSetFrostProtectionActivity.this).f27791d.setText(KasaTRVSetFrostProtectionActivity.this.getString(R.string.ke110_frost_protection_hint_note));
                }
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.z5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSetFrostProtectionActivity.Dh(lVar, obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z11 = false;
        if (view != null && view.getId() == R.id.text_nav_action) {
            z11 = true;
        }
        if (z11) {
            if (Eh()) {
                Kh();
            } else {
                Gh();
            }
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        Bh().v1().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.v5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSetFrostProtectionActivity.Nh(this.f44100a, (FrostProtectionBean) obj);
            }
        });
        MediatorLiveData<FrostProtectionBean> mediatorLiveDataF = zh().F();
        final yf0.l<FrostProtectionBean, pf0.j> lVar = new yf0.l<FrostProtectionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetFrostProtectionActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FrostProtectionBean frostProtectionBean) {
                invoke2(frostProtectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FrostProtectionBean frostProtectionBean) {
                pf0.j jVar;
                if (KasaTRVSetFrostProtectionActivity.this.Eh()) {
                    KasaTRVSetFrostProtectionActivity.this.mOriginInfo = frostProtectionBean;
                    if (frostProtectionBean != null) {
                        KasaTRVSetFrostProtectionActivity kasaTRVSetFrostProtectionActivity = KasaTRVSetFrostProtectionActivity.this;
                        kasaTRVSetFrostProtectionActivity.mMinTemperature = frostProtectionBean.getMinTemp();
                        kasaTRVSetFrostProtectionActivity.mTempUnit = EnumTemperatureUnit.INSTANCE.a(frostProtectionBean.getTempUnit());
                        kasaTRVSetFrostProtectionActivity.Ph();
                        jVar = pf0.j.f86523a;
                    } else {
                        jVar = null;
                    }
                    if (jVar == null) {
                        KasaTRVSetFrostProtectionActivity.this.Lh();
                    }
                }
            }
        };
        mediatorLiveDataF.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.w5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSetFrostProtectionActivity.Oh(lVar, obj);
            }
        });
        MediatorLiveData<List<String>> mediatorLiveDataN = zh().N();
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        mediatorLiveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.x5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSetFrostProtectionActivity.subscribeToViewModel$lambda$5(anonymousClass3, obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
    }
}
