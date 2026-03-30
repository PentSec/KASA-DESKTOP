package com.tplink.iot.view.group.trv;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.RadioGroup;
import androidx.annotation.CallSuper;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.google.firebase.messaging.Constants;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.databinding.ActivityGroupKasaTrvNightModeBinding;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVNightModeEffectiveTimeActivity;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.view.group.trv.GroupKasaTRVNightModeActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.EffectiveTime;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: GroupKasaTRVNightModeActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u00014B\u0007¢\u0006\u0004\b1\u00102J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002J \u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002J \u0010\u0018\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0016J\b\u0010\u001a\u001a\u00020\u0007H\u0016J\b\u0010\u001b\u001a\u00020\u0007H\u0016J\b\u0010\u001c\u001a\u00020\u0007H\u0016J\b\u0010\u001d\u001a\u00020\u0007H\u0016J\b\u0010\u001e\u001a\u00020\u0007H\u0016J\u0012\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0017J\u001a\u0010%\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\u0014H\u0016R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00065"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupKasaTRVNightModeActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityGroupKasaTrvNightModeBinding;", "Landroid/view/View$OnClickListener;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/NightModeInfo;", "nightModeInfo", "Lpf0/j;", "rh", "mh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EffectiveTime;", "et", "oh", "", "totalStr", Constants.MessagePayloadKeys.FROM, "to", "Landroid/text/SpannableString;", "qh", "type", "", "min", "", "isFrom", "ph", "getLayoutId", "initData", "initView", "loadData", "setupDataBinding", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Landroid/widget/RadioGroup;", MigrationParams.Trait.GROUP, "checkedId", "onCheckedChanged", "Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "b", "Lpf0/f;", "nh", "()Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "mGroupSettingViewModel", "c", "Ljava/lang/String;", "mGroupId", "d", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/NightModeInfo;", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupKasaTRVNightModeActivity extends IoTMVVMAutoSizeBaseActivity<ActivityGroupKasaTrvNightModeBinding> implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private NightModeInfo nightModeInfo;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f50492e = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGroupSettingViewModel = kotlin.b.b(new yf0.a<GroupSettingViewModel>() { // from class: com.tplink.iot.view.group.trv.GroupKasaTRVNightModeActivity$mGroupSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupSettingViewModel invoke() {
            return (GroupSettingViewModel) new ViewModelProvider(this.this$0).get(GroupSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: com.tplink.iot.view.group.trv.GroupKasaTRVNightModeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GroupKasaTRVNightModeActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupKasaTRVNightModeActivity$a;", "", "Landroid/app/Activity;", "activity", "", "groupId", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String groupId) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(groupId, "groupId");
            Intent intent = new Intent(activity, (Class<?>) GroupKasaTRVNightModeActivity.class);
            intent.putExtra("GROUP_ID", groupId);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.group.trv.GroupKasaTRVNightModeActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: GroupKasaTRVNightModeActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "", "syncFailedDeviceIds", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass2 extends Lambda implements yf0.l<List<String>, pf0.j> {
        AnonymousClass2() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(GroupKasaTRVNightModeActivity this$0, List list, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            f0.w(this$0);
            this$0.nh().e0(list, this$0.nightModeInfo);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<String> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final List<String> list) {
            f0.j();
            if (list.size() == 0) {
                TSnackbar.x(GroupKasaTRVNightModeActivity.this, R.string.settings_sync_to_group_device_success, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
            } else {
                final GroupKasaTRVNightModeActivity groupKasaTRVNightModeActivity = GroupKasaTRVNightModeActivity.this;
                com.tplink.iot.Utils.iot.t.k(groupKasaTRVNightModeActivity, list, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.view.group.trv.c
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        GroupKasaTRVNightModeActivity.AnonymousClass2.b(groupKasaTRVNightModeActivity, list, dialogInterface, i11);
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityGroupKasaTrvNightModeBinding gh(GroupKasaTRVNightModeActivity groupKasaTRVNightModeActivity) {
        return (ActivityGroupKasaTrvNightModeBinding) groupKasaTRVNightModeActivity.getMBinding();
    }

    private final void mh(NightModeInfo nightModeInfo) {
        EffectiveTime effectiveTime;
        EffectiveTime effectiveTime2;
        EffectiveTime effectiveTime3;
        EffectiveTime effectiveTime4;
        EffectiveTime effectiveTime5;
        if (nightModeInfo.getEnable() == null) {
            nightModeInfo.setEnable(Boolean.FALSE);
        }
        if (nightModeInfo.getEffectiveTime() == null) {
            nightModeInfo.setEffectiveTime(new EffectiveTime("sunrise_sunset", 0, 0, 0, 0));
            return;
        }
        EffectiveTime effectiveTime6 = nightModeInfo.getEffectiveTime();
        String type = effectiveTime6 != null ? effectiveTime6.getType() : null;
        if ((type == null || type.length() == 0) && (effectiveTime5 = nightModeInfo.getEffectiveTime()) != null) {
            effectiveTime5.setType("sunrise_sunset");
        }
        EffectiveTime effectiveTime7 = nightModeInfo.getEffectiveTime();
        if ((effectiveTime7 != null ? effectiveTime7.getStartMin() : null) == null && (effectiveTime4 = nightModeInfo.getEffectiveTime()) != null) {
            effectiveTime4.setStartMin(0);
        }
        EffectiveTime effectiveTime8 = nightModeInfo.getEffectiveTime();
        if ((effectiveTime8 != null ? effectiveTime8.getEndMin() : null) == null && (effectiveTime3 = nightModeInfo.getEffectiveTime()) != null) {
            effectiveTime3.setEndMin(0);
        }
        EffectiveTime effectiveTime9 = nightModeInfo.getEffectiveTime();
        if ((effectiveTime9 != null ? effectiveTime9.getSunriseOffset() : null) == null && (effectiveTime2 = nightModeInfo.getEffectiveTime()) != null) {
            effectiveTime2.setSunriseOffset(0);
        }
        EffectiveTime effectiveTime10 = nightModeInfo.getEffectiveTime();
        if ((effectiveTime10 != null ? effectiveTime10.getSunsetOffset() : null) != null || (effectiveTime = nightModeInfo.getEffectiveTime()) == null) {
            return;
        }
        effectiveTime.setSunsetOffset(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupSettingViewModel nh() {
        return (GroupSettingViewModel) this.mGroupSettingViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void oh(EffectiveTime effectiveTime) {
        Integer startMin = effectiveTime.getStartMin();
        int iIntValue = startMin != null ? startMin.intValue() : 0;
        Integer endMin = effectiveTime.getEndMin();
        int iIntValue2 = endMin != null ? endMin.intValue() : 0;
        String strPh = ph("custom", iIntValue, true);
        String strPh2 = ph("custom", iIntValue2, false);
        String str = "From " + strPh + " to " + strPh2 + ' ';
        if (iIntValue <= iIntValue2) {
            ((ActivityGroupKasaTrvNightModeBinding) getMBinding()).f26993f.setText(qh(str, strPh, strPh2));
            return;
        }
        String str2 = "From " + strPh + " to " + strPh2 + " +1 Day";
        SpannableString spannableStringQh = qh(str2, strPh, strPh2);
        spannableStringQh.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.color_FF5156)), str.length(), str2.length(), 33);
        ((ActivityGroupKasaTrvNightModeBinding) getMBinding()).f26993f.setText(spannableStringQh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String ph(String type, int min, boolean isFrom) {
        if (kotlin.jvm.internal.j.c(type, "custom")) {
            return tr.a.u(this, Integer.valueOf(min));
        }
        String str = min > 0 ? "+" : "";
        if (min == 0) {
            return isFrom ? "sunset" : "sunrise";
        }
        if (isFrom) {
            return "sunset " + str + min + "min";
        }
        return "sunrise " + str + min + "min";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SpannableString qh(String totalStr, String from, String to2) {
        SpannableString spannableString = new SpannableString(totalStr);
        try {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(ContextCompat.getColor(this, R.color.color_00CCB4));
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(ContextCompat.getColor(this, R.color.color_00CCB4));
            int iQ = StringsKt__StringsKt.Q(totalStr, from, 0, false, 6, null);
            int iQ2 = StringsKt__StringsKt.Q(totalStr, to2, 0, false, 6, null);
            spannableString.setSpan(foregroundColorSpan, iQ, from.length() + iQ, 33);
            spannableString.setSpan(foregroundColorSpan2, iQ2, to2.length() + iQ2, 33);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return spannableString;
    }

    private final void rh(NightModeInfo nightModeInfo) {
        mh(nightModeInfo);
        this.nightModeInfo = nightModeInfo;
        nh().d0(this.mGroupId, nightModeInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f50492e.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f50492e;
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
        return R.layout.activity_group_kasa_trv_night_mode;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("GROUP_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mGroupId = stringExtra;
        nh().Y(this.mGroupId);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_night_mode_title);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        nh().Q(this.mGroupId);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        if (i11 == R.id.disable_rb) {
            f0.w(this);
            NightModeInfo value = nh().J().getValue();
            if (value == null) {
                rh(new NightModeInfo(Boolean.FALSE, new EffectiveTime("sunrise_sunset", 0, 0, 0, 0)));
                return;
            } else {
                rh(new NightModeInfo(Boolean.FALSE, value.getEffectiveTime()));
                return;
            }
        }
        if (i11 != R.id.enable_rb) {
            return;
        }
        f0.w(this);
        NightModeInfo value2 = nh().J().getValue();
        if (value2 == null) {
            rh(new NightModeInfo(Boolean.TRUE, new EffectiveTime("sunrise_sunset", 0, 0, 0, 0)));
        } else {
            rh(new NightModeInfo(Boolean.TRUE, value2.getEffectiveTime()));
        }
    }

    @Override // android.view.View.OnClickListener
    @CallSuper
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_from_to_setting) {
            KasaTRVNightModeEffectiveTimeActivity.INSTANCE.a(this, this.mGroupId);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityGroupKasaTrvNightModeBinding activityGroupKasaTrvNightModeBinding = (ActivityGroupKasaTrvNightModeBinding) getMBinding();
        activityGroupKasaTrvNightModeBinding.setVariable(BR.nightModeSetting, nh());
        activityGroupKasaTrvNightModeBinding.setVariable(BR.onClickListener, this);
        ((ActivityGroupKasaTrvNightModeBinding) getMBinding()).f26996k.setOnCheckedChangeListener(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MediatorLiveData<NightModeInfo> mediatorLiveDataJ = nh().J();
        final yf0.l<NightModeInfo, pf0.j> lVar = new yf0.l<NightModeInfo, pf0.j>() { // from class: com.tplink.iot.view.group.trv.GroupKasaTRVNightModeActivity.subscribeToViewModel.1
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
                EffectiveTime effectiveTime;
                GroupKasaTRVNightModeActivity.gh(GroupKasaTRVNightModeActivity.this).f26996k.setOnCheckedChangeListener(null);
                if (nightModeInfo != null) {
                    GroupKasaTRVNightModeActivity.gh(GroupKasaTRVNightModeActivity.this).f26996k.check(kotlin.jvm.internal.j.c(nightModeInfo.getEnable(), Boolean.TRUE) ? R.id.enable_rb : R.id.disable_rb);
                }
                GroupKasaTRVNightModeActivity.gh(GroupKasaTRVNightModeActivity.this).f26996k.setOnCheckedChangeListener(GroupKasaTRVNightModeActivity.this);
                if (nightModeInfo == null || (effectiveTime = nightModeInfo.getEffectiveTime()) == null) {
                    return;
                }
                GroupKasaTRVNightModeActivity groupKasaTRVNightModeActivity = GroupKasaTRVNightModeActivity.this;
                if (kotlin.jvm.internal.j.c(effectiveTime.getType(), "custom")) {
                    groupKasaTRVNightModeActivity.oh(effectiveTime);
                    return;
                }
                Integer sunsetOffset = effectiveTime.getSunsetOffset();
                String strPh = groupKasaTRVNightModeActivity.ph("sunrise_sunset", sunsetOffset != null ? sunsetOffset.intValue() : 0, true);
                Integer sunriseOffset = effectiveTime.getSunriseOffset();
                String strPh2 = groupKasaTRVNightModeActivity.ph("sunrise_sunset", sunriseOffset != null ? sunriseOffset.intValue() : 0, false);
                GroupKasaTRVNightModeActivity.gh(groupKasaTRVNightModeActivity).f26993f.setText(groupKasaTRVNightModeActivity.qh("From " + strPh + " to " + strPh2, strPh, strPh2));
            }
        };
        mediatorLiveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupKasaTRVNightModeActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        MediatorLiveData<List<String>> mediatorLiveDataN = nh().N();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        mediatorLiveDataN.observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupKasaTRVNightModeActivity.sh(anonymousClass2, obj);
            }
        });
    }
}
