package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i06 implements r90 {
    public final ft6 U;
    public final c90 V;
    public boolean W;

    public i06(ft6 ft6Var) {
        ft6Var.getClass();
        this.U = ft6Var;
        this.V = new c90();
    }

    @Override // defpackage.ft6
    public final void a0(long j, c90 c90Var) {
        c90Var.getClass();
        if (this.W) {
            ev2.r("closed");
        } else {
            this.V.a0(j, c90Var);
            g();
        }
    }

    @Override // defpackage.ft6, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws Throwable {
        ft6 ft6Var = this.U;
        if (this.W) {
            return;
        }
        c90 c90Var = this.V;
        long j = c90Var.V;
        if (j > 0) {
            ft6Var.a0(j, c90Var);
        }
        th = null;
        try {
            ft6Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.W = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.r90
    public final r90 f0(ic0 ic0Var) {
        ic0Var.getClass();
        if (this.W) {
            ev2.r("closed");
            return null;
        }
        this.V.V(ic0Var);
        g();
        return this;
    }

    @Override // defpackage.r90, defpackage.ft6, java.io.Flushable
    public final void flush() {
        if (this.W) {
            ev2.r("closed");
            return;
        }
        c90 c90Var = this.V;
        long j = c90Var.V;
        ft6 ft6Var = this.U;
        if (j > 0) {
            ft6Var.a0(j, c90Var);
        }
        ft6Var.flush();
    }

    public final r90 g() {
        if (this.W) {
            ev2.r("closed");
            return null;
        }
        c90 c90Var = this.V;
        long jH = c90Var.h();
        if (jH > 0) {
            this.U.a0(jH, c90Var);
        }
        return this;
    }

    public final r90 h(long j) {
        if (this.W) {
            ev2.r("closed");
            return null;
        }
        this.V.d0(j);
        g();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.W;
    }

    @Override // defpackage.ft6
    public final cf7 j() {
        return this.U.j();
    }

    @Override // defpackage.r90
    public final r90 n0(String str) {
        str.getClass();
        if (this.W) {
            ev2.r("closed");
            return null;
        }
        this.V.u0(str);
        g();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.U + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.W) {
            ev2.r("closed");
            return 0;
        }
        int iWrite = this.V.write(byteBuffer);
        g();
        return iWrite;
    }

    @Override // defpackage.r90
    public final r90 writeByte(int i) {
        if (this.W) {
            ev2.r("closed");
            return null;
        }
        this.V.b0(i);
        g();
        return this;
    }

    @Override // defpackage.r90
    public final r90 writeInt(int i) {
        if (this.W) {
            ev2.r("closed");
            return null;
        }
        this.V.o0(i);
        g();
        return this;
    }

    @Override // defpackage.r90
    public final r90 writeShort(int i) {
        if (this.W) {
            ev2.r("closed");
            return null;
        }
        this.V.s0(i);
        g();
        return this;
    }

    @Override // defpackage.r90
    public final r90 write(byte[] bArr) {
        if (!this.W) {
            this.V.write(bArr, 0, bArr.length);
            g();
            return this;
        }
        ev2.r("closed");
        return null;
    }
}
