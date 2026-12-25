package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@wl6
public final class gp0 {
    public static final fp0 Companion = new fp0();
    public static final m74[] s = {null, null, null, null, null, null, null, null, null, null, null, null, u8a.d(ya4.U, new e4(22)), null, null, null, null, null};
    public final long a;
    public final boolean b;
    public final float c;
    public final boolean d;
    public final float e;
    public final long f;
    public final boolean g;
    public final float h;
    public final boolean i;
    public final long j;
    public final boolean k;
    public final float l;
    public final w76 m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;

    public /* synthetic */ gp0(int i, long j, boolean z, float f, boolean z2, float f2, long j2, boolean z3, float f3, boolean z4, long j3, boolean z5, float f4, w76 w76Var, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.a = (i & 1) == 0 ? 0L : j;
        if ((i & 2) == 0) {
            this.b = true;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = 0.0f;
        } else {
            this.c = f;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z2;
        }
        if ((i & 16) == 0) {
            this.e = 1.0f;
        } else {
            this.e = f2;
        }
        if ((i & 32) == 0) {
            this.f = 7L;
        } else {
            this.f = j2;
        }
        if ((i & 64) == 0) {
            this.g = true;
        } else {
            this.g = z3;
        }
        if ((i & 128) == 0) {
            this.h = 0.7f;
        } else {
            this.h = f3;
        }
        if ((i & 256) == 0) {
            this.i = true;
        } else {
            this.i = z4;
        }
        this.j = (i & 512) != 0 ? j3 : 7L;
        if ((i & 1024) == 0) {
            this.k = true;
        } else {
            this.k = z5;
        }
        this.l = (i & 2048) == 0 ? 0.2f : f4;
        this.m = (i & 4096) == 0 ? w76.V : w76Var;
        if ((i & 8192) == 0) {
            this.n = false;
        } else {
            this.n = z6;
        }
        if ((i & 16384) == 0) {
            this.o = false;
        } else {
            this.o = z7;
        }
        if ((32768 & i) == 0) {
            this.p = true;
        } else {
            this.p = z8;
        }
        if ((65536 & i) == 0) {
            this.q = false;
        } else {
            this.q = z9;
        }
        if ((i & 131072) == 0) {
            this.r = false;
        } else {
            this.r = z10;
        }
    }

    public static gp0 a(gp0 gp0Var, long j, boolean z, float f, boolean z2, float f2, long j2, boolean z3, float f3, boolean z4, long j3, boolean z5, float f4, w76 w76Var, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i) {
        long j4 = (i & 1) != 0 ? gp0Var.a : j;
        boolean z11 = (i & 2) != 0 ? gp0Var.b : z;
        float f5 = (i & 4) != 0 ? gp0Var.c : f;
        boolean z12 = (i & 8) != 0 ? gp0Var.d : z2;
        float f6 = (i & 16) != 0 ? gp0Var.e : f2;
        long j5 = (i & 32) != 0 ? gp0Var.f : j2;
        boolean z13 = (i & 64) != 0 ? gp0Var.g : z3;
        float f7 = (i & 128) != 0 ? gp0Var.h : f3;
        boolean z14 = (i & 256) != 0 ? gp0Var.i : z4;
        long j6 = (i & 512) != 0 ? gp0Var.j : j3;
        boolean z15 = (i & 1024) != 0 ? gp0Var.k : z5;
        long j7 = j4;
        float f8 = (i & 2048) != 0 ? gp0Var.l : f4;
        w76 w76Var2 = (i & 4096) != 0 ? gp0Var.m : w76Var;
        float f9 = f8;
        boolean z16 = (i & 8192) != 0 ? gp0Var.n : z6;
        boolean z17 = (i & 16384) != 0 ? gp0Var.o : z7;
        boolean z18 = (i & 32768) != 0 ? gp0Var.p : z8;
        boolean z19 = (i & ShadeBlockUserService.DISABLE_EXPAND) != 0 ? gp0Var.q : z9;
        boolean z20 = (i & 131072) != 0 ? gp0Var.r : z10;
        gp0Var.getClass();
        w76Var2.getClass();
        return new gp0(j7, z11, f5, z12, f6, j5, z13, f7, z14, j6, z15, f9, w76Var2, z16, z17, z18, z19, z20);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gp0)) {
            return false;
        }
        gp0 gp0Var = (gp0) obj;
        return this.a == gp0Var.a && this.b == gp0Var.b && Float.compare(this.c, gp0Var.c) == 0 && this.d == gp0Var.d && Float.compare(this.e, gp0Var.e) == 0 && this.f == gp0Var.f && this.g == gp0Var.g && Float.compare(this.h, gp0Var.h) == 0 && this.i == gp0Var.i && this.j == gp0Var.j && this.k == gp0Var.k && Float.compare(this.l, gp0Var.l) == 0 && this.m == gp0Var.m && this.n == gp0Var.n && this.o == gp0Var.o && this.p == gp0Var.p && this.q == gp0Var.q && this.r == gp0Var.r;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.r) + kq5.g(kq5.g(kq5.g(kq5.g((this.m.hashCode() + kq5.d(this.l, kq5.g(uq1.c(kq5.g(kq5.d(this.h, kq5.g(uq1.c(kq5.d(this.e, kq5.g(kq5.d(this.c, kq5.g(Long.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d), 31), 31, this.f), 31, this.g), 31), 31, this.i), 31, this.j), 31, this.k), 31)) * 31, 31, this.n), 31, this.o), 31, this.p), 31, this.q);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CapsuleCardSettings(cardColorCombinationId=");
        sb.append(this.a);
        sb.append(", cardColorCombinationIsDefault=");
        sb.append(this.b);
        sb.append(", cardTransparency=");
        sb.append(this.c);
        sb.append(", outline=");
        sb.append(this.d);
        sb.append(", outlineWidth=");
        sb.append(this.e);
        sb.append(", outlineColorCombinationId=");
        sb.append(this.f);
        sb.append(", outlineColorCombinationIsDefault=");
        sb.append(this.g);
        sb.append(", outlineTransparency=");
        sb.append(this.h);
        sb.append(", ripple=");
        sb.append(this.i);
        kq5.A(sb, ", rippleColorCombinationId=", this.j, ", rippleColorCombinationIsDefault=");
        sb.append(this.k);
        sb.append(", rippleTransparency=");
        sb.append(this.l);
        sb.append(", rippleStyle=");
        sb.append(this.m);
        sb.append(", softLight=");
        sb.append(this.n);
        sb.append(", shadow=");
        sb.append(this.o);
        sb.append(", bouncyEffect=");
        sb.append(this.p);
        sb.append(", gradient=");
        sb.append(this.q);
        sb.append(", grain=");
        sb.append(this.r);
        sb.append(")");
        return sb.toString();
    }

    public gp0(long j, boolean z, float f, boolean z2, float f2, long j2, boolean z3, float f3, boolean z4, long j3, boolean z5, float f4, w76 w76Var, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.a = j;
        this.b = z;
        this.c = f;
        this.d = z2;
        this.e = f2;
        this.f = j2;
        this.g = z3;
        this.h = f3;
        this.i = z4;
        this.j = j3;
        this.k = z5;
        this.l = f4;
        this.m = w76Var;
        this.n = z6;
        this.o = z7;
        this.p = z8;
        this.q = z9;
        this.r = z10;
    }

    public /* synthetic */ gp0(long j, boolean z, float f, boolean z2, boolean z3, boolean z4, int i) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? true : z, (i & 4) != 0 ? 0.0f : f, (i & 8) != 0 ? false : z2, 1.0f, 7L, true, 0.7f, true, 7L, true, 0.2f, w76.V, false, (i & 16384) != 0 ? false : z3, true, (i & ShadeBlockUserService.DISABLE_EXPAND) != 0 ? false : z4, false);
    }
}
