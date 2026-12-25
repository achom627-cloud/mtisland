package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c16 extends z56 {
    public final String V;
    public final long W;
    public final k06 X;

    public c16(String str, long j, k06 k06Var) {
        this.V = str;
        this.W = j;
        this.X = k06Var;
    }

    @Override // defpackage.z56
    public final long g() {
        return this.W;
    }

    @Override // defpackage.z56
    public final qp4 h() {
        String str = this.V;
        if (str != null) {
            p26 p26Var = qp4.b;
            try {
                return v58.a(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.z56
    public final s90 k0() {
        return this.X;
    }
}
