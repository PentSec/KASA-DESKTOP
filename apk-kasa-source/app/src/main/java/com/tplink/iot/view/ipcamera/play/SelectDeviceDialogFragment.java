package com.tplink.iot.view.ipcamera.play;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.iot.databinding.DialogSelectDeviceBinding;
import com.tplink.iot.viewmodel.ipcamera.play.SelectDeviceViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class SelectDeviceDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f52382f = "SelectDeviceDialogFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SelectDeviceViewModel f52383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    RecyclerView f52384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    DataBindingListAdapter f52385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    b f52386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f52387e;

    class a extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52388a;

        a() {
            this.f52388a = wb0.a.a(SelectDeviceDialogFragment.this.getContext(), 0.5f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            if (recyclerView.getChildAdapterPosition(view) != 0) {
                rect.set(0, 0, 0, this.f52388a);
            } else {
                int i11 = this.f52388a;
                rect.set(0, i11, 0, i11);
            }
        }
    }

    interface b {
        void a(ArrayList<String> arrayList, ArrayList<String> arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Tc(View view, int i11) {
        this.f52383a.t(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Uc(View view) {
        b bVar = this.f52386d;
        if (bVar != null) {
            bVar.a(this.f52383a.z(), this.f52383a.C());
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Vc(View view) {
        for (SelectDeviceViewModel.a aVar : this.f52383a.A()) {
            if (!aVar.f59385g.get()) {
                this.f52383a.u(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wc(x40.f fVar) {
        int iK = this.f52383a.K((String) fVar.a());
        if (iK < 0 || iK >= this.f52383a.A().size()) {
            return;
        }
        this.f52385c.notifyItemChanged(iK);
    }

    private void Yc() {
        for (Map.Entry<String, MutableLiveData<x40.f<String>>> entry : this.f52383a.f59375d.entrySet()) {
            LiveMediaAPI.previewCapture(entry.getKey(), entry.getValue());
        }
    }

    private void Zc() {
        Iterator<Map.Entry<String, MutableLiveData<x40.f<String>>>> it = this.f52383a.f59375d.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.g4
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f52633a.Wc((x40.f) obj);
                }
            });
        }
    }

    private int gd(Context context, float f11) {
        return Math.round(TypedValue.applyDimension(2, f11, context.getResources().getDisplayMetrics()));
    }

    void cd(b bVar) {
        this.f52386d = bVar;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f52383a = (SelectDeviceViewModel) ViewModelProviders.of(this).get(SelectDeviceViewModel.class);
        if (getArguments() != null) {
            this.f52383a.E(getArguments().getStringArrayList("added_mac_list"), getArguments().getString("persisted_mac"));
        }
        Paint paint = new Paint();
        paint.setTextSize(gd(getContext(), 14.0f));
        String string = getResources().getString(R.string.select_all);
        String string2 = getResources().getString(R.string.select_camera);
        SelectDeviceViewModel selectDeviceViewModel = this.f52383a;
        String strY = selectDeviceViewModel.y(((Integer) g80.i.f(selectDeviceViewModel.f59376e, 0)).intValue());
        float fMeasureText = paint.measureText(string);
        float fMeasureText2 = paint.measureText(string2);
        float fMeasureText3 = paint.measureText(strY);
        if (fMeasureText <= fMeasureText3) {
            fMeasureText = fMeasureText3;
        }
        this.f52387e = ((int) ((fMeasureText * 2.0f) + fMeasureText2 + wb0.a.a(getContext(), 90.0f))) + 1;
        Zc();
        Yc();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        getDialog().requestWindowFeature(1);
        DialogSelectDeviceBinding dialogSelectDeviceBinding = (DialogSelectDeviceBinding) DataBindingUtil.inflate(layoutInflater, R.layout.dialog_select_device, viewGroup, true);
        dialogSelectDeviceBinding.setLifecycleOwner(this);
        dialogSelectDeviceBinding.d(this.f52383a);
        this.f52384b = dialogSelectDeviceBinding.f30995b;
        DataBindingListAdapter dataBindingListAdapter = new DataBindingListAdapter(R.layout.item_camera_select_device_full_screen, new int[]{63, 23}, new int[]{63}, this.f52383a.A(), new gp.d() { // from class: com.tplink.iot.view.ipcamera.play.d4
            @Override // gp.d
            public final void c(View view, int i11) {
                this.f52523a.Tc(view, i11);
            }
        });
        this.f52385c = dataBindingListAdapter;
        dataBindingListAdapter.B(this);
        this.f52384b.setAdapter(this.f52385c);
        this.f52384b.addItemDecoration(new a());
        dialogSelectDeviceBinding.f30994a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.e4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52562a.Uc(view);
            }
        });
        dialogSelectDeviceBinding.f30996c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.f4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52572a.Vc(view);
            }
        });
        return dialogSelectDeviceBinding.getRoot();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            window.setBackgroundDrawable(new ColorDrawable(0));
            DisplayMetrics displayMetrics = new DisplayMetrics();
            window.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i11 = ((int) (((double) displayMetrics.widthPixels) * 0.5d)) + 1;
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = GravityCompat.END;
            int i12 = this.f52387e;
            if (i11 <= i12) {
                i11 = i12;
            }
            attributes.width = i11;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
    }
}
