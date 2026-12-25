package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sc4 implements fy7 {
    public final fy7 a;
    public final int b;

    public sc4(fy7 fy7Var, int i) {
        this.a = fy7Var;
        this.b = i;
    }

    @Override // defpackage.fy7
    public final int a(dc2 dc2Var) {
        if ((this.b & 32) != 0) {
            return this.a.a(dc2Var);
        }
        return 0;
    }

    @Override // defpackage.fy7
    public final int b(dc2 dc2Var) {
        if ((this.b & 16) != 0) {
            return this.a.b(dc2Var);
        }
        return 0;
    }

    @Override // defpackage.fy7
    public final int c(dc2 dc2Var, d64 d64Var) {
        if (((d64Var == d64.U ? 4 : 1) & this.b) != 0) {
            return this.a.c(dc2Var, d64Var);
        }
        return 0;
    }

    @Override // defpackage.fy7
    public final int d(dc2 dc2Var, d64 d64Var) {
        if (((d64Var == d64.U ? 8 : 2) & this.b) != 0) {
            return this.a.d(dc2Var, d64Var);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sc4)) {
            return false;
        }
        sc4 sc4Var = (sc4) obj;
        return oz3.d(this.a, sc4Var.a) && this.b == sc4Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.b;
        int i2 = g59.c;
        if ((i & i2) == i2) {
            g59.b(sb, "Start");
        }
        int i3 = g59.e;
        if ((i & i3) == i3) {
            g59.b(sb, "Left");
        }
        if ((i & 16) == 16) {
            g59.b(sb, "Top");
        }
        int i4 = g59.d;
        if ((i & i4) == i4) {
            g59.b(sb, "End");
        }
        int i5 = g59.f;
        if ((i & i5) == i5) {
            g59.b(sb, "Right");
        }
        if ((i & 32) == 32) {
            g59.b(sb, "Bottom");
        }
        return "(" + this.a + " only " + kq5.o("WindowInsetsSides(", sb.toString(), ")") + ")";
    }
}
