package com.tplink.iot.devices.lightstrip.view.effects;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.FragmentColorPickerDialogBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.colorbulb.ColorPlateWrapView;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ColorPickerDialogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u001d B\u0007¢\u0006\u0004\b.\u0010/J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\rJ\u0010\u0010\u0013\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u0007J \u0010\u0016\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\u0007J\u000e\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010'\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010!R\u0016\u0010+\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010!R\u0016\u0010-\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010&¨\u00061"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/ColorPickerDialogFragment;", "Lcom/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog;", "Lcom/tplink/iot/databinding/FragmentColorPickerDialogBinding;", "Lt00/a;", "Lpf0/j;", "gd", "cd", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "color", "", "fromUser", "F5", "A6", "shown", "kd", "pd", "hue", "sat", "qd", DefaultStatesBean.KEY_BRIGHTNESS, "jd", "Wc", "Lcom/tplink/iot/devices/lightstrip/view/effects/ColorPickerDialogFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "rd", "a", "Lcom/tplink/iot/devices/lightstrip/view/effects/ColorPickerDialogFragment$b;", "mListener", "b", "I", "mHue", "c", "mSat", "d", "Z", "offSelected", "e", "mOriginHue", "f", "mOriginSat", "g", "mIsFromUserChange", "<init>", "()V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPickerDialogFragment extends BaseBottomSheetDialog<FragmentColorPickerDialogBinding> implements t00.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b mListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @IntRange(from = 0, to = 360)
    private int mHue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @IntRange(from = 0, to = 100)
    private int mSat;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean offSelected;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @IntRange(from = 0, to = 360)
    private int mOriginHue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @IntRange(from = 0, to = 100)
    private int mOriginSat;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFromUserChange;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f40303i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.view.effects.ColorPickerDialogFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ColorPickerDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/ColorPickerDialogFragment$a;", "", "", "initColor", "Lcom/tplink/iot/devices/lightstrip/view/effects/ColorPickerDialogFragment;", "a", "", "ARG_INIT_COLOR", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final ColorPickerDialogFragment a(@ColorInt int initColor) {
            ColorPickerDialogFragment colorPickerDialogFragment = new ColorPickerDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("InitColorArg", initColor);
            colorPickerDialogFragment.setArguments(bundle);
            return colorPickerDialogFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ColorPickerDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\"\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/ColorPickerDialogFragment$b;", "", "", "color", "hue", "sat", "Lpf0/j;", "jd", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void jd(@ColorInt int i11, int i12, int i13);
    }

    /* JADX INFO: compiled from: BaseBottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/databinding/ViewDataBinding;", "VDB", "Lpf0/j;", "run", "()V", "com/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f40305b;

        public c(int i11) {
            this.f40305b = i11;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ColorPickerDialogFragment.Rc(ColorPickerDialogFragment.this).f32446a.c(this.f40305b);
        }
    }

    /* JADX INFO: compiled from: BaseBottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/databinding/ViewDataBinding;", "VDB", "Lpf0/j;", "run", "()V", "com/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f40307b;

        public d(boolean z11) {
            this.f40307b = z11;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LinearLayout linearLayout = ColorPickerDialogFragment.Rc(ColorPickerDialogFragment.this).f32450e;
            kotlin.jvm.internal.j.g(linearLayout, "mBinding.llBrightness");
            linearLayout.setVisibility(this.f40307b ? 0 : 8);
            ColorPickerDialogFragment.this.getMBehavior().setState(3);
        }
    }

    /* JADX INFO: compiled from: BaseBottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/databinding/ViewDataBinding;", "VDB", "Lpf0/j;", "run", "()V", "com/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f40309b;

        public e(int i11) {
            this.f40309b = i11;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ColorPickerDialogFragment.Rc(ColorPickerDialogFragment.this).f32447b.setColor(this.f40309b);
            ColorPickerDialogFragment.this.mIsFromUserChange = true;
        }
    }

    /* JADX INFO: compiled from: BaseBottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/databinding/ViewDataBinding;", "VDB", "Lpf0/j;", "run", "()V", "com/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class f implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f40311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f40312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f40313d;

        public f(int i11, int i12, int i13) {
            this.f40311b = i11;
            this.f40312c = i12;
            this.f40313d = i13;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ColorPickerDialogFragment.Rc(ColorPickerDialogFragment.this).f32447b.setColor(this.f40311b, this.f40312c, this.f40313d);
            ColorPickerDialogFragment.this.mIsFromUserChange = false;
            ColorPickerDialogFragment.this.mOriginHue = this.f40312c;
            ColorPickerDialogFragment.this.mOriginSat = this.f40313d;
        }
    }

    public static final /* synthetic */ FragmentColorPickerDialogBinding Rc(ColorPickerDialogFragment colorPickerDialogFragment) {
        return colorPickerDialogFragment.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yc(ColorPickerDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zc(ColorPickerDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.cd();
    }

    private final void cd() {
        dismissAllowingStateLoss();
    }

    private final void gd() {
        if (this.offSelected) {
            b bVar = this.mListener;
            if (bVar != null) {
                bVar.jd(0, 0, 0);
            }
            dismissAllowingStateLoss();
            return;
        }
        int iHSVToColor = Color.HSVToColor(new float[]{this.mHue, this.mSat / 100.0f, 1.0f});
        b bVar2 = this.mListener;
        if (bVar2 != null) {
            bVar2.jd(iHSVToColor, this.mHue, this.mSat);
        }
        dismissAllowingStateLoss();
    }

    @Override // t00.a
    public void A6() {
        this.offSelected = true;
    }

    @Override // t00.a
    public void F5(int i11, boolean z11) {
        this.mIsFromUserChange = z11;
        this.offSelected = false;
        float[] fArr = new float[3];
        Color.colorToHSV(i11 | ViewCompat.MEASURED_STATE_MASK, fArr);
        this.mHue = (int) fArr[0];
        this.mSat = (int) (fArr[1] * 100.0f);
    }

    public final int Wc() {
        return getMBinding().f32446a.getProgress();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void _$_clearFindViewByIdCache() {
        this.f40303i.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f40303i;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public int getLayoutId() {
        return R.layout.fragment_color_picker_dialog;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(false).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void initView() {
        ColorPlateWrapView colorPlateWrapView = getMBinding().f32447b;
        colorPlateWrapView.setButtonOffVisible(true);
        colorPlateWrapView.setOnColorUpdateListener(this);
        getMBinding().f32449d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.effects.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ColorPickerDialogFragment.Yc(this.f40437a, view);
            }
        });
        getMBinding().f32448c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.effects.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ColorPickerDialogFragment.Zc(this.f40439a, view);
            }
        });
        getMBinding().f32446a.c(100);
        Bundle arguments = getArguments();
        if (arguments != null) {
            pd(arguments.getInt("InitColorArg"));
        }
        setCancelable(false);
    }

    public final void jd(int i11) {
        if (((BaseBottomSheetDialog) this).mIsViewCreated) {
            Rc(this).f32446a.c(i11);
        } else {
            ((BaseBottomSheetDialog) this).mPendingViewRunQueue.add(new c(i11));
        }
    }

    public final void kd(boolean z11) {
        if (!((BaseBottomSheetDialog) this).mIsViewCreated) {
            ((BaseBottomSheetDialog) this).mPendingViewRunQueue.add(new d(z11));
            return;
        }
        LinearLayout linearLayout = Rc(this).f32450e;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.llBrightness");
        linearLayout.setVisibility(z11 ? 0 : 8);
        getMBehavior().setState(3);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void pd(@ColorInt int i11) {
        if (!((BaseBottomSheetDialog) this).mIsViewCreated) {
            ((BaseBottomSheetDialog) this).mPendingViewRunQueue.add(new e(i11));
        } else {
            Rc(this).f32447b.setColor(i11);
            this.mIsFromUserChange = true;
        }
    }

    public final void qd(@ColorInt int i11, int i12, int i13) {
        if (!((BaseBottomSheetDialog) this).mIsViewCreated) {
            ((BaseBottomSheetDialog) this).mPendingViewRunQueue.add(new f(i11, i12, i13));
            return;
        }
        Rc(this).f32447b.setColor(i11, i12, i13);
        this.mIsFromUserChange = false;
        this.mOriginHue = i12;
        this.mOriginSat = i13;
    }

    public final void rd(b listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mListener = listener;
    }
}
