package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class px2 implements y46 {
    public final z46 U;
    public final long V;

    public px2(z46 z46Var, long j) {
        z46Var.getClass();
        this.U = z46Var;
        this.V = j;
    }

    @Override // defpackage.y46
    public final boolean Q() {
        return false;
    }

    @Override // defpackage.y46
    public final int T() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof px2) {
            px2 px2Var = (px2) obj;
            return oz3.d(this.U, px2Var.U) && this.V == px2Var.V;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + uq1.c(kq5.g(this.U.hashCode() * 31, 31, false), 31, this.V);
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        return null;
    }

    public final String toString() {
        return "ExtensionRequestFailure(requestMetadata=" + this.U + ", wasImageCaptured=false, frameNumber=" + ((Object) h83.a(this.V)) + ", reason=0)";
    }
}
