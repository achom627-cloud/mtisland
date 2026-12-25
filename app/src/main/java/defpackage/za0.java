package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class za0 implements ya0 {
    public final wl0 b;
    public final Throwable c;

    public za0(wl0 wl0Var) {
        this.b = wl0Var;
        String property = System.getProperty("io.ktor.development");
        if (property == null || !Boolean.parseBoolean(property)) {
            return;
        }
        int iHashCode = wl0Var.hashCode();
        n58.b(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        Throwable th = new Throwable("WriteTask 0x".concat(string));
        fv9.d(th);
        this.c = th;
    }

    @Override // defpackage.ya0
    public final Throwable b() {
        return this.c;
    }

    @Override // defpackage.ya0
    public final rp1 c() {
        return this.b;
    }
}
