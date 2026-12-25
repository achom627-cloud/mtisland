package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class su3 extends qu4 {
    public final boolean b;
    public final boolean c;
    public final nx4 d;
    public final ma7 e;
    public final mo6 f;

    public su3(boolean z, boolean z2, nx4 nx4Var, ma7 ma7Var, mo6 mo6Var) {
        this.b = z;
        this.c = z2;
        this.d = nx4Var;
        this.e = ma7Var;
        this.f = mo6Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new uu3(this.b, this.c, this.d, this.e, this.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su3)) {
            return false;
        }
        su3 su3Var = (su3) obj;
        return this.b == su3Var.b && this.c == su3Var.c && oz3.d(this.d, su3Var.d) && this.e.equals(su3Var.e) && oz3.d(this.f, su3Var.f) && ch2.b(2.0f, 2.0f) && ch2.b(1.0f, 1.0f);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        boolean z;
        uu3 uu3Var = (uu3) ku4Var;
        boolean z2 = uu3Var.k0;
        boolean z3 = this.b;
        boolean z4 = true;
        if (z2 != z3) {
            uu3Var.k0 = z3;
            z = true;
        } else {
            z = false;
        }
        boolean z5 = uu3Var.l0;
        boolean z6 = this.c;
        if (z5 != z6) {
            uu3Var.l0 = z6;
            z = true;
        }
        nx4 nx4Var = uu3Var.m0;
        nx4 nx4Var2 = this.d;
        if (nx4Var != nx4Var2) {
            uu3Var.m0 = nx4Var2;
            dz6 dz6Var = uu3Var.q0;
            rp1 rp1Var = null;
            if (dz6Var != null) {
                dz6Var.m(null);
            }
            uu3Var.q0 = t7a.e(uu3Var.L0(), null, null, new tu3(uu3Var, rp1Var, 3), 3);
        }
        ma7 ma7Var = uu3Var.r0;
        ma7 ma7Var2 = this.e;
        if (!oz3.d(ma7Var, ma7Var2)) {
            uu3Var.r0 = ma7Var2;
            z = true;
        }
        mo6 mo6Var = uu3Var.t0;
        mo6 mo6Var2 = this.f;
        if (!oz3.d(mo6Var, mo6Var2)) {
            if (!oz3.d(uu3Var.t0, mo6Var2)) {
                uu3Var.t0 = mo6Var2;
                uu3Var.v0.X0();
            }
            z = true;
        }
        if (!ch2.b(uu3Var.n0, 2.0f)) {
            uu3Var.n0 = 2.0f;
            z = true;
        }
        if (ch2.b(uu3Var.o0, 1.0f)) {
            z4 = z;
        } else {
            uu3Var.o0 = 1.0f;
        }
        if (z4) {
            uu3Var.b1();
        }
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + kq5.g(Boolean.hashCode(this.b) * 31, 31, this.c)) * 31)) * 31;
        mo6 mo6Var = this.f;
        return Float.hashCode(1.0f) + kq5.d(2.0f, (iHashCode + (mo6Var == null ? 0 : mo6Var.hashCode())) * 31, 31);
    }

    public final String toString() {
        String strC = ch2.c(2.0f);
        String strC2 = ch2.c(1.0f);
        StringBuilder sb = new StringBuilder("IndicatorLineElement(enabled=");
        sb.append(this.b);
        sb.append(", isError=");
        sb.append(this.c);
        sb.append(", interactionSource=");
        sb.append(this.d);
        sb.append(", colors=");
        sb.append(this.e);
        sb.append(", textFieldShape=");
        sb.append(this.f);
        sb.append(", focusedIndicatorLineThickness=");
        sb.append(strC);
        sb.append(", unfocusedIndicatorLineThickness=");
        return kq5.q(sb, strC2, ")");
    }
}
