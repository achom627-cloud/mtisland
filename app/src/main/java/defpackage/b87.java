package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b87 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ ss5 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b87(ss5 ss5Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = ss5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((b87) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((b87) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 2:
                ((b87) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 3:
                ((b87) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 4:
                ((b87) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 5:
                ((b87) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 6:
                ((b87) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((b87) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        ss5 ss5Var = this.Z;
        switch (i) {
            case 0:
                return new b87(ss5Var, rp1Var, 0);
            case 1:
                return new b87(ss5Var, rp1Var, 1);
            case 2:
                return new b87(ss5Var, rp1Var, 2);
            case 3:
                return new b87(ss5Var, rp1Var, 3);
            case 4:
                return new b87(ss5Var, rp1Var, 4);
            case 5:
                return new b87(ss5Var, rp1Var, 5);
            case 6:
                return new b87(ss5Var, rp1Var, 6);
            default:
                return new b87(ss5Var, rp1Var, 7);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        ss5 ss5Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                ss5Var.a();
                break;
            case 1:
                fy9.e(obj);
                ss5Var.c();
                break;
            case 2:
                fy9.e(obj);
                ss5Var.c();
                break;
            case 3:
                fy9.e(obj);
                ss5Var.a();
                break;
            case 4:
                fy9.e(obj);
                ss5Var.c();
                break;
            case 5:
                fy9.e(obj);
                ss5Var.c();
                break;
            case 6:
                fy9.e(obj);
                ss5Var.a();
                break;
            default:
                fy9.e(obj);
                ss5Var.c();
                break;
        }
        return mm7Var;
    }
}
