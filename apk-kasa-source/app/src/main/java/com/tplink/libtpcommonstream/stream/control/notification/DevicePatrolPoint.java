package com.tplink.libtpcommonstream.stream.control.notification;

import com.google.firebase.analytics.FirebaseAnalytics;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DevicePatrolPoint {

    @c(FirebaseAnalytics.Param.INDEX)
    int patrolPointIndex;

    public int getPatrolPointIndex() {
        return this.patrolPointIndex;
    }

    public void setPatrolPointIndex(int patrolPointIndex) {
        this.patrolPointIndex = patrolPointIndex;
    }
}
