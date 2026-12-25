package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jy2 implements ft6 {
    public final /* synthetic */ int U = 1;
    public boolean V;
    public final Object W;
    public final Object X;

    public jy2(dm3 dm3Var) {
        this.X = dm3Var;
        this.W = new a73(((i06) dm3Var.c.X).U.j());
    }

    @Override // defpackage.ft6
    public final void a0(long j, c90 c90Var) throws EOFException {
        int i = this.U;
        Object obj = this.X;
        switch (i) {
            case 0:
                if (this.V) {
                    c90Var.skip(j);
                } else {
                    try {
                        ((ft6) this.W).a0(j, c90Var);
                    } catch (IOException e) {
                        this.V = true;
                        ((ip1) obj).n(e);
                        return;
                    }
                }
                break;
            default:
                if (!this.V) {
                    l18.a(c90Var.V, 0L, j);
                    ((i06) ((dm3) obj).c.X).a0(j, c90Var);
                } else {
                    ev2.r("closed");
                }
                break;
        }
    }

    @Override // defpackage.ft6, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        int i = this.U;
        Object obj = this.W;
        Object obj2 = this.X;
        switch (i) {
            case 0:
                try {
                    ((ft6) obj).close();
                } catch (IOException e) {
                    this.V = true;
                    ((ip1) obj2).n(e);
                    return;
                }
                break;
            default:
                dm3 dm3Var = (dm3) obj2;
                if (!this.V) {
                    this.V = true;
                    ((i06) dm3Var.c.X).flush();
                    a73 a73Var = (a73) obj;
                    cf7 cf7Var = a73Var.e;
                    a73Var.e = cf7.d;
                    cf7Var.a();
                    cf7Var.b();
                    dm3Var.d = 3;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ft6, java.io.Flushable
    public final void flush() {
        int i = this.U;
        Object obj = this.X;
        switch (i) {
            case 0:
                try {
                    ((ft6) this.W).flush();
                } catch (IOException e) {
                    this.V = true;
                    ((ip1) obj).n(e);
                    return;
                }
                break;
            default:
                if (!this.V) {
                    ((i06) ((dm3) obj).c.X).flush();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ft6
    public final cf7 j() {
        switch (this.U) {
            case 0:
                return ((ft6) this.W).j();
            default:
                return (a73) this.W;
        }
    }

    public jy2(ft6 ft6Var, ip1 ip1Var) {
        this.W = ft6Var;
        this.X = ip1Var;
    }
}
