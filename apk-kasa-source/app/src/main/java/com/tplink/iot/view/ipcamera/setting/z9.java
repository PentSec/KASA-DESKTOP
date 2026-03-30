package com.tplink.iot.view.ipcamera.setting;

import androidx.databinding.BindingAdapter;
import com.tplink.iot.widget.camerasetting.SimpleProcessBarNewIpc;
import com.tplink.libtapocameranetwork.model.SdCardStatus;

/* JADX INFO: compiled from: ProgressBarBindingAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class z9 {
    @BindingAdapter({"percent"})
    public static void a(SimpleProcessBarNewIpc simpleProcessBarNewIpc, int i11) {
        simpleProcessBarNewIpc.setProcess(i11);
    }

    @BindingAdapter({"status"})
    public static void b(SimpleProcessBarNewIpc simpleProcessBarNewIpc, SdCardStatus sdCardStatus) {
        simpleProcessBarNewIpc.setStatus(sdCardStatus);
    }
}
