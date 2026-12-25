package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ih2 implements z83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ f26 V;

    public /* synthetic */ ih2(f26 f26Var) {
        this.V = f26Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        ni7 ni7Var = ni7.U;
        f26 f26Var = this.V;
        switch (i) {
            case 0:
                jh2 jh2Var = (jh2) obj;
                if (!jh2Var.h0) {
                    return ni7.V;
                }
                if (jh2Var.j0 != null) {
                    vv3.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                jh2Var.j0 = null;
                f26Var.U = f26Var.U;
                return ni7Var;
            default:
                if (!((nl3) obj).k0) {
                    return ni7Var;
                }
                f26Var.U = false;
                return ni7.W;
        }
    }

    public /* synthetic */ ih2(i86 i86Var, jh2 jh2Var, f26 f26Var) {
        this.V = f26Var;
    }
}
