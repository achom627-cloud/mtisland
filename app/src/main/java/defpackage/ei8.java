package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ei8 implements nh8 {
    public volatile boolean V;
    public ph8 W;
    public nh8 X;
    public pe8 Y;
    public t37 a0;
    public long b0;
    public long c0;
    public final vl8 e0;
    public final lb8 f0;
    public final wa8[] g0;
    public volatile pe8 h0;
    public String i0;
    public String j0;
    public final /* synthetic */ fi8 k0;
    public List Z = new ArrayList();
    public ArrayList d0 = new ArrayList();
    public final String U = "connecting_and_lb";

    public ei8(fi8 fi8Var, vl8 vl8Var, wa8[] wa8VarArr, String str, String str2) {
        this.k0 = fi8Var;
        Logger logger = lb8.a;
        lb8 lb8VarC = fb8.a.c();
        this.f0 = lb8VarC == null ? lb8.b : lb8VarC;
        this.e0 = vl8Var;
        this.g0 = wa8VarArr;
        this.i0 = str;
        this.j0 = str2;
        for (wa8 wa8Var : wa8VarArr) {
        }
    }

    @Override // defpackage.nh8
    public final boolean a() {
        if (this.V) {
            return this.X.a();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:11:0x001f, B:13:0x0029, B:14:0x002d, B:18:0x0031, B:19:0x0037), top: B:41:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042 A[LOOP:3: B:21:0x003c->B:23:0x0042, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0063, code lost:
    
        if (r0.hasNext() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r5)
            java.util.List r1 = r5.Z     // Catch: java.lang.Throwable -> L54
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L54
            if (r1 == 0) goto L56
            r0 = 0
            r5.Z = r0     // Catch: java.lang.Throwable -> L54
            r1 = 1
            r5.V = r1     // Catch: java.lang.Throwable -> L54
            t37 r2 = r5.a0     // Catch: java.lang.Throwable -> L54
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L53
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L1e:
            monitor-enter(r2)
            java.util.Collection r3 = r2.W     // Catch: java.lang.Throwable -> L2f
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L2f
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L2f
            if (r3 == 0) goto L31
            r2.W = r0     // Catch: java.lang.Throwable -> L2f
            r2.U = r1     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            return
        L2f:
            r5 = move-exception
            goto L51
        L31:
            java.util.Collection r3 = r2.W     // Catch: java.lang.Throwable -> L2f
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L2f
            r2.W = r5     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            java.util.Iterator r5 = r3.iterator()
        L3c:
            boolean r4 = r5.hasNext()
            if (r4 == 0) goto L4c
            java.lang.Object r4 = r5.next()
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r4.run()
            goto L3c
        L4c:
            r3.clear()
            r5 = r3
            goto L1e
        L51:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            throw r5
        L53:
            return
        L54:
            r0 = move-exception
            goto L74
        L56:
            java.util.List r1 = r5.Z     // Catch: java.lang.Throwable -> L54
            r5.Z = r0     // Catch: java.lang.Throwable -> L54
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            java.util.Iterator r0 = r1.iterator()
        L5f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L6f
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L5f
        L6f:
            r1.clear()
            r0 = r1
            goto L5
        L74:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei8.b():void");
    }

    public final synchronized void c() {
        if (this.i0 != null) {
            this.i0 = null;
            this.j0 = null;
            for (wa8 wa8Var : this.g0) {
            }
        }
    }

    @Override // defpackage.nh8
    public final void d() {
        c89.k("May only be called after start", this.W != null);
        e(new hi8(this, 3));
    }

    public final void e(Runnable runnable) {
        c89.k("May only be called after start", this.W != null);
        synchronized (this) {
            try {
                if (this.V) {
                    runnable.run();
                } else {
                    this.Z.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nh8
    public final void f(ab8 ab8Var) {
        c89.k("May only be called before start", this.W == null);
        this.d0.add(new ju8(this, ab8Var, false, 11));
    }

    @Override // defpackage.nh8
    public final void g() {
        c89.k("May only be called after start", this.W != null);
        if (this.V) {
            this.X.g();
        } else {
            e(new hi8(this, 2));
        }
    }

    @Override // defpackage.nh8
    public final void h(qb8 qb8Var) {
        c89.k("May only be called before start", this.W == null);
        c89.n(qb8Var, "decompressorRegistry");
        this.d0.add(new ca3(this, qb8Var, false, 12));
    }

    @Override // defpackage.nh8
    public final void j(ob8 ob8Var) {
        c89.k("May only be called before start", this.W == null);
        this.d0.add(new ju8(this, ob8Var, false, 12));
    }

    @Override // defpackage.nh8
    public final void k(int i) {
        c89.k("May only be called before start", this.W == null);
        this.d0.add(new gi8(this, i, 1));
    }

    @Override // defpackage.nh8
    public final void l(int i) {
        c89.k("May only be called after start", this.W != null);
        if (this.V) {
            this.X.l(i);
        } else {
            e(new gi8(this, i, 0));
        }
    }

    @Override // defpackage.nh8
    public final void o() {
        c89.k("May only be called before start", this.W == null);
        this.d0.add(new hi8(this, 0));
    }

    @Override // defpackage.nh8
    public final void q(gb0 gb0Var) {
        c89.k("May only be called after start", this.W != null);
        if (this.V) {
            this.X.q(gb0Var);
        } else {
            e(new ca3(this, gb0Var, false, 13));
        }
    }

    @Override // defpackage.nh8
    public final void r(gj8 gj8Var) {
        if (this.e0.a.c()) {
            gj8Var.a.add("wait_for_ready");
            pe8 pe8Var = this.h0;
            if (pe8Var != null && !pe8Var.f()) {
                gj8Var.a(pe8Var, "Last Pick Failure");
            }
        }
        synchronized (this) {
            try {
                if (this.W == null) {
                    return;
                }
                nh8 nh8Var = this.X;
                String str = this.U;
                if (nh8Var != null) {
                    StringBuilder sb = new StringBuilder(str.length() + 6);
                    sb.append(str);
                    sb.append("_delay");
                    String string = sb.toString();
                    long j = this.c0 - this.b0;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 2);
                    sb2.append(j);
                    sb2.append("ns");
                    gj8Var.a(sb2.toString(), string);
                    this.X.r(gj8Var);
                } else {
                    StringBuilder sb3 = new StringBuilder(str.length() + 6);
                    sb3.append(str);
                    sb3.append("_delay");
                    String string2 = sb3.toString();
                    long jNanoTime = System.nanoTime() - this.b0;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(jNanoTime).length() + 2);
                    sb4.append(jNanoTime);
                    sb4.append("ns");
                    gj8Var.a(sb4.toString(), string2);
                    gj8Var.a.add("was_still_waiting");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nh8
    public final void s(ph8 ph8Var) {
        pe8 pe8Var;
        boolean z;
        int i = 0;
        c89.k("already started", this.W == null);
        synchronized (this) {
            try {
                pe8Var = this.Y;
                z = this.V;
                if (!z) {
                    t37 t37Var = new t37(ph8Var);
                    this.a0 = t37Var;
                    ph8Var = t37Var;
                }
                this.W = ph8Var;
                this.b0 = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pe8Var != null) {
            ph8Var.m(pe8Var, oh8.U, new od8());
            return;
        }
        if (z) {
            ArrayList arrayList = this.d0;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
            this.d0 = null;
            this.X.s(ph8Var);
        }
    }

    @Override // defpackage.nh8
    public final void t(int i) {
        c89.k("May only be called before start", this.W == null);
        this.d0.add(new gi8(this, i, 2));
    }

    @Override // defpackage.nh8
    public final void v(pe8 pe8Var) {
        int i = 0;
        boolean z = true;
        c89.k("May only be called after start", this.W != null);
        c89.n(pe8Var, "reason");
        synchronized (this) {
            try {
                nh8 nh8Var = this.X;
                if (nh8Var == null) {
                    gl8 gl8Var = gl8.U;
                    if (nh8Var != null) {
                        z = false;
                    }
                    c89.l(nh8Var, "realStream already set to %s", z);
                    this.X = gl8Var;
                    this.c0 = System.nanoTime();
                    this.Y = pe8Var;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            e(new ju8(this, pe8Var, false, 13));
        } else {
            b();
            c();
            while (true) {
                wa8[] wa8VarArr = this.g0;
                if (i >= wa8VarArr.length) {
                    break;
                }
                wa8 wa8Var = wa8VarArr[i];
                i++;
            }
            this.W.m(pe8Var, oh8.U, new od8());
        }
        fi8 fi8Var = this.k0;
        synchronized (fi8Var.b) {
            try {
                if (fi8Var.g != null) {
                    boolean zRemove = fi8Var.i.remove(this);
                    if (!fi8Var.f() && zRemove) {
                        fi8Var.d.b(fi8Var.f);
                        if (((pe8) fi8Var.j.V) != null) {
                            fi8Var.d.b(fi8Var.g);
                            fi8Var.g = null;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.k0.d.a();
    }
}
