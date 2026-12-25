package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gl4 extends il4 implements Iterator, h34 {
    public final /* synthetic */ int Y;

    public gl4(jl4 jl4Var, int i) {
        this.Y = i;
        jl4Var.getClass();
        this.X = jl4Var;
        this.V = -1;
        this.W = jl4Var.b0;
        c();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.Y) {
            case 0:
                b();
                int i = this.U;
                jl4 jl4Var = (jl4) this.X;
                if (i >= jl4Var.Z) {
                    e83.b();
                    return null;
                }
                this.U = i + 1;
                this.V = i;
                hl4 hl4Var = new hl4(jl4Var, i);
                c();
                return hl4Var;
            case 1:
                b();
                int i2 = this.U;
                jl4 jl4Var2 = (jl4) this.X;
                if (i2 >= jl4Var2.Z) {
                    e83.b();
                    return null;
                }
                this.U = i2 + 1;
                this.V = i2;
                Object obj = jl4Var2.U[i2];
                c();
                return obj;
            default:
                b();
                int i3 = this.U;
                jl4 jl4Var3 = (jl4) this.X;
                if (i3 >= jl4Var3.Z) {
                    e83.b();
                    return null;
                }
                this.U = i3 + 1;
                this.V = i3;
                Object[] objArr = jl4Var3.V;
                objArr.getClass();
                Object obj2 = objArr[this.V];
                c();
                return obj2;
        }
    }
}
