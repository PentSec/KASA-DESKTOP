package com.tplink.libtpappcommonmedia.bean.stream;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface MediaType {
    public static final int DOUBLE_TALK = 2;
    public static final int LIVE = 0;
    public static final int PICTURE = 3;
    public static final int USR_AUDIO = 4;
    public static final int VOD = 1;
    public static final int VOD_FILE = 5;
}
