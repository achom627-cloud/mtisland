package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class id1 extends e67 implements n93 {
    public final /* synthetic */ int Y = 1;
    public int Z;
    public final /* synthetic */ a01 a0;
    public final /* synthetic */ qx0 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ oy4 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id1(qx0 qx0Var, oy4 oy4Var, oy4 oy4Var2, a01 a01Var, oy4 oy4Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = qx0Var;
        this.c0 = oy4Var;
        this.d0 = oy4Var2;
        this.a0 = a01Var;
        this.e0 = oy4Var3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((id1) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new id1(this.b0, this.c0, this.d0, this.a0, this.e0, rp1Var);
            default:
                return new id1(this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        oy4 oy4Var = this.e0;
        oy4 oy4Var2 = this.d0;
        oy4 oy4Var3 = this.c0;
        qx0 qx0Var = this.b0;
        mm7 mm7Var = mm7.a;
        a01 a01Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                t13 t13VarI = pz9.i(new xv0(qx0Var.E, 5));
                fd1 fd1Var = new fd1(oy4Var3, oy4Var2, a01Var, oy4Var);
                this.Z = 1;
                return t13VarI.a(fd1Var, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        fy9.e(obj);
                    }
                    return null;
                }
                fy9.e(obj);
                iu0 iu0Var = a01Var.a;
                if (iu0Var != iu0.X && iu0Var != iu0.c0 && iu0Var != iu0.W && iu0Var != iu0.F0 && iu0Var != iu0.E0) {
                    return mm7Var;
                }
                g06 g06Var = qx0Var.q0;
                fd1 fd1Var2 = new fd1(a01Var, oy4Var3, oy4Var2, oy4Var);
                this.Z = 1;
                if (g06Var.U.a(fd1Var2, this) == hr1Var) {
                    return hr1Var;
                }
                ev2.q();
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id1(a01 a01Var, qx0 qx0Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = a01Var;
        this.b0 = qx0Var;
        this.c0 = oy4Var;
        this.d0 = oy4Var2;
        this.e0 = oy4Var3;
    }
}
