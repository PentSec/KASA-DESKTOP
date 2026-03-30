package com.tplink.iot.kasame.geofencing.dialog;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.ActivityEnhancedLocationBinding;
import com.tplink.iot.kasame.geofencing.GeofencingLocationAllowActivity;
import com.tplink.iot.kasame.geofencing.dialog.AccuracyBottomPickerDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: EnhancedLocationActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b4\u00105J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0012\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0018\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u001a\u0010\u001e\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u000fH\u0016J\"\u0010#\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010/\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010)R\u0016\u00103\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010)¨\u00066"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/dialog/EnhancedLocationActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/kasame/geofencing/dialog/AccuracyBottomPickerDialog$b;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Lpf0/j;", "gh", "jh", "kh", "lh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Landroid/view/View;", "v", "onClick", "isAccuracy", "", "value", "Q4", "Landroid/widget/CompoundButton;", "buttonView", "isChecked", "onCheckedChanged", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplink/iot/databinding/ActivityEnhancedLocationBinding;", "a", "Lcom/tplink/iot/databinding/ActivityEnhancedLocationBinding;", "mBinding", "b", "I", "accuracy", "c", "frequency", "d", "Z", "preEnableStatus", "e", "preAccuracy", "f", "preFrequency", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnhancedLocationActivity extends BaseActivity implements View.OnClickListener, AccuracyBottomPickerDialog.b, CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityEnhancedLocationBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean preEnableStatus;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f46058g = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int accuracy = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int frequency = 60;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int preAccuracy = 100;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int preFrequency = 60;

    private final void gh() {
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(this);
        TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        kotlin.jvm.internal.j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
        builder.setMessage(R.string.disable_enhanced_location_message).l(R.string.smart_action_disable, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.kasame.geofencing.dialog.b
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                EnhancedLocationActivity.hh(this.f46082a, view);
            }
        }).j(R.string.common_cancel, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.kasame.geofencing.dialog.c
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                EnhancedLocationActivity.ih(this.f46083a, view);
            }
        }).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(EnhancedLocationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding = this$0.mBinding;
        if (activityEnhancedLocationBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnhancedLocationBinding = null;
        }
        activityEnhancedLocationBinding.f26742e.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(EnhancedLocationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding = this$0.mBinding;
        if (activityEnhancedLocationBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnhancedLocationBinding = null;
        }
        activityEnhancedLocationBinding.f26738a.setChecked(true);
    }

    private final void jh() {
        kh();
        w10.c.C0(true);
        w10.c.B0(this.accuracy);
        w10.c.A0(this.frequency);
        finish();
    }

    private final void kh() {
        Intent intent = new Intent(this, (Class<?>) GeofencingService.class);
        intent.setAction("START_FOREGROUND_ACTION");
        intent.putExtra("LOCATION_REQUEST_PRIORITY", this.accuracy);
        intent.putExtra("LOCATION_REQUEST_FREQUENCY", this.frequency);
        if (Build.VERSION.SDK_INT >= 26) {
            startForegroundService(intent);
        } else {
            startService(intent);
        }
    }

    private final void lh() {
        Intent intent = new Intent(this, (Class<?>) GeofencingService.class);
        intent.setAction("STOP_FOREGROUND_ACTION");
        startService(intent);
    }

    @Override // com.tplink.iot.kasame.geofencing.dialog.AccuracyBottomPickerDialog.b
    public void Q4(boolean z11, int i11) {
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding = null;
        if (z11) {
            this.accuracy = i11;
            w10.c.B0(i11);
            ActivityEnhancedLocationBinding activityEnhancedLocationBinding2 = this.mBinding;
            if (activityEnhancedLocationBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityEnhancedLocationBinding = activityEnhancedLocationBinding2;
            }
            activityEnhancedLocationBinding.f26745i.setText(AccuracyBottomPickerDialog.INSTANCE.c(this, this.accuracy));
            return;
        }
        this.frequency = i11;
        w10.c.A0(i11);
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding3 = this.mBinding;
        if (activityEnhancedLocationBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityEnhancedLocationBinding = activityEnhancedLocationBinding3;
        }
        activityEnhancedLocationBinding.f26746k.setText(AccuracyBottomPickerDialog.INSTANCE.e(this.frequency));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 18 && i12 == -1) {
            jh();
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
        if (!z11) {
            gh();
            return;
        }
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding = this.mBinding;
        if (activityEnhancedLocationBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnhancedLocationBinding = null;
        }
        activityEnhancedLocationBinding.f26742e.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_accuracy) {
            AccuracyBottomPickerDialog.Companion companion = AccuracyBottomPickerDialog.INSTANCE;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            companion.g(supportFragmentManager, true, this.accuracy, this);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_frequency) {
            AccuracyBottomPickerDialog.Companion companion2 = AccuracyBottomPickerDialog.INSTANCE;
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager2, "supportFragmentManager");
            companion2.g(supportFragmentManager2, false, this.frequency, this);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_enhanced_location);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…tivity_enhanced_location)");
        this.mBinding = (ActivityEnhancedLocationBinding) contentView;
        setToolbarTitle(getString(R.string.geofencing_enhanced_location));
        Boolean boolR = w10.c.r();
        kotlin.jvm.internal.j.g(boolR, "getEnhancedLocationStatus()");
        this.preEnableStatus = boolR.booleanValue();
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding = this.mBinding;
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding2 = null;
        if (activityEnhancedLocationBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnhancedLocationBinding = null;
        }
        activityEnhancedLocationBinding.f26738a.setChecked(this.preEnableStatus);
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding3 = this.mBinding;
        if (activityEnhancedLocationBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnhancedLocationBinding3 = null;
        }
        LinearLayout linearLayout = activityEnhancedLocationBinding3.f26742e;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.layoutLocationSetting");
        linearLayout.setVisibility(this.preEnableStatus ? 0 : 8);
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding4 = this.mBinding;
        if (activityEnhancedLocationBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnhancedLocationBinding4 = null;
        }
        activityEnhancedLocationBinding4.f26738a.setOnCheckedChangeListener(this);
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding5 = this.mBinding;
        if (activityEnhancedLocationBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnhancedLocationBinding5 = null;
        }
        activityEnhancedLocationBinding5.f26739b.setOnClickListener(this);
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding6 = this.mBinding;
        if (activityEnhancedLocationBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnhancedLocationBinding6 = null;
        }
        activityEnhancedLocationBinding6.f26741d.setOnClickListener(this);
        int iQ = w10.c.q();
        this.preAccuracy = iQ;
        if (iQ == 0) {
            iQ = 100;
        }
        this.accuracy = iQ;
        int iP = w10.c.p();
        this.preFrequency = iP;
        if (iP == 0) {
            iP = 60;
        }
        this.frequency = iP;
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding7 = this.mBinding;
        if (activityEnhancedLocationBinding7 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnhancedLocationBinding7 = null;
        }
        TextView textView = activityEnhancedLocationBinding7.f26745i;
        AccuracyBottomPickerDialog.Companion companion = AccuracyBottomPickerDialog.INSTANCE;
        textView.setText(companion.c(this, this.accuracy));
        ActivityEnhancedLocationBinding activityEnhancedLocationBinding8 = this.mBinding;
        if (activityEnhancedLocationBinding8 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityEnhancedLocationBinding2 = activityEnhancedLocationBinding8;
        }
        activityEnhancedLocationBinding2.f26746k.setText(companion.e(this.frequency));
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_done, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.action_done) {
            ActivityEnhancedLocationBinding activityEnhancedLocationBinding = this.mBinding;
            if (activityEnhancedLocationBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityEnhancedLocationBinding = null;
            }
            if (!activityEnhancedLocationBinding.f26738a.isChecked()) {
                if (this.preEnableStatus) {
                    w10.c.C0(false);
                    lh();
                }
                finish();
            } else if (!z70.b.f() || com.tplink.iot.view.smart.actionsetup.conditionterminal.f.b(this)) {
                jh();
            } else {
                GeofencingLocationAllowActivity.INSTANCE.a(this);
            }
        }
        return super.onOptionsItemSelected(item);
    }
}
