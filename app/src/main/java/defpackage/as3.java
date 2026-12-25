package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class as3 implements hm6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ as3(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.hm6
    public final void a(jm6 jm6Var) {
        int i = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (i) {
            case 0:
                es3 es3Var = (es3) obj;
                if (es3Var.d() != null) {
                    x77 x77Var = es3Var.w;
                    x77Var.getClass();
                    saa.a();
                    x77Var.X = true;
                    es3Var.F(true);
                    String strF = es3Var.f();
                    fs3 fs3Var = (fs3) es3Var.h;
                    gx gxVar = es3Var.i;
                    gxVar.getClass();
                    fm6 fm6VarG = es3Var.G(strF, fs3Var, gxVar);
                    es3Var.u = fm6VarG;
                    es3Var.D(List.of(fm6VarG.c()));
                    es3Var.q();
                    x77 x77Var2 = es3Var.w;
                    x77Var2.getClass();
                    saa.a();
                    x77Var2.X = false;
                    x77Var2.c();
                    break;
                }
                break;
            case 1:
                zs5 zs5Var = (zs5) obj;
                if (zs5Var.d() != null) {
                    zs5Var.H((kt5) zs5Var.h, zs5Var.i);
                    zs5Var.q();
                    break;
                }
                break;
            default:
                ArrayList arrayList = ((im6) obj).n;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((hm6) obj2).a(jm6Var);
                }
                break;
        }
    }
}
