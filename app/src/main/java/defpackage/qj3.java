package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class qj3 extends qu4 {
    public final hd7 b;
    public final int c;
    public final int d;

    public qj3(hd7 hd7Var, int i, int i2) {
        this.b = hd7Var;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        sj3 sj3Var = new sj3();
        sj3Var.i0 = this.b;
        sj3Var.j0 = this.c;
        sj3Var.k0 = this.d;
        sj3Var.m0 = -1;
        sj3Var.n0 = -1;
        return sj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qj3)) {
            return false;
        }
        qj3 qj3Var = (qj3) obj;
        return oz3.d(this.b, qj3Var.b) && this.c == qj3Var.c && this.d == qj3Var.d;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        sj3 sj3Var = (sj3) ku4Var;
        hd7 hd7Var = sj3Var.i0;
        hd7 hd7Var2 = this.b;
        boolean zD = oz3.d(hd7Var, hd7Var2);
        int i = this.c;
        int i2 = this.d;
        if (zD && sj3Var.j0 == i && sj3Var.k0 == i2) {
            return;
        }
        sj3Var.i0 = hd7Var2;
        sj3Var.j0 = i;
        sj3Var.k0 = i2;
        sj3Var.o0 = haa.c(hd7Var2, x99.h(sj3Var).t0);
        sj3Var.l0 = true;
        k8a.b(sj3Var);
    }

    public final int hashCode() {
        return (((this.b.hashCode() * 31) + this.c) * 31) + this.d;
    }
}
