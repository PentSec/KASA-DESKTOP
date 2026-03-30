package io.netty.handler.codec.spdy;

import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public interface SpdySettingsFrame extends a {
    public static final int SETTINGS_CLIENT_CERTIFICATE_VECTOR_SIZE = 8;
    public static final int SETTINGS_CURRENT_CWND = 5;
    public static final int SETTINGS_DOWNLOAD_BANDWIDTH = 2;
    public static final int SETTINGS_DOWNLOAD_RETRANS_RATE = 6;
    public static final int SETTINGS_INITIAL_WINDOW_SIZE = 7;
    public static final int SETTINGS_MAX_CONCURRENT_STREAMS = 4;
    public static final int SETTINGS_MINOR_VERSION = 0;
    public static final int SETTINGS_ROUND_TRIP_TIME = 3;
    public static final int SETTINGS_UPLOAD_BANDWIDTH = 1;

    boolean clearPreviouslyPersistedSettings();

    int getValue(int i11);

    Set<Integer> ids();

    boolean isPersistValue(int i11);

    boolean isPersisted(int i11);

    boolean isSet(int i11);

    SpdySettingsFrame removeValue(int i11);

    SpdySettingsFrame setClearPreviouslyPersistedSettings(boolean z11);

    SpdySettingsFrame setPersistValue(int i11, boolean z11);

    SpdySettingsFrame setPersisted(int i11, boolean z11);

    SpdySettingsFrame setValue(int i11, int i12);

    SpdySettingsFrame setValue(int i11, int i12, boolean z11, boolean z12);
}
