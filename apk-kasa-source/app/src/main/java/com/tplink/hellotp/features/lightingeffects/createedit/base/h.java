package com.tplink.hellotp.features.lightingeffects.createedit.base;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.device.detail.light.picker.circle.ColorSpectrumPickerView;
import com.tplink.hellotp.features.lightingeffects.createedit.base.c;
import com.tplink.hellotp.features.lightingeffects.createedit.base.e;
import com.tplink.hellotp.ui.dialog.appstyle.AppStyleDialogFragment;
import com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar;
import com.tplink.hellotp.util.a0;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import gh.b;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.internal.j;
import ln.ContentLoadingProgressDialogBundleBuilder;
import u7.i;
import u7.p;
import u7.q;
import vh.SyncEffectResult;
import xc.ColorCursor;

/* JADX INFO: compiled from: CreateEditCustomEffectCommonMvpView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0019\u0012\u0006\u0010f\u001a\u00020e\u0012\b\b\u0002\u0010K\u001a\u00020\u000b¢\u0006\u0004\bg\u0010hJ\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0002J\b\u0010\u0010\u001a\u00020\tH\u0002J\b\u0010\u0011\u001a\u00020\tH\u0002J\b\u0010\u0012\u001a\u00020\tH\u0002J\u001a\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u000bH\u0002J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0018\u0010$\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002J\u0010\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020%H\u0002J\u0010\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u000bH\u0002J\u0010\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010-\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u000bH\u0002J\u0014\u00101\u001a\u00020\t2\n\u00100\u001a\u00060.j\u0002`/H\u0002J\u0010\u00103\u001a\u00020\t2\u0006\u00102\u001a\u00020\"H\u0002J\u0010\u00104\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u000bH\u0002J\u0010\u00107\u001a\u00020\t2\u0006\u00106\u001a\u000205H\u0016J\u0012\u0010:\u001a\u00020\t2\b\u00109\u001a\u0004\u0018\u000108H\u0016J \u0010@\u001a\u00020\t2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020>H\u0016J*\u0010H\u001a\u00020\t2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\u000bH\u0016J\"\u0010I\u001a\u00020\t2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0016J*\u0010J\u001a\u00020\t2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\u000bH\u0016R\u0014\u0010K\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0018R\"\u0010Q\u001a\u0002088\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bH\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0016\u0010U\u001a\u0004\u0018\u00010R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010Y\u001a\u0004\u0018\u00010V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\\\u001a\u0004\u0018\u00010A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u0004\u0018\u0001088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010LR\u0016\u0010`\u001a\u0004\u0018\u00010R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010TR\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006i"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/h;", "Lrn/a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/d;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/b;", "Lcom/tplink/hellotp/features/device/detail/light/picker/circle/ColorSpectrumPickerView$a;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/hellotp/ui/seekbar/TPBubbleSeekBar$k;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "Y", "", "editMode", "U0", "Y0", "J0", "I0", "g1", "e1", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "viewModelData", "previewEffect", "G0", "s0", "Z", "E0", "Lvh/a;", "syncEffectResult", "F0", "Landroid/content/Context;", "context", "Lmn/a;", ExifInterface.LONGITUDE_WEST, "", "", "deviceNames", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "effect", "D0", "shouldConfirm", "n0", "needReplacement", "e0", "show", "r0", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "i0", HitTask.PushType.MESSAGE, "showMessage", ExifInterface.LATITUDE_SOUTH, "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e;", "viewState", "X3", "Landroid/view/View;", "view", "onClick", "", "colorHSV", "lastFromUser", "Lxc/a;", "colorCursor", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/hellotp/ui/seekbar/TPBubbleSeekBar;", "bubbleSeekBar", "", NotificationCompat.CATEGORY_PROGRESS, "", "progressFloat", "fromUser", "f", "x", "B", "isEditMode", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "rootView", "Landroid/widget/TextView;", "g", "Landroid/widget/TextView;", "saveNavTextView", "Lcom/tplink/hellotp/features/device/detail/light/picker/circle/ColorSpectrumPickerView;", "i", "Lcom/tplink/hellotp/features/device/detail/light/picker/circle/ColorSpectrumPickerView;", "colorControlView", "k", "Lcom/tplink/hellotp/ui/seekbar/TPBubbleSeekBar;", "speedSeekBar", "o", "randomColorButton", "p", "primaryButton", "Lgh/a;", "q", "Lgh/a;", "nameControlRowViewDelegate", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class h extends rn.a<d> implements b, ColorSpectrumPickerView.a, View.OnClickListener, TPBubbleSeekBar.k {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isEditMode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private View rootView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final TextView saveNavTextView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ColorSpectrumPickerView colorControlView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final TPBubbleSeekBar speedSeekBar;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final View randomColorButton;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final TextView primaryButton;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private gh.a nameControlRowViewDelegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ViewGroup container, boolean z11) {
        super(null, 1, null);
        j.h(container, "container");
        this.isEditMode = z11;
        this.rootView = container;
        this.saveNavTextView = (TextView) G(i.text_nav_action);
        this.colorControlView = (ColorSpectrumPickerView) G(i.color_spectrum_picker);
        this.speedSeekBar = (TPBubbleSeekBar) G(i.seekbar_speed);
        this.randomColorButton = G(i.button_random_color);
        this.primaryButton = (TextView) G(i.button_primary);
        this.nameControlRowViewDelegate = new gh.a(container.findViewById(i.view_effect_name_row));
        U0(z11);
        J0();
        I0();
        g1();
        Y0(z11);
        e1();
    }

    private final void D0(CustomizedEffect customizedEffect) {
        Y(new c.SaveSuccessful(customizedEffect));
    }

    private final void E0(CustomEffectViewModelData customEffectViewModelData) {
        TPBubbleSeekBar tPBubbleSeekBar = this.speedSeekBar;
        float max = (tPBubbleSeekBar != null ? tPBubbleSeekBar.getMax() : 100.0f) - customEffectViewModelData.getSpeed();
        TPBubbleSeekBar tPBubbleSeekBar2 = this.speedSeekBar;
        if (tPBubbleSeekBar2 != null) {
            tPBubbleSeekBar2.setProgress(max);
        }
    }

    private final void F0(SyncEffectResult syncEffectResult) {
        AppStyleDialogFragment appStyleDialogFragmentTc = AppStyleDialogFragment.Tc(W(K(), syncEffectResult));
        Activity activityG = a0.g(K());
        if (activityG == null || appStyleDialogFragmentTc == null) {
            return;
        }
        appStyleDialogFragmentTc.kd((AppCompatActivity) activityG);
    }

    private final void G0(CustomEffectViewModelData customEffectViewModelData, boolean z11) {
        s0(customEffectViewModelData);
        Z(customEffectViewModelData);
        E0(customEffectViewModelData);
        Y(new c.Loaded(customEffectViewModelData, z11));
    }

    private final void I0() {
        ColorSpectrumPickerView colorSpectrumPickerView = this.colorControlView;
        if (colorSpectrumPickerView != null) {
            colorSpectrumPickerView.setSpectrumSelectionListener(this);
        }
    }

    private final void J0() {
        this.nameControlRowViewDelegate.a(new b.C0502b().o(M(p.customized_effects_effect_name)).p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.base.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.L0(this.f18024a, view);
            }
        }).n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(h this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Y(new c.EffectNameRowSelected(this$0.nameControlRowViewDelegate.e()));
    }

    private final void S(boolean z11) {
        TextView textView = this.saveNavTextView;
        if (textView == null) {
            return;
        }
        textView.setVisibility(z11 ? 0 : 4);
    }

    private final void U0(boolean z11) {
        TextView textView = this.saveNavTextView;
        if (textView != null) {
            textView.setTextColor(ContextCompat.getColor(K(), u7.f.title_bar_nav_action_text_color_selected));
        }
        TextView textView2 = this.saveNavTextView;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
    }

    private final String V(List<String> deviceNames) {
        Iterator<String> it = deviceNames.iterator();
        String str = "";
        int i11 = 0;
        while (it.hasNext()) {
            int i12 = i11 + 1;
            str = str + it.next();
            if (i11 < deviceNames.size() - 1) {
                str = str + ", ";
            }
            i11 = i12;
        }
        return str;
    }

    private final mn.a W(Context context, SyncEffectResult syncEffectResult) {
        String string = context.getString(p.customized_effects_sync_alert_title);
        j.g(string, "context.getString(R.stri…effects_sync_alert_title)");
        String string2 = context.getString(p.customized_effects_sync_alert_success_text, syncEffectResult.getUpdatedEffect());
        j.g(string2, "context.getString(R.stri…fectResult.updatedEffect)");
        String string3 = context.getString(p.customized_effects_sync_alert_error_text, V(syncEffectResult.a()));
        j.g(string3, "context.getString(R.stri…ectResult.failedDevices))");
        mn.a aVarA = new com.tplink.hellotp.ui.dialog.appstyle.a().c(string).b(context.getString(p.button_ok_uppercase)).f(u7.j.dialog_custom_effect_action_result).g(string2).h(string3).d(-2).a();
        j.g(aVarA, "AppStyleDialogViewModelB…\n                .build()");
        return aVarA;
    }

    private final void Y(c cVar) {
        Iterator<d> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(cVar);
        }
    }

    private final void Y0(boolean z11) {
        if (z11) {
            TextView textView = this.primaryButton;
            if (textView != null) {
                textView.setText(M(p.button_delete));
            }
        } else {
            TextView textView2 = this.primaryButton;
            if (textView2 != null) {
                textView2.setText(M(p.button_save));
            }
        }
        TextView textView3 = this.primaryButton;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
    }

    private final void Z(final CustomEffectViewModelData customEffectViewModelData) {
        ColorSpectrumPickerView colorSpectrumPickerView = this.colorControlView;
        if (colorSpectrumPickerView != null) {
            colorSpectrumPickerView.post(new Runnable() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.base.f
                @Override // java.lang.Runnable
                public final void run() {
                    h.a0(this.f18022a, customEffectViewModelData);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(h this$0, CustomEffectViewModelData viewModelData) {
        j.h(this$0, "this$0");
        j.h(viewModelData, "$viewModelData");
        this$0.colorControlView.setCursors(viewModelData.d());
        this$0.colorControlView.invalidate();
    }

    private final void e0(boolean z11) {
        if (z11) {
            Y(c.d.f18003a);
        } else {
            Y(c.C0302c.f18002a);
        }
    }

    private final void e1() {
        View view = this.randomColorButton;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    private final void g1() {
        TPBubbleSeekBar tPBubbleSeekBar = this.speedSeekBar;
        if (tPBubbleSeekBar == null) {
            return;
        }
        tPBubbleSeekBar.setOnProgressChangedListener(this);
    }

    private final void i0(Exception exc) {
        if (!(exc instanceof IOTRuntimeException)) {
            showMessage(M(p.text_something_went_wrong));
            return;
        }
        Integer errorCode = ((IOTRuntimeException) exc).getErrorCode();
        if (errorCode != null && errorCode.intValue() == 15019) {
            showMessage(M(p.same_name_home_exist));
            return;
        }
        if (errorCode == null || errorCode.intValue() != 15020) {
            showMessage(M(p.text_something_went_wrong));
            return;
        }
        String string = K().getString(p.smart_action_add_limit_tip, 50);
        j.g(string, "getContext().getString(R…action_add_limit_tip, 50)");
        showMessage(string);
    }

    private final void n0(boolean z11) {
        Y(new c.ExitScreen(z11));
    }

    private final void r0(boolean z11) {
        Activity activityG = a0.g(getRootView().getContext());
        if (activityG != null) {
            if (z11) {
                S(false);
                ln.b.c((AppCompatActivity) activityG, ln.b.f82009a, new ContentLoadingProgressDialogBundleBuilder(null, Integer.valueOf(q.AppTheme2), Boolean.TRUE, 1, null).a());
            } else {
                ln.b.g((AppCompatActivity) activityG, ln.b.f82009a);
                S(true);
            }
        }
    }

    private final void s0(CustomEffectViewModelData customEffectViewModelData) {
        this.nameControlRowViewDelegate.x(customEffectViewModelData.getName());
    }

    private final void showMessage(String str) {
        Snackbar.make(getRootView(), str, -1).show();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.circle.ColorSpectrumPickerView.a
    public void A(float[] colorHSV, boolean z11, ColorCursor colorCursor) {
        j.h(colorHSV, "colorHSV");
        j.h(colorCursor, "colorCursor");
        Y(new c.ColorCursorValueChange(m.M(colorHSV), z11, colorCursor));
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.b
    public void X3(e viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof e.DataState) {
            e.DataState dataState = (e.DataState) viewState;
            G0(dataState.getViewModelData(), dataState.getPreviewEffect());
            return;
        }
        if (viewState instanceof e.SyncFailedState) {
            F0(((e.SyncFailedState) viewState).getSyncEffectResult());
            return;
        }
        if (viewState instanceof e.SaveSuccessfulState) {
            D0(((e.SaveSuccessfulState) viewState).getEffect());
            return;
        }
        if (viewState instanceof e.LoadingState) {
            r0(((e.LoadingState) viewState).getLoading());
            return;
        }
        if (viewState instanceof e.ErrorState) {
            i0(((e.ErrorState) viewState).getException());
        } else if (viewState instanceof e.DeleteState) {
            e0(((e.DeleteState) viewState).getNeedReplacement());
        } else if (viewState instanceof e.ExitScreenState) {
            n0(((e.ExitScreenState) viewState).getShouldConfirm());
        }
    }

    @Override // rn.c
    public View getRootView() {
        return this.rootView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.text_nav_action;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            if (this.isEditMode) {
                Y(c.j.f18010a);
                return;
            }
            return;
        }
        int i12 = i.button_primary;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            if (this.isEditMode) {
                Y(c.b.f18001a);
                return;
            } else {
                Y(c.j.f18010a);
                return;
            }
        }
        int i13 = i.button_random_color;
        if (numValueOf != null && numValueOf.intValue() == i13) {
            ColorSpectrumPickerView colorSpectrumPickerView = this.colorControlView;
            Y(new c.RandomColorClicked(colorSpectrumPickerView != null ? colorSpectrumPickerView.getNumCursors() : 1));
        }
    }

    @Override // com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar.k
    public void x(TPBubbleSeekBar tPBubbleSeekBar, int i11, float f11) {
        TPBubbleSeekBar tPBubbleSeekBar2 = this.speedSeekBar;
        Y(new c.SpeedSeekbarOnFinalValue((int) ((tPBubbleSeekBar2 != null ? tPBubbleSeekBar2.getMax() : 100.0f) - i11)));
    }

    @Override // com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar.k
    public void B(TPBubbleSeekBar tPBubbleSeekBar, int i11, float f11, boolean z11) {
    }

    @Override // com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar.k
    public void f(TPBubbleSeekBar tPBubbleSeekBar, int i11, float f11, boolean z11) {
    }
}
