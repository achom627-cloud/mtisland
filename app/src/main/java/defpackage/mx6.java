package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mx6 implements ht3 {
    public final tz2 U;
    public final h5a V;
    public final Object W = new Object();
    public boolean X;
    public final s90 Y;

    public mx6(s90 s90Var, tz2 tz2Var, h5a h5aVar) {
        this.U = tz2Var;
        this.V = h5aVar;
        this.Y = s90Var;
    }

    @Override // defpackage.ht3
    public final aj5 P() {
        synchronized (this.W) {
            if (this.X) {
                throw new IllegalStateException("closed");
            }
        }
        return null;
    }

    @Override // defpackage.ht3
    public final h5a S() {
        return this.V;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.W) {
            this.X = true;
            s90 s90Var = this.Y;
            if (s90Var != null) {
                try {
                    s90Var.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // defpackage.ht3
    public final tz2 getFileSystem() {
        return this.U;
    }

    @Override // defpackage.ht3
    public final s90 k0() {
        s90 s90Var;
        synchronized (this.W) {
            try {
                if (this.X) {
                    throw new IllegalStateException("closed");
                }
                s90Var = this.Y;
                if (s90Var == null) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return s90Var;
    }
}
