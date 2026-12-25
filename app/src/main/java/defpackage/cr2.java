package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cr2 implements hu3 {
    public final boolean U;

    public cr2(boolean z) {
        this.U = z;
    }

    @Override // defpackage.hu3
    public final boolean h() {
        return this.U;
    }

    @Override // defpackage.hu3
    public final b45 i() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.U ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
