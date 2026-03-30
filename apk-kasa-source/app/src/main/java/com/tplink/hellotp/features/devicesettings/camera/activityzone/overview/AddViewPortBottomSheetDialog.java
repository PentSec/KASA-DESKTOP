package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.hellotp.features.device.detail.camera.pantilt.PanTiltCameraDetailFragment;
import com.tplinkra.iot.devices.DeviceContext;
import u7.j;
import u7.q;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AddViewPortBottomSheetDialog extends BottomSheetDialogFragment implements com.tplink.hellotp.features.device.detail.camera.pantilt.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContext f16122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.tplink.hellotp.features.device.detail.camera.pantilt.b f16123b;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Pc(BottomSheetDialog bottomSheetDialog, DialogInterface dialogInterface) {
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        frameLayout.getLayoutParams().height = -1;
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
        bottomSheetBehaviorFrom.setHideable(false);
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setDraggable(false);
    }

    public static AddViewPortBottomSheetDialog Rc(String str) {
        Bundle bundle = new Bundle();
        AddViewPortBottomSheetDialog addViewPortBottomSheetDialog = new AddViewPortBottomSheetDialog();
        bundle.putString("EXTRA_KEY_DEVICE_ID", str);
        addViewPortBottomSheetDialog.setArguments(bundle);
        return addViewPortBottomSheetDialog;
    }

    public void Lc() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f16122a = i.u().c().z(arguments.getString("EXTRA_KEY_DEVICE_ID"));
        }
    }

    public void Tc(com.tplink.hellotp.features.device.detail.camera.pantilt.b bVar) {
        this.f16123b = bVar;
    }

    public void Uc(Fragment fragment, String str) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (fragment.isAdded()) {
            childFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            childFragmentManager.beginTransaction().add(u7.i.content, fragment, str).addToBackStack(str).commit();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.b
    public void W8() {
        dismiss();
        com.tplink.hellotp.features.device.detail.camera.pantilt.b bVar = this.f16123b;
        if (bVar != null) {
            bVar.W8();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return q.CustomBottomSheetDialog_RoundCorner;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Lc();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        if (dialogOnCreateDialog instanceof BottomSheetDialog) {
            final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
            bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.g
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    AddViewPortBottomSheetDialog.Pc(bottomSheetDialog, dialogInterface);
                }
            });
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.dialog_add_view_port, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        PanTiltCameraDetailFragment panTiltCameraDetailFragmentB = PanTiltCameraDetailFragment.INSTANCE.b(this.f16122a, false, true);
        panTiltCameraDetailFragmentB.li(this);
        Uc(panTiltCameraDetailFragmentB, "AddViewPortBottomSheetDialog");
    }
}
