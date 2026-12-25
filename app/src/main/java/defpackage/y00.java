package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y00 implements x00 {
    public float U = -1.0f;
    public Object V;

    @Override // defpackage.x00
    public float a() {
        return ((l44) this.V).a();
    }

    @Override // defpackage.x00
    public boolean b(float f) {
        if (this.U == f) {
            return true;
        }
        this.U = f;
        return false;
    }

    @Override // defpackage.x00
    public float c() {
        return ((l44) this.V).b();
    }

    @Override // defpackage.x00
    public l44 d() {
        return (l44) this.V;
    }

    @Override // defpackage.x00
    public boolean e(float f) {
        return !((l44) this.V).c();
    }

    @Override // defpackage.x00
    public boolean isEmpty() {
        return false;
    }
}
