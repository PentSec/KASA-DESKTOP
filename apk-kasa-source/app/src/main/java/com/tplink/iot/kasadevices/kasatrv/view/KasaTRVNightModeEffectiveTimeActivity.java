package com.tplink.iot.kasadevices.kasatrv.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.databinding.ActivityKasaTrvNightModeEffectiveTimeBinding;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeEffectiveTimeActivity;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.TimeAmPmPickerFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.EffectiveTime;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: KasaTRVNightModeEffectiveTimeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00018B\u0007¢\u0006\u0004\b5\u00106J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0007H\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\b\u0010\u0019\u001a\u00020\u0007H\u0016J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001d\u001a\u00020\u0007H\u0016J\u0012\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101¨\u00069"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVNightModeEffectiveTimeActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvNightModeEffectiveTimeBinding;", "Landroid/view/View$OnClickListener;", "", "yh", "xh", "Lpf0/j;", "zh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/NightModeInfo;", "nightModeInfo", "Dh", "Nh", "Ah", "Bh", "", "fromOrTo", "Ih", "Mh", "Ch", "getLayoutId", "initData", "initView", "loadData", "setupDataBinding", "onBackPressed", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "b", "Lpf0/f;", "wh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "c", "vh", "()Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "mGroupSettingViewModel", "", "d", "Ljava/lang/String;", "mGroupId", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/NightModeInfo;", "mOriginalNightModeInfo", "f", "mEditNightModeInfo", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVNightModeEffectiveTimeActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvNightModeEffectiveTimeBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private NightModeInfo mOriginalNightModeInfo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private NightModeInfo mEditNightModeInfo;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f43329g = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeEffectiveTimeActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVNightModeEffectiveTimeActivity kasaTRVNightModeEffectiveTimeActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVNightModeEffectiveTimeActivity, new IoTViewModelFactory(kasaTRVNightModeEffectiveTimeActivity, kasaTRVNightModeEffectiveTimeActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGroupSettingViewModel = kotlin.b.b(new yf0.a<GroupSettingViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeEffectiveTimeActivity$mGroupSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupSettingViewModel invoke() {
            return (GroupSettingViewModel) new ViewModelProvider(this.this$0).get(GroupSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeEffectiveTimeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVNightModeEffectiveTimeActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVNightModeEffectiveTimeActivity$a;", "", "Landroid/app/Activity;", "activity", "", "groupId", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String groupId) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(groupId, "groupId");
            Intent intent = new Intent(activity, (Class<?>) KasaTRVNightModeEffectiveTimeActivity.class);
            intent.putExtra("GROUP_ID", groupId);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeEffectiveTimeActivity$subscribeToViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: KasaTRVNightModeEffectiveTimeActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "", "syncFailedDeviceIds", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass3 extends Lambda implements yf0.l<List<String>, pf0.j> {
        AnonymousClass3() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(KasaTRVNightModeEffectiveTimeActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.finish();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(KasaTRVNightModeEffectiveTimeActivity this$0, List list, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            com.tplink.libbaseui.base.utils.f0.w(this$0);
            this$0.vh().e0(list, this$0.mEditNightModeInfo);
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
                final KasaTRVNightModeEffectiveTimeActivity kasaTRVNightModeEffectiveTimeActivity = KasaTRVNightModeEffectiveTimeActivity.this;
                com.tplink.iot.Utils.iot.t.k(kasaTRVNightModeEffectiveTimeActivity, list, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.w2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        KasaTRVNightModeEffectiveTimeActivity.AnonymousClass3.d(kasaTRVNightModeEffectiveTimeActivity, list, dialogInterface, i11);
                    }
                });
            } else {
                TSnackbar.x(KasaTRVNightModeEffectiveTimeActivity.this, R.string.settings_sync_to_group_device_success, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
                com.tplink.libbaseui.base.core.r rVar = ((BaseActivity) KasaTRVNightModeEffectiveTimeActivity.this).mHandler;
                final KasaTRVNightModeEffectiveTimeActivity kasaTRVNightModeEffectiveTimeActivity2 = KasaTRVNightModeEffectiveTimeActivity.this;
                rVar.postDelayed(new Runnable() { // from class: com.tplink.iot.kasadevices.kasatrv.view.v2
                    @Override // java.lang.Runnable
                    public final void run() {
                        KasaTRVNightModeEffectiveTimeActivity.AnonymousClass3.c(kasaTRVNightModeEffectiveTimeActivity2);
                    }
                }, 2000L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ah() {
        ((ActivityKasaTrvNightModeEffectiveTimeBinding) getMBinding()).f27697k.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_radio_not_selected));
        ((ActivityKasaTrvNightModeEffectiveTimeBinding) getMBinding()).f27690b.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_radio_selected_green));
        ((ActivityKasaTrvNightModeEffectiveTimeBinding) getMBinding()).f27694f.setVisibility(4);
        ((ActivityKasaTrvNightModeEffectiveTimeBinding) getMBinding()).f27691c.setVisibility(0);
        NightModeInfo nightModeInfo = this.mEditNightModeInfo;
        if (nightModeInfo != null) {
            Mh(nightModeInfo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Bh() {
        ((ActivityKasaTrvNightModeEffectiveTimeBinding) getMBinding()).f27697k.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_radio_selected_green));
        ((ActivityKasaTrvNightModeEffectiveTimeBinding) getMBinding()).f27690b.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_radio_not_selected));
        ((ActivityKasaTrvNightModeEffectiveTimeBinding) getMBinding()).f27694f.setVisibility(0);
        ((ActivityKasaTrvNightModeEffectiveTimeBinding) getMBinding()).f27691c.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ch(NightModeInfo nightModeInfo) {
        if (yh()) {
            vh().X(nightModeInfo);
        } else {
            wh().G2(nightModeInfo);
        }
    }

    private final void Dh(NightModeInfo nightModeInfo) {
        if (yh()) {
            com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
            vh().d0(this.mGroupId, nightModeInfo);
            return;
        }
        ze0.a aVarU = wh().I2(nightModeInfo).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeEffectiveTimeActivity$setNightModeInfo$1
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
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.s2
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVNightModeEffectiveTimeActivity.Eh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.t2
            @Override // df0.a
            public final void run() {
                KasaTRVNightModeEffectiveTimeActivity.Fh(this.f44075a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeEffectiveTimeActivity$setNightModeInfo$3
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
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.u2
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVNightModeEffectiveTimeActivity.Gh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(KasaTRVNightModeEffectiveTimeActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.j();
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(KasaTRVNightModeEffectiveTimeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (!this$0.xh()) {
            this$0.finish();
            return;
        }
        NightModeInfo nightModeInfo = this$0.mEditNightModeInfo;
        if (nightModeInfo != null) {
            this$0.Dh(nightModeInfo);
        }
    }

    private final void Ih(int i11) {
        EffectiveTime effectiveTime;
        Integer endMin;
        EffectiveTime effectiveTime2;
        Integer startMin;
        EffectiveTime effectiveTime3;
        Integer startMin2;
        EffectiveTime effectiveTime4;
        Integer endMin2;
        b bVar = new b();
        int iIntValue = 0;
        int iIntValue2 = -1;
        if (i11 == 0) {
            NightModeInfo nightModeInfo = this.mEditNightModeInfo;
            if (nightModeInfo != null && (effectiveTime4 = nightModeInfo.getEffectiveTime()) != null && (endMin2 = effectiveTime4.getEndMin()) != null) {
                iIntValue2 = endMin2.intValue();
            }
            NightModeInfo nightModeInfo2 = this.mEditNightModeInfo;
            if (nightModeInfo2 != null && (effectiveTime3 = nightModeInfo2.getEffectiveTime()) != null && (startMin2 = effectiveTime3.getStartMin()) != null) {
                iIntValue = startMin2.intValue();
            }
        } else {
            NightModeInfo nightModeInfo3 = this.mEditNightModeInfo;
            if (nightModeInfo3 != null && (effectiveTime2 = nightModeInfo3.getEffectiveTime()) != null && (startMin = effectiveTime2.getStartMin()) != null) {
                iIntValue2 = startMin.intValue();
            }
            NightModeInfo nightModeInfo4 = this.mEditNightModeInfo;
            if (nightModeInfo4 != null && (effectiveTime = nightModeInfo4.getEffectiveTime()) != null && (endMin = effectiveTime.getEndMin()) != null) {
                iIntValue = endMin.intValue();
            }
        }
        TimeAmPmPickerFragment timeAmPmPickerFragmentA = TimeAmPmPickerFragment.INSTANCE.a(iIntValue, i11, iIntValue2);
        timeAmPmPickerFragmentA.ud(bVar);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        timeAmPmPickerFragmentA.yd(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Mh(NightModeInfo nightModeInfo) {
        Integer endMin;
        Integer startMin;
        ActivityKasaTrvNightModeEffectiveTimeBinding activityKasaTrvNightModeEffectiveTimeBinding = (ActivityKasaTrvNightModeEffectiveTimeBinding) getMBinding();
        EffectiveTime effectiveTime = nightModeInfo.getEffectiveTime();
        int iIntValue = (effectiveTime == null || (startMin = effectiveTime.getStartMin()) == null) ? 0 : startMin.intValue();
        EffectiveTime effectiveTime2 = nightModeInfo.getEffectiveTime();
        int iIntValue2 = (effectiveTime2 == null || (endMin = effectiveTime2.getEndMin()) == null) ? 0 : endMin.intValue();
        activityKasaTrvNightModeEffectiveTimeBinding.f27689a.setText(tr.a.u(this, Integer.valueOf(iIntValue)));
        activityKasaTrvNightModeEffectiveTimeBinding.f27692d.setText(tr.a.u(this, Integer.valueOf(iIntValue2)));
        activityKasaTrvNightModeEffectiveTimeBinding.f27695g.setVisibility(iIntValue <= iIntValue2 ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Nh() {
        EffectiveTime effectiveTime;
        NightModeInfo nightModeInfo = this.mEditNightModeInfo;
        String type = (nightModeInfo == null || (effectiveTime = nightModeInfo.getEffectiveTime()) == null) ? null : effectiveTime.getType();
        if (kotlin.jvm.internal.j.c(type, "sunrise_sunset")) {
            Bh();
        } else if (kotlin.jvm.internal.j.c(type, "custom")) {
            Ah();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupSettingViewModel vh() {
        return (GroupSettingViewModel) this.mGroupSettingViewModel.getValue();
    }

    private final TRVSettingsViewModel wh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    private final boolean xh() {
        return !kotlin.jvm.internal.j.c(this.mOriginalNightModeInfo, this.mEditNightModeInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean yh() {
        return !(this.mGroupId.length() == 0);
    }

    private final void zh() {
        EffectiveTime effectiveTime;
        NightModeInfo nightModeInfo = this.mEditNightModeInfo;
        String type = null;
        EffectiveTime effectiveTime2 = nightModeInfo != null ? nightModeInfo.getEffectiveTime() : null;
        if (effectiveTime2 != null) {
            NightModeInfo nightModeInfo2 = this.mOriginalNightModeInfo;
            if (nightModeInfo2 != null && (effectiveTime = nightModeInfo2.getEffectiveTime()) != null) {
                type = effectiveTime.getType();
            }
            effectiveTime2.setType(type);
        }
        NightModeInfo nightModeInfo3 = this.mEditNightModeInfo;
        if (nightModeInfo3 != null) {
            Ch(nightModeInfo3);
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43329g.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43329g;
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
        return R.layout.activity_kasa_trv_night_mode_effective_time;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("GROUP_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mGroupId = stringExtra;
        if (yh()) {
            vh().Y(this.mGroupId);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_effective_time);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        zh();
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    @CallSuper
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if ((numValueOf != null && numValueOf.intValue() == R.id.sunrise_sunset_select_iv) || (numValueOf != null && numValueOf.intValue() == R.id.sunrise_sunset_tv)) {
            NightModeInfo nightModeInfo = this.mEditNightModeInfo;
            if (nightModeInfo != null) {
                EffectiveTime effectiveTime = nightModeInfo.getEffectiveTime();
                if (effectiveTime != null) {
                    effectiveTime.setType("sunrise_sunset");
                }
                Ch(nightModeInfo);
            }
            ((ActivityKasaTrvNightModeEffectiveTimeBinding) getMBinding()).f27694f.setVisibility(0);
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.custom_select_iv) || (numValueOf != null && numValueOf.intValue() == R.id.custom_tv)) {
            NightModeInfo nightModeInfo2 = this.mEditNightModeInfo;
            if (nightModeInfo2 != null) {
                EffectiveTime effectiveTime2 = nightModeInfo2.getEffectiveTime();
                if (effectiveTime2 != null) {
                    effectiveTime2.setType("custom");
                }
                Ch(nightModeInfo2);
            }
            ((ActivityKasaTrvNightModeEffectiveTimeBinding) getMBinding()).f27694f.setVisibility(4);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.offset_setting_iv) {
            if (yh()) {
                KasaTRVNightModeOffsetSettingActivity.INSTANCE.a(this, this.mGroupId);
                return;
            } else {
                gotoActivityByDeviceIdMD5(KasaTRVNightModeOffsetSettingActivity.class, getMDeviceIdMD5());
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.custom_from_time_tv) {
            Ih(0);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.custom_to_time_tv) {
            Ih(1);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == 16908332) {
            zh();
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityKasaTrvNightModeEffectiveTimeBinding activityKasaTrvNightModeEffectiveTimeBinding = (ActivityKasaTrvNightModeEffectiveTimeBinding) getMBinding();
        activityKasaTrvNightModeEffectiveTimeBinding.setVariable(BR.nightModeSetting, wh());
        activityKasaTrvNightModeEffectiveTimeBinding.setVariable(BR.onClickListener, this);
        activityKasaTrvNightModeEffectiveTimeBinding.f27699p.f38328b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.o2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVNightModeEffectiveTimeActivity.Hh(this.f43971a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<NightModeInfo> liveDataE1 = wh().E1();
        final yf0.l<NightModeInfo, pf0.j> lVar = new yf0.l<NightModeInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeEffectiveTimeActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(NightModeInfo nightModeInfo) {
                invoke2(nightModeInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(NightModeInfo nightModeInfo) {
                int sunriseOffset;
                EffectiveTime effectiveTime;
                int sunsetOffset;
                EffectiveTime effectiveTime2;
                int endMin;
                EffectiveTime effectiveTime3;
                int startMin;
                EffectiveTime effectiveTime4;
                String type;
                EffectiveTime effectiveTime5;
                Boolean enable;
                if (KasaTRVNightModeEffectiveTimeActivity.this.yh()) {
                    return;
                }
                if (KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo == null) {
                    KasaTRVNightModeEffectiveTimeActivity kasaTRVNightModeEffectiveTimeActivity = KasaTRVNightModeEffectiveTimeActivity.this;
                    Boolean bool = Boolean.TRUE;
                    kasaTRVNightModeEffectiveTimeActivity.mOriginalNightModeInfo = new NightModeInfo(bool, new EffectiveTime("sunrise_sunset", 0, 0, 0, 0));
                    NightModeInfo nightModeInfo2 = KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo;
                    if (nightModeInfo2 != null) {
                        if (nightModeInfo != null && (enable = nightModeInfo.getEnable()) != null) {
                            bool = enable;
                        }
                        nightModeInfo2.setEnable(bool);
                    }
                    NightModeInfo nightModeInfo3 = KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo;
                    EffectiveTime effectiveTime6 = nightModeInfo3 != null ? nightModeInfo3.getEffectiveTime() : null;
                    if (effectiveTime6 != null) {
                        if (nightModeInfo == null || (effectiveTime5 = nightModeInfo.getEffectiveTime()) == null || (type = effectiveTime5.getType()) == null) {
                            type = "sunrise_sunset";
                        }
                        effectiveTime6.setType(type);
                    }
                    NightModeInfo nightModeInfo4 = KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo;
                    EffectiveTime effectiveTime7 = nightModeInfo4 != null ? nightModeInfo4.getEffectiveTime() : null;
                    if (effectiveTime7 != null) {
                        if (nightModeInfo == null || (effectiveTime4 = nightModeInfo.getEffectiveTime()) == null || (startMin = effectiveTime4.getStartMin()) == null) {
                            startMin = 0;
                        }
                        effectiveTime7.setStartMin(startMin);
                    }
                    NightModeInfo nightModeInfo5 = KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo;
                    EffectiveTime effectiveTime8 = nightModeInfo5 != null ? nightModeInfo5.getEffectiveTime() : null;
                    if (effectiveTime8 != null) {
                        if (nightModeInfo == null || (effectiveTime3 = nightModeInfo.getEffectiveTime()) == null || (endMin = effectiveTime3.getEndMin()) == null) {
                            endMin = 0;
                        }
                        effectiveTime8.setEndMin(endMin);
                    }
                    NightModeInfo nightModeInfo6 = KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo;
                    EffectiveTime effectiveTime9 = nightModeInfo6 != null ? nightModeInfo6.getEffectiveTime() : null;
                    if (effectiveTime9 != null) {
                        if (nightModeInfo == null || (effectiveTime2 = nightModeInfo.getEffectiveTime()) == null || (sunsetOffset = effectiveTime2.getSunsetOffset()) == null) {
                            sunsetOffset = 0;
                        }
                        effectiveTime9.setSunsetOffset(sunsetOffset);
                    }
                    NightModeInfo nightModeInfo7 = KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo;
                    EffectiveTime effectiveTime10 = nightModeInfo7 != null ? nightModeInfo7.getEffectiveTime() : null;
                    if (effectiveTime10 != null) {
                        if (nightModeInfo == null || (effectiveTime = nightModeInfo.getEffectiveTime()) == null || (sunriseOffset = effectiveTime.getSunriseOffset()) == null) {
                            sunriseOffset = 0;
                        }
                        effectiveTime10.setSunriseOffset(sunriseOffset);
                    }
                }
                KasaTRVNightModeEffectiveTimeActivity.this.mEditNightModeInfo = nightModeInfo;
                KasaTRVNightModeEffectiveTimeActivity.this.Nh();
            }
        };
        liveDataE1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.p2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVNightModeEffectiveTimeActivity.Jh(lVar, obj);
            }
        });
        MediatorLiveData<NightModeInfo> mediatorLiveDataE = vh().E();
        final yf0.l<NightModeInfo, pf0.j> lVar2 = new yf0.l<NightModeInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeEffectiveTimeActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(NightModeInfo nightModeInfo) {
                invoke2(nightModeInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(NightModeInfo nightModeInfo) {
                int sunriseOffset;
                EffectiveTime effectiveTime;
                int sunsetOffset;
                EffectiveTime effectiveTime2;
                int endMin;
                EffectiveTime effectiveTime3;
                int startMin;
                EffectiveTime effectiveTime4;
                String type;
                EffectiveTime effectiveTime5;
                Boolean enable;
                if (KasaTRVNightModeEffectiveTimeActivity.this.yh()) {
                    if (KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo == null) {
                        KasaTRVNightModeEffectiveTimeActivity kasaTRVNightModeEffectiveTimeActivity = KasaTRVNightModeEffectiveTimeActivity.this;
                        Boolean bool = Boolean.TRUE;
                        kasaTRVNightModeEffectiveTimeActivity.mOriginalNightModeInfo = new NightModeInfo(bool, new EffectiveTime("sunrise_sunset", 0, 0, 0, 0));
                        NightModeInfo nightModeInfo2 = KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo;
                        if (nightModeInfo2 != null) {
                            if (nightModeInfo != null && (enable = nightModeInfo.getEnable()) != null) {
                                bool = enable;
                            }
                            nightModeInfo2.setEnable(bool);
                        }
                        NightModeInfo nightModeInfo3 = KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo;
                        EffectiveTime effectiveTime6 = nightModeInfo3 != null ? nightModeInfo3.getEffectiveTime() : null;
                        if (effectiveTime6 != null) {
                            if (nightModeInfo == null || (effectiveTime5 = nightModeInfo.getEffectiveTime()) == null || (type = effectiveTime5.getType()) == null) {
                                type = "sunrise_sunset";
                            }
                            effectiveTime6.setType(type);
                        }
                        NightModeInfo nightModeInfo4 = KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo;
                        EffectiveTime effectiveTime7 = nightModeInfo4 != null ? nightModeInfo4.getEffectiveTime() : null;
                        if (effectiveTime7 != null) {
                            if (nightModeInfo == null || (effectiveTime4 = nightModeInfo.getEffectiveTime()) == null || (startMin = effectiveTime4.getStartMin()) == null) {
                                startMin = 0;
                            }
                            effectiveTime7.setStartMin(startMin);
                        }
                        NightModeInfo nightModeInfo5 = KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo;
                        EffectiveTime effectiveTime8 = nightModeInfo5 != null ? nightModeInfo5.getEffectiveTime() : null;
                        if (effectiveTime8 != null) {
                            if (nightModeInfo == null || (effectiveTime3 = nightModeInfo.getEffectiveTime()) == null || (endMin = effectiveTime3.getEndMin()) == null) {
                                endMin = 0;
                            }
                            effectiveTime8.setEndMin(endMin);
                        }
                        NightModeInfo nightModeInfo6 = KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo;
                        EffectiveTime effectiveTime9 = nightModeInfo6 != null ? nightModeInfo6.getEffectiveTime() : null;
                        if (effectiveTime9 != null) {
                            if (nightModeInfo == null || (effectiveTime2 = nightModeInfo.getEffectiveTime()) == null || (sunsetOffset = effectiveTime2.getSunsetOffset()) == null) {
                                sunsetOffset = 0;
                            }
                            effectiveTime9.setSunsetOffset(sunsetOffset);
                        }
                        NightModeInfo nightModeInfo7 = KasaTRVNightModeEffectiveTimeActivity.this.mOriginalNightModeInfo;
                        EffectiveTime effectiveTime10 = nightModeInfo7 != null ? nightModeInfo7.getEffectiveTime() : null;
                        if (effectiveTime10 != null) {
                            if (nightModeInfo == null || (effectiveTime = nightModeInfo.getEffectiveTime()) == null || (sunriseOffset = effectiveTime.getSunriseOffset()) == null) {
                                sunriseOffset = 0;
                            }
                            effectiveTime10.setSunriseOffset(sunriseOffset);
                        }
                    }
                    KasaTRVNightModeEffectiveTimeActivity.this.mEditNightModeInfo = nightModeInfo;
                    KasaTRVNightModeEffectiveTimeActivity.this.Nh();
                }
            }
        };
        mediatorLiveDataE.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.q2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVNightModeEffectiveTimeActivity.Kh(lVar2, obj);
            }
        });
        MediatorLiveData<List<String>> mediatorLiveDataN = vh().N();
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        mediatorLiveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.r2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVNightModeEffectiveTimeActivity.Lh(anonymousClass3, obj);
            }
        });
    }

    /* JADX INFO: compiled from: KasaTRVNightModeEffectiveTimeActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J!\u0010\u0007\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/KasaTRVNightModeEffectiveTimeActivity$b", "Lcom/tplink/iot/widget/trv/TimeAmPmPickerFragment$b;", "Lpf0/j;", "onCancel", "", "chooseMin", "fromOrTo", "b", "(Ljava/lang/Integer;I)V", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TimeAmPmPickerFragment.b {
        b() {
        }

        @Override // com.tplink.iot.widget.trv.TimeAmPmPickerFragment.b
        public boolean a() {
            return true;
        }

        @Override // com.tplink.iot.widget.trv.TimeAmPmPickerFragment.b
        public void b(Integer chooseMin, int fromOrTo) {
            NightModeInfo nightModeInfo = KasaTRVNightModeEffectiveTimeActivity.this.mEditNightModeInfo;
            if (nightModeInfo != null) {
                KasaTRVNightModeEffectiveTimeActivity kasaTRVNightModeEffectiveTimeActivity = KasaTRVNightModeEffectiveTimeActivity.this;
                if (fromOrTo == 0) {
                    EffectiveTime effectiveTime = nightModeInfo.getEffectiveTime();
                    if (effectiveTime != null) {
                        effectiveTime.setStartMin(chooseMin);
                    }
                } else {
                    EffectiveTime effectiveTime2 = nightModeInfo.getEffectiveTime();
                    if (effectiveTime2 != null) {
                        effectiveTime2.setEndMin(chooseMin);
                    }
                }
                kasaTRVNightModeEffectiveTimeActivity.Ch(nightModeInfo);
            }
        }

        @Override // com.tplink.iot.widget.trv.TimeAmPmPickerFragment.b
        public void onCancel() {
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
    }
}
