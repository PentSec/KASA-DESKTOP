package com.tplink.iot.kasame.geofencing.dialog;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.databinding.DialogLocationAccuracyPickerBinding;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AccuracyBottomPickerDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0017\u0018B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/dialog/AccuracyBottomPickerDialog;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/DialogLocationAccuracyPickerBinding;", "", FirebaseAnalytics.Param.INDEX, "td", "getLayoutId", "Lpf0/j;", "initView", "", "g", "Z", "isAccuracy", "i", "I", "defaultValue", "Lcom/tplink/iot/kasame/geofencing/dialog/AccuracyBottomPickerDialog$b;", "k", "Lcom/tplink/iot/kasame/geofencing/dialog/AccuracyBottomPickerDialog$b;", "onSaveClickedListener", "<init>", "()V", "p", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AccuracyBottomPickerDialog extends BaseBottomSheetFragment<DialogLocationAccuracyPickerBinding> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Integer[] f46044q = {Integer.valueOf(R.string.text_high), Integer.valueOf(R.string.text_balanced), Integer.valueOf(R.string.text_low), Integer.valueOf(R.string.text_passive)};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Integer[] f46045r = {100, 102, 104, 105};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String[] f46046s = {"1s", "5s", "10s", "30s", "60s", "120s", "300s", "600s"};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Integer[] f46047v = {1, 5, 10, 30, 60, 120, 300, 600};

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int defaultValue;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private b onSaveClickedListener;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f46051o = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isAccuracy = true;

    /* JADX INFO: renamed from: com.tplink.iot.kasame.geofencing.dialog.AccuracyBottomPickerDialog$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AccuracyBottomPickerDialog.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J&\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/dialog/AccuracyBottomPickerDialog$a;", "", "", "value", "d", "f", "Landroidx/fragment/app/FragmentManager;", "supportedFragmentManager", "", "isAccuracy", "defaultValue", "Lcom/tplink/iot/kasame/geofencing/dialog/AccuracyBottomPickerDialog$b;", "onSaveClickedListener", "Lpf0/j;", "g", "Landroid/content/Context;", "context", "", "c", "e", "", "accuracyDisplayValues", "[Ljava/lang/Integer;", "accuracyValues", "frequencyDisplayValues", "[Ljava/lang/String;", "frequencyValues", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int d(int value) {
            int length = AccuracyBottomPickerDialog.f46045r.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (AccuracyBottomPickerDialog.f46045r[i11].intValue() == value) {
                    return i11;
                }
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int f(int value) {
            int length = AccuracyBottomPickerDialog.f46047v.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (AccuracyBottomPickerDialog.f46047v[i11].intValue() == value) {
                    return i11;
                }
            }
            return 5;
        }

        public final String c(Context context, int value) {
            kotlin.jvm.internal.j.h(context, "context");
            String string = context.getString(AccuracyBottomPickerDialog.f46044q[d(value)].intValue());
            kotlin.jvm.internal.j.g(string, "context.getString(accura…lveAccuracyIndex(value)])");
            return string;
        }

        public final String e(int value) {
            return AccuracyBottomPickerDialog.f46046s[f(value)];
        }

        public final void g(FragmentManager supportedFragmentManager, boolean z11, int i11, b onSaveClickedListener) {
            kotlin.jvm.internal.j.h(supportedFragmentManager, "supportedFragmentManager");
            kotlin.jvm.internal.j.h(onSaveClickedListener, "onSaveClickedListener");
            AccuracyBottomPickerDialog accuracyBottomPickerDialog = new AccuracyBottomPickerDialog();
            accuracyBottomPickerDialog.isAccuracy = z11;
            accuracyBottomPickerDialog.defaultValue = i11;
            accuracyBottomPickerDialog.onSaveClickedListener = onSaveClickedListener;
            accuracyBottomPickerDialog.showSingle(supportedFragmentManager);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AccuracyBottomPickerDialog.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/dialog/AccuracyBottomPickerDialog$b;", "", "", "isAccuracy", "", "value", "Lpf0/j;", "Q4", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void Q4(boolean z11, int i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(AccuracyBottomPickerDialog this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        b bVar = this$0.onSaveClickedListener;
        if (bVar != null) {
            bVar.Q4(this$0.isAccuracy, this$0.td(this$0.getMBinding().f30866a.getValue()));
        }
        this$0.dismiss();
    }

    private final int td(int index) {
        return this.isAccuracy ? f46045r[index].intValue() : f46047v[index].intValue();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f46051o.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.dialog_location_accuracy_picker;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        NumberPickerView numberPickerView = getMBinding().f30866a;
        if (this.isAccuracy) {
            int length = f46044q.length;
            String[] strArr = new String[length];
            for (int i11 = 0; i11 < length; i11++) {
                strArr[i11] = getString(f46044q[i11].intValue());
            }
            numberPickerView.setDisplayedValues(strArr);
            numberPickerView.setMinValue(0);
            numberPickerView.setMaxValue(f46044q.length - 1);
            numberPickerView.setPickedIndexRelativeToRaw(INSTANCE.d(this.defaultValue));
        } else {
            numberPickerView.setDisplayedValues(f46046s);
            numberPickerView.setMinValue(0);
            numberPickerView.setMaxValue(r1.length - 1);
            numberPickerView.setPickedIndexRelativeToRaw(INSTANCE.f(this.defaultValue));
        }
        getMBinding().f30867b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasame.geofencing.dialog.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccuracyBottomPickerDialog.sd(this.f46081a, view);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
