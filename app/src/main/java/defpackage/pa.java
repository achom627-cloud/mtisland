package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pa extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ x83 b0;
    public final /* synthetic */ n93 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pa(x83 x83Var, n93 n93Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = x83Var;
        this.c0 = n93Var;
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
        return ((pa) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                pa paVar = new pa(this.b0, this.c0, rp1Var, 0);
                paVar.a0 = obj;
                return paVar;
            default:
                pa paVar2 = new pa(this.b0, this.c0, rp1Var, 1);
                paVar2.a0 = obj;
                return paVar2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        n93 n93Var = this.c0;
        x83 x83Var = this.b0;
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
                gr1 gr1Var = (gr1) this.a0;
                j26 j26Var = new j26();
                tw0 tw0VarO = a5a.o(x83Var);
                oa oaVar = new oa(j26Var, gr1Var, n93Var, 0);
                this.Z = 1;
                return tw0VarO.a(oaVar, this) == hr1Var ? hr1Var : mm7Var;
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
                gr1 gr1Var2 = (gr1) this.a0;
                j26 j26Var2 = new j26();
                tw0 tw0VarO2 = a5a.o(x83Var);
                oa oaVar2 = new oa(j26Var2, gr1Var2, n93Var, 1);
                this.Z = 1;
                return tw0VarO2.a(oaVar2, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
