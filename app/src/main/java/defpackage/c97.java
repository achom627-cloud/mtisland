package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c97 extends qu4 {
    public final nm b;
    public final hd7 c;
    public final m53 d;
    public final z83 e;
    public final int f;
    public final boolean g;
    public final int h;
    public final int i;
    public final vv j;

    public c97(nm nmVar, hd7 hd7Var, m53 m53Var, z83 z83Var, int i, boolean z, int i2, int i3, vv vvVar) {
        this.b = nmVar;
        this.c = hd7Var;
        this.d = m53Var;
        this.e = z83Var;
        this.f = i;
        this.g = z;
        this.h = i2;
        this.i = i3;
        this.j = vvVar;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        f97 f97Var = new f97();
        f97Var.i0 = this.b;
        f97Var.j0 = this.c;
        f97Var.k0 = this.d;
        f97Var.l0 = this.e;
        f97Var.m0 = this.f;
        f97Var.n0 = this.g;
        f97Var.o0 = this.h;
        f97Var.p0 = this.i;
        f97Var.q0 = this.j;
        return f97Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c97)) {
            return false;
        }
        c97 c97Var = (c97) obj;
        return this.b.equals(c97Var.b) && oz3.d(this.c, c97Var.c) && oz3.d(this.d, c97Var.d) && this.e == c97Var.e && this.f == c97Var.f && this.g == c97Var.g && this.h == c97Var.h && this.i == c97Var.i;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:46:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        boolean z;
        nm nmVar;
        boolean zD;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z4;
        boolean z5;
        m53 m53Var;
        m53 m53Var2;
        int i5;
        int i6;
        vv vvVar;
        vv vvVar2;
        z83 z83Var;
        z83 z83Var2;
        f97 f97Var = (f97) ku4Var;
        hd7 hd7Var = f97Var.j0;
        boolean z6 = false;
        hd7 hd7Var2 = this.c;
        if (hd7Var2 != hd7Var) {
            if (!hd7Var2.a.b(hd7Var.a)) {
                z = true;
            }
            String str = f97Var.i0.V;
            nmVar = this.b;
            zD = oz3.d(str, nmVar.V);
            boolean zD2 = oz3.d(f97Var.i0.U, nmVar.U);
            if (zD || !zD2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f97Var.i0 = nmVar;
            }
            if (!zD) {
                f97Var.u0 = null;
            }
            z3 = !f97Var.j0.c(hd7Var2);
            f97Var.j0 = hd7Var2;
            i = f97Var.p0;
            i2 = this.i;
            if (i != i2) {
                f97Var.p0 = i2;
                z3 = true;
            }
            i3 = f97Var.o0;
            i4 = this.h;
            if (i3 != i4) {
                f97Var.o0 = i4;
                z3 = true;
            }
            z4 = f97Var.n0;
            z5 = this.g;
            if (z4 != z5) {
                f97Var.n0 = z5;
                z3 = true;
            }
            m53Var = f97Var.k0;
            m53Var2 = this.d;
            if (!oz3.d(m53Var, m53Var2)) {
                f97Var.k0 = m53Var2;
                z3 = true;
            }
            i5 = f97Var.m0;
            i6 = this.f;
            if (i5 != i6) {
                f97Var.m0 = i6;
                z3 = true;
            }
            vvVar = f97Var.q0;
            vvVar2 = this.j;
            if (!oz3.d(vvVar, vvVar2)) {
                f97Var.q0 = vvVar2;
                z3 = true;
            }
            z83Var = f97Var.l0;
            z83Var2 = this.e;
            if (z83Var != z83Var2) {
                f97Var.l0 = z83Var2;
                z6 = true;
            }
            if (z2 || z3 || z6) {
                yv4 yv4VarX0 = f97Var.X0();
                nm nmVar2 = f97Var.i0;
                hd7 hd7Var3 = f97Var.j0;
                m53 m53Var3 = f97Var.k0;
                int i7 = f97Var.m0;
                boolean z7 = f97Var.n0;
                int i8 = f97Var.o0;
                int i9 = f97Var.p0;
                vv vvVar3 = f97Var.q0;
                yv4VarX0.a = nmVar2;
                yv4VarX0.f(hd7Var3);
                yv4VarX0.b = m53Var3;
                yv4VarX0.c = i7;
                yv4VarX0.d = z7;
                yv4VarX0.e = i8;
                yv4VarX0.f = i9;
                yv4VarX0.g = null;
                yv4VarX0.h = vvVar3;
                yv4VarX0.s = (yv4VarX0.s << 2) | 2;
                yv4VarX0.m = null;
                yv4VarX0.o = null;
                yv4VarX0.q = -1;
                yv4VarX0.p = -1;
                yv4VarX0.r = null;
            }
            if (f97Var.h0) {
                if (z2 || (z && f97Var.t0 != null)) {
                    o1a.c(f97Var);
                }
                if (z2 || z3 || z6) {
                    k8a.b(f97Var);
                    df9.h(f97Var);
                }
                if (z) {
                    df9.h(f97Var);
                }
            }
            return;
        }
        hd7Var2.getClass();
        z = false;
        String str2 = f97Var.i0.V;
        nmVar = this.b;
        zD = oz3.d(str2, nmVar.V);
        boolean zD3 = oz3.d(f97Var.i0.U, nmVar.U);
        if (zD) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (z2) {
            f97Var.i0 = nmVar;
        }
        if (!zD) {
            f97Var.u0 = null;
        }
        z3 = !f97Var.j0.c(hd7Var2);
        f97Var.j0 = hd7Var2;
        i = f97Var.p0;
        i2 = this.i;
        if (i != i2) {
            f97Var.p0 = i2;
            z3 = true;
        }
        i3 = f97Var.o0;
        i4 = this.h;
        if (i3 != i4) {
            f97Var.o0 = i4;
            z3 = true;
        }
        z4 = f97Var.n0;
        z5 = this.g;
        if (z4 != z5) {
            f97Var.n0 = z5;
            z3 = true;
        }
        m53Var = f97Var.k0;
        m53Var2 = this.d;
        if (!oz3.d(m53Var, m53Var2)) {
            f97Var.k0 = m53Var2;
            z3 = true;
        }
        i5 = f97Var.m0;
        i6 = this.f;
        if (i5 != i6) {
            f97Var.m0 = i6;
            z3 = true;
        }
        vvVar = f97Var.q0;
        vvVar2 = this.j;
        if (!oz3.d(vvVar, vvVar2)) {
            f97Var.q0 = vvVar2;
            z3 = true;
        }
        z83Var = f97Var.l0;
        z83Var2 = this.e;
        if (z83Var != z83Var2) {
            f97Var.l0 = z83Var2;
            z6 = true;
        }
        if (z2) {
            yv4 yv4VarX1 = f97Var.X0();
            nm nmVar3 = f97Var.i0;
            hd7 hd7Var4 = f97Var.j0;
            m53 m53Var4 = f97Var.k0;
            int i10 = f97Var.m0;
            boolean z8 = f97Var.n0;
            int i11 = f97Var.o0;
            int i12 = f97Var.p0;
            vv vvVar4 = f97Var.q0;
            yv4VarX1.a = nmVar3;
            yv4VarX1.f(hd7Var4);
            yv4VarX1.b = m53Var4;
            yv4VarX1.c = i10;
            yv4VarX1.d = z8;
            yv4VarX1.e = i11;
            yv4VarX1.f = i12;
            yv4VarX1.g = null;
            yv4VarX1.h = vvVar4;
            yv4VarX1.s = (yv4VarX1.s << 2) | 2;
            yv4VarX1.m = null;
            yv4VarX1.o = null;
            yv4VarX1.q = -1;
            yv4VarX1.p = -1;
            yv4VarX1.r = null;
        } else {
            yv4 yv4VarX2 = f97Var.X0();
            nm nmVar4 = f97Var.i0;
            hd7 hd7Var5 = f97Var.j0;
            m53 m53Var5 = f97Var.k0;
            int i13 = f97Var.m0;
            boolean z9 = f97Var.n0;
            int i14 = f97Var.o0;
            int i15 = f97Var.p0;
            vv vvVar5 = f97Var.q0;
            yv4VarX2.a = nmVar4;
            yv4VarX2.f(hd7Var5);
            yv4VarX2.b = m53Var5;
            yv4VarX2.c = i13;
            yv4VarX2.d = z9;
            yv4VarX2.e = i14;
            yv4VarX2.f = i15;
            yv4VarX2.g = null;
            yv4VarX2.h = vvVar5;
            yv4VarX2.s = (yv4VarX2.s << 2) | 2;
            yv4VarX2.m = null;
            yv4VarX2.o = null;
            yv4VarX2.q = -1;
            yv4VarX2.p = -1;
            yv4VarX2.r = null;
        }
        if (f97Var.h0) {
            return;
        }
        if (z2) {
            o1a.c(f97Var);
        } else {
            o1a.c(f97Var);
        }
        if (z2) {
            k8a.b(f97Var);
            df9.h(f97Var);
        } else {
            k8a.b(f97Var);
            df9.h(f97Var);
        }
        if (z) {
            df9.h(f97Var);
        }
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + kq5.h(this.c, this.b.hashCode() * 31, 31)) * 31;
        z83 z83Var = this.e;
        return (((kq5.g(hi0.x(this.f, (iHashCode + (z83Var != null ? z83Var.hashCode() : 0)) * 31, 31), 31, this.g) + this.h) * 31) + this.i) * 28629151;
    }
}
