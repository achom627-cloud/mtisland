package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pa3 extends dl1 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final iy4 e;
    public final ji5 f;
    public final /* synthetic */ ra3 g;

    public pa3(ra3 ra3Var, long j, boolean z, boolean z2, i86 i86Var) {
        this.g = ra3Var;
        this.a = j;
        this.b = z;
        this.c = z2;
        iy4 iy4Var = sb6.a;
        this.e = new iy4();
        this.f = new ji5(qk5.X, hu4.a0);
    }

    @Override // defpackage.dl1
    public final void a(il1 il1Var, n93 n93Var) {
        this.g.b.a(il1Var, n93Var);
    }

    @Override // defpackage.dl1
    public final iy4 b(il1 il1Var, xr6 xr6Var, n93 n93Var) {
        return this.g.b.b(il1Var, xr6Var, n93Var);
    }

    @Override // defpackage.dl1
    public final void c() {
        this.g.A--;
    }

    @Override // defpackage.dl1
    public final boolean d() {
        return this.g.b.d();
    }

    @Override // defpackage.dl1
    public final boolean e() {
        return this.b;
    }

    @Override // defpackage.dl1
    public final boolean f() {
        return this.c;
    }

    @Override // defpackage.dl1
    public final long g() {
        return this.a;
    }

    @Override // defpackage.dl1
    public final cl1 h() {
        return this.g.h;
    }

    @Override // defpackage.dl1
    public final qk5 i() {
        return (qk5) this.f.getValue();
    }

    @Override // defpackage.dl1
    public final xq1 j() {
        return this.g.b.j();
    }

    @Override // defpackage.dl1
    public final boolean k() {
        return this.g.b.k();
    }

    @Override // defpackage.dl1
    public final void l(il1 il1Var) {
        ra3 ra3Var = this.g;
        ra3Var.b.l(ra3Var.h);
        ra3Var.b.l(il1Var);
    }

    @Override // defpackage.dl1
    public final nv4 m(ov4 ov4Var) {
        return this.g.b.m(ov4Var);
    }

    @Override // defpackage.dl1
    public final iy4 n(il1 il1Var, xr6 xr6Var, iy4 iy4Var) {
        return this.g.b.n(il1Var, xr6Var, iy4Var);
    }

    @Override // defpackage.dl1
    public final void o(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.dl1
    public final void p(ra3 ra3Var) {
        this.e.a(ra3Var);
    }

    @Override // defpackage.dl1
    public final void q(m16 m16Var) {
        this.g.b.q(m16Var);
    }

    @Override // defpackage.dl1
    public final void r(il1 il1Var) {
        this.g.b.r(il1Var);
    }

    @Override // defpackage.dl1
    public final xl0 s(nz2 nz2Var) {
        return this.g.b.s(nz2Var);
    }

    @Override // defpackage.dl1
    public final void t() {
        this.g.A++;
    }

    @Override // defpackage.dl1
    public final void u(ra3 ra3Var) {
        HashSet<Set> hashSet = this.d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                ra3Var.getClass();
                set.remove(ra3Var.x());
            }
        }
        if (ra3Var != null) {
            this.e.l(ra3Var);
        }
    }

    @Override // defpackage.dl1
    public final void v(il1 il1Var) {
        this.g.b.v(il1Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[LOOP:0: B:9:0x0017->B:22:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[EDGE_INSN: B:26:0x0066->B:23:0x0066 BREAK  A[LOOP:0: B:9:0x0017->B:22:0x0063], SYNTHETIC] */
    public final void w() {
        iy4 iy4Var = this.e;
        if (iy4Var.h()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                Object[] objArr = iy4Var.b;
                long[] jArr = iy4Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    ra3 ra3Var = (ra3) objArr[(i << 3) + i3];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(ra3Var.x());
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            iy4Var.b();
        }
    }
}
