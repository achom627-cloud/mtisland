package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class zz3 extends IOException {
    public boolean U;

    public static zz3 a() {
        return new zz3("Protocol message had invalid UTF-8.");
    }

    public static xz3 b() {
        return new xz3("Protocol message tag had invalid wire type.");
    }

    public static zz3 c() {
        return new zz3("CodedInputStream encountered a malformed varint.");
    }

    public static zz3 d() {
        return new zz3("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static zz3 e() {
        return new zz3("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
