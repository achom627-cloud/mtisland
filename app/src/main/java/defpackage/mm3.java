package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mm3 implements ix6 {
    public final s90 U;
    public int V;
    public int W;
    public int X;
    public int Y;

    public mm3(s90 s90Var) {
        s90Var.getClass();
        this.U = s90Var;
    }

    @Override // defpackage.ix6
    public final long K(long j, c90 c90Var) throws IOException {
        int i;
        int i2;
        c90Var.getClass();
        do {
            int i3 = this.X;
            s90 s90Var = this.U;
            if (i3 == 0) {
                s90Var.skip(this.Y);
                this.Y = 0;
                if ((this.V & 4) == 0) {
                    i = this.W;
                    int iM = l18.m(s90Var);
                    this.X = iM;
                    int i4 = s90Var.readByte() & 255;
                    this.V = s90Var.readByte() & 255;
                    Logger logger = nm3.X;
                    if (logger.isLoggable(Level.FINE)) {
                        ic0 ic0Var = em3.a;
                        logger.fine(em3.b(true, this.W, iM, i4, this.V));
                    }
                    i2 = s90Var.readInt() & Integer.MAX_VALUE;
                    this.W = i2;
                    if (i4 != 9) {
                        throw new IOException(i4 + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long jK = s90Var.K(Math.min(j, i3), c90Var);
                if (jK != -1) {
                    this.X -= (int) jK;
                    return jK;
                }
            }
            return -1L;
        } while (i2 == i);
        e83.i("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return this.U.j();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
