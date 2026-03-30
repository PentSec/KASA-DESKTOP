package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.annotation.StringRes;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;

/* JADX INFO: compiled from: NotificationUtil.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public final class b0 {
    public static void a(Context context, String id2, @StringRes int nameResourceId, @StringRes int descriptionResourceId, int importance) {
        if (s0.f6669a >= 26) {
            NotificationManager notificationManager = (NotificationManager) a.e((NotificationManager) context.getSystemService(StreamControlType.NOTIFICATION));
            NotificationChannel notificationChannel = new NotificationChannel(id2, context.getString(nameResourceId), importance);
            if (descriptionResourceId != 0) {
                notificationChannel.setDescription(context.getString(descriptionResourceId));
            }
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }
}
