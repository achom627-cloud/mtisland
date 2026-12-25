package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o57 implements on1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o57(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.on1
    public final void accept(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                kx kxVar = (kx) obj;
                for (Map.Entry entry : ((Map) obj2).entrySet()) {
                    int i2 = kxVar.b - ((zw) entry.getKey()).f;
                    if (((zw) entry.getKey()).g) {
                        i2 = -i2;
                    }
                    int i3 = uh7.i(i2);
                    g57 g57Var = (g57) entry.getValue();
                    g57Var.getClass();
                    saa.e(new e57(g57Var, i3, -1));
                }
                break;
            case 1:
                ca2 ca2Var = (ca2) obj2;
                cba.b("SurfaceViewImpl", "Safe to release surface.");
                if (ca2Var != null) {
                    ca2Var.a();
                }
                break;
            default:
                ((ie0) obj2).a((jx) obj);
                break;
        }
    }
}
