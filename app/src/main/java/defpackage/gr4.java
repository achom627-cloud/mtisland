package defpackage;

import android.media.ImageReader;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gr4 implements xs3, v63 {
    public final Object U;
    public final rg0 V;
    public int W;
    public final tq1 X;
    public boolean Y;
    public final x8a Z;
    public ws3 a0;
    public Executor b0;
    public final LongSparseArray c0;
    public final LongSparseArray d0;
    public int e0;
    public final ArrayList f0;
    public final ArrayList g0;

    public gr4(int i, int i2, int i3, int i4) {
        x8a x8aVar = new x8a(ImageReader.newInstance(i, i2, i3, i4));
        this.U = new Object();
        this.V = new rg0(this);
        this.W = 0;
        this.X = new tq1(11, this);
        this.Y = false;
        this.c0 = new LongSparseArray();
        this.d0 = new LongSparseArray();
        this.g0 = new ArrayList();
        this.Z = x8aVar;
        this.e0 = 0;
        this.f0 = new ArrayList(m());
    }

    @Override // defpackage.v63
    public final void a(w63 w63Var) {
        synchronized (this.U) {
            d(w63Var);
        }
    }

    @Override // defpackage.xs3
    public final int b() {
        int iB;
        synchronized (this.U) {
            iB = this.Z.b();
        }
        return iB;
    }

    @Override // defpackage.xs3
    public final int c() {
        int iC;
        synchronized (this.U) {
            iC = this.Z.c();
        }
        return iC;
    }

    @Override // defpackage.xs3
    public final void close() {
        synchronized (this.U) {
            try {
                if (this.Y) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f0);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((us3) obj).close();
                }
                this.f0.clear();
                this.Z.close();
                this.Y = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(w63 w63Var) {
        synchronized (this.U) {
            try {
                int iIndexOf = this.f0.indexOf(w63Var);
                if (iIndexOf >= 0) {
                    this.f0.remove(iIndexOf);
                    int i = this.e0;
                    if (iIndexOf <= i) {
                        this.e0 = i - 1;
                    }
                }
                this.g0.remove(w63Var);
                if (this.W > 0) {
                    h(this.Z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(xm6 xm6Var) {
        ws3 ws3Var;
        Executor executor;
        synchronized (this.U) {
            try {
                if (this.f0.size() < m()) {
                    xm6Var.g(this);
                    this.f0.add(xm6Var);
                    ws3Var = this.a0;
                    executor = this.b0;
                } else {
                    cba.b("TAG", "Maximum image number reached.");
                    xm6Var.close();
                    ws3Var = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ws3Var != null) {
            if (executor != null) {
                executor.execute(new kd(24, this, ws3Var));
            } else {
                ws3Var.d(this);
            }
        }
    }

    @Override // defpackage.xs3
    public final us3 f() {
        synchronized (this.U) {
            try {
                if (this.f0.isEmpty()) {
                    return null;
                }
                if (this.e0 >= this.f0.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (int i2 = 0; i2 < this.f0.size() - 1; i2++) {
                    if (!this.g0.contains(this.f0.get(i2))) {
                        arrayList.add((us3) this.f0.get(i2));
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((us3) obj).close();
                }
                int size2 = this.f0.size();
                ArrayList arrayList2 = this.f0;
                this.e0 = size2;
                us3 us3Var = (us3) arrayList2.get(size2 - 1);
                this.g0.add(us3Var);
                return us3Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xs3
    public final int g() {
        int iG;
        synchronized (this.U) {
            iG = this.Z.g();
        }
        return iG;
    }

    @Override // defpackage.xs3
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.U) {
            surface = this.Z.getSurface();
        }
        return surface;
    }

    public final void h(xs3 xs3Var) {
        us3 us3VarN;
        synchronized (this.U) {
            try {
                if (this.Y) {
                    return;
                }
                int size = this.d0.size() + this.f0.size();
                if (size >= xs3Var.m()) {
                    cba.b("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        us3VarN = xs3Var.n();
                        if (us3VarN != null) {
                            this.W--;
                            size++;
                            this.d0.put(us3VarN.w().c(), us3VarN);
                            i();
                        }
                    } catch (IllegalStateException e) {
                        if (cba.f("MetadataImageReader", 3)) {
                            Log.d("MetadataImageReader", "Failed to acquire next image.", e);
                        }
                        us3VarN = null;
                    }
                    if (us3VarN == null || this.W <= 0) {
                        break;
                    }
                } while (size < xs3Var.m());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        synchronized (this.U) {
            try {
                for (int size = this.c0.size() - 1; size >= 0; size--) {
                    js3 js3Var = (js3) this.c0.valueAt(size);
                    long jC = js3Var.c();
                    us3 us3Var = (us3) this.d0.get(jC);
                    if (us3Var != null) {
                        this.d0.remove(jC);
                        this.c0.removeAt(size);
                        e(new xm6(us3Var, null, js3Var));
                    }
                }
                l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xs3
    public final void j() {
        synchronized (this.U) {
            this.Z.j();
            this.a0 = null;
            this.b0 = null;
            this.W = 0;
        }
    }

    @Override // defpackage.xs3
    public final void k(ws3 ws3Var, Executor executor) {
        synchronized (this.U) {
            ws3Var.getClass();
            this.a0 = ws3Var;
            executor.getClass();
            this.b0 = executor;
            this.Z.k(this.X, executor);
        }
    }

    public final void l() {
        synchronized (this.U) {
            try {
                if (this.d0.size() != 0 && this.c0.size() != 0) {
                    long jKeyAt = this.d0.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.c0.keyAt(0);
                    bj9.c(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.d0.size() - 1; size >= 0; size--) {
                            if (this.d0.keyAt(size) < jKeyAt2) {
                                ((us3) this.d0.valueAt(size)).close();
                                this.d0.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.c0.size() - 1; size2 >= 0; size2--) {
                            if (this.c0.keyAt(size2) < jKeyAt) {
                                this.c0.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xs3
    public final int m() {
        int iM;
        synchronized (this.U) {
            iM = this.Z.m();
        }
        return iM;
    }

    @Override // defpackage.xs3
    public final us3 n() {
        synchronized (this.U) {
            try {
                if (this.f0.isEmpty()) {
                    return null;
                }
                if (this.e0 >= this.f0.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = this.f0;
                int i = this.e0;
                this.e0 = i + 1;
                us3 us3Var = (us3) arrayList.get(i);
                this.g0.add(us3Var);
                return us3Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
