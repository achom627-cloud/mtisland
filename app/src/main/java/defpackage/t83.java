package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t83 implements i47 {
    public final Context U;
    public final String V;
    public final ts8 W;
    public final g77 X;
    public boolean Y;

    public t83(Context context, String str, ts8 ts8Var) {
        ts8Var.getClass();
        this.U = context;
        this.V = str;
        this.W = ts8Var;
        this.X = new g77(new nz2(2, this));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        g77 g77Var = this.X;
        if (g77Var.e()) {
            ((s83) g77Var.getValue()).close();
        }
    }

    @Override // defpackage.i47
    public final String getDatabaseName() {
        return this.V;
    }

    @Override // defpackage.i47
    public final n83 h0() {
        return ((s83) this.X.getValue()).g(false);
    }

    @Override // defpackage.i47
    public final n83 p0() {
        return ((s83) this.X.getValue()).g(true);
    }

    @Override // defpackage.i47
    public final void setWriteAheadLoggingEnabled(boolean z) {
        g77 g77Var = this.X;
        if (g77Var.e()) {
            ((s83) g77Var.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.Y = z;
    }
}
