package com.tplink.hellotp.features.activitycenterold.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class EditCenterActivityBottomSheetDialog extends BottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f12094a;

    public interface a {
        void a();

        void b();
    }

    public static EditCenterActivityBottomSheetDialog Jc(a aVar) {
        EditCenterActivityBottomSheetDialog editCenterActivityBottomSheetDialog = new EditCenterActivityBottomSheetDialog();
        editCenterActivityBottomSheetDialog.f12094a = aVar;
        return editCenterActivityBottomSheetDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == i.delete) {
            a aVar = this.f12094a;
            if (aVar != null) {
                aVar.b();
            }
            dismiss();
            return;
        }
        if (id2 != i.filter) {
            if (id2 == i.cancel) {
                dismiss();
            }
        } else {
            a aVar2 = this.f12094a;
            if (aVar2 != null) {
                aVar2.a();
            }
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.bottom_sheet_edit_center_activity, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.findViewById(i.delete).setOnClickListener(this);
        view.findViewById(i.filter).setOnClickListener(this);
        view.findViewById(i.cancel).setOnClickListener(this);
    }
}
