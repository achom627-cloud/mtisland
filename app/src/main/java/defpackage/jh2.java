package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jh2 extends ku4 implements oi7, a64 {
    public jh2 i0;
    public jh2 j0;
    public long k0;

    @Override // defpackage.ku4
    public final void Q0() {
        this.j0 = null;
        this.i0 = null;
    }

    public final boolean X0() {
        jh2 jh2Var = this.i0;
        if (jh2Var != null) {
            return jh2Var.X0();
        }
        jh2 jh2Var2 = this.j0;
        if (jh2Var2 != null) {
            return jh2Var2.X0();
        }
        return false;
    }

    public final void Y0() {
        jh2 jh2Var = this.j0;
        if (jh2Var != null) {
            jh2Var.Y0();
            return;
        }
        jh2 jh2Var2 = this.i0;
        if (jh2Var2 != null) {
            jh2Var2.Y0();
        }
    }

    public final void Z0() {
        jh2 jh2Var = this.j0;
        if (jh2Var != null) {
            jh2Var.Z0();
        }
        jh2 jh2Var2 = this.i0;
        if (jh2Var2 != null) {
            jh2Var2.Z0();
        }
        this.i0 = null;
    }

    public final void a1(i86 i86Var) {
        oi7 oi7Var;
        jh2 jh2Var;
        jh2 jh2Var2 = this.i0;
        int i = 1;
        if (jh2Var2 == null || !ie9.d(jh2Var2, me9.d(i86Var))) {
            if (this.U.h0) {
                j26 j26Var = new j26();
                i18.i(this, new q20(i, j26Var, this, i86Var));
                oi7Var = (oi7) j26Var.U;
            } else {
                oi7Var = null;
            }
            jh2Var = (jh2) oi7Var;
        } else {
            jh2Var = jh2Var2;
        }
        if (jh2Var != null && jh2Var2 == null) {
            jh2Var.Y0();
            jh2Var.a1(i86Var);
            jh2 jh2Var3 = this.j0;
            if (jh2Var3 != null) {
                jh2Var3.Z0();
            }
        } else if (jh2Var == null && jh2Var2 != null) {
            jh2 jh2Var4 = this.j0;
            if (jh2Var4 != null) {
                jh2Var4.Y0();
                jh2Var4.a1(i86Var);
            }
            jh2Var2.Z0();
        } else if (!oz3.d(jh2Var, jh2Var2)) {
            if (jh2Var != null) {
                jh2Var.Y0();
                jh2Var.a1(i86Var);
            }
            if (jh2Var2 != null) {
                jh2Var2.Z0();
            }
        } else if (jh2Var != null) {
            jh2Var.a1(i86Var);
        } else {
            jh2 jh2Var5 = this.j0;
            if (jh2Var5 != null) {
                jh2Var5.a1(i86Var);
            }
        }
        this.i0 = jh2Var;
    }

    public final void b1() {
        jh2 jh2Var = this.j0;
        if (jh2Var != null) {
            jh2Var.b1();
            return;
        }
        jh2 jh2Var2 = this.i0;
        if (jh2Var2 != null) {
            jh2Var2.b1();
        }
    }

    @Override // defpackage.a64, defpackage.zn4
    public final void c(long j) {
        this.k0 = j;
    }

    @Override // defpackage.oi7
    public final Object t() {
        return tm9.X;
    }
}
