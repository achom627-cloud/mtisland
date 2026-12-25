package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m71 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ k81 V;

    public /* synthetic */ m71(k81 k81Var, int i) {
        this.U = i;
        this.V = k81Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        k81 k81Var = this.V;
        switch (i) {
            case 0:
                k81Var.i(new j81(3, ((Boolean) obj).booleanValue()));
                break;
            case 1:
                k81Var.i(new j81(5, ((Boolean) obj).booleanValue()));
                break;
            case 2:
                k81Var.i(new j81(4, ((Boolean) obj).booleanValue()));
                break;
            case 3:
                k81Var.i(new j81(0, ((Boolean) obj).booleanValue()));
                break;
            case 4:
                k81Var.i(new j81(1, ((Boolean) obj).booleanValue()));
                break;
            case 5:
                xq7.I(k81Var, new c6(k81Var, ((Boolean) obj).booleanValue(), null, 6));
                break;
            case 6:
                k81Var.i(new j81(2, ((Boolean) obj).booleanValue()));
                break;
            case 7:
                w76 w76Var = (w76) obj;
                w76Var.getClass();
                k81Var.i(new x(24, w76Var));
                break;
            case 8:
                k81Var.i(new r60(2, ((Float) obj).floatValue()));
                break;
            default:
                ff1 ff1Var = (ff1) obj;
                ff1Var.getClass();
                xq7.I(k81Var, new ou0(k81Var, ff1Var, (rp1) null, 7));
                break;
        }
        return mm7Var;
    }
}
