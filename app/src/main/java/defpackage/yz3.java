package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class yz3 extends IOException {
    public boolean U;

    public static yz3 a() {
        return new yz3("Protocol message contained an invalid tag (zero).");
    }

    public static yz3 b() {
        return new yz3("Protocol message had invalid UTF-8.");
    }

    public static wz3 c() {
        return new wz3("Protocol message tag had invalid wire type.");
    }

    public static yz3 d() {
        return new yz3("CodedInputStream encountered a malformed varint.");
    }

    public static yz3 e() {
        return new yz3("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static yz3 f() {
        return new yz3("Failed to parse the message.");
    }

    public static yz3 g() {
        return new yz3("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
