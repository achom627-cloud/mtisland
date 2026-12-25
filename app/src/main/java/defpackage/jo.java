package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jo implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ vo V;

    public /* synthetic */ jo(vo voVar, int i) {
        this.U = i;
        this.V = voVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i = this.U;
        vo voVar = this.V;
        switch (i) {
            case 0:
                if ((voVar.S0 & 1) != 0) {
                    voVar.z(0);
                }
                if ((voVar.S0 & 4096) != 0) {
                    voVar.z(108);
                }
                voVar.R0 = false;
                voVar.S0 = 0;
                break;
            default:
                voVar.p0.showAtLocation(voVar.o0, 55, 0, 0);
                mu7 mu7Var = voVar.r0;
                if (mu7Var != null) {
                    mu7Var.b();
                }
                if (voVar.s0 && (viewGroup = voVar.t0) != null && viewGroup.isLaidOut()) {
                    voVar.o0.setAlpha(0.0f);
                    mu7 mu7VarA = vt7.a(voVar.o0);
                    mu7VarA.a(1.0f);
                    voVar.r0 = mu7VarA;
                    mu7VarA.d(new mo(0, this));
                } else {
                    voVar.o0.setAlpha(1.0f);
                    voVar.o0.setVisibility(0);
                }
                break;
        }
    }
}
