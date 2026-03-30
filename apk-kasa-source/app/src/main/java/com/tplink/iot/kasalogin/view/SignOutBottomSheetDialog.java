package com.tplink.iot.kasalogin.view;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.databinding.LayoutSignOutBottomSheetBinding;
import com.tplink.iot.kasalogin.view.SignOutBottomSheetDialog;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SignOutBottomSheetDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\b\fB\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/kasalogin/view/SignOutBottomSheetDialog;", "Lcom/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog;", "Lcom/tplink/iot/databinding/LayoutSignOutBottomSheetBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/kasalogin/view/SignOutBottomSheetDialog$b;", "a", "Lcom/tplink/iot/kasalogin/view/SignOutBottomSheetDialog$b;", "signOutListener", "Landroid/view/View$OnClickListener;", "b", "Landroid/view/View$OnClickListener;", "dismissClickListener", "<init>", "()V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SignOutBottomSheetDialog extends BaseBottomSheetDialog<LayoutSignOutBottomSheetBinding> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b signOutListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f45939c = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener dismissClickListener = new View.OnClickListener() { // from class: at.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SignOutBottomSheetDialog.Rc(this.f852a, view);
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.kasalogin.view.SignOutBottomSheetDialog$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SignOutBottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasalogin/view/SignOutBottomSheetDialog$a;", "", "Landroidx/fragment/app/FragmentManager;", "supportedFragmentManager", "Lcom/tplink/iot/kasalogin/view/SignOutBottomSheetDialog$b;", "signOutListener", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(FragmentManager supportedFragmentManager, b signOutListener) {
            j.h(supportedFragmentManager, "supportedFragmentManager");
            j.h(signOutListener, "signOutListener");
            Fragment fragmentFindFragmentByTag = supportedFragmentManager.findFragmentByTag(SignOutBottomSheetDialog.class.getSimpleName());
            SignOutBottomSheetDialog signOutBottomSheetDialog = fragmentFindFragmentByTag instanceof SignOutBottomSheetDialog ? (SignOutBottomSheetDialog) fragmentFindFragmentByTag : null;
            if (signOutBottomSheetDialog != null) {
                supportedFragmentManager.beginTransaction().show(signOutBottomSheetDialog).commit();
                return;
            }
            SignOutBottomSheetDialog signOutBottomSheetDialog2 = new SignOutBottomSheetDialog();
            signOutBottomSheetDialog2.signOutListener = signOutListener;
            signOutBottomSheetDialog2.show(supportedFragmentManager, SignOutBottomSheetDialog.class.getSimpleName());
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SignOutBottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/kasalogin/view/SignOutBottomSheetDialog$b;", "", "Lpf0/j;", "g7", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void g7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rc(SignOutBottomSheetDialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Tc(SignOutBottomSheetDialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
        b bVar = this$0.signOutListener;
        if (bVar != null) {
            bVar.g7();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void _$_clearFindViewByIdCache() {
        this.f45939c.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f45939c;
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
        return R.layout.layout_sign_out_bottom_sheet;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void initView() {
        getMBinding().f38121d.setOnClickListener(this.dismissClickListener);
        getMBinding().f38118a.setOnClickListener(this.dismissClickListener);
        getMBinding().f38119b.setOnClickListener(new View.OnClickListener() { // from class: at.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SignOutBottomSheetDialog.Tc(this.f853a, view);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
