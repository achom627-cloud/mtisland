package defpackage;

import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mr3 implements hm6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ to7 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mr3(to7 to7Var, Object obj, int i) {
        this.a = i;
        this.b = to7Var;
        this.c = obj;
    }

    @Override // defpackage.hm6
    public final void a(jm6 jm6Var) {
        int i = this.a;
        Object obj = this.c;
        to7 to7Var = this.b;
        switch (i) {
            case 0:
                rr3 rr3Var = (rr3) to7Var;
                tr3 tr3Var = (tr3) obj;
                if (rr3Var.d() != null) {
                    saa.a();
                    gm6 gm6Var = rr3Var.y;
                    if (gm6Var != null) {
                        gm6Var.b();
                        rr3Var.y = null;
                    }
                    tt3 tt3Var = rr3Var.x;
                    if (tt3Var != null) {
                        tt3Var.a();
                        rr3Var.x = null;
                    }
                    tr3Var.c();
                    rr3Var.f();
                    vr3 vr3Var = (vr3) rr3Var.h;
                    gx gxVar = rr3Var.i;
                    gxVar.getClass();
                    fm6 fm6VarF = rr3Var.F(vr3Var, gxVar);
                    rr3Var.w = fm6VarF;
                    rr3Var.D(List.of(fm6VarF.c()));
                    rr3Var.q();
                    break;
                }
                break;
            default:
                or4 or4Var = (or4) to7Var;
                jm6Var.getClass();
                or4Var.D(qz8.k(or4Var.G((Size) obj).c()));
                or4Var.q();
                break;
        }
    }
}
