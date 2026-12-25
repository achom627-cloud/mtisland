package defpackage;

import android.view.DragEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ee implements View.OnDragListener, hh2 {
    public final jh2 a;
    public final at b;
    public final de c;

    public ee() {
        jh2 jh2Var = new jh2();
        jh2Var.k0 = 0L;
        this.a = jh2Var;
        this.b = new at(0);
        this.c = new de(this);
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        i86 i86Var = new i86(23, dragEvent);
        int action = dragEvent.getAction();
        ni7 ni7Var = ni7.U;
        at atVar = this.b;
        jh2 jh2Var = this.a;
        switch (action) {
            case 1:
                f26 f26Var = new f26();
                ih2 ih2Var = new ih2(i86Var, jh2Var, f26Var);
                if (ih2Var.n(jh2Var) == ni7Var) {
                    i18.i(jh2Var, ih2Var);
                }
                boolean z = f26Var.U;
                atVar.getClass();
                us usVar = new us(atVar);
                while (usVar.hasNext()) {
                    ((jh2) usVar.next()).b1();
                }
                return z;
            case 2:
                jh2Var.a1(i86Var);
                return false;
            case 3:
                return jh2Var.X0();
            case 4:
                ip1 ip1Var = new ip1(6, i86Var);
                if (ip1Var.n(jh2Var) == ni7Var) {
                    i18.i(jh2Var, ip1Var);
                }
                atVar.clear();
                return false;
            case 5:
                jh2Var.Y0();
                return false;
            case 6:
                jh2Var.Z0();
                return false;
            default:
                return false;
        }
    }
}
