package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pu1 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public final /* synthetic */ c86 a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ z83 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu1(rp1 rp1Var, c86 c86Var, boolean z, boolean z2, z83 z83Var) {
        super(2, rp1Var);
        this.a0 = c86Var;
        this.b0 = z;
        this.c0 = z2;
        this.d0 = z83Var;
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
        return ((pu1) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new pu1(this.a0, this.b0, this.c0, this.d0, rp1Var);
            default:
                return new pu1(rp1Var, this.a0, this.b0, this.c0, this.d0);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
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
                c86 c86Var = this.a0;
                boolean z = !(c86Var.h() && c86Var.i()) && this.b0;
                boolean z2 = this.c0;
                c86 c86Var2 = this.a0;
                ou1 ou1Var = new ou1(z, z2, c86Var2, (rp1) null, this.d0, 0);
                this.Z = 1;
                Object objK = c86Var2.k(z2, ou1Var, this);
                return objK == hr1Var ? hr1Var : objK;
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
                boolean z3 = this.c0;
                boolean z4 = this.b0;
                c86 c86Var3 = this.a0;
                ou1 ou1Var2 = new ou1(z3, z4, c86Var3, (rp1) null, this.d0, 1);
                this.Z = 1;
                Object objK2 = c86Var3.k(z4, ou1Var2, this);
                return objK2 == hr1Var ? hr1Var : objK2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu1(c86 c86Var, boolean z, boolean z2, z83 z83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = c86Var;
        this.b0 = z;
        this.c0 = z2;
        this.d0 = z83Var;
    }
}
