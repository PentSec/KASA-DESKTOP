package com.tplink.iot.kasadevices.kasatrv.view;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.ActivityKasaTrvTroubleShootingBinding;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVTroubleShootingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016R\u0016\u0010\u0015\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVTroubleShootingActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvTroubleShootingBinding;", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "secondaryText", "Landroid/view/View;", "fh", "tipsStr", "", "imgResId", "gh", "(Ljava/lang/String;Ljava/lang/Integer;)Landroid/view/View;", "Lpf0/j;", "initData", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "b", "I", "mErrorType", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "c", "Lpf0/f;", "getMViewModel", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "<init>", "()V", "e", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVTroubleShootingActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvTroubleShootingBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mErrorType;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f43513d = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTroubleShootingActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVTroubleShootingActivity kasaTRVTroubleShootingActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVTroubleShootingActivity, new IoTViewModelFactory(kasaTRVTroubleShootingActivity, kasaTRVTroubleShootingActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTroubleShootingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVTroubleShootingActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007R\u0014\u0010\n\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVTroubleShootingActivity$a;", "", "Landroid/app/Activity;", "activity", "", "deviceIdMD5", "", "errorType", "Lpf0/j;", "a", "ERROR_TYPE_BATTERIES", "I", "ERROR_TYPE_E1_E2", "KEY_ERROR_TYPE", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ void b(Companion companion, Activity activity, String str, int i11, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                i11 = 1;
            }
            companion.a(activity, str, i11);
        }

        public final void a(Activity activity, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(activity, (Class<?>) KasaTRVTroubleShootingActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("KEY_ERROR_TYPE", i11);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final View fh(String title, String secondaryText) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_item_kasa_trv_trouble_shooting, (ViewGroup) null);
        kotlin.jvm.internal.j.g(viewInflate, "from(this@KasaTRVTrouble…v_trouble_shooting, null)");
        TextViewPlus textViewPlus = (TextViewPlus) viewInflate.findViewById(R.id.tv_item_title);
        TextViewPlus textViewPlus2 = (TextViewPlus) viewInflate.findViewById(R.id.tv_tips);
        textViewPlus.setText(title);
        textViewPlus2.setText(secondaryText);
        return viewInflate;
    }

    private final View gh(String tipsStr, Integer imgResId) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_item_kasa_trv_replace_batteries, (ViewGroup) null);
        kotlin.jvm.internal.j.g(viewInflate, "from(this@KasaTRVTrouble…_replace_batteries, null)");
        ((TextViewPlus) viewInflate.findViewById(R.id.tv_tips)).setText(tipsStr);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_introduce);
        if (imgResId == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageResource(imgResId.intValue());
        }
        return viewInflate;
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43513d.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43513d;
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
        return R.layout.activity_kasa_trv_trouble_shooting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.mErrorType = intent != null ? intent.getIntExtra("KEY_ERROR_TYPE", 1) : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        if (this.mErrorType != 1) {
            setToolbarTitle(R.string.trv_how_to_replace_batteries);
            String string = getString(R.string.trv_battery_e1);
            kotlin.jvm.internal.j.g(string, "getString(R.string.trv_battery_e1)");
            View viewGh = gh(string, Integer.valueOf(R.drawable.ic_trv_rotate_open));
            String string2 = getString(R.string.trv_battery_e2_new);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.trv_battery_e2_new)");
            View viewGh2 = gh(string2, Integer.valueOf(R.drawable.ic_trv_replace_batteries));
            String string3 = getString(R.string.trv_battery_e3);
            kotlin.jvm.internal.j.g(string3, "getString(R.string.trv_battery_e3)");
            View viewGh3 = gh(string3, null);
            ((ActivityKasaTrvTroubleShootingBinding) getMBinding()).f27935a.addView(viewGh);
            ((ActivityKasaTrvTroubleShootingBinding) getMBinding()).f27935a.addView(viewGh2);
            ((ActivityKasaTrvTroubleShootingBinding) getMBinding()).f27935a.addView(viewGh3);
            return;
        }
        setToolbarTitle(R.string.share_device_troubleshooting);
        String string4 = getString(R.string.trv_trouble_shooting_e1_title);
        kotlin.jvm.internal.j.g(string4, "getString(R.string.trv_trouble_shooting_e1_title)");
        View viewFh = fh(string4, getString(R.string.trv_trouble_shooting_e1_1_tips) + '\n' + getString(R.string.trv_trouble_shooting_e1_2_tips) + '\n' + getString(R.string.trv_trouble_shooting_e1_3_tips));
        String string5 = getString(R.string.trv_trouble_shooting_e2_title);
        kotlin.jvm.internal.j.g(string5, "getString(R.string.trv_trouble_shooting_e2_title)");
        View viewFh2 = fh(string5, getString(R.string.trv_trouble_shooting_e2_1_tips) + '\n' + getString(R.string.trv_trouble_shooting_e2_2_tips) + '\n' + getString(R.string.trv_trouble_shooting_e2_3_tips) + '\n' + getString(R.string.trv_trouble_shooting_e2_4_tips));
        String string6 = getString(R.string.ke100_device_display_off);
        kotlin.jvm.internal.j.g(string6, "getString(R.string.ke100_device_display_off)");
        String string7 = getString(R.string.ke100_rotate_to_active_display);
        kotlin.jvm.internal.j.g(string7, "getString(R.string.ke100_rotate_to_active_display)");
        View viewFh3 = fh(string6, string7);
        ((ActivityKasaTrvTroubleShootingBinding) getMBinding()).f27935a.addView(viewFh);
        ((ActivityKasaTrvTroubleShootingBinding) getMBinding()).f27935a.addView(viewFh2);
        ((ActivityKasaTrvTroubleShootingBinding) getMBinding()).f27935a.addView(viewFh3);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
    }
}
