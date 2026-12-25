package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ik0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ik0(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((ik0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((ik0) v((rp1) obj2, Integer.valueOf(((Number) obj).intValue()))).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = 2;
        switch (this.Y) {
            case 0:
                return new ik0(i, 0, rp1Var);
            default:
                ik0 ik0Var = new ik0(i, 1, rp1Var);
                ik0Var.Z = ((Number) obj).intValue();
                return ik0Var;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        switch (this.Y) {
            case 0:
                int i = this.Z;
                if (i == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    Object objB = u99.b(3000L, this);
                    hr1 hr1Var = hr1.U;
                    if (objB == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7.a;
            default:
                int i2 = this.Z;
                fy9.e(obj);
                return Boolean.valueOf(i2 > 0);
        }
    }
}
