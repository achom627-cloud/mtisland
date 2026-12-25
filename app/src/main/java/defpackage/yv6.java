package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yv6 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ float V;
    public final /* synthetic */ g26 W;
    public final /* synthetic */ xe6 X;
    public final /* synthetic */ z83 Y;

    public /* synthetic */ yv6(float f, g26 g26Var, xe6 xe6Var, z83 z83Var, int i) {
        this.U = i;
        this.V = f;
        this.W = g26Var;
        this.X = xe6Var;
        this.Y = z83Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        float fA;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        z83 z83Var = this.Y;
        xe6 xe6Var = this.X;
        g26 g26Var = this.W;
        float f = this.V;
        wl wlVar = (wl) obj;
        switch (i) {
            case 0:
                float fAbs = Math.abs(((Number) wlVar.e.getValue()).floatValue());
                float fAbs2 = Math.abs(f);
                ji5 ji5Var = wlVar.e;
                if (fAbs < fAbs2) {
                    w4a.c(wlVar, xe6Var, z83Var, ((Number) ji5Var.getValue()).floatValue() - g26Var.U);
                    g26Var.U = ((Number) ji5Var.getValue()).floatValue();
                } else {
                    float fD = w4a.d(((Number) ji5Var.getValue()).floatValue(), f);
                    w4a.c(wlVar, xe6Var, z83Var, fD - g26Var.U);
                    wlVar.a();
                    g26Var.U = fD;
                }
                break;
            default:
                float fD2 = w4a.d(((Number) wlVar.e.getValue()).floatValue(), f);
                float f2 = fD2 - g26Var.U;
                try {
                    fA = xe6Var.a(f2);
                } catch (CancellationException unused) {
                    wlVar.a();
                    fA = 0.0f;
                }
                z83Var.n(Float.valueOf(fA));
                if (Math.abs(f2 - fA) > 0.5f || fD2 != ((Number) wlVar.e.getValue()).floatValue()) {
                    wlVar.a();
                }
                g26Var.U += fA;
                break;
        }
        return mm7Var;
    }
}
