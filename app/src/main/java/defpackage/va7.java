package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class va7 implements w93 {
    public final /* synthetic */ x83 a;

    public va7(x83 x83Var) {
        this.a = x83Var;
    }

    public final float a() {
        return ((Number) this.a.c()).floatValue();
    }

    @Override // defpackage.w93
    public final j93 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof va7)) {
            return false;
        }
        return oz3.d(this.a, ((w93) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
