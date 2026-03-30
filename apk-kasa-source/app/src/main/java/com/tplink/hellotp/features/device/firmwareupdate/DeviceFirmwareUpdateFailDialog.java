package com.tplink.hellotp.features.device.firmwareupdate;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.util.r;
import java.util.ArrayList;
import java.util.List;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceFirmwareUpdateFailDialog extends DialogFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f15295f = "DeviceFirmwareUpdateFailDialog";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ListView f15296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f15297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f15298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f15299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f15300e = new ArrayList();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceFirmwareUpdateFailDialog.this.dismiss();
            ((FirmwareUpdateActivity) DeviceFirmwareUpdateFailDialog.this.getActivity()).rh("FirmwareUpdateActivity.TAG_FIRMWARE_UPDATE_FRAGMENT", null);
        }
    }

    private void Jc() {
        View view = new View(getActivity());
        view.setMinimumHeight(m1.a.a(8.0f, getResources()));
        this.f15296a.addHeaderView(view);
        this.f15296a.addFooterView(view);
        this.f15296a.setAdapter((ListAdapter) new ArrayAdapter(getActivity(), j.dialog_list_item, this.f15300e));
        this.f15299d.setVisibility(this.f15300e.isEmpty() ? 8 : 0);
    }

    public static DeviceFirmwareUpdateFailDialog Lc(List<String> list) {
        DeviceFirmwareUpdateFailDialog deviceFirmwareUpdateFailDialog = new DeviceFirmwareUpdateFailDialog();
        deviceFirmwareUpdateFailDialog.setArguments(new Bundle());
        deviceFirmwareUpdateFailDialog.Pc(list);
        return deviceFirmwareUpdateFailDialog;
    }

    private void Pc(List<String> list) {
        this.f15300e = list;
    }

    public void Rc(AppCompatActivity appCompatActivity) {
        try {
            show(appCompatActivity.getSupportFragmentManager(), f15295f);
        } catch (IllegalStateException e11) {
            r.g(f15295f, Log.getStackTraceString(e11));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.getWindow().requestFeature(1);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.dialog_firmware_update_failed, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f15298c = (TextView) view.findViewById(i.dialogText);
        this.f15299d = view.findViewById(i.deviceListContainerView);
        this.f15296a = (ListView) view.findViewById(i.deviceListView);
        Button button = (Button) view.findViewById(i.actionButton);
        this.f15297b = button;
        button.setOnClickListener(new a());
        Jc();
    }
}
