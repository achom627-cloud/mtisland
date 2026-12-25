package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ia7 {
    public final nm a;
    public final hd7 b;
    public final boolean e;
    public final dc2 g;
    public final m53 h;
    public kf1 j;
    public d64 k;
    public final int c = Integer.MAX_VALUE;
    public final int d = 1;
    public final int f = 1;
    public final List i = kr2.U;

    public ia7(nm nmVar, hd7 hd7Var, boolean z, dc2 dc2Var, m53 m53Var, int i) {
        this.a = nmVar;
        this.b = hd7Var;
        this.e = z;
        this.g = dc2Var;
        this.h = m53Var;
    }

    public final void a(d64 d64Var) {
        kf1 kf1Var = this.j;
        if (kf1Var == null || d64Var != this.k || kf1Var.c()) {
            this.k = d64Var;
            kf1Var = new kf1(this.a, haa.c(this.b, d64Var), this.i, this.g, this.h, this.e);
        }
        this.j = kf1Var;
    }
}
