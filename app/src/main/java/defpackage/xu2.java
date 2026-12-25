package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xu2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ av2 a0;
    public final /* synthetic */ long b0;
    public final /* synthetic */ boolean c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xu2(av2 av2Var, long j, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = av2Var;
        this.b0 = j;
        this.c0 = z;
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
        return ((xu2) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new xu2(this.a0, this.b0, this.c0, rp1Var, 0);
            default:
                return new xu2(this.a0, this.b0, this.c0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        av2 av2Var = this.a0;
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
                s62 s62Var = av2Var.b;
                boolean z = ((ru2) av2Var.p.U.getValue()).a;
                rv2 rv2Var = av2Var.i;
                this.Z = 1;
                return s62Var.j(this.b0, this.c0, z, rv2Var, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                s62 s62Var2 = av2Var.b;
                boolean z2 = ((ru2) av2Var.p.U.getValue()).a;
                rv2 rv2Var2 = av2Var.i;
                this.Z = 1;
                return s62Var2.k(this.b0, this.c0, z2, rv2Var2, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
