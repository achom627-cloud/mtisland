package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class az1 extends e67 implements o93 {
    public final /* synthetic */ int Y = 1;
    public int Z;
    public /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az1(nz1 nz1Var, rp1 rp1Var) {
        super(3, rp1Var);
        this.a0 = nz1Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return new az1((nz1) this.a0, (rp1) obj3).x(mm7Var);
            default:
                ((Boolean) obj2).getClass();
                az1 az1Var = new az1(3, (rp1) obj3);
                az1Var.a0 = (zz5) obj;
                return az1Var.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    nz1 nz1Var = (nz1) this.a0;
                    this.Z = 1;
                    if (nz1.a(nz1Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7.a;
            default:
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                zz5 zz5Var = (zz5) this.a0;
                this.Z = 1;
                Object objD = zz5Var.d(this);
                return objD == hr1Var ? hr1Var : objD;
        }
    }

    public /* synthetic */ az1(int i, rp1 rp1Var) {
        super(i, rp1Var);
    }
}
