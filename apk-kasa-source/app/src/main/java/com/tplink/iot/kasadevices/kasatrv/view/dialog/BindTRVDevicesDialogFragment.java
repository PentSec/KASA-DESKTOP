package com.tplink.iot.kasadevices.kasatrv.view.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BindTRVDevicesDialogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001dB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BindTRVDevicesDialogFragment;", "Lcom/tplink/libbaseui/base/view/colorbulb/BaseBottomSheetDialogFragment;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "", "getLayoutId", "getTheme", "Landroid/view/View;", "view", "Lpf0/j;", "Lc", "Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BindTRVDevicesDialogFragment$b;", "callback", "cd", "", "d", "Ljava/lang/String;", "mDeviceIdMD5", "e", "mParentDeviceIdMd5", "f", "Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BindTRVDevicesDialogFragment$b;", "mOnAddNewDeviceCallback", "<init>", "()V", "i", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BindTRVDevicesDialogFragment extends BaseBottomSheetDialogFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f43789k;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mParentDeviceIdMd5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b mOnAddNewDeviceCallback;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f43793g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.dialog.BindTRVDevicesDialogFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BindTRVDevicesDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BindTRVDevicesDialogFragment$a;", "", "", "deviceIdMD5", "parentDeviceIdMd5", "Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BindTRVDevicesDialogFragment;", "a", "PARENT_DEVICE_ID_MD5", "Ljava/lang/String;", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final BindTRVDevicesDialogFragment a(String deviceIdMD5, String parentDeviceIdMd5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(parentDeviceIdMd5, "parentDeviceIdMd5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putString("parent_device_id_md5", parentDeviceIdMd5);
            BindTRVDevicesDialogFragment bindTRVDevicesDialogFragment = new BindTRVDevicesDialogFragment();
            bindTRVDevicesDialogFragment.setArguments(bundle);
            return bindTRVDevicesDialogFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: BindTRVDevicesDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BindTRVDevicesDialogFragment$b;", "", "Lpf0/j;", "o6", "gb", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void gb();

        void o6();
    }

    static {
        String simpleName = BindTRVDevicesDialogFragment.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "BindTRVDevicesDialogFrag…nt::class.java.simpleName");
        f43789k = simpleName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wc(BindTRVDevicesDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        b bVar = this$0.mOnAddNewDeviceCallback;
        if (bVar != null) {
            bVar.gb();
        }
        this$0.Pc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yc(BindTRVDevicesDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        b bVar = this$0.mOnAddNewDeviceCallback;
        if (bVar != null) {
            bVar.o6();
        }
        this$0.Pc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zc(BindTRVDevicesDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Pc();
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("parent_device_id_md5") : null;
        this.mParentDeviceIdMd5 = string2 != null ? string2 : "";
        if (view != null && (viewFindViewById3 = view.findViewById(R.id.cl_bind_trvs)) != null) {
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BindTRVDevicesDialogFragment.Wc(this.f43834a, view2);
                }
            });
        }
        if (view != null && (viewFindViewById2 = view.findViewById(R.id.cl_add_trv)) != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BindTRVDevicesDialogFragment.Yc(this.f43835a, view2);
                }
            });
        }
        if (view == null || (viewFindViewById = view.findViewById(R.id.iv_close)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BindTRVDevicesDialogFragment.Zc(this.f43836a, view2);
            }
        });
    }

    public void _$_clearFindViewByIdCache() {
        this.f43793g.clear();
    }

    public final void cd(b bVar) {
        this.mOnAddNewDeviceCallback = bVar;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return R.layout.fragment_bind_trv_devices;
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.CustomBottomSheetDialog_RoundCorner;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        this.f64326c = true;
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        kotlin.jvm.internal.j.g(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
