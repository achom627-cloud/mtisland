package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ kf6 a0;
    public /* synthetic */ long b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f1(kf6 kf6Var, long j, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = kf6Var;
        this.b0 = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                long j = ((p95) obj).a;
                f1 f1Var = new f1(this.a0, (rp1) obj2);
                f1Var.b0 = j;
                return f1Var.x(mm7Var);
            case 1:
                return ((f1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((f1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((f1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                f1 f1Var = new f1(this.a0, rp1Var);
                f1Var.b0 = ((p95) obj).a;
                return f1Var;
            case 1:
                return new f1(this.a0, this.b0, rp1Var, 1);
            case 2:
                return new f1(this.a0, this.b0, rp1Var, 2);
            default:
                return new f1(this.a0, this.b0, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        kf6 kf6Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                long j = this.b0;
                this.Z = 1;
                Object objA = gf6.a(kf6Var.L0, j, this);
                return objA == hr1Var ? hr1Var : objA;
            case 1:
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
                wf6 wf6Var = kf6Var.L0;
                f52 f52Var = new f52(this.b0, null, 1);
                this.Z = 1;
                return wf6Var.g(vy4.V, f52Var, this) == hr1Var ? hr1Var : mm7Var;
            case 2:
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                wf6 wf6Var2 = kf6Var.L0;
                long j2 = this.b0;
                this.Z = 1;
                return wf6Var2.c(j2, true, this) == hr1Var ? hr1Var : mm7Var;
            default:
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
                wf6 wf6Var3 = kf6Var.L0;
                long j3 = this.b0;
                this.Z = 1;
                return wf6Var3.c(j3, false, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(kf6 kf6Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.a0 = kf6Var;
    }
}
