package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ik extends t54 implements n93 {
    public static final ik W;
    public static final ik X;
    public static final ik Y;
    public static final ik Z;
    public final /* synthetic */ int V;

    static {
        int i = 2;
        W = new ik(i, 0);
        X = new ik(i, 1);
        Y = new ik(i, 2);
        Z = new ik(i, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ik(int i, int i2) {
        super(i);
        this.V = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        boolean z = false;
        switch (this.V) {
            case 0:
                long j = ((tx3) obj).a;
                long j2 = ((tx3) obj2).a;
                Map map = dv7.a;
                return u2a.e(0.0f, 400.0f, new tx3(4294967297L), 1);
            case 1:
                js2 js2Var = (js2) obj2;
                if (((js2) obj) == js2Var && js2Var == js2.W) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                x16 x16Var = (x16) obj;
                x16 x16Var2 = (x16) obj2;
                x16Var.getClass();
                x16Var2.getClass();
                float f = x16Var.b;
                float f2 = x16Var.d;
                float f3 = p95.f(x16Var2.c());
                if (f3 >= f && f3 < f2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                x16 x16Var3 = (x16) obj;
                x16 x16Var4 = (x16) obj2;
                x16Var3.getClass();
                x16Var4.getClass();
                float f4 = x16Var3.a;
                float f5 = x16Var3.c;
                float fE = p95.e(x16Var4.c());
                if (fE >= f4 && fE < f5) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
