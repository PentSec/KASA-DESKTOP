package com.tplink.iot.mfa.accountsetting.view.turnonoff;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.databinding.LayoutTurnOnOffMfaGuideBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import jt.c;
import kotlin.Metadata;

/* JADX INFO: compiled from: TurnOnOffMfaGuideBottomDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/TurnOnOffMfaGuideBottomDialog;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/LayoutTurnOnOffMfaGuideBinding;", "Lpf0/j;", "kd", "", "getLayoutId", "initView", "", "g", "Z", "isTurnOn", "Landroid/view/View$OnClickListener;", "i", "Landroid/view/View$OnClickListener;", "goToTurnOnMfa", "k", "maybeLater", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TurnOnOffMfaGuideBottomDialog extends BaseBottomSheetFragment<LayoutTurnOnOffMfaGuideBinding> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isTurnOn;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f46385o = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener goToTurnOnMfa = new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.h
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TurnOnOffMfaGuideBottomDialog.jd(this.f46417a, view);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener maybeLater = new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.i
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TurnOnOffMfaGuideBottomDialog.pd(this.f46418a, view);
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.mfa.accountsetting.view.turnonoff.TurnOnOffMfaGuideBottomDialog$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TurnOnOffMfaGuideBottomDialog.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/TurnOnOffMfaGuideBottomDialog$a;", "", "", "isTurnOn", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(boolean z11, FragmentManager fragmentManager) {
            kotlin.jvm.internal.j.h(fragmentManager, "fragmentManager");
            TurnOnOffMfaGuideBottomDialog turnOnOffMfaGuideBottomDialog = new TurnOnOffMfaGuideBottomDialog();
            BaseBottomSheetFragment.INSTANCE.a(turnOnOffMfaGuideBottomDialog, new BottomSheetOptions().fullscreen(true));
            turnOnOffMfaGuideBottomDialog.isTurnOn = z11;
            turnOnOffMfaGuideBottomDialog.showSingle(fragmentManager);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(TurnOnOffMfaGuideBottomDialog this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            VerifyPasswordActivity.INSTANCE.a(activity, this$0.isTurnOn, false);
        }
        this$0.dismiss();
    }

    private final void kd() {
        if (this.isTurnOn) {
            ft.a.n();
        } else {
            ft.a.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(TurnOnOffMfaGuideBottomDialog this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f46385o.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.layout_turn_on_off_mfa_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().e(Boolean.valueOf(com.tplink.libbaseui.base.core.m.i()));
        if (this.isTurnOn) {
            getMBinding().f38448g.setText(getString(R.string.turn_on_mfa));
            TextView textView = getMBinding().f38446e;
            c.Companion companion = jt.c.INSTANCE;
            textView.setText(getString(R.string.turn_on_mfa_subtitle_1, getString(companion.c())));
            getMBinding().f38447f.setText(getString(R.string.turn_on_mfa_subtitle_2, getString(companion.c())));
            getMBinding().f38447f.setVisibility(0);
            getMBinding().f38443b.setText(getString(R.string.smart_action_device_turn_on));
        } else {
            getMBinding().f38448g.setText(getString(R.string.turn_off_mfa));
            getMBinding().f38446e.setText(getString(R.string.turn_off_subtitle, getString(jt.c.INSTANCE.c())));
            getMBinding().f38447f.setVisibility(8);
            getMBinding().f38443b.setText(getString(R.string.smart_action_device_turn_off));
        }
        getMBinding().f38444c.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.mipmap.protect_account_security_kasa : R.mipmap.protect_account_security);
        getMBinding().d(this.goToTurnOnMfa);
        getMBinding().f(this.maybeLater);
        kd();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
