package com.tplink.iot.kasahome.dialog;

import android.os.Bundle;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaGroupOfflineDeviceActionSheet.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00062\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/iot/kasahome/dialog/KasaGroupOfflineDeviceActionSheet;", "Lcom/tplink/iot/kasahome/dialog/KasaHomeOfflineDeviceActionSheet;", "Lpf0/j;", "initView", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaGroupOfflineDeviceActionSheet extends KasaHomeOfflineDeviceActionSheet {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f45726r = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasahome.dialog.KasaGroupOfflineDeviceActionSheet$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaGroupOfflineDeviceActionSheet.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasahome/dialog/KasaGroupOfflineDeviceActionSheet$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/kasahome/dialog/KasaGroupOfflineDeviceActionSheet;", "a", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final KasaGroupOfflineDeviceActionSheet a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            KasaGroupOfflineDeviceActionSheet kasaGroupOfflineDeviceActionSheet = new KasaGroupOfflineDeviceActionSheet();
            kasaGroupOfflineDeviceActionSheet.setArguments(bundle);
            return kasaGroupOfflineDeviceActionSheet;
        }

        private Companion() {
        }
    }

    public static final KasaGroupOfflineDeviceActionSheet Od(String str) {
        return INSTANCE.a(str);
    }

    @Override // com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f45726r.clear();
    }

    @Override // com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        super.initView();
        getMBinding().f32925g.setVisibility(8);
    }

    @Override // com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
