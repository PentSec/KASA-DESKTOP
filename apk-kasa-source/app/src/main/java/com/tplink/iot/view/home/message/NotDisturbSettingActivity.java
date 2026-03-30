package com.tplink.iot.view.home.message;

import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.cloud.bean.push.SilentModeRule;
import com.tplink.iot.base.BaseKtActivity;
import com.tplink.iot.databinding.ActivityNotDisturbSettingBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.notification.NotDisturbViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.widget.TimeScrollPickerDialog;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotDisturbSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u001fB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0014J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/tplink/iot/view/home/message/NotDisturbSettingActivity;", "Lcom/tplink/iot/base/BaseKtActivity;", "Lcom/tplink/iot/databinding/ActivityNotDisturbSettingBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/libbaseui/base/widget/TimeScrollPickerDialog$a;", "", "getLayoutId", "Lpf0/j;", "setupDataBinding", "initView", "subscribeToViewModel", "loadData", "onRestart", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/libbaseui/base/widget/TimeScrollPickerDialog;", "view", "minutesOfDay", "x7", "onBackPressed", "onDestroy", "Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "c", "Lpf0/f;", "kh", "()Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "mViewModel", "<init>", "()V", "e", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotDisturbSettingActivity extends BaseKtActivity<ActivityNotDisturbSettingBinding> implements View.OnClickListener, TimeScrollPickerDialog.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f50818d = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<NotDisturbViewModel>() { // from class: com.tplink.iot.view.home.message.NotDisturbSettingActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final NotDisturbViewModel invoke() {
            return (NotDisturbViewModel) new ViewModelProvider(this.this$0).get(NotDisturbViewModel.class);
        }
    });

    public static final /* synthetic */ ActivityNotDisturbSettingBinding ih(NotDisturbSettingActivity notDisturbSettingActivity) {
        return notDisturbSettingActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotDisturbViewModel kh() {
        return (NotDisturbViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(NotDisturbSettingActivity this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.getMBinding().A.getWeekDay() == 0) {
            this$0.getMBinding().A.setWeekDay(1 << i11);
            TSnackbar.x(this$0, R.string.smart_effect_time_tip, -1).O();
        }
        this$0.kh().getWeekDaysInt().set(this$0.getMBinding().A.getWeekDay());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(NotDisturbSettingActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (compoundButton.isPressed()) {
            this$0.kh().getRuleEnable().set(z11);
            uo.r.k(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public int getLayoutId() {
        return R.layout.activity_not_disturb_setting;
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, getMBinding().f28478k);
        getMBinding().A.setOnWeekPickClick(new WeekdayPickerView.a() { // from class: com.tplink.iot.view.home.message.j
            @Override // com.tplink.libbaseui.base.widget.WeekdayPickerView.a
            public final void a(int i11) {
                NotDisturbSettingActivity.lh(this.f50908a, i11);
            }
        });
        getMBinding().f28481q.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.home.message.k
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                NotDisturbSettingActivity.mh(this.f50910a, compoundButton, z11);
            }
        });
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public void loadData() {
        super.loadData();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        kh().K();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.ll_time_from) {
            com.tplink.libbaseui.base.utils.x.b(getSupportFragmentManager(), kh().getStartTimeInt().get(), false, true, kh().getEndTimeInt().get(), true, this, "tag_start_time");
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.ll_time_to) {
            com.tplink.libbaseui.base.utils.x.b(getSupportFragmentManager(), kh().getEndTimeInt().get(), true, true, kh().getStartTimeInt().get(), true, this, "tag_end_time");
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.card_exclude_device) {
            gotoActivity(NotDisturbExcludeDeviceListActivity.class);
        } else {
            if (numValueOf == null) {
                return;
            }
            numValueOf.intValue();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        kh().v();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        getMBinding().f28483s.setText(String.valueOf(kh().E()));
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().d(this);
        getMBinding().e(kh());
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataW = kh().w();
        final AnonymousClass1 anonymousClass1 = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotDisturbSettingActivity.subscribeToViewModel.1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> list) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }
        };
        mediatorLiveDataW.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotDisturbSettingActivity.nh(anonymousClass1, obj);
            }
        });
        MediatorLiveData<SilentModeRule> mediatorLiveDataA = kh().A();
        final yf0.l<SilentModeRule, pf0.j> lVar = new yf0.l<SilentModeRule, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotDisturbSettingActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SilentModeRule silentModeRule) {
                invoke2(silentModeRule);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SilentModeRule silentModeRule) {
                NotDisturbSettingActivity.ih(NotDisturbSettingActivity.this).f28483s.setText(String.valueOf(NotDisturbSettingActivity.this.kh().E()));
            }
        };
        mediatorLiveDataA.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotDisturbSettingActivity.oh(lVar, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.widget.TimeScrollPickerDialog.a
    public void x7(TimeScrollPickerDialog timeScrollPickerDialog, int i11) {
        String tag = timeScrollPickerDialog != null ? timeScrollPickerDialog.getTag() : null;
        if (tag != null) {
            int iHashCode = tag.hashCode();
            if (iHashCode == -1661848906) {
                if (tag.equals("tag_end_time")) {
                    kh().getEndTimeInt().set(i11);
                    kh().P();
                    return;
                }
                return;
            }
            if (iHashCode == -1279760817 && tag.equals("tag_start_time")) {
                kh().getStartTimeInt().set(i11);
                kh().P();
            }
        }
    }
}
