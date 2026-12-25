package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n40 implements ft6 {
    @Override // defpackage.ft6
    public final void a0(long j, c90 c90Var) throws EOFException {
        c90Var.skip(j);
    }

    @Override // defpackage.ft6
    public final cf7 j() {
        return cf7.d;
    }

    @Override // defpackage.ft6, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
    }

    @Override // defpackage.ft6, java.io.Flushable
    public final void flush() {
    }
}
