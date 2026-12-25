package defpackage;

import java.time.Duration;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xa3 extends Exception {
    public final int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa3(Throwable th) {
        super(kq5.q(new StringBuilder("This feature is not available on this device. It is due to either the device not supporting it or the latest configuration file has not been downloaded.".length() + String.valueOf(8).length() + 13), "[ErrorCode 8] ", "This feature is not available on this device. It is due to either the device not supporting it or the latest configuration file has not been downloaded."), th);
        Duration duration = Duration.ZERO;
        this.U = 8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa3(int i, String str, Throwable th) {
        super(str, th);
        Duration duration = Duration.ZERO;
        this.U = i;
    }
}
