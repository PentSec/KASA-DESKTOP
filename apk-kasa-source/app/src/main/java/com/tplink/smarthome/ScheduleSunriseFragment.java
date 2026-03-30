package com.tplink.smarthome;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.fragment.TPFragment;
import u7.j;

/* JADX INFO: loaded from: classes6.dex */
public class ScheduleSunriseFragment extends TPFragment {
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(j.fragment_schedule_sunrise, viewGroup, false);
    }
}
