package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gk1 extends f66 implements n93 {
    public int W;
    public int X;
    public int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ hk1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk1(hk1 hk1Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = hk1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((gk1) v((rp1) obj2, (ml6) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        gk1 gk1Var = new gk1(this.b0, rp1Var);
        gk1Var.a0 = obj;
        return gk1Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        ml6 ml6Var;
        int i;
        int i2;
        int i3;
        String strI;
        int i4;
        int i5;
        String str;
        hk1 hk1Var = this.b0;
        yx4 yx4Var = hk1Var.U;
        kx4 kx4Var = hk1Var.W;
        int i6 = this.Z;
        if (i6 == 0) {
            fy9.e(obj);
            ml6Var = (ml6) this.a0;
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (i6 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.Y;
            i2 = this.X;
            i3 = this.W;
            ml6Var = (ml6) this.a0;
            fy9.e(obj);
        }
        if (i3 >= Math.min(hk1Var.X + 10, kx4Var.b)) {
            return mm7.a;
        }
        int i7 = i3 + 1;
        int iC = kx4Var.c(i3);
        switch (iC) {
            case 0:
                strI = "up";
                break;
            case 1:
                Object objG = yx4Var.g(i2);
                i2++;
                strI = "down " + objG;
                break;
            case 2:
                strI = hi0.i(kx4Var.c(i7), kx4Var.c(i3 + 2), "remove ", " ");
                i7 = i3 + 3;
                break;
            case 3:
                int iC2 = kx4Var.c(i7);
                int iC3 = kx4Var.c(i3 + 2);
                int iC4 = kx4Var.c(i3 + 3);
                StringBuilder sbN = hi0.n(iC2, iC3, "move ", " ", " ");
                sbN.append(iC4);
                strI = sbN.toString();
                i7 = i3 + 4;
                break;
            case 4:
                strI = "clear";
                break;
            case 5:
                i4 = i3 + 2;
                int iC5 = kx4Var.c(i7);
                i5 = i2 + 1;
                str = "insertBottomUp " + iC5 + " " + yx4Var.g(i2);
                int i8 = i4;
                strI = str;
                i7 = i8;
                i2 = i5;
                break;
            case 6:
                i4 = i3 + 2;
                int iC6 = kx4Var.c(i7);
                i5 = i2 + 1;
                str = "insertTopDown " + iC6 + " " + yx4Var.g(i2);
                int i9 = i4;
                strI = str;
                i7 = i9;
                i2 = i5;
                break;
            case 7:
                Object objG2 = yx4Var.g(i2);
                objG2.getClass();
                qj7.f(2, objG2);
                i2 += 2;
                strI = "apply " + ((n93) objG2);
                break;
            case 8:
                strI = "reuse " + hk1Var.V.g(i);
                i++;
                break;
            case 9:
                strI = "recompose pending";
                break;
            default:
                strI = kq5.n("unknown op: ", iC);
                break;
        }
        this.a0 = ml6Var;
        this.W = i7;
        this.X = i2;
        this.Y = i;
        this.Z = 1;
        ml6Var.c(this, i3 + ": " + strI);
        return hr1.U;
    }
}
