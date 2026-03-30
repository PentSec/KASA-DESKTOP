package com.tplink.iot.kasadevices.tapoplug.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.viewmodel.iotplug.PlugPowerOnAgainViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpnetwork.enumerate.EnumPowerOnState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: TapoPlugSettingPowerOnAgainKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u001a\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0005H\u0002J\u001a\u0010\f\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/TapoPlugSettingPowerOnAgainKasaStyleActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initView", "subscribeToViewModel", "", "buttonId", "strId", "jh", "id", "Lcom/tplink/libtpnetwork/enumerate/EnumPowerOnState;", DefaultStatesBean.KEY_STATE, "ih", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "a", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/viewmodel/iotplug/PlugPowerOnAgainViewModel;", "b", "Lpf0/f;", "kh", "()Lcom/tplink/iot/viewmodel/iotplug/PlugPowerOnAgainViewModel;", "mViewModel", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "mTvPowerOnTip", "Landroid/widget/RadioGroup;", "d", "Landroid/widget/RadioGroup;", "mRgState", "", "e", "Z", "mIsFromUser", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoPlugSettingPowerOnAgainKasaStyleActivity extends BaseActivity {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextView mTvPowerOnTip;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private RadioGroup mRgState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFromUser;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44948f = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugPowerOnAgainViewModel>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.TapoPlugSettingPowerOnAgainKasaStyleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugPowerOnAgainViewModel invoke() {
            TapoPlugSettingPowerOnAgainKasaStyleActivity tapoPlugSettingPowerOnAgainKasaStyleActivity = this.this$0;
            TapoPlugSettingPowerOnAgainKasaStyleActivity tapoPlugSettingPowerOnAgainKasaStyleActivity2 = this.this$0;
            return (PlugPowerOnAgainViewModel) new ViewModelProvider(tapoPlugSettingPowerOnAgainKasaStyleActivity, new IoTViewModelFactory(tapoPlugSettingPowerOnAgainKasaStyleActivity2, tapoPlugSettingPowerOnAgainKasaStyleActivity2.mDeviceIdMD5)).get(PlugPowerOnAgainViewModel.class);
        }
    });

    /* JADX INFO: compiled from: TapoPlugSettingPowerOnAgainKasaStyleActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44949a;

        static {
            int[] iArr = new int[EnumPowerOnState.values().length];
            try {
                iArr[EnumPowerOnState.LAST_STATES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumPowerOnState.ALWAYS_ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumPowerOnState.ALWAYS_OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f44949a = iArr;
        }
    }

    private final void ih(@StringRes int i11, EnumPowerOnState enumPowerOnState) {
        TextView textView = this.mTvPowerOnTip;
        Boolean bool = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("mTvPowerOnTip");
            textView = null;
        }
        textView.setText(i11);
        qb0.a.j("savePowerOnState：" + enumPowerOnState.name());
        f0.w(this);
        kh().D(enumPowerOnState);
        int i12 = a.f44949a[enumPowerOnState.ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                bool = Boolean.TRUE;
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                bool = Boolean.FALSE;
            }
        }
        uo.t.b(this.mDeviceIdMD5, enumPowerOnState.getType(), bool);
    }

    private final void initView() {
        setToolbarTitle(R.string.bulb_settings_default_state);
        View viewFindViewById = findViewById(R.id.power_on_tip);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.power_on_tip)");
        this.mTvPowerOnTip = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.rg_state);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.rg_state)");
        RadioGroup radioGroup = (RadioGroup) viewFindViewById2;
        this.mRgState = radioGroup;
        if (radioGroup == null) {
            kotlin.jvm.internal.j.y("mRgState");
            radioGroup = null;
        }
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.n
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i11) {
                TapoPlugSettingPowerOnAgainKasaStyleActivity.lh(this.f45362a, radioGroup2, i11);
            }
        });
    }

    private final void jh(int i11, @StringRes int i12) {
        this.mIsFromUser = false;
        TextView textView = this.mTvPowerOnTip;
        RadioGroup radioGroup = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("mTvPowerOnTip");
            textView = null;
        }
        textView.setText(i12);
        RadioGroup radioGroup2 = this.mRgState;
        if (radioGroup2 == null) {
            kotlin.jvm.internal.j.y("mRgState");
        } else {
            radioGroup = radioGroup2;
        }
        radioGroup.check(i11);
        this.mIsFromUser = true;
    }

    private final PlugPowerOnAgainViewModel kh() {
        return (PlugPowerOnAgainViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(TapoPlugSettingPowerOnAgainKasaStyleActivity this$0, RadioGroup radioGroup, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        qb0.a.b("poweronagain radiogroup onCheckedChange isFromUser: " + this$0.mIsFromUser + " checkedId: " + i11);
        if (this$0.mIsFromUser) {
            switch (i11) {
                case R.id.rb_always_off /* 2131367312 */:
                    this$0.ih(R.string.tapo_power_on_always_off_tip, EnumPowerOnState.ALWAYS_OFF);
                    break;
                case R.id.rb_always_on /* 2131367313 */:
                    this$0.ih(R.string.tapo_power_on_always_on_tip, EnumPowerOnState.ALWAYS_ON);
                    break;
                case R.id.rb_last_states /* 2131367343 */:
                    this$0.ih(R.string.tapo_power_on_last_states_tip, EnumPowerOnState.LAST_STATES);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(TapoPlugSettingPowerOnAgainKasaStyleActivity this$0, EnumPowerOnState enumPowerOnState) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (enumPowerOnState == null) {
            return;
        }
        qb0.a.j("poweronagain: oncheckedchanged livedata state: " + enumPowerOnState.name());
        int i11 = a.f44949a[enumPowerOnState.ordinal()];
        if (i11 == 1) {
            this$0.jh(R.id.rb_last_states, R.string.tapo_power_on_last_states_tip);
        } else if (i11 == 2) {
            this$0.jh(R.id.rb_always_on, R.string.tapo_power_on_always_on_tip);
        } else {
            if (i11 != 3) {
                return;
            }
            this$0.jh(R.id.rb_always_off, R.string.tapo_power_on_always_off_tip);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(TapoPlugSettingPowerOnAgainKasaStyleActivity this$0, Boolean success) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(success, "success");
        if (success.booleanValue()) {
            f0.j();
        } else {
            f0.A(this$0, R.string.common_operation_failed);
        }
    }

    private final void subscribeToViewModel() {
        kh().B().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoPlugSettingPowerOnAgainKasaStyleActivity.mh(this.f45363a, (EnumPowerOnState) obj);
            }
        });
        kh().C().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoPlugSettingPowerOnAgainKasaStyleActivity.nh(this.f45364a, (Boolean) obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_plug_setting_power_on_again_kasa_style);
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.toolbar));
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
        initView();
        subscribeToViewModel();
    }
}
