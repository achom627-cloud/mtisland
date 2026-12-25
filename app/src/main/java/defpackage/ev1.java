package defpackage;

import android.os.Trace;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ev1 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    public ev1() {
        ty4 ty4Var = new ty4(new va3[16]);
        this.c = ty4Var;
        iy4 iy4Var = sb6.a;
        this.d = new iy4();
        this.e = ty4Var;
        this.f = new ty4(new Object[16]);
        this.g = new ty4(new x83[16]);
    }

    public static final boolean f(va3 va3Var, ty4 ty4Var) {
        Object[] objArr = ty4Var.U;
        int i = ty4Var.W;
        for (int i2 = 0; i2 < i; i2++) {
            c36 c36Var = ((va3) objArr[i2]).a;
            if (c36Var instanceof gk5) {
                ty4 ty4Var2 = ((gk5) c36Var).V;
                if (ty4Var2.m(va3Var) || f(va3Var, ty4Var2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void a() {
        this.a = null;
        this.b = null;
        ty4 ty4Var = (ty4) this.c;
        ty4Var.j();
        ((iy4) this.d).b();
        this.e = ty4Var;
        ((ty4) this.f).j();
        ((ty4) this.g).j();
        this.h = null;
        this.i = null;
        this.j = null;
    }

    public void b() {
        Set set = (Set) this.a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                c36 c36Var = (c36) it.next();
                it.remove();
                c36Var.b();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x006e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c() {
        /*
            r8 = this;
            java.lang.Object r0 = r8.c
            ty4 r0 = (defpackage.ty4) r0
            java.lang.Object r1 = r8.f
            ty4 r1 = (defpackage.ty4) r1
            java.lang.Object r2 = r8.a
            java.util.Set r2 = (java.util.Set) r2
            if (r2 != 0) goto L10
            goto Lb4
        L10:
            r3 = 0
            r8.k = r3
            int r3 = r1.W
            r4 = 13
            if (r3 == 0) goto L73
            java.lang.String r3 = "Compose:onForgotten"
            android.os.Trace.beginSection(r3)
            java.lang.Object r3 = r8.h     // Catch: java.lang.Throwable -> L6e
            iy4 r3 = (defpackage.iy4) r3     // Catch: java.lang.Throwable -> L6e
            int r5 = r1.W     // Catch: java.lang.Throwable -> L6e
            int r5 = r5 + (-1)
        L26:
            r6 = -1
            if (r6 >= r5) goto L6a
            java.lang.Object[] r6 = r1.U     // Catch: java.lang.Throwable -> L6e
            r6 = r6[r5]     // Catch: java.lang.Throwable -> L6e
            boolean r7 = r6 instanceof defpackage.va3     // Catch: java.lang.Throwable -> L3d
            if (r7 == 0) goto L3f
            r7 = r6
            va3 r7 = (defpackage.va3) r7     // Catch: java.lang.Throwable -> L3d
            c36 r7 = r7.a     // Catch: java.lang.Throwable -> L3d
            r2.remove(r7)     // Catch: java.lang.Throwable -> L3d
            r7.c()     // Catch: java.lang.Throwable -> L3d
            goto L3f
        L3d:
            r0 = move-exception
            goto L5b
        L3f:
            boolean r7 = r6 instanceof defpackage.fk1     // Catch: java.lang.Throwable -> L3d
            if (r7 == 0) goto L58
            if (r3 == 0) goto L52
            boolean r7 = r3.c(r6)     // Catch: java.lang.Throwable -> L3d
            if (r7 == 0) goto L52
            r7 = r6
            fk1 r7 = (defpackage.fk1) r7     // Catch: java.lang.Throwable -> L3d
            r7.e()     // Catch: java.lang.Throwable -> L3d
            goto L58
        L52:
            r7 = r6
            fk1 r7 = (defpackage.fk1) r7     // Catch: java.lang.Throwable -> L3d
            r7.g()     // Catch: java.lang.Throwable -> L3d
        L58:
            int r5 = r5 + (-1)
            goto L26
        L5b:
            java.lang.Object r8 = r8.b     // Catch: java.lang.Throwable -> L6e
            gl1 r8 = (defpackage.gl1) r8     // Catch: java.lang.Throwable -> L6e
            if (r8 == 0) goto L69
            up0 r1 = new up0     // Catch: java.lang.Throwable -> L6e
            r1.<init>(r4, r8, r6)     // Catch: java.lang.Throwable -> L6e
            defpackage.t29.c(r0, r1)     // Catch: java.lang.Throwable -> L6e
        L69:
            throw r0     // Catch: java.lang.Throwable -> L6e
        L6a:
            android.os.Trace.endSection()
            goto L73
        L6e:
            r8 = move-exception
            android.os.Trace.endSection()
            throw r8
        L73:
            int r1 = r0.W
            if (r1 == 0) goto Lb4
            java.lang.String r1 = "Compose:onRemembered"
            android.os.Trace.beginSection(r1)
            java.lang.Object r1 = r8.a     // Catch: java.lang.Throwable -> La9
            java.util.Set r1 = (java.util.Set) r1     // Catch: java.lang.Throwable -> La9
            if (r1 != 0) goto L83
            goto Lac
        L83:
            java.lang.Object[] r2 = r0.U     // Catch: java.lang.Throwable -> La9
            int r0 = r0.W     // Catch: java.lang.Throwable -> La9
            r3 = 0
        L88:
            if (r3 >= r0) goto Lac
            r5 = r2[r3]     // Catch: java.lang.Throwable -> La9
            va3 r5 = (defpackage.va3) r5     // Catch: java.lang.Throwable -> La9
            c36 r6 = r5.a     // Catch: java.lang.Throwable -> La9
            r1.remove(r6)     // Catch: java.lang.Throwable -> La9
            r6.a()     // Catch: java.lang.Throwable -> L99
            int r3 = r3 + 1
            goto L88
        L99:
            r0 = move-exception
            java.lang.Object r8 = r8.b     // Catch: java.lang.Throwable -> La9
            gl1 r8 = (defpackage.gl1) r8     // Catch: java.lang.Throwable -> La9
            if (r8 == 0) goto Lab
            up0 r1 = new up0     // Catch: java.lang.Throwable -> La9
            r1.<init>(r4, r8, r5)     // Catch: java.lang.Throwable -> La9
            defpackage.t29.c(r0, r1)     // Catch: java.lang.Throwable -> La9
            goto Lab
        La9:
            r8 = move-exception
            goto Lb0
        Lab:
            throw r0     // Catch: java.lang.Throwable -> La9
        Lac:
            android.os.Trace.endSection()
            return
        Lb0:
            android.os.Trace.endSection()
            throw r8
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ev1.c():void");
    }

    public void d() {
        ty4 ty4Var = (ty4) this.g;
        if (ty4Var.W != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = ty4Var.U;
                int i = ty4Var.W;
                for (int i2 = 0; i2 < i; i2++) {
                    ((x83) objArr[i2]).c();
                }
                ty4Var.j();
            } finally {
                Trace.endSection();
            }
        }
    }

    public void e(va3 va3Var) {
        ty4 ty4Var = (ty4) this.c;
        if (!((iy4) this.d).c(va3Var)) {
            iy4 iy4Var = (iy4) this.k;
            if (iy4Var == null || !iy4Var.c(va3Var)) {
                ((ty4) this.f).c(va3Var);
                return;
            }
            return;
        }
        ((iy4) this.d).l(va3Var);
        if (!((ty4) this.e).m(va3Var) && !ty4Var.m(va3Var)) {
            f(va3Var, ty4Var);
        }
        Set set = (Set) this.a;
        if (set == null) {
            return;
        }
        set.add(va3Var.a);
    }

    public void g(Set set, gl1 gl1Var) {
        a();
        this.a = set;
        this.b = gl1Var;
    }
}
