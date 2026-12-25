package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jz2 implements ht3 {
    public final aj5 U;
    public final tz2 V;
    public final String W;
    public final AutoCloseable X;
    public final Object Y = new Object();
    public boolean Z;
    public k06 a0;

    public jz2(aj5 aj5Var, tz2 tz2Var, String str, AutoCloseable autoCloseable) {
        this.U = aj5Var;
        this.V = tz2Var;
        this.W = str;
        this.X = autoCloseable;
    }

    @Override // defpackage.ht3
    public final aj5 P() {
        aj5 aj5Var;
        synchronized (this.Y) {
            if (this.Z) {
                throw new IllegalStateException("closed");
            }
            aj5Var = this.U;
        }
        return aj5Var;
    }

    @Override // defpackage.ht3
    public final h5a S() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0014 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.AutoCloseable
    public final void close() {
        AutoCloseable autoCloseable;
        synchronized (this.Y) {
            this.Z = true;
            k06 k06Var = this.a0;
            if (k06Var != null) {
                try {
                    k06Var.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
                autoCloseable = this.X;
                if (autoCloseable != null) {
                    try {
                        kq5.x(autoCloseable);
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                    }
                }
            } else {
                autoCloseable = this.X;
                if (autoCloseable != null) {
                    kq5.x(autoCloseable);
                }
            }
            throw th;
        }
    }

    @Override // defpackage.ht3
    public final tz2 getFileSystem() {
        return this.V;
    }

    @Override // defpackage.ht3
    public final s90 k0() {
        synchronized (this.Y) {
            if (this.Z) {
                throw new IllegalStateException("closed");
            }
            k06 k06Var = this.a0;
            if (k06Var != null) {
                return k06Var;
            }
            k06 k06VarH = f79.h(this.V.T(this.U));
            this.a0 = k06VarH;
            return k06VarH;
        }
    }
}
