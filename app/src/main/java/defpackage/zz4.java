package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zz4 implements cc4 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ zz4(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // defpackage.cc4
    public final void r(fc4 fc4Var, rb4 rb4Var) {
        int i = this.U;
        int i2 = 0;
        Object obj = this.V;
        switch (i) {
            case 0:
                b05 b05Var = (b05) obj;
                b05Var.q = rb4Var.a();
                if (b05Var.c != null) {
                    ArrayList arrayListO0 = df1.o0(b05Var.f);
                    int size = arrayListO0.size();
                    while (i2 < size) {
                        Object obj2 = arrayListO0.get(i2);
                        i2++;
                        uz4 uz4Var = (uz4) obj2;
                        uz4Var.getClass();
                        wz4 wz4Var = uz4Var.b0;
                        wz4Var.getClass();
                        wz4Var.a.X = rb4Var.a();
                        wz4Var.d = rb4Var.a();
                        wz4Var.b();
                    }
                }
                break;
            case 1:
                ((n93) ((oy4) obj).getValue()).k(fc4Var, rb4Var);
                break;
            default:
                za6 za6Var = (za6) obj;
                if (rb4Var == rb4.ON_START) {
                    za6Var.h = true;
                } else if (rb4Var == rb4.ON_STOP) {
                    za6Var.h = false;
                }
                break;
        }
    }
}
