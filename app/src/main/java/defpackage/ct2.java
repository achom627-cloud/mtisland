package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ct2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ ct2(int i, gr1 gr1Var, ug5 ug5Var) {
        this.U = 3;
        this.W = gr1Var;
        this.X = ug5Var;
        this.V = i;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj = this.X;
        int i2 = this.V;
        Object obj2 = this.W;
        switch (i) {
            case 0:
                String str = (String) obj2;
                dt2 dt2Var = (dt2) obj;
                rl6[] rl6VarArr = new rl6[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    rl6VarArr[i3] = b2a.d(str + '.' + dt2Var.e[i3], c37.e, new rl6[0]);
                }
                return rl6VarArr;
            case 1:
                x83 x83Var = (x83) obj2;
                dt7 dt7Var = (dt7) obj;
                if (i2 > 0) {
                    x83Var.c();
                } else {
                    dt7Var.i(et7.V);
                }
                return mm7Var;
            case 2:
                km3 km3Var = (km3) obj2;
                try {
                    km3Var.q0.z(i2, (pt2) obj);
                    break;
                } catch (IOException e) {
                    pt2 pt2Var = pt2.X;
                    km3Var.g(pt2Var, pt2Var, e);
                }
                return mm7Var;
            case 3:
                t7a.e((gr1) obj2, null, null, new tg5((ug5) obj, i2, null, 3), 3);
                return mm7Var;
            default:
                ((x83) ((oy4) obj).getValue()).c();
                return Boolean.valueOf(((ed0) obj2).E(i2) != null);
        }
    }

    public /* synthetic */ ct2(int i, Object obj, Object obj2, int i2) {
        this.U = i2;
        this.V = i;
        this.W = obj;
        this.X = obj2;
    }

    public /* synthetic */ ct2(Object obj, int i, Object obj2, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = i;
        this.X = obj2;
    }
}
