package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dd7 extends qu4 {
    public final String b;
    public final hd7 c;
    public final m53 d;
    public final int e;
    public final boolean f;
    public final int g;
    public final int h;

    public dd7(String str, hd7 hd7Var, m53 m53Var, int i, boolean z, int i2, int i3) {
        this.b = str;
        this.c = hd7Var;
        this.d = m53Var;
        this.e = i;
        this.f = z;
        this.g = i2;
        this.h = i3;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        gd7 gd7Var = new gd7();
        gd7Var.i0 = this.b;
        gd7Var.j0 = this.c;
        gd7Var.k0 = this.d;
        gd7Var.l0 = this.e;
        gd7Var.m0 = this.f;
        gd7Var.n0 = this.g;
        gd7Var.o0 = this.h;
        return gd7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dd7)) {
            return false;
        }
        dd7 dd7Var = (dd7) obj;
        return oz3.d(this.b, dd7Var.b) && oz3.d(this.c, dd7Var.c) && oz3.d(this.d, dd7Var.d) && this.e == dd7Var.e && this.f == dd7Var.f && this.g == dd7Var.g && this.h == dd7Var.h;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        boolean z;
        String str;
        String str2;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z3;
        boolean z4;
        m53 m53Var;
        m53 m53Var2;
        int i5;
        int i6;
        gd7 gd7Var = (gd7) ku4Var;
        gd7Var.getClass();
        hd7 hd7Var = gd7Var.j0;
        boolean z5 = false;
        boolean z6 = true;
        hd7 hd7Var2 = this.c;
        if (hd7Var2 != hd7Var) {
            if (!hd7Var2.a.b(hd7Var.a)) {
                z = true;
            }
            str = gd7Var.i0;
            str2 = this.b;
            if (!oz3.d(str, str2)) {
                gd7Var.i0 = str2;
                gd7Var.s0 = null;
                z5 = true;
            }
            z2 = !gd7Var.j0.c(hd7Var2);
            gd7Var.j0 = hd7Var2;
            i = gd7Var.o0;
            i2 = this.h;
            if (i != i2) {
                gd7Var.o0 = i2;
                z2 = true;
            }
            i3 = gd7Var.n0;
            i4 = this.g;
            if (i3 != i4) {
                gd7Var.n0 = i4;
                z2 = true;
            }
            z3 = gd7Var.m0;
            z4 = this.f;
            if (z3 != z4) {
                gd7Var.m0 = z4;
                z2 = true;
            }
            m53Var = gd7Var.k0;
            m53Var2 = this.d;
            if (!oz3.d(m53Var, m53Var2)) {
                gd7Var.k0 = m53Var2;
                z2 = true;
            }
            i5 = gd7Var.l0;
            i6 = this.e;
            if (i5 == i6) {
                z6 = z2;
            } else {
                gd7Var.l0 = i6;
            }
            if (z5 || z6) {
                xh5 xh5VarX0 = gd7Var.X0();
                String str3 = gd7Var.i0;
                hd7 hd7Var3 = gd7Var.j0;
                m53 m53Var3 = gd7Var.k0;
                int i7 = gd7Var.l0;
                boolean z7 = gd7Var.m0;
                int i8 = gd7Var.n0;
                int i9 = gd7Var.o0;
                xh5VarX0.a = str3;
                xh5VarX0.b = hd7Var3;
                xh5VarX0.c = m53Var3;
                xh5VarX0.d = i7;
                xh5VarX0.e = z7;
                xh5VarX0.f = i8;
                xh5VarX0.g = i9;
                xh5VarX0.s = (xh5VarX0.s << 2) | 2;
                xh5VarX0.c();
            }
            if (gd7Var.h0) {
                if (z5 || (z && gd7Var.r0 != null)) {
                    o1a.c(gd7Var);
                }
                if (z5 || z6) {
                    k8a.b(gd7Var);
                    df9.h(gd7Var);
                }
                if (z) {
                    df9.h(gd7Var);
                }
            }
            return;
        }
        hd7Var2.getClass();
        z = false;
        str = gd7Var.i0;
        str2 = this.b;
        if (!oz3.d(str, str2)) {
            gd7Var.i0 = str2;
            gd7Var.s0 = null;
            z5 = true;
        }
        z2 = !gd7Var.j0.c(hd7Var2);
        gd7Var.j0 = hd7Var2;
        i = gd7Var.o0;
        i2 = this.h;
        if (i != i2) {
            gd7Var.o0 = i2;
            z2 = true;
        }
        i3 = gd7Var.n0;
        i4 = this.g;
        if (i3 != i4) {
            gd7Var.n0 = i4;
            z2 = true;
        }
        z3 = gd7Var.m0;
        z4 = this.f;
        if (z3 != z4) {
            gd7Var.m0 = z4;
            z2 = true;
        }
        m53Var = gd7Var.k0;
        m53Var2 = this.d;
        if (!oz3.d(m53Var, m53Var2)) {
            gd7Var.k0 = m53Var2;
            z2 = true;
        }
        i5 = gd7Var.l0;
        i6 = this.e;
        if (i5 == i6) {
            z6 = z2;
        } else {
            gd7Var.l0 = i6;
        }
        if (z5) {
            xh5 xh5VarX1 = gd7Var.X0();
            String str4 = gd7Var.i0;
            hd7 hd7Var4 = gd7Var.j0;
            m53 m53Var4 = gd7Var.k0;
            int i10 = gd7Var.l0;
            boolean z8 = gd7Var.m0;
            int i11 = gd7Var.n0;
            int i12 = gd7Var.o0;
            xh5VarX1.a = str4;
            xh5VarX1.b = hd7Var4;
            xh5VarX1.c = m53Var4;
            xh5VarX1.d = i10;
            xh5VarX1.e = z8;
            xh5VarX1.f = i11;
            xh5VarX1.g = i12;
            xh5VarX1.s = (xh5VarX1.s << 2) | 2;
            xh5VarX1.c();
        } else {
            xh5 xh5VarX2 = gd7Var.X0();
            String str5 = gd7Var.i0;
            hd7 hd7Var5 = gd7Var.j0;
            m53 m53Var5 = gd7Var.k0;
            int i13 = gd7Var.l0;
            boolean z9 = gd7Var.m0;
            int i14 = gd7Var.n0;
            int i15 = gd7Var.o0;
            xh5VarX2.a = str5;
            xh5VarX2.b = hd7Var5;
            xh5VarX2.c = m53Var5;
            xh5VarX2.d = i13;
            xh5VarX2.e = z9;
            xh5VarX2.f = i14;
            xh5VarX2.g = i15;
            xh5VarX2.s = (xh5VarX2.s << 2) | 2;
            xh5VarX2.c();
        }
        if (gd7Var.h0) {
            return;
        }
        if (z5) {
            o1a.c(gd7Var);
        } else {
            o1a.c(gd7Var);
        }
        if (z5) {
            k8a.b(gd7Var);
            df9.h(gd7Var);
        } else {
            k8a.b(gd7Var);
            df9.h(gd7Var);
        }
        if (z) {
            df9.h(gd7Var);
        }
    }

    public final int hashCode() {
        return (((kq5.g(hi0.x(this.e, (this.d.hashCode() + kq5.h(this.c, this.b.hashCode() * 31, 31)) * 31, 31), 31, this.f) + this.g) * 31) + this.h) * 31;
    }
}
