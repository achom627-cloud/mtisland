package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oq0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oq0(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return ((oq0) v(rp1Var, bool)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = 2;
        switch (this.Y) {
            case 0:
                oq0 oq0Var = new oq0(i, 0, rp1Var);
                oq0Var.Z = ((Boolean) obj).booleanValue();
                return oq0Var;
            case 1:
                oq0 oq0Var2 = new oq0(i, 1, rp1Var);
                oq0Var2.Z = ((Boolean) obj).booleanValue();
                return oq0Var2;
            case 2:
                oq0 oq0Var3 = new oq0(i, i, rp1Var);
                oq0Var3.Z = ((Boolean) obj).booleanValue();
                return oq0Var3;
            case 3:
                oq0 oq0Var4 = new oq0(i, 3, rp1Var);
                oq0Var4.Z = ((Boolean) obj).booleanValue();
                return oq0Var4;
            case 4:
                oq0 oq0Var5 = new oq0(i, 4, rp1Var);
                oq0Var5.Z = ((Boolean) obj).booleanValue();
                return oq0Var5;
            case 5:
                oq0 oq0Var6 = new oq0(i, 5, rp1Var);
                oq0Var6.Z = ((Boolean) obj).booleanValue();
                return oq0Var6;
            case 6:
                oq0 oq0Var7 = new oq0(i, 6, rp1Var);
                oq0Var7.Z = ((Boolean) obj).booleanValue();
                return oq0Var7;
            default:
                oq0 oq0Var8 = new oq0(i, 7, rp1Var);
                oq0Var8.Z = ((Boolean) obj).booleanValue();
                return oq0Var8;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        boolean z = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                return Boolean.valueOf(!z);
            case 1:
                fy9.e(obj);
                return Boolean.valueOf(!z);
            case 2:
                fy9.e(obj);
                return Boolean.valueOf(!z);
            case 3:
                fy9.e(obj);
                return Boolean.valueOf(!z);
            case 4:
                fy9.e(obj);
                return Boolean.valueOf(z);
            case 5:
                fy9.e(obj);
                return Boolean.valueOf(z);
            case 6:
                fy9.e(obj);
                return Boolean.valueOf(!z);
            default:
                fy9.e(obj);
                return Boolean.valueOf(z);
        }
    }
}
