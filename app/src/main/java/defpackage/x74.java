package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x74 extends ku4 implements m64 {
    public static final v74 l0 = new v74();
    public y74 i0;
    public d80 j0;
    public vd5 k0;

    public final boolean X0(t74 t74Var, int i) {
        if (i != 5 && i != 6) {
            if (i == 3 || i == 4) {
                if (this.k0 != vd5.U) {
                }
            } else if (i != 1 && i != 2) {
                ev2.r("Lazy list does not support beyond bounds layout for the specified direction");
                return false;
            }
            if (Y0(i) ? t74Var.a > 0 : t74Var.b < this.i0.a() - 1) {
                return true;
            }
        } else if (this.k0 != vd5.V) {
            if (Y0(i)) {
            }
        }
        return false;
    }

    public final boolean Y0(int i) {
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        if (i == 5) {
            return false;
        }
        if (i == 6) {
            return true;
        }
        if (i == 3) {
            int iOrdinal = x99.h(this).t0.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal == 1) {
                return true;
            }
            ev2.m();
            return false;
        }
        if (i != 4) {
            ev2.r("Lazy list does not support beyond bounds layout for the specified direction");
            return false;
        }
        int iOrdinal2 = x99.h(this).t0.ordinal();
        if (iOrdinal2 == 0) {
            return true;
        }
        if (iOrdinal2 == 1) {
            return false;
        }
        ev2.m();
        return false;
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        tl5 tl5VarE = nn4Var.e(j);
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 8));
    }
}
