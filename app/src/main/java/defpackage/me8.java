package defpackage;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum me8 {
    W("OK"),
    X("CANCELLED"),
    Y("UNKNOWN"),
    Z("INVALID_ARGUMENT"),
    a0("DEADLINE_EXCEEDED"),
    b0("NOT_FOUND"),
    c0("ALREADY_EXISTS"),
    d0("PERMISSION_DENIED"),
    e0("RESOURCE_EXHAUSTED"),
    f0("FAILED_PRECONDITION"),
    g0("ABORTED"),
    h0("OUT_OF_RANGE"),
    i0("UNIMPLEMENTED"),
    j0("INTERNAL"),
    k0("UNAVAILABLE"),
    l0("DATA_LOSS"),
    m0("UNAUTHENTICATED");

    public final int U;
    public final byte[] V;

    me8(String str) {
        this.U = i;
        this.V = Integer.toString(i).getBytes(StandardCharsets.US_ASCII);
    }

    public final pe8 a() {
        return (pe8) pe8.d.get(this.U);
    }
}
