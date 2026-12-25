package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b26 implements lo1 {
    public final /* synthetic */ int a = 1;
    public final String b;
    public final nj c;
    public final boolean d;
    public final uj e;
    public final Object f;

    public b26(String str, nj njVar, nj njVar2, sj sjVar, boolean z) {
        this.b = str;
        this.c = njVar;
        this.e = njVar2;
        this.f = sjVar;
        this.d = z;
    }

    @Override // defpackage.lo1
    public final wn1 a(ti4 ti4Var, ji4 ji4Var, a10 a10Var) {
        switch (this.a) {
            case 0:
                return new a26(ti4Var, a10Var, this);
            default:
                return new e46(ti4Var, a10Var, this);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "RectangleShape{position=" + this.e + ", size=" + ((uj) this.f) + '}';
            default:
                return super.toString();
        }
    }

    public b26(String str, uj ujVar, mj mjVar, nj njVar, boolean z) {
        this.b = str;
        this.e = ujVar;
        this.f = mjVar;
        this.c = njVar;
        this.d = z;
    }
}
