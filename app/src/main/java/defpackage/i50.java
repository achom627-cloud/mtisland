package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i50 extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i50(Object obj, rp1 rp1Var, int i) {
        super(3, rp1Var);
        this.Y = i;
        this.Z = obj;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        int i2 = 3;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                i50 i50Var = new i50(i2, (rp1) obj3);
                i50Var.Z = (no3) obj;
                i50Var.x(mm7Var);
                return null;
            case 1:
                new i50((qx0) this.Z, (rp1) obj3, 1).x(mm7Var);
                return mm7Var;
            case 2:
                new i50((f26) this.Z, (rp1) obj3, 2).x(mm7Var);
                return mm7Var;
            default:
                new i50((f04) this.Z, (rp1) obj3, i2).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        switch (this.Y) {
            case 0:
                no3 no3Var = (no3) this.Z;
                fy9.e(obj);
                if (no3Var.f.d(j50.a) == null) {
                    return null;
                }
                e83.s();
                return null;
            case 1:
                fy9.e(obj);
                ((qx0) this.Z).b0 = kr2.U;
                ((qx0) this.Z).s();
                return mm7.a;
            case 2:
                fy9.e(obj);
                ((f26) this.Z).U = true;
                return mm7.a;
            default:
                fy9.e(obj);
                ((f04) this.Z).e.decrementAndGet();
                return mm7.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i50(int i, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = 0;
    }
}
