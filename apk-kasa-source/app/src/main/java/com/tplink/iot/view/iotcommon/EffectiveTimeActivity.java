package com.tplink.iot.view.iotcommon;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import com.fasterxml.jackson.core.JsonFactory;
import com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting;
import com.tplink.iot.databinding.ActivityEffectiveTimeBinding;
import com.tplink.iot.view.smart.actionsetup.SelectCustomTimeFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartPeriodSettingV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: EffectiveTimeActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\f\b\u0016\u0018\u0000 K2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001)B\u0007¢\u0006\u0004\bI\u0010JJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J+\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0006H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0002J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0012\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001d\u001a\u00020\u0006H\u0016J\b\u0010\u001e\u001a\u00020\u0006H\u0016J\b\u0010\u001f\u001a\u00020\u0006H\u0016J\b\u0010 \u001a\u00020\u0006H\u0016J\u0012\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004J \u0010&\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016J\b\u0010'\u001a\u00020\u0006H\u0016R\u001b\u0010-\u001a\u00020(8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u00104\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00108\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b5\u0010/\u001a\u0004\b6\u00101\"\u0004\b7\u00103R$\u0010?\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010E\u001a\u00020@8\u0016X\u0096D¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010H\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010/\u001a\u0004\bG\u00101¨\u0006L"}, d2 = {"Lcom/tplink/iot/view/iotcommon/EffectiveTimeActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/view/smart/actionsetup/SelectCustomTimeFragment$b;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/smart/SmartPeriodSettingV2;", "setting", "Lpf0/j;", "wh", "uh", "", "timeType", "timeOffset", "requestTimeType", "th", "(Ljava/lang/Integer;Ljava/lang/Integer;I)V", "vh", "", "qh", "gh", "rh", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "subscribeToViewModel", "mh", "loadData", "initView", "Landroid/view/View;", "v", "onClick", "xh", "offsetMin", "da", "onBackPressed", "Lcom/tplink/iot/databinding/ActivityEffectiveTimeBinding;", "a", "Lpf0/f;", "ih", "()Lcom/tplink/iot/databinding/ActivityEffectiveTimeBinding;", "mBinding", "b", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/smart/SmartPeriodSettingV2;", "kh", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/smart/SmartPeriodSettingV2;", "ph", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/smart/SmartPeriodSettingV2;)V", "oldSetting", "c", "jh", "oh", "newSetting", "d", "Landroid/view/MenuItem;", "getMSaveItem", "()Landroid/view/MenuItem;", "setMSaveItem", "(Landroid/view/MenuItem;)V", "mSaveItem", "", "e", "Ljava/lang/String;", "lh", "()Ljava/lang/String;", "periodTypeAlwaysAllDay", "f", "hh", "defaultSetting", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class EffectiveTimeActivity extends BaseActivity implements View.OnClickListener, SelectCustomTimeFragment.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public SmartPeriodSettingV2 oldSetting;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public SmartPeriodSettingV2 newSetting;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private MenuItem mSaveItem;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f50952g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBinding = kotlin.b.b(new yf0.a<ActivityEffectiveTimeBinding>() { // from class: com.tplink.iot.view.iotcommon.EffectiveTimeActivity$mBinding$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ActivityEffectiveTimeBinding invoke() {
            return (ActivityEffectiveTimeBinding) DataBindingUtil.setContentView(this.this$0, R.layout.activity_effective_time);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String periodTypeAlwaysAllDay = "ALL_DAY";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final SmartPeriodSettingV2 defaultSetting = new SmartPeriodSettingV2("ALL_DAY", (byte) 127, new SmartTimeSetting(1320, 420));

    /* JADX INFO: renamed from: com.tplink.iot.view.iotcommon.EffectiveTimeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EffectiveTimeActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/iotcommon/EffectiveTimeActivity$a;", "", "Landroid/content/Intent;", "intent", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/smart/SmartPeriodSettingV2;", "a", "", JsonFactory.FORMAT_NAME_JSON, "Ljava/lang/String;", "", "REQUEST_CODE", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SmartPeriodSettingV2 a(Intent intent) {
            kotlin.jvm.internal.j.h(intent, "intent");
            Object objB = xc0.b.b(intent.getStringExtra("json"), SmartPeriodSettingV2.class);
            kotlin.jvm.internal.j.g(objB, "fromJson(json, SmartPeriodSettingV2::class.java)");
            return (SmartPeriodSettingV2) objB;
        }

        private Companion() {
        }
    }

    private final void gh() {
        MenuItem menuItem = this.mSaveItem;
        if (menuItem == null) {
            return;
        }
        boolean z11 = false;
        if (!kotlin.jvm.internal.j.c(kh().getPeriodType(), jh().getPeriodType()) ? !(!kotlin.jvm.internal.j.c(jh().getPeriodType(), getPeriodTypeAlwaysAllDay()) && jh().getCustomTime().getStartTime() == jh().getCustomTime().getEndTime()) : !(kotlin.jvm.internal.j.c(kh().getPeriodType(), getPeriodTypeAlwaysAllDay()) || ((kh().getStartType() == jh().getStartType() && kh().getEndType() == jh().getEndType() && kh().getDaysOfWeek() == jh().getDaysOfWeek() && kh().getCustomTime().getStartTime() == jh().getCustomTime().getStartTime() && kh().getCustomTime().getEndTime() == jh().getCustomTime().getEndTime()) || jh().getCustomTime().getStartTime() == jh().getCustomTime().getEndTime()))) {
            z11 = true;
        }
        menuItem.setEnabled(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(EffectiveTimeActivity this$0, ActivityEffectiveTimeBinding this_apply, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        this$0.jh().setDaysOfWeek((byte) this_apply.f26667q.getWeekDay());
        this$0.gh();
    }

    private final boolean qh() {
        return kotlin.jvm.internal.j.c(jh().getPeriodType(), "CUSTOM") && jh().getStartType() == 0 && jh().getEndType() == 0 && jh().getCustomTime().getStartTime() > jh().getCustomTime().getEndTime();
    }

    private final void rh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).j(getString(R.string.smart_action_quit_edit)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_leave, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.iotcommon.b
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                EffectiveTimeActivity.sh(this.f51023a, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create();
        kotlin.jvm.internal.j.g(tPMaterialDialogV2Create, "Builder(this)\n          …se)\n            .create()");
        tPMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(EffectiveTimeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    private final void th(Integer timeType, Integer timeOffset, int requestTimeType) {
        if (timeType == null || timeOffset == null) {
            return;
        }
        SelectCustomTimeFragment selectCustomTimeFragmentA = SelectCustomTimeFragment.INSTANCE.a(timeType.intValue(), timeOffset.intValue(), requestTimeType);
        selectCustomTimeFragmentA.gd(this);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        selectCustomTimeFragmentA.jd(supportFragmentManager);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void uh(com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartPeriodSettingV2 r5) {
        /*
            r4 = this;
            java.lang.String r0 = r5.getPeriodType()
            java.lang.String r1 = "CUSTOM"
            boolean r0 = kotlin.jvm.internal.j.c(r0, r1)
            if (r0 == 0) goto L94
            int r0 = r5.getEndType()
            r1 = 1
            java.lang.String r2 = "getTimeOffsetFormatStrFo…tting.customTime.endTime)"
            if (r0 == r1) goto L48
            r1 = 2
            if (r0 == r1) goto L2c
            com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting r5 = r5.getCustomTime()
            int r5 = r5.getEndTime()
            java.lang.String r5 = com.tplink.libbaseui.base.utils.y.a(r4, r5)
            java.lang.String r0 = "get12And24hourTimeStr(th…tting.customTime.endTime)"
            kotlin.jvm.internal.j.g(r5, r0)
            java.lang.String r0 = ""
            goto L66
        L2c:
            r0 = 2131961590(0x7f1326f6, float:1.9559881E38)
            java.lang.String r0 = r4.getString(r0)
            java.lang.String r1 = "getString(R.string.sunset)"
            kotlin.jvm.internal.j.g(r0, r1)
            com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting r5 = r5.getCustomTime()
            int r5 = r5.getEndTime()
            java.lang.String r5 = com.tplink.libbaseui.base.utils.y.s(r4, r5)
            kotlin.jvm.internal.j.g(r5, r2)
            goto L63
        L48:
            r0 = 2131961587(0x7f1326f3, float:1.9559875E38)
            java.lang.String r0 = r4.getString(r0)
            java.lang.String r1 = "getString(R.string.sunrise)"
            kotlin.jvm.internal.j.g(r0, r1)
            com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting r5 = r5.getCustomTime()
            int r5 = r5.getEndTime()
            java.lang.String r5 = com.tplink.libbaseui.base.utils.y.s(r4, r5)
            kotlin.jvm.internal.j.g(r5, r2)
        L63:
            r3 = r0
            r0 = r5
            r5 = r3
        L66:
            com.tplink.iot.databinding.ActivityEffectiveTimeBinding r1 = r4.ih()
            android.widget.TextView r1 = r1.f26658c
            r1.setText(r5)
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            if (r5 == 0) goto L81
            com.tplink.iot.databinding.ActivityEffectiveTimeBinding r5 = r4.ih()
            android.widget.TextView r5 = r5.f26665o
            r0 = 8
            r5.setVisibility(r0)
            goto L94
        L81:
            com.tplink.iot.databinding.ActivityEffectiveTimeBinding r5 = r4.ih()
            android.widget.TextView r5 = r5.f26665o
            r5.setText(r0)
            com.tplink.iot.databinding.ActivityEffectiveTimeBinding r5 = r4.ih()
            android.widget.TextView r5 = r5.f26665o
            r0 = 0
            r5.setVisibility(r0)
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.iotcommon.EffectiveTimeActivity.uh(com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartPeriodSettingV2):void");
    }

    private final void vh() {
        ih().f26659d.setVisibility(qh() ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void wh(com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartPeriodSettingV2 r5) {
        /*
            r4 = this;
            java.lang.String r0 = r5.getPeriodType()
            java.lang.String r1 = "CUSTOM"
            boolean r0 = kotlin.jvm.internal.j.c(r0, r1)
            if (r0 == 0) goto L94
            int r0 = r5.getStartType()
            r1 = 1
            java.lang.String r2 = "getTimeOffsetFormatStrFo…ing.customTime.startTime)"
            if (r0 == r1) goto L48
            r1 = 2
            if (r0 == r1) goto L2c
            com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting r5 = r5.getCustomTime()
            int r5 = r5.getStartTime()
            java.lang.String r5 = com.tplink.libbaseui.base.utils.y.a(r4, r5)
            java.lang.String r0 = "get12And24hourTimeStr(th…ing.customTime.startTime)"
            kotlin.jvm.internal.j.g(r5, r0)
            java.lang.String r0 = ""
            goto L66
        L2c:
            r0 = 2131961590(0x7f1326f6, float:1.9559881E38)
            java.lang.String r0 = r4.getString(r0)
            java.lang.String r1 = "getString(R.string.sunset)"
            kotlin.jvm.internal.j.g(r0, r1)
            com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting r5 = r5.getCustomTime()
            int r5 = r5.getStartTime()
            java.lang.String r5 = com.tplink.libbaseui.base.utils.y.s(r4, r5)
            kotlin.jvm.internal.j.g(r5, r2)
            goto L63
        L48:
            r0 = 2131961587(0x7f1326f3, float:1.9559875E38)
            java.lang.String r0 = r4.getString(r0)
            java.lang.String r1 = "getString(R.string.sunrise)"
            kotlin.jvm.internal.j.g(r0, r1)
            com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting r5 = r5.getCustomTime()
            int r5 = r5.getStartTime()
            java.lang.String r5 = com.tplink.libbaseui.base.utils.y.s(r4, r5)
            kotlin.jvm.internal.j.g(r5, r2)
        L63:
            r3 = r0
            r0 = r5
            r5 = r3
        L66:
            com.tplink.iot.databinding.ActivityEffectiveTimeBinding r1 = r4.ih()
            android.widget.TextView r1 = r1.f26662g
            r1.setText(r5)
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            if (r5 == 0) goto L81
            com.tplink.iot.databinding.ActivityEffectiveTimeBinding r5 = r4.ih()
            android.widget.TextView r5 = r5.f26666p
            r0 = 8
            r5.setVisibility(r0)
            goto L94
        L81:
            com.tplink.iot.databinding.ActivityEffectiveTimeBinding r5 = r4.ih()
            android.widget.TextView r5 = r5.f26666p
            r5.setText(r0)
            com.tplink.iot.databinding.ActivityEffectiveTimeBinding r5 = r4.ih()
            android.widget.TextView r5 = r5.f26666p
            r0 = 0
            r5.setVisibility(r0)
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.iotcommon.EffectiveTimeActivity.wh(com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartPeriodSettingV2):void");
    }

    @Override // com.tplink.iot.view.smart.actionsetup.SelectCustomTimeFragment.b
    public void da(int i11, int i12, int i13) {
        if (i13 == 1) {
            SmartPeriodSettingV2 smartPeriodSettingV2Jh = jh();
            smartPeriodSettingV2Jh.setStartType(i11);
            smartPeriodSettingV2Jh.getCustomTime().setStartTime(i12);
            wh(smartPeriodSettingV2Jh);
        } else if (i13 == 2) {
            SmartPeriodSettingV2 smartPeriodSettingV2Jh2 = jh();
            smartPeriodSettingV2Jh2.setEndType(i11);
            smartPeriodSettingV2Jh2.getCustomTime().setEndTime(i12);
            uh(smartPeriodSettingV2Jh2);
        }
        vh();
        gh();
    }

    /* JADX INFO: renamed from: hh, reason: from getter */
    public SmartPeriodSettingV2 getDefaultSetting() {
        return this.defaultSetting;
    }

    public final ActivityEffectiveTimeBinding ih() {
        Object value = this.mBinding.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mBinding>(...)");
        return (ActivityEffectiveTimeBinding) value;
    }

    public void initView() {
        final ActivityEffectiveTimeBinding activityEffectiveTimeBindingIh = ih();
        setToolbarTitle(R.string.smart_action_effective_time);
        activityEffectiveTimeBindingIh.f26656a.setOnClickListener(this);
        activityEffectiveTimeBindingIh.f26657b.setOnClickListener(this);
        activityEffectiveTimeBindingIh.f26662g.setOnClickListener(this);
        activityEffectiveTimeBindingIh.f26658c.setOnClickListener(this);
        activityEffectiveTimeBindingIh.f26659d.setOnClickListener(this);
        activityEffectiveTimeBindingIh.f26667q.setOnWeekPickClick(new WeekdayPickerView.a() { // from class: com.tplink.iot.view.iotcommon.a
            @Override // com.tplink.libbaseui.base.widget.WeekdayPickerView.a
            public final void a(int i11) {
                EffectiveTimeActivity.nh(this.f51021a, activityEffectiveTimeBindingIh, i11);
            }
        });
        xh(getDefaultSetting());
        xh(jh());
    }

    public final SmartPeriodSettingV2 jh() {
        SmartPeriodSettingV2 smartPeriodSettingV2 = this.newSetting;
        if (smartPeriodSettingV2 != null) {
            return smartPeriodSettingV2;
        }
        kotlin.jvm.internal.j.y("newSetting");
        return null;
    }

    public final SmartPeriodSettingV2 kh() {
        SmartPeriodSettingV2 smartPeriodSettingV2 = this.oldSetting;
        if (smartPeriodSettingV2 != null) {
            return smartPeriodSettingV2;
        }
        kotlin.jvm.internal.j.y("oldSetting");
        return null;
    }

    /* JADX INFO: renamed from: lh, reason: from getter */
    public String getPeriodTypeAlwaysAllDay() {
        return this.periodTypeAlwaysAllDay;
    }

    public void loadData() {
        Companion companion = INSTANCE;
        Intent intent = getIntent();
        kotlin.jvm.internal.j.g(intent, "intent");
        ph(companion.a(intent));
        Intent intent2 = getIntent();
        kotlin.jvm.internal.j.g(intent2, "intent");
        oh(companion.a(intent2));
        if (kh().getCustomTime() == null) {
            kh().setCustomTime(new SmartTimeSetting(getDefaultSetting().getCustomTime().getStartTime(), getDefaultSetting().getCustomTime().getEndTime()));
            jh().setCustomTime(new SmartTimeSetting(getDefaultSetting().getCustomTime().getStartTime(), getDefaultSetting().getCustomTime().getEndTime()));
        }
    }

    public void mh() {
        getIntent().putExtra("json", xc0.b.g(jh()));
        setResult(-1, getIntent());
        finish();
    }

    public final void oh(SmartPeriodSettingV2 smartPeriodSettingV2) {
        kotlin.jvm.internal.j.h(smartPeriodSettingV2, "<set-?>");
        this.newSetting = smartPeriodSettingV2;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        MenuItem menuItem = this.mSaveItem;
        boolean z11 = false;
        if (menuItem != null && menuItem.isEnabled()) {
            z11 = true;
        }
        if (z11) {
            rh();
        } else {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.cv_all_day) {
            jh().setPeriodType(getPeriodTypeAlwaysAllDay());
            xh(jh());
            gh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.cv_custom) {
            jh().setPeriodType("CUSTOM");
            xh(jh());
            gh();
            return;
        }
        boolean z11 = true;
        if (numValueOf != null && numValueOf.intValue() == R.id.start_time) {
            Integer numValueOf2 = Integer.valueOf(jh().getStartType());
            SmartTimeSetting customTime = jh().getCustomTime();
            th(numValueOf2, customTime != null ? Integer.valueOf(customTime.getStartTime()) : null, 1);
            return;
        }
        if ((numValueOf == null || numValueOf.intValue() != R.id.end_time) && (numValueOf == null || numValueOf.intValue() != R.id.item_schedule_next_day_tv)) {
            z11 = false;
        }
        if (z11) {
            Integer numValueOf3 = Integer.valueOf(jh().getEndType());
            SmartTimeSetting customTime2 = jh().getCustomTime();
            th(numValueOf3, customTime2 != null ? Integer.valueOf(customTime2.getEndTime()) : null, 2);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        loadData();
        initView();
        subscribeToViewModel();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu != null ? menu.findItem(R.id.common_save) : null;
        this.mSaveItem = menuItemFindItem;
        if (menuItemFindItem != null) {
            menuItemFindItem.setEnabled(false);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.common_save) {
            mh();
        } else if (item.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public final void ph(SmartPeriodSettingV2 smartPeriodSettingV2) {
        kotlin.jvm.internal.j.h(smartPeriodSettingV2, "<set-?>");
        this.oldSetting = smartPeriodSettingV2;
    }

    protected final void xh(SmartPeriodSettingV2 setting) {
        kotlin.jvm.internal.j.h(setting, "setting");
        ActivityEffectiveTimeBinding activityEffectiveTimeBindingIh = ih();
        boolean zC = kotlin.jvm.internal.j.c(setting.getPeriodType(), getPeriodTypeAlwaysAllDay());
        TextView textView = activityEffectiveTimeBindingIh.f26663i;
        int i11 = R.mipmap.icon_shortcut_success;
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, zC ? R.mipmap.icon_shortcut_success : 0, 0);
        TextView textView2 = activityEffectiveTimeBindingIh.f26664k;
        if (zC) {
            i11 = 0;
        }
        textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, i11, 0);
        LinearLayout llCustomTime = activityEffectiveTimeBindingIh.f26661f;
        kotlin.jvm.internal.j.g(llCustomTime, "llCustomTime");
        llCustomTime.setVisibility(zC ^ true ? 0 : 8);
        wh(setting);
        uh(setting);
        ih().f26659d.setVisibility((kotlin.jvm.internal.j.c(setting.getPeriodType(), "CUSTOM") && setting.getStartType() == 0 && setting.getEndType() == 0 && setting.getCustomTime().getStartTime() > setting.getCustomTime().getEndTime()) ? 0 : 8);
        ih().f26667q.setWeekDay(setting.getDaysOfWeek());
    }

    public void subscribeToViewModel() {
    }
}
