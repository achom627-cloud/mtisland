package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ov5 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ yv5 V;

    public /* synthetic */ ov5(yv5 yv5Var, int i) {
        this.U = i;
        this.V = yv5Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        int i2 = 9;
        int i3 = 8;
        int i4 = 7;
        mm7 mm7Var = mm7.a;
        yv5 yv5Var = this.V;
        switch (i) {
            case 0:
                yv5Var.e(new j81(12, ((Boolean) obj).booleanValue()));
                break;
            case 1:
                yv5Var.e(new j81(8, ((Boolean) obj).booleanValue()));
                break;
            case 2:
                te1 te1Var = (te1) obj;
                te1Var.getClass();
                yv5Var.e(new h84(29, te1Var));
                break;
            case 3:
                yv5Var.e(new j81(11, ((Boolean) obj).booleanValue()));
                break;
            case 4:
                yv5Var.e(new r60(i2, ((Float) obj).floatValue()));
                break;
            case 5:
                yv5Var.e(new j81(9, ((Boolean) obj).booleanValue()));
                break;
            case 6:
                yv5Var.e(new j81(7, ((Boolean) obj).booleanValue()));
                break;
            case 7:
                yv5Var.e(new r60(i3, ((Float) obj).floatValue()));
                break;
            case 8:
                lt0 lt0Var = (lt0) obj;
                lt0Var.getClass();
                yv5Var.e(new h84(26, lt0Var));
                break;
            case 9:
                yv5Var.e(new r60(i4, ((Float) obj).floatValue()));
                break;
            case 10:
                mt0 mt0Var = (mt0) obj;
                mt0Var.getClass();
                yv5Var.e(new h84(25, mt0Var));
                break;
            case 11:
                is4 is4Var = (is4) obj;
                is4Var.getClass();
                yv5Var.e(new wv5(0, is4Var));
                break;
            case 12:
                vr4 vr4Var = (vr4) obj;
                vr4Var.getClass();
                yv5Var.e(new h84(28, vr4Var));
                break;
            default:
                bx2 bx2Var = (bx2) obj;
                bx2Var.getClass();
                yv5Var.e(new h84(27, bx2Var));
                break;
        }
        return mm7Var;
    }
}
