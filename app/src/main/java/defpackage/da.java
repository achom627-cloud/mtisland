package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class da<T> extends qu4 {
    public final gb b;
    public final boolean c;
    public final y60 d;

    public da(gb gbVar, boolean z, y60 y60Var) {
        this.b = gbVar;
        this.c = z;
        this.d = y60Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        ta taVar = new ta(o82.a, this.c, null, vd5.U);
        taVar.D0 = this.b;
        taVar.E0 = this.d;
        return taVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da)) {
            return false;
        }
        da daVar = (da) obj;
        return oz3.d(this.b, daVar.b) && this.c == daVar.c && oz3.d(this.d, daVar.d);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        boolean z;
        boolean z2;
        ta taVar = (ta) ku4Var;
        y60 y60Var = this.d;
        taVar.E0 = y60Var;
        gb gbVar = taVar.D0;
        gb gbVar2 = this.b;
        if (oz3.d(gbVar, gbVar2)) {
            z = false;
        } else {
            taVar.D0 = gbVar2;
            taVar.u1(y60Var);
            z = true;
        }
        vd5 vd5Var = taVar.k0;
        vd5 vd5Var2 = vd5.U;
        if (vd5Var != vd5Var2) {
            taVar.k0 = vd5Var2;
            z2 = true;
        } else {
            z2 = z;
        }
        taVar.r1(taVar.l0, this.c, null, vd5Var2, z2);
    }

    public final int hashCode() {
        int iG = kq5.g((vd5.U.hashCode() + (this.b.hashCode() * 31)) * 31, 28629151, this.c);
        y60 y60Var = this.d;
        return iG + (y60Var != null ? y60Var.hashCode() : 0);
    }
}
