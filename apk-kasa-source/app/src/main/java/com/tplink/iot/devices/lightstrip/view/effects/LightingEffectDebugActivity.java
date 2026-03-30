package com.tplink.iot.devices.lightstrip.view.effects;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.graphics.Color;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Toast;
import androidx.databinding.Observable;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.tplink.iot.databinding.ActivityLightingEffectDebugBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.lightstrip.adapter.HorizontalPredefinedEffectsAdapter;
import com.tplink.iot.devices.lightstrip.adapter.PredefinedEffectsAdapter;
import com.tplink.iot.devices.lightstrip.view.effects.ColorPickerDialogFragment;
import com.tplink.iot.devices.lightstrip.widget.IntRangePickerDialog;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectMeta;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import gr.a;
import hr.PredefinedEffectsItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import v00.HSB;
import v00.RGB;

/* JADX INFO: compiled from: LightingEffectDebugActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 U2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00029>B\u0007¢\u0006\u0004\bS\u0010TJ\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002J%\u0010\u0013\u001a\u00020\u00072\u0014\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\u00072\u0014\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J%\u0010\u0018\u001a\u00020\u00072\u0014\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J(\u0010\u001d\u001a\u00020\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\u001bH\u0002J\u001c\u0010\u001f\u001a\u00020\u00072\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\u001bH\u0002JF\u0010%\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00112\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\"2\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070$H\u0002J\b\u0010&\u001a\u00020\u0007H\u0002J\b\u0010'\u001a\u00020\u0007H\u0002J\b\u0010(\u001a\u00020\u0007H\u0002J\b\u0010)\u001a\u00020\rH\u0002J\b\u0010*\u001a\u00020\u0011H\u0016J\b\u0010+\u001a\u00020\u0007H\u0016J\b\u0010,\u001a\u00020\u0007H\u0016J\b\u0010-\u001a\u00020\u0007H\u0016J\u0012\u00100\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010.H\u0016J\u0012\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u000101H\u0016J\u0010\u00107\u001a\u0002032\u0006\u00106\u001a\u000205H\u0016R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010@\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010:\u001a\u0004\b?\u0010<R\u001b\u0010C\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010:\u001a\u0004\bB\u0010<R\u0018\u0010F\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010:\u001a\u0004\bP\u0010Q¨\u0006V"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/LightingEffectDebugActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityLightingEffectDebugBinding;", "Landroid/view/View$OnClickListener;", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "predefinedEffects", "Lpf0/j;", "Sh", "Hh", "Lhr/e;", "effectItem", "Jh", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "data", "Ih", "", "", "sequence", "Th", "([[Ljava/lang/Integer;)V", "backgrounds", "Qh", "initStates", "Rh", "Lv00/a;", "initHSB", "Lkotlin/Function1;", "onPicked", "Kh", "onDone", "Dh", "min", "max", "Lkotlin/Pair;", "initValues", "Lkotlin/Function2;", "Nh", "Oh", "wh", "Fh", "vh", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/iot/devices/lightstrip/view/effects/d;", "a", "Lpf0/f;", "zh", "()Lcom/tplink/iot/devices/lightstrip/view/effects/d;", "mSequenceColorAdapter", "b", "xh", "mBackgroundsColorAdapter", "c", "yh", "mInitStatesColorAdapter", "d", "Lv00/a;", "mLastPickedColor", "Lcom/tplink/iot/devices/lightstrip/adapter/HorizontalPredefinedEffectsAdapter;", "e", "Lcom/tplink/iot/devices/lightstrip/adapter/HorizontalPredefinedEffectsAdapter;", "mPredefinedEffectsAdapter", "f", "Z", "mLoadDefault", "Lcom/tplink/iot/devices/lightstrip/view/effects/LightingEffectDebugViewModel;", "g", "Ah", "()Lcom/tplink/iot/devices/lightstrip/view/effects/LightingEffectDebugViewModel;", "mViewModel", "<init>", "()V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectDebugActivity extends IoTMVVMBaseActivity<ActivityLightingEffectDebugBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private HSB mLastPickedColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private HorizontalPredefinedEffectsAdapter mPredefinedEffectsAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mLoadDefault;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f40365i = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSequenceColorAdapter = kotlin.b.b(new yf0.a<com.tplink.iot.devices.lightstrip.view.effects.d>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity$mSequenceColorAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final d invoke() {
            return new d(this.this$0);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBackgroundsColorAdapter = kotlin.b.b(new yf0.a<com.tplink.iot.devices.lightstrip.view.effects.d>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity$mBackgroundsColorAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final d invoke() {
            return new d(this.this$0);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mInitStatesColorAdapter = kotlin.b.b(new yf0.a<com.tplink.iot.devices.lightstrip.view.effects.d>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity$mInitStatesColorAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final d invoke() {
            return new d(this.this$0);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<LightingEffectDebugViewModel>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LightingEffectDebugViewModel invoke() {
            LightingEffectDebugActivity lightingEffectDebugActivity = this.this$0;
            return (LightingEffectDebugViewModel) ((AndroidViewModel) new ViewModelProvider(lightingEffectDebugActivity, new IoTViewModelFactory(lightingEffectDebugActivity, lightingEffectDebugActivity.getMDeviceIdMD5())).get(LightingEffectDebugViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity$b, reason: from toString */
    /* JADX INFO: compiled from: LightingEffectDebugActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/LightingEffectDebugActivity$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", AppMeasurementSdk.ConditionalUserProperty.NAME, "Landroidx/databinding/ObservableBoolean;", "b", "Landroidx/databinding/ObservableBoolean;", "()Landroidx/databinding/ObservableBoolean;", "visible", "<init>", "(Ljava/lang/String;Landroidx/databinding/ObservableBoolean;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class EffectParamItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String name;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final ObservableBoolean visible;

        public EffectParamItem(String name, ObservableBoolean visible) {
            kotlin.jvm.internal.j.h(name, "name");
            kotlin.jvm.internal.j.h(visible, "visible");
            this.name = name;
            this.visible = visible;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ObservableBoolean getVisible() {
            return this.visible;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EffectParamItem)) {
                return false;
            }
            EffectParamItem effectParamItem = (EffectParamItem) other;
            return kotlin.jvm.internal.j.c(this.name, effectParamItem.name) && kotlin.jvm.internal.j.c(this.visible, effectParamItem.visible);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.visible.hashCode();
        }

        public String toString() {
            return "EffectParamItem(name=" + this.name + ", visible=" + this.visible + ')';
        }
    }

    /* JADX INFO: compiled from: LightingEffectDebugActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/devices/lightstrip/view/effects/LightingEffectDebugActivity$c", "Lgr/a;", "Lhr/e;", "data", "", "pos", "Lpf0/j;", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements gr.a<PredefinedEffectsItem> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HorizontalPredefinedEffectsAdapter f40368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LightingEffectDebugActivity f40369b;

        c(HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter, LightingEffectDebugActivity lightingEffectDebugActivity) {
            this.f40368a = horizontalPredefinedEffectsAdapter;
            this.f40369b = lightingEffectDebugActivity;
        }

        @Override // gr.a
        public void a() {
            a.C0507a.a(this);
        }

        @Override // gr.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(PredefinedEffectsItem data, int i11) {
            kotlin.jvm.internal.j.h(data, "data");
            this.f40368a.R(i11);
            this.f40369b.Jh(data);
        }
    }

    /* JADX INFO: compiled from: LightingEffectDebugActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    static final class d implements IntRangePickerDialog.b, kotlin.jvm.internal.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ yf0.p f40370a;

        d(yf0.p function) {
            kotlin.jvm.internal.j.h(function, "function");
            this.f40370a = function;
        }

        @Override // kotlin.jvm.internal.g
        public final pf0.c<?> a() {
            return this.f40370a;
        }

        @Override // com.tplink.iot.devices.lightstrip.widget.IntRangePickerDialog.b
        public final /* synthetic */ void b(int i11, int i12) {
            this.f40370a.mo6invoke(Integer.valueOf(i11), Integer.valueOf(i12));
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof IntRangePickerDialog.b) && (obj instanceof kotlin.jvm.internal.g)) {
                return kotlin.jvm.internal.j.c(a(), ((kotlin.jvm.internal.g) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LightingEffectDebugViewModel Ah() {
        return (LightingEffectDebugViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(EffectParamItem item, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(item, "$item");
        item.getVisible().set(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(LightingEffectDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ChipGroup chipGroup = this$0.getMBinding().f28091g;
        kotlin.jvm.internal.j.g(chipGroup, "mBinding.chipGroupParams");
        ChipGroup chipGroup2 = this$0.getMBinding().f28091g;
        kotlin.jvm.internal.j.g(chipGroup2, "mBinding.chipGroupParams");
        chipGroup.setVisibility((chipGroup2.getVisibility() == 0) ^ true ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dh(final yf0.l<? super HSB, pf0.j> lVar) {
        final EditText editText = new EditText(this);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.setMargins(32, 32, 32, 32);
        editText.setLayoutParams(marginLayoutParams);
        new MaterialAlertDialogBuilder(this, 2132017990).setTitle((CharSequence) "输入颜色。RGB格式：#FFFFFF").setView((View) editText).setNegativeButton((CharSequence) "取消", (DialogInterface.OnClickListener) null).setPositiveButton((CharSequence) "确定", new DialogInterface.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.effects.p0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                LightingEffectDebugActivity.Eh(editText, lVar, this, dialogInterface, i11);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(EditText editText, yf0.l onDone, LightingEffectDebugActivity this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(editText, "$editText");
        kotlin.jvm.internal.j.h(onDone, "$onDone");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        try {
            onDone.invoke(RGB.INSTANCE.a(Color.parseColor(editText.getText().toString())).c());
        } catch (Exception unused) {
            Toast.makeText(this$0, "输入错误", 0).show();
        }
    }

    private final void Fh() {
        final EditText editText = new EditText(this);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.setMargins(32, 32, 32, 32);
        editText.setLayoutParams(marginLayoutParams);
        editText.setPadding(36, editText.getPaddingTop(), 36, editText.getPaddingBottom());
        new MaterialAlertDialogBuilder(this, 2132017990).setTitle((CharSequence) "输入光效参数（JSON格式）。").setView((View) editText).setNegativeButton((CharSequence) "取消", (DialogInterface.OnClickListener) null).setPositiveButton((CharSequence) "确定", new DialogInterface.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.effects.i0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                LightingEffectDebugActivity.Gh(editText, this, dialogInterface, i11);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(EditText editText, LightingEffectDebugActivity this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(editText, "$editText");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        try {
            Object objB = xc0.b.b(editText.getText().toString(), LightingEffectData.class);
            kotlin.jvm.internal.j.g(objB, "fromJson(editText.text.t…ngEffectData::class.java)");
            this$0.Ih((LightingEffectData) objB);
            HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter = this$0.mPredefinedEffectsAdapter;
            if (horizontalPredefinedEffectsAdapter != null) {
                horizontalPredefinedEffectsAdapter.C();
            }
        } catch (Exception unused) {
            Toast.makeText(this$0, "参数错误", 0).show();
        }
    }

    private final void Hh() {
        PredefinedEffectsItem predefinedEffectsItemO;
        if (this.mLoadDefault) {
            return;
        }
        HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter = this.mPredefinedEffectsAdapter;
        if (horizontalPredefinedEffectsAdapter != null) {
            horizontalPredefinedEffectsAdapter.R(0);
        }
        HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter2 = this.mPredefinedEffectsAdapter;
        if (horizontalPredefinedEffectsAdapter2 == null || (predefinedEffectsItemO = horizontalPredefinedEffectsAdapter2.o(0)) == null) {
            return;
        }
        this.mLoadDefault = true;
        Jh(predefinedEffectsItemO);
    }

    private final void Ih(LightingEffectData lightingEffectData) {
        Th(lightingEffectData.sequence);
        Qh(lightingEffectData.backgrounds);
        Rh(lightingEffectData.init_states);
        Ah().r0(lightingEffectData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Jh(PredefinedEffectsItem predefinedEffectsItem) {
        String title = predefinedEffectsItem.getTitle();
        if (kotlin.jvm.internal.j.c(title, "Sunrise") ? true : kotlin.jvm.internal.j.c(title, "Sunset")) {
            LightingEffectData presetLightingEffectData = predefinedEffectsItem.getPresetLightingEffectData();
            if (presetLightingEffectData != null) {
                Ih(presetLightingEffectData);
                return;
            }
            return;
        }
        PredefinedEffect predefinedEffect = predefinedEffectsItem.getPredefinedEffect();
        if (predefinedEffect != null) {
            Ih(cr.d.G(predefinedEffect));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Kh(HSB hsb, final yf0.l<? super HSB, pf0.j> lVar) {
        final ColorPickerDialogFragment colorPickerDialogFragment = new ColorPickerDialogFragment();
        if (hsb == null && (hsb = this.mLastPickedColor) == null) {
            hsb = new HSB(0, 0, 100);
        }
        colorPickerDialogFragment.qd(hsb.g(), hsb.getHue(), hsb.getSaturation());
        colorPickerDialogFragment.jd(hsb.getBrightness());
        colorPickerDialogFragment.rd(new ColorPickerDialogFragment.b() { // from class: com.tplink.iot.devices.lightstrip.view.effects.o0
            @Override // com.tplink.iot.devices.lightstrip.view.effects.ColorPickerDialogFragment.b
            public final void jd(int i11, int i12, int i13) {
                LightingEffectDebugActivity.Mh(colorPickerDialogFragment, this, lVar, i11, i12, i13);
            }
        });
        colorPickerDialogFragment.kd(true);
        colorPickerDialogFragment.show(getSupportFragmentManager(), (String) null);
    }

    static /* synthetic */ void Lh(LightingEffectDebugActivity lightingEffectDebugActivity, HSB hsb, yf0.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hsb = null;
        }
        lightingEffectDebugActivity.Kh(hsb, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(ColorPickerDialogFragment this_run, LightingEffectDebugActivity this$0, yf0.l onPicked, int i11, int i12, int i13) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(onPicked, "$onPicked");
        HSB hsb = new HSB(i12, i13, this_run.Wc());
        this$0.mLastPickedColor = hsb;
        onPicked.invoke(hsb);
    }

    private final void Nh(int i11, int i12, Pair<Integer, Integer> pair, yf0.p<? super Integer, ? super Integer, pf0.j> pVar) {
        IntRangePickerDialog intRangePickerDialogA = IntRangePickerDialog.INSTANCE.a(i11, i12, pair);
        intRangePickerDialogA.rd(new d(pVar));
        intRangePickerDialogA.show(getSupportFragmentManager(), (String) null);
    }

    private final void Oh() {
        new MaterialAlertDialogBuilder(this, 2132017990).setTitle((CharSequence) "光效参数").setMessage((CharSequence) xc0.b.k(vh())).setNegativeButton((CharSequence) "取消", (DialogInterface.OnClickListener) null).setPositiveButton((CharSequence) "复制", new DialogInterface.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.effects.j0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                LightingEffectDebugActivity.Ph(this.f40432a, dialogInterface, i11);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(LightingEffectDebugActivity this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.wh();
    }

    private final void Qh(Integer[][] backgrounds) {
        Collection collectionI;
        if (backgrounds != null) {
            collectionI = new ArrayList();
            for (Integer[] numArr : backgrounds) {
                HSB hsb = numArr.length == 3 ? new HSB(numArr[0].intValue(), numArr[1].intValue(), numArr[2].intValue()) : null;
                if (hsb != null) {
                    collectionI.add(hsb);
                }
            }
        } else {
            collectionI = kotlin.collections.r.i();
        }
        xh().y(collectionI);
    }

    private final void Rh(Integer[][] initStates) {
        Collection collectionI;
        if (initStates != null) {
            collectionI = new ArrayList();
            for (Integer[] numArr : initStates) {
                HSB hsb = numArr.length == 3 ? new HSB(numArr[0].intValue(), numArr[1].intValue(), numArr[2].intValue()) : null;
                if (hsb != null) {
                    collectionI.add(hsb);
                }
            }
        } else {
            collectionI = kotlin.collections.r.i();
        }
        yh().y(collectionI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Sh(List<? extends PredefinedEffect> list) {
        PredefinedEffectsItem predefinedEffectsItemB;
        ArrayList arrayList = new ArrayList();
        PredefinedEffectsItem predefinedEffectsItem = new PredefinedEffectsItem("Sunrise", R.mipmap.ls_effect_valentines, null, 4, null);
        predefinedEffectsItem.m(h0.SunriseLightingEffectData);
        PredefinedEffectsItem predefinedEffectsItem2 = new PredefinedEffectsItem("Sunset", R.mipmap.ls_effect_valentines, null, 4, null);
        predefinedEffectsItem2.m(h0.SunsetLightingEffectData);
        arrayList.add(predefinedEffectsItem);
        arrayList.add(predefinedEffectsItem2);
        for (PredefinedEffect predefinedEffect : list) {
            LightingEffectMeta meta = predefinedEffect.getMeta();
            String alias = meta != null ? meta.getAlias() : null;
            if (alias != null && (predefinedEffectsItemB = PredefinedEffectsAdapter.INSTANCE.b(alias)) != null) {
                predefinedEffectsItemB.l(predefinedEffect);
                arrayList.add(predefinedEffectsItemB);
            }
        }
        HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter = this.mPredefinedEffectsAdapter;
        if (horizontalPredefinedEffectsAdapter != null) {
            horizontalPredefinedEffectsAdapter.V(arrayList);
        }
        Hh();
    }

    private final void Th(Integer[][] sequence) {
        Collection collectionI;
        if (sequence != null) {
            collectionI = new ArrayList();
            for (Integer[] numArr : sequence) {
                HSB hsb = numArr.length == 3 ? new HSB(numArr[0].intValue(), numArr[1].intValue(), numArr[2].intValue()) : null;
                if (hsb != null) {
                    collectionI.add(hsb);
                }
            }
        } else {
            collectionI = kotlin.collections.r.i();
        }
        zh().y(collectionI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$22(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$23(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final LightingEffectData vh() {
        Ah().q0(zh().K());
        Ah().o0(xh().K());
        Ah().p0(yh().K());
        return Ah().A();
    }

    private final void wh() {
        String strK = xc0.b.k(vh());
        Object systemService = getSystemService("clipboard");
        kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("光效参数", strK));
        Toast.makeText(this, "复制成功", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.tplink.iot.devices.lightstrip.view.effects.d xh() {
        return (com.tplink.iot.devices.lightstrip.view.effects.d) this.mBackgroundsColorAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.tplink.iot.devices.lightstrip.view.effects.d yh() {
        return (com.tplink.iot.devices.lightstrip.view.effects.d) this.mInitStatesColorAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.tplink.iot.devices.lightstrip.view.effects.d zh() {
        return (com.tplink.iot.devices.lightstrip.view.effects.d) this.mSequenceColorAdapter.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40365i.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40365i;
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
        return R.layout.activity_lighting_effect_debug;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle("调试光效参数");
        zh().P(new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.1
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                final LightingEffectDebugActivity lightingEffectDebugActivity = LightingEffectDebugActivity.this;
                LightingEffectDebugActivity.Lh(lightingEffectDebugActivity, null, new yf0.l<HSB, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.1.1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(HSB hsb) {
                        invoke2(hsb);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(HSB it) {
                        kotlin.jvm.internal.j.h(it, "it");
                        lightingEffectDebugActivity.zh().D(it);
                    }
                }, 1, null);
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.2
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                final LightingEffectDebugActivity lightingEffectDebugActivity = LightingEffectDebugActivity.this;
                lightingEffectDebugActivity.Dh(new yf0.l<HSB, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.2.1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(HSB hsb) {
                        invoke2(hsb);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(HSB it) {
                        kotlin.jvm.internal.j.h(it, "it");
                        lightingEffectDebugActivity.zh().D(it);
                    }
                });
            }
        }, new yf0.p<Integer, HSB, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.3
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(Integer num, HSB hsb) {
                invoke(num.intValue(), hsb);
                return pf0.j.f86523a;
            }

            public final void invoke(final int i11, HSB hsb) {
                kotlin.jvm.internal.j.h(hsb, "hsb");
                final LightingEffectDebugActivity lightingEffectDebugActivity = LightingEffectDebugActivity.this;
                lightingEffectDebugActivity.Kh(hsb, new yf0.l<HSB, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.3.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(HSB hsb2) {
                        invoke2(hsb2);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(HSB it) {
                        kotlin.jvm.internal.j.h(it, "it");
                        lightingEffectDebugActivity.zh().Q(i11, it);
                    }
                });
            }
        });
        getMBinding().f28095p.setAdapter(zh());
        xh().P(new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.5
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                final LightingEffectDebugActivity lightingEffectDebugActivity = LightingEffectDebugActivity.this;
                LightingEffectDebugActivity.Lh(lightingEffectDebugActivity, null, new yf0.l<HSB, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.5.1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(HSB hsb) {
                        invoke2(hsb);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(HSB it) {
                        kotlin.jvm.internal.j.h(it, "it");
                        lightingEffectDebugActivity.xh().D(it);
                    }
                }, 1, null);
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.6
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                final LightingEffectDebugActivity lightingEffectDebugActivity = LightingEffectDebugActivity.this;
                lightingEffectDebugActivity.Dh(new yf0.l<HSB, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.6.1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(HSB hsb) {
                        invoke2(hsb);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(HSB it) {
                        kotlin.jvm.internal.j.h(it, "it");
                        lightingEffectDebugActivity.xh().D(it);
                    }
                });
            }
        }, new yf0.p<Integer, HSB, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.7
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(Integer num, HSB hsb) {
                invoke(num.intValue(), hsb);
                return pf0.j.f86523a;
            }

            public final void invoke(final int i11, HSB hsb) {
                kotlin.jvm.internal.j.h(hsb, "hsb");
                final LightingEffectDebugActivity lightingEffectDebugActivity = LightingEffectDebugActivity.this;
                lightingEffectDebugActivity.Kh(hsb, new yf0.l<HSB, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.7.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(HSB hsb2) {
                        invoke2(hsb2);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(HSB it) {
                        kotlin.jvm.internal.j.h(it, "it");
                        lightingEffectDebugActivity.xh().Q(i11, it);
                    }
                });
            }
        });
        getMBinding().f28092i.setAdapter(xh());
        yh().P(new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.8
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                final LightingEffectDebugActivity lightingEffectDebugActivity = LightingEffectDebugActivity.this;
                LightingEffectDebugActivity.Lh(lightingEffectDebugActivity, null, new yf0.l<HSB, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.8.1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(HSB hsb) {
                        invoke2(hsb);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(HSB it) {
                        kotlin.jvm.internal.j.h(it, "it");
                        lightingEffectDebugActivity.yh().D(it);
                    }
                }, 1, null);
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.9
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                final LightingEffectDebugActivity lightingEffectDebugActivity = LightingEffectDebugActivity.this;
                lightingEffectDebugActivity.Dh(new yf0.l<HSB, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.9.1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(HSB hsb) {
                        invoke2(hsb);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(HSB it) {
                        kotlin.jvm.internal.j.h(it, "it");
                        lightingEffectDebugActivity.yh().D(it);
                    }
                });
            }
        }, new yf0.p<Integer, HSB, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.10
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(Integer num, HSB hsb) {
                invoke(num.intValue(), hsb);
                return pf0.j.f86523a;
            }

            public final void invoke(final int i11, HSB hsb) {
                kotlin.jvm.internal.j.h(hsb, "hsb");
                final LightingEffectDebugActivity lightingEffectDebugActivity = LightingEffectDebugActivity.this;
                lightingEffectDebugActivity.Kh(hsb, new yf0.l<HSB, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.initView.10.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(HSB hsb2) {
                        invoke2(hsb2);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(HSB it) {
                        kotlin.jvm.internal.j.h(it, "it");
                        lightingEffectDebugActivity.yh().Q(i11, it);
                    }
                });
            }
        });
        getMBinding().f28093k.setAdapter(yh());
        HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter = new HorizontalPredefinedEffectsAdapter(this, kotlin.collections.r.i(), 0, 4, null);
        horizontalPredefinedEffectsAdapter.U(new c(horizontalPredefinedEffectsAdapter, this));
        this.mPredefinedEffectsAdapter = horizontalPredefinedEffectsAdapter;
        RecyclerView initView$lambda$2 = getMBinding().f28094o;
        initView$lambda$2.setAdapter(this.mPredefinedEffectsAdapter);
        kotlin.jvm.internal.j.g(initView$lambda$2, "initView$lambda$2");
        com.tplink.iot.Utils.extension.z.m(initView$lambda$2);
        for (final EffectParamItem effectParamItem : kotlin.collections.r.l(new EffectParamItem("Effect Type", Ah().getEffectTypeVisible()), new EffectParamItem("Repeat Times", Ah().getRepeatTimesVisible()), new EffectParamItem("Direction", Ah().getDirectionVisible()), new EffectParamItem("Transition", Ah().getTransitionVisible()), new EffectParamItem("Duration", Ah().getDurationVisible()), new EffectParamItem("Sequence colos", Ah().getSequenceColorsVisible()), new EffectParamItem("Expansion strategy", Ah().getExpansionStrategyVisible()), new EffectParamItem("Spread number", Ah().getSpreadNumberVisible()), new EffectParamItem("Transition range", Ah().getTransitionRangeVisible()), new EffectParamItem("Fade off", Ah().getFadeOffVisible()), new EffectParamItem("Backgrounds", Ah().getBackgroundsColorsVisible()), new EffectParamItem("Random seed", Ah().getRandomSeedVisible()), new EffectParamItem("Hue range", Ah().getHueRangeVisible()), new EffectParamItem("Saturation range", Ah().getSaturationRangeVisible()), new EffectParamItem("Brightness range", Ah().getBrightnessRangeVisible()), new EffectParamItem("Init states", Ah().getInitStatesColorsVisible()))) {
            View viewInflate = getLayoutInflater().inflate(R.layout.chip_filter, (ViewGroup) getMBinding().f28091g, false);
            kotlin.jvm.internal.j.f(viewInflate, "null cannot be cast to non-null type com.google.android.material.chip.Chip");
            final Chip chip = (Chip) viewInflate;
            chip.setText(effectParamItem.getName());
            chip.setChecked(true);
            chip.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.devices.lightstrip.view.effects.m0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    LightingEffectDebugActivity.Bh(effectParamItem, compoundButton, z11);
                }
            });
            effectParamItem.getVisible().addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity$initView$13$chip$1$2
                @Override // androidx.databinding.Observable.OnPropertyChangedCallback
                public void onPropertyChanged(Observable observable, int i11) {
                    ObservableBoolean observableBoolean = observable instanceof ObservableBoolean ? (ObservableBoolean) observable : null;
                    if (observableBoolean != null) {
                        chip.setChecked(observableBoolean.get());
                    }
                }
            });
            getMBinding().f28091g.addView(chip);
        }
        getMBinding().H.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.effects.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LightingEffectDebugActivity.Ch(this.f40440a, view);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_remove_seq_color) {
            zh().O();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_remove_bg_color) {
            xh().O();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_remove_init_states_color) {
            yh().O();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_hue_range) {
            Nh(0, 360, pf0.h.a(Integer.valueOf(Ah().getHueRangeStart().get()), Integer.valueOf(Ah().getHueRangeEnd().get())), new yf0.p<Integer, Integer, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.onClick.1
                {
                    super(2);
                }

                @Override // yf0.p
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ pf0.j mo6invoke(Integer num, Integer num2) {
                    invoke(num.intValue(), num2.intValue());
                    return pf0.j.f86523a;
                }

                public final void invoke(int i11, int i12) {
                    LightingEffectDebugActivity.this.Ah().getHueRangeStart().set(i11);
                    LightingEffectDebugActivity.this.Ah().getHueRangeEnd().set(i12);
                }
            });
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_saturation_range) {
            Nh(0, 100, pf0.h.a(Integer.valueOf(Ah().getSaturationRangeStart().get()), Integer.valueOf(Ah().getSaturationRangeEnd().get())), new yf0.p<Integer, Integer, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.onClick.2
                {
                    super(2);
                }

                @Override // yf0.p
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ pf0.j mo6invoke(Integer num, Integer num2) {
                    invoke(num.intValue(), num2.intValue());
                    return pf0.j.f86523a;
                }

                public final void invoke(int i11, int i12) {
                    LightingEffectDebugActivity.this.Ah().getSaturationRangeStart().set(i11);
                    LightingEffectDebugActivity.this.Ah().getSaturationRangeEnd().set(i12);
                }
            });
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_brightness_range) {
            Nh(0, 100, pf0.h.a(Integer.valueOf(Ah().getBrightnessRangeStart().get()), Integer.valueOf(Ah().getBrightnessRangeEnd().get())), new yf0.p<Integer, Integer, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.onClick.3
                {
                    super(2);
                }

                @Override // yf0.p
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ pf0.j mo6invoke(Integer num, Integer num2) {
                    invoke(num.intValue(), num2.intValue());
                    return pf0.j.f86523a;
                }

                public final void invoke(int i11, int i12) {
                    LightingEffectDebugActivity.this.Ah().getBrightnessRangeStart().set(i11);
                    LightingEffectDebugActivity.this.Ah().getBrightnessRangeEnd().set(i12);
                }
            });
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_lighting_effect_debug, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        switch (item.getItemId()) {
            case R.id.btn_apply /* 2131362379 */:
                Ah().t(vh()).C();
                break;
            case R.id.btn_copy /* 2131362406 */:
                wh();
                break;
            case R.id.btn_input /* 2131362458 */:
                Fh();
                break;
            case R.id.btn_see /* 2131362527 */:
                Oh();
                break;
            default:
                super.onOptionsItemSelected(item);
                break;
        }
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().d(this);
        getMBinding().e(Ah());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<p20.a<Integer>> liveDataB = Ah().B();
        final yf0.l<p20.a<Integer>, pf0.j> lVar = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                Integer numA = aVar != null ? aVar.a() : null;
                if (numA != null && numA.intValue() == 100) {
                    com.tplink.iot.Utils.extension.l.x(LightingEffectDebugActivity.this, null, 1, null);
                    return;
                }
                if (numA != null && numA.intValue() == 200) {
                    com.tplink.iot.Utils.extension.l.o(LightingEffectDebugActivity.this, null, 1, null);
                } else if (numA != null && numA.intValue() == 300) {
                    com.tplink.iot.Utils.extension.l.l(LightingEffectDebugActivity.this, null, 1, null);
                }
            }
        };
        liveDataB.observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.effects.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightingEffectDebugActivity.subscribeToViewModel$lambda$22(lVar, obj);
            }
        });
        LiveData<List<PredefinedEffect>> liveDataX = Ah().X();
        final yf0.l<List<? extends PredefinedEffect>, pf0.j> lVar2 = new yf0.l<List<? extends PredefinedEffect>, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends PredefinedEffect> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends PredefinedEffect> list) {
                if (list != null) {
                    LightingEffectDebugActivity.this.Sh(list);
                }
            }
        };
        liveDataX.observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.effects.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightingEffectDebugActivity.subscribeToViewModel$lambda$23(lVar2, obj);
            }
        });
    }
}
