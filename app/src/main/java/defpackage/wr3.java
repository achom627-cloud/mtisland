package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wr3 implements v63 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ wr3(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // defpackage.v63
    public final void a(w63 w63Var) {
        v63 v63Var;
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                yr3 yr3Var = (yr3) ((WeakReference) ((xr3) obj).Y).get();
                if (yr3Var != null) {
                    yr3Var.p0.execute(new b0(17, yr3Var));
                    return;
                }
                return;
            default:
                a16 a16Var = (a16) obj;
                synchronized (a16Var.X) {
                    try {
                        int i2 = a16Var.W - 1;
                        a16Var.W = i2;
                        if (a16Var.U && i2 == 0) {
                            a16Var.close();
                        }
                        v63Var = (v63) a16Var.Z;
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (v63Var != null) {
                    v63Var.a(w63Var);
                    return;
                }
                return;
        }
    }
}
