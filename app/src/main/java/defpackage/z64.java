package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z64 implements n37, vn4 {
    public final /* synthetic */ c74 U;
    public final /* synthetic */ i74 V;

    public z64(i74 i74Var) {
        this.V = i74Var;
        this.U = i74Var.b0;
    }

    @Override // defpackage.dc2
    public final long A(float f) {
        return this.U.A(f);
    }

    @Override // defpackage.dc2
    public final float A0(int i) {
        return this.U.A0(i);
    }

    @Override // defpackage.dc2
    public final long B(long j) {
        return this.U.B(j);
    }

    @Override // defpackage.dc2
    public final float C(float f) {
        return this.U.b() * f;
    }

    @Override // defpackage.dc2
    public final float F0(float f) {
        return f / this.U.b();
    }

    @Override // defpackage.n37
    public final List M(n93 n93Var, Object obj) {
        i74 i74Var = this.V;
        u64 u64Var = i74Var.U;
        hy4 hy4Var = i74Var.a0;
        u64 u64Var2 = (u64) hy4Var.g(obj);
        if (u64Var2 != null && ((ty4) ((wx4) u64Var.o()).V).l(u64Var2) < i74Var.X) {
            return u64Var2.m();
        }
        hy4 hy4Var2 = i74Var.f0;
        hy4 hy4Var3 = i74Var.d0;
        ty4 ty4Var = i74Var.g0;
        if (ty4Var.W < i74Var.Y) {
            vv3.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        u64 u64Var3 = (u64) hy4Var.g(obj);
        int i = ty4Var.W;
        int i2 = i74Var.Y;
        if (i == i2) {
            ty4Var.c(obj);
        } else {
            Object[] objArr = ty4Var.U;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        i74Var.Y++;
        boolean zB = hy4Var3.b(obj);
        if (zB || u64Var3 != null) {
            if (!zB && u64Var3 != null) {
                i74Var.j(((ty4) ((wx4) u64Var.o()).V).l(u64Var3), ((ty4) ((wx4) u64Var.o()).V).W);
                i74Var.i0++;
                hy4Var.k(obj);
                hy4Var3.m(obj, u64Var3);
                hy4Var2.m(obj, i74Var.d(obj));
                if (u64Var.I()) {
                    i74Var.h();
                }
            }
            u64 u64Var4 = (u64) hy4Var3.g(obj);
            a74 a74Var = u64Var4 != null ? (a74) i74Var.Z.g(u64Var4) : null;
            if (a74Var != null && a74Var.d) {
                i74Var.m(u64Var4, obj, false, n93Var);
            }
            if ((a74Var != null ? a74Var.f : null) != null) {
                i74Var.b(a74Var, true);
            }
        } else {
            i74Var.k(obj, n93Var, false);
            hy4Var2.m(obj, i74Var.d(obj));
        }
        u64 u64Var5 = (u64) hy4Var3.g(obj);
        if (u64Var5 == null) {
            return kr2.U;
        }
        List listV0 = u64Var5.A0.p.v0();
        wx4 wx4Var = (wx4) listV0;
        int i3 = ((ty4) wx4Var.V).W;
        for (int i4 = 0; i4 < i3; i4++) {
            ((rn4) wx4Var.get(i4)).Z.b = true;
        }
        return listV0;
    }

    @Override // defpackage.dc2
    public final int N(long j) {
        return this.U.N(j);
    }

    @Override // defpackage.dc2
    public final float P(long j) {
        return this.U.P(j);
    }

    @Override // defpackage.vn4
    public final un4 U(int i, int i2, Map map, z83 z83Var, z83 z83Var2) {
        return this.U.U(i, i2, map, z83Var, z83Var2);
    }

    @Override // defpackage.dc2
    public final int W(float f) {
        return this.U.W(f);
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.U.V;
    }

    @Override // defpackage.dc2
    public final long g0(long j) {
        return this.U.g0(j);
    }

    @Override // defpackage.fz3
    public final d64 getLayoutDirection() {
        return this.U.U;
    }

    @Override // defpackage.dc2
    public final float k0(long j) {
        return this.U.k0(j);
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.U.W;
    }

    @Override // defpackage.vn4
    public final un4 p0(int i, int i2, Map map, z83 z83Var) {
        return this.U.U(i, i2, map, null, z83Var);
    }

    @Override // defpackage.dc2
    public final long s0(float f) {
        return this.U.s0(f);
    }

    @Override // defpackage.fz3
    public final boolean v() {
        return this.U.v();
    }
}
