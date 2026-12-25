package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class mz2 implements zz5 {
    public final File a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    public mz2(File file) {
        this.a = file;
    }

    @Override // defpackage.yd1
    public final void close() {
        this.b.set(true);
    }

    @Override // defpackage.zz5
    public final Object d(az1 az1Var) {
        rp1 rp1Var = null;
        if (this.b.get()) {
            ev2.r("This scope has already been closed.");
            return null;
        }
        return py9.d(this.a, new xa(this, rp1Var, 6), az1Var);
    }
}
