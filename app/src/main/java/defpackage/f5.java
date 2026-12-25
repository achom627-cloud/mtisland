package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f5 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ r43 Z;
    public final /* synthetic */ bx6 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f5(r43 r43Var, bx6 bx6Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = r43Var;
        this.a0 = bx6Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((f5) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((f5) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 2:
                ((f5) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 3:
                ((f5) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((f5) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new f5(this.Z, this.a0, rp1Var, 0);
            case 1:
                return new f5(this.Z, this.a0, rp1Var, 1);
            case 2:
                return new f5(this.Z, this.a0, rp1Var, 2);
            case 3:
                return new f5(this.Z, this.a0, rp1Var, 3);
            default:
                return new f5(this.Z, this.a0, rp1Var, 4);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        bx6 bx6Var = this.a0;
        r43 r43Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                r43.a(r43Var);
                if (bx6Var != null) {
                    ((sb2) bx6Var).b();
                }
                break;
            case 1:
                fy9.e(obj);
                r43.a(r43Var);
                if (bx6Var != null) {
                    ((sb2) bx6Var).b();
                }
                break;
            case 2:
                fy9.e(obj);
                r43.a(r43Var);
                if (bx6Var != null) {
                    ((sb2) bx6Var).b();
                }
                break;
            case 3:
                fy9.e(obj);
                r43.a(r43Var);
                if (bx6Var != null) {
                    ((sb2) bx6Var).b();
                }
                break;
            default:
                fy9.e(obj);
                r43.a(r43Var);
                if (bx6Var != null) {
                    ((sb2) bx6Var).b();
                }
                break;
        }
        return mm7Var;
    }
}
