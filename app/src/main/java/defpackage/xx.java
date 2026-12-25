package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xx extends ku4 {
    public re7 i0;
    public final /* synthetic */ yx j0;

    public xx(yx yxVar) {
        this.j0 = yxVar;
    }

    @Override // defpackage.ku4
    public final void P0() {
        yx yxVar = this.j0;
        yxVar.b = this;
        if (yxVar.c != null) {
            this.i0 = h79.c(this, new n(11, this, yxVar));
        }
    }

    @Override // defpackage.ku4
    public final void Q0() {
        yx yxVar = this.j0;
        if (yxVar.b == this) {
            yxVar.b = null;
        }
        re7 re7Var = this.i0;
        if (re7Var != null) {
            re7Var.b();
        }
        this.i0 = null;
    }
}
