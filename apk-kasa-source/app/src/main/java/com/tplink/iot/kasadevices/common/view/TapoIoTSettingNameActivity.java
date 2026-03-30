package com.tplink.iot.kasadevices.common.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.ui.ClearableEditTextPlus;
import com.tplink.iot.viewmodel.iotcommon.IoTSettingNameViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TapoIoTSettingNameActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016J*\u0010\u0016\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J*\u0010\u0018\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0019H\u0016R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u0016\u0010'\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/TapoIoTSettingNameActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/text/TextWatcher;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "eh", "fh", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "gh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "", "s", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "", "a", "Ljava/lang/String;", "deviceIdMd5", "Lcom/tplink/iot/viewmodel/iotcommon/IoTSettingNameViewModel;", "b", "Lcom/tplink/iot/viewmodel/iotcommon/IoTSettingNameViewModel;", "mViewModel", "c", "oldName", "d", "Ljava/lang/CharSequence;", "charSequence", "Lcom/tplink/hellotp/ui/ClearableEditTextPlus;", "e", "Lcom/tplink/hellotp/ui/ClearableEditTextPlus;", "nameEditText", "Landroid/widget/TextView;", "f", "Landroid/widget/TextView;", "mSaveActionTv", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoIoTSettingNameActivity extends BaseActivity implements TextWatcher, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMd5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private IoTSettingNameViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String oldName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private CharSequence charSequence;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ClearableEditTextPlus nameEditText;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TextView mSaveActionTv;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f42431g = new LinkedHashMap();

    private final void eh() {
        View viewFindViewById = findViewById(R.id.text_nav_action);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.text_nav_action)");
        TextView textView = (TextView) viewFindViewById;
        this.mSaveActionTv = textView;
        IoTSettingNameViewModel ioTSettingNameViewModel = null;
        String str = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("mSaveActionTv");
            textView = null;
        }
        textView.setOnClickListener(this);
        View viewFindViewById2 = findViewById(R.id.text_device_name);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.text_device_name)");
        ClearableEditTextPlus clearableEditTextPlus = (ClearableEditTextPlus) viewFindViewById2;
        this.nameEditText = clearableEditTextPlus;
        if (clearableEditTextPlus == null) {
            kotlin.jvm.internal.j.y("nameEditText");
            clearableEditTextPlus = null;
        }
        clearableEditTextPlus.addTextChangedListener(this);
        IoTSettingNameViewModel ioTSettingNameViewModel2 = this.mViewModel;
        if (ioTSettingNameViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            ioTSettingNameViewModel2 = null;
        }
        String strW = ioTSettingNameViewModel2.w();
        kotlin.jvm.internal.j.g(strW, "mViewModel.oldName");
        this.oldName = strW;
        if (strW == null) {
            kotlin.jvm.internal.j.y("oldName");
            strW = null;
        }
        if (TextUtils.isEmpty(strW)) {
            IoTSettingNameViewModel ioTSettingNameViewModel3 = this.mViewModel;
            if (ioTSettingNameViewModel3 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
                ioTSettingNameViewModel3 = null;
            }
            String strQ = ioTSettingNameViewModel3.q(this);
            ClearableEditTextPlus clearableEditTextPlus2 = this.nameEditText;
            if (clearableEditTextPlus2 == null) {
                kotlin.jvm.internal.j.y("nameEditText");
                clearableEditTextPlus2 = null;
            }
            IoTSettingNameViewModel ioTSettingNameViewModel4 = this.mViewModel;
            if (ioTSettingNameViewModel4 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
            } else {
                ioTSettingNameViewModel = ioTSettingNameViewModel4;
            }
            ss.a.a(clearableEditTextPlus2, strQ, ioTSettingNameViewModel.v());
            gh(true);
            return;
        }
        ClearableEditTextPlus clearableEditTextPlus3 = this.nameEditText;
        if (clearableEditTextPlus3 == null) {
            kotlin.jvm.internal.j.y("nameEditText");
            clearableEditTextPlus3 = null;
        }
        String str2 = this.oldName;
        if (str2 == null) {
            kotlin.jvm.internal.j.y("oldName");
            str2 = null;
        }
        clearableEditTextPlus3.setText(str2);
        ClearableEditTextPlus clearableEditTextPlus4 = this.nameEditText;
        if (clearableEditTextPlus4 == null) {
            kotlin.jvm.internal.j.y("nameEditText");
            clearableEditTextPlus4 = null;
        }
        String str3 = this.oldName;
        if (str3 == null) {
            kotlin.jvm.internal.j.y("oldName");
        } else {
            str = str3;
        }
        clearableEditTextPlus4.setSelection(str.length());
        gh(false);
    }

    private final void fh() {
        ClearableEditTextPlus clearableEditTextPlus = this.nameEditText;
        IoTSettingNameViewModel ioTSettingNameViewModel = null;
        if (clearableEditTextPlus == null) {
            kotlin.jvm.internal.j.y("nameEditText");
            clearableEditTextPlus = null;
        }
        String strValueOf = String.valueOf(clearableEditTextPlus.getText());
        IoTSettingNameViewModel ioTSettingNameViewModel2 = this.mViewModel;
        if (ioTSettingNameViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            ioTSettingNameViewModel = ioTSettingNameViewModel2;
        }
        ioTSettingNameViewModel.A(strValueOf);
        uo.i.h(this.deviceIdMd5, strValueOf);
        finish();
    }

    private final void gh(boolean z11) {
        TextView textView = this.mSaveActionTv;
        TextView textView2 = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("mSaveActionTv");
            textView = null;
        }
        textView.setEnabled(z11);
        TextView textView3 = this.mSaveActionTv;
        if (textView3 == null) {
            kotlin.jvm.internal.j.y("mSaveActionTv");
        } else {
            textView2 = textView3;
        }
        textView2.setAlpha(z11 ? 1.0f : 0.5f);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void afterTextChanged(android.text.Editable r6) {
        /*
            r5 = this;
            java.lang.String r0 = "s"
            kotlin.jvm.internal.j.h(r6, r0)
            java.lang.CharSequence r0 = r5.charSequence
            java.lang.String r1 = "charSequence"
            r2 = 0
            if (r0 != 0) goto L10
            kotlin.jvm.internal.j.y(r1)
            r0 = r2
        L10:
            java.lang.String r0 = r0.toString()
            java.nio.charset.Charset r3 = kotlin.text.d.UTF_8
            byte[] r0 = r0.getBytes(r3)
            java.lang.String r3 = "this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.j.g(r0, r3)
            int r0 = r0.length
            com.tplink.iot.viewmodel.iotcommon.IoTSettingNameViewModel r3 = r5.mViewModel
            if (r3 != 0) goto L2a
            java.lang.String r3 = "mViewModel"
            kotlin.jvm.internal.j.y(r3)
            r3 = r2
        L2a:
            int r3 = r3.v()
            r4 = 1
            if (r0 <= r3) goto L69
            java.lang.CharSequence r0 = r5.charSequence
            if (r0 != 0) goto L39
            kotlin.jvm.internal.j.y(r1)
            r0 = r2
        L39:
            int r0 = r0.length()
            int r0 = r0 - r4
            java.lang.CharSequence r3 = r5.charSequence
            if (r3 != 0) goto L46
            kotlin.jvm.internal.j.y(r1)
            r3 = r2
        L46:
            int r1 = r3.length()
            r6.delete(r0, r1)
            com.tplink.hellotp.ui.ClearableEditTextPlus r0 = r5.nameEditText
            java.lang.String r1 = "nameEditText"
            if (r0 != 0) goto L57
            kotlin.jvm.internal.j.y(r1)
            r0 = r2
        L57:
            r0.setText(r6)
            com.tplink.hellotp.ui.ClearableEditTextPlus r0 = r5.nameEditText
            if (r0 != 0) goto L62
            kotlin.jvm.internal.j.y(r1)
            r0 = r2
        L62:
            int r1 = r6.length()
            r0.setSelection(r1)
        L69:
            java.lang.String r0 = r6.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 == 0) goto L76
        L74:
            r4 = r1
            goto L9a
        L76:
            java.lang.String r0 = r5.oldName
            java.lang.String r3 = "oldName"
            if (r0 != 0) goto L80
            kotlin.jvm.internal.j.y(r3)
            r0 = r2
        L80:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L87
            goto L9a
        L87:
            java.lang.String r0 = r5.oldName
            if (r0 != 0) goto L8f
            kotlin.jvm.internal.j.y(r3)
            goto L90
        L8f:
            r2 = r0
        L90:
            java.lang.String r6 = r6.toString()
            boolean r6 = kotlin.jvm.internal.j.c(r2, r6)
            if (r6 != 0) goto L74
        L9a:
            r5.gh(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.common.view.TapoIoTSettingNameActivity.afterTextChanged(android.text.Editable):void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        if (v11.getId() == R.id.text_nav_action) {
            fh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tapo_iot_setting_name);
        StatusBarUtils.m(this, R.color.grey_97);
        this.deviceIdMd5 = getIntent().getStringExtra("device_id_md5");
        this.mViewModel = (IoTSettingNameViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, this.deviceIdMd5)).get(IoTSettingNameViewModel.class);
        eh();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        if (charSequence != null) {
            this.charSequence = charSequence;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
