package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a07 implements zz6 {
    public final mu U = new mu(0);

    public final boolean g(int i) {
        return (this.U.get() & i) != 0;
    }

    public final void h(int i) {
        mu muVar;
        int i2;
        do {
            muVar = this.U;
            i2 = muVar.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!muVar.compareAndSet(i2, i2 | i));
    }
}
