package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class go0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 2;
    public int Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ int b0;
    public /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go0(int i, int i2, ug5 ug5Var, boolean[] zArr, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = i;
        this.b0 = i2;
        this.c0 = ug5Var;
        this.d0 = zArr;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((go0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((go0) v((rp1) obj2, (xe6) obj)).x(mm7Var);
            default:
                return ((go0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.d0;
        switch (i) {
            case 0:
                return new go0((g70) this.c0, this.a0, this.b0, (x83) obj2, rp1Var);
            case 1:
                go0 go0Var = new go0((v94) obj2, this.a0, this.b0, rp1Var);
                go0Var.c0 = obj;
                return go0Var;
            default:
                return new go0(this.a0, this.b0, (ug5) this.c0, (boolean[]) obj2, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        int i2 = this.b0;
        int i3 = this.a0;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.d0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    if (((g70) this.c0) == g70.U) {
                        i2 = i3;
                    }
                    this.Z = 1;
                    if (u99.b(i2, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                ((x83) obj2).c();
                return mm7Var;
            case 1:
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                v94 v94Var = (v94) obj2;
                q94 q94Var = new q94((xe6) this.c0, v94Var, 0);
                dc2 dc2Var = ((o94) v94Var.f.getValue()).i;
                this.Z = 1;
                return k9a.a(q94Var, this.a0, this.b0, 100, dc2Var, this) == hr1Var ? hr1Var : mm7Var;
            default:
                ug5 ug5Var = (ug5) this.c0;
                int i6 = this.Z;
                if (i6 != 0) {
                    if (i6 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                if (i3 < 0 || i3 >= i2 || ug5Var.k.b()) {
                    return mm7Var;
                }
                int iK = ug5Var.k();
                int i7 = this.a0;
                if (iK == i7) {
                    return mm7Var;
                }
                ug5 ug5Var2 = (ug5) this.c0;
                this.Z = 1;
                return dj6.f(this.b0, (boolean[]) obj2, ug5Var2, i7, true, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go0(g70 g70Var, int i, int i2, x83 x83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = g70Var;
        this.a0 = i;
        this.b0 = i2;
        this.d0 = x83Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go0(v94 v94Var, int i, int i2, rp1 rp1Var) {
        super(2, rp1Var);
        this.d0 = v94Var;
        this.a0 = i;
        this.b0 = i2;
    }
}
