package com.tplink.hellotp.features.onboarding.softap;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.softap.OBChooseCorrectVersionFragment;
import com.tplink.hellotp.util.s;
import com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.q;

/* JADX INFO: compiled from: OBChooseCorrectVersionFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0016J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/softap/OBChooseCorrectVersionFragment;", "Lcom/tplink/libbaseui/base/view/colorbulb/BaseBottomSheetDialogFragment;", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "Vc", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "", "getLayoutId", "getTheme", "Landroid/view/View;", "view", "Lpf0/j;", "Lc", "d", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "<init>", "()V", "f", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class OBChooseCorrectVersionFragment extends BaseBottomSheetDialogFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f19574g;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private AddDeviceViewType addDeviceViewType;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f19576e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.softap.OBChooseCorrectVersionFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OBChooseCorrectVersionFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/softap/OBChooseCorrectVersionFragment$a;", "", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "Lcom/tplink/hellotp/features/onboarding/softap/OBChooseCorrectVersionFragment;", "a", "", "EXTRA_ADD_DEVICE_VIEW_TYPE", "Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final OBChooseCorrectVersionFragment a(AddDeviceViewType addDeviceViewType) {
            j.h(addDeviceViewType, "addDeviceViewType");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_ADD_DEVICE_VIEW_TYPE", addDeviceViewType.getValue());
            OBChooseCorrectVersionFragment oBChooseCorrectVersionFragment = new OBChooseCorrectVersionFragment();
            oBChooseCorrectVersionFragment.setArguments(bundle);
            return oBChooseCorrectVersionFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = OBChooseCorrectVersionFragment.class.getSimpleName();
        j.g(simpleName, "OBChooseCorrectVersionFr…nt::class.java.simpleName");
        f19574g = simpleName;
    }

    private final AddDeviceViewType Vc() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("EXTRA_ADD_DEVICE_VIEW_TYPE")) {
            return null;
        }
        String string = arguments.getString("EXTRA_ADD_DEVICE_VIEW_TYPE");
        if (string == null) {
            string = "";
        }
        j.g(string, "it.getString(EXTRA_ADD_DEVICE_VIEW_TYPE) ?: \"\"");
        if (string.length() > 0) {
            return AddDeviceViewType.fromValue(string);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wc(OBChooseCorrectVersionFragment this$0, View view) {
        j.h(this$0, "this$0");
        w00.a.e(this$0.getContext(), s.a(this$0.addDeviceViewType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yc(OBChooseCorrectVersionFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Pc();
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        View viewFindViewById;
        View viewFindViewById2;
        this.addDeviceViewType = Vc();
        if (view != null && (viewFindViewById2 = view.findViewById(i.btn_bottom)) != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: sk.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OBChooseCorrectVersionFragment.Wc(this.f89097a, view2);
                }
            });
        }
        if (view == null || (viewFindViewById = view.findViewById(i.iv_close)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: sk.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OBChooseCorrectVersionFragment.Yc(this.f89098a, view2);
            }
        });
    }

    public void _$_clearFindViewByIdCache() {
        this.f19576e.clear();
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return u7.j.fragment_ob_choose_correct_version;
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return q.CustomBottomSheetDialog_RoundCorner;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        this.f64326c = true;
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        j.g(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
