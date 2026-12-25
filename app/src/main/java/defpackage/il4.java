package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class il4 {
    public int U;
    public int V;
    public int W;
    public Object X;

    public il4() {
        if (z09.e0 == null) {
            z09.e0 = new z09(25);
        }
    }

    public int a(int i) {
        if (i < this.W) {
            return ((ByteBuffer) this.X).getShort(this.V + i);
        }
        return 0;
    }

    public void b() {
        if (((jl4) this.X).b0 == this.W) {
            return;
        }
        ev2.b();
    }

    public void c() {
        while (true) {
            int i = this.U;
            jl4 jl4Var = (jl4) this.X;
            if (i >= jl4Var.Z || jl4Var.W[i] >= 0) {
                return;
            } else {
                this.U = i + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.U < ((jl4) this.X).Z;
    }

    public void remove() {
        jl4 jl4Var = (jl4) this.X;
        b();
        if (this.V == -1) {
            ev2.r("Call next() before removing element from the iterator.");
            return;
        }
        jl4Var.c();
        jl4Var.k(this.V);
        this.V = -1;
        this.W = jl4Var.b0;
    }
}
