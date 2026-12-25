package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a51 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ dt7 V;

    public /* synthetic */ a51(dt7 dt7Var, int i) {
        this.U = i;
        this.V = dt7Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        Object g66Var;
        Object g66Var2;
        boolean zC;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        dt7 dt7Var = this.V;
        switch (i) {
            case 0:
                dt7Var.d();
                return mm7Var;
            case 1:
                dt7Var.d();
                return mm7Var;
            case 2:
                dt7Var.d();
                return mm7Var;
            case 3:
                dt7Var.d();
                return mm7Var;
            case 4:
                dt7Var.d();
                return mm7Var;
            case 5:
                dt7Var.d();
                return mm7Var;
            case 6:
                dt7Var.d();
                return mm7Var;
            case 7:
                dt7Var.d();
                return mm7Var;
            case 8:
                dt7Var.d();
                return mm7Var;
            case 9:
                dt7Var.d();
                return mm7Var;
            case 10:
                dt7Var.d();
                return mm7Var;
            case 11:
                dt7Var.d();
                return mm7Var;
            case 12:
                dt7Var.d();
                return mm7Var;
            case 13:
                dt7Var.d();
                return mm7Var;
            case 14:
                dt7Var.d();
                return mm7Var;
            case 15:
                dt7Var.d();
                return mm7Var;
            case 16:
                dt7Var.d();
                return mm7Var;
            case 17:
                dt7Var.d();
                return mm7Var;
            case 18:
                dt7Var.d();
                return mm7Var;
            case 19:
                dt7Var.d();
                return mm7Var;
            case 20:
                try {
                    g66Var2 = Boolean.valueOf(dt7Var.b().areAllPrimitivesSupported(7, 1, 2));
                    break;
                } catch (Throwable th) {
                    g66Var2 = new g66(th);
                }
                Object obj = Boolean.FALSE;
                if (g66Var2 instanceof g66) {
                    g66Var2 = obj;
                }
                return (Boolean) g66Var2;
            case 21:
                try {
                    g66Var = Boolean.valueOf(dt7Var.b().hasAmplitudeControl());
                    break;
                } catch (Throwable th2) {
                    g66Var = new g66(th2);
                }
                Object obj2 = Boolean.FALSE;
                if (g66Var instanceof g66) {
                    g66Var = obj2;
                }
                return (Boolean) g66Var;
            case 22:
                zC = dt7Var.c(5);
                break;
            case 23:
                zC = dt7Var.c(6);
                break;
            default:
                zC = dt7Var.c(8);
                break;
        }
        return Boolean.valueOf(zC);
    }
}
