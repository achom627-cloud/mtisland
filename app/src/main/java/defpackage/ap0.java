package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ap0 extends e67 implements z83 {
    public int Y;
    public final /* synthetic */ bp0 Z;
    public final /* synthetic */ float a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap0(bp0 bp0Var, float f, rp1 rp1Var) {
        super(1, rp1Var);
        this.Z = bp0Var;
        this.a0 = f;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        return ((ap0) u((rp1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        return new ap0(this.Z, this.a0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            sy1 sy1Var = this.Z.b;
            this.Y = 1;
            Object objV = sy1Var.v(this.a0, this);
            hr1 hr1Var = hr1.U;
            if (objV == hr1Var) {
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
    }
}
