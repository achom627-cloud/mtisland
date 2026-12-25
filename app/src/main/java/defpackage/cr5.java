package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cr5 {
    public final int a;
    public final x83 b;
    public final ReentrantLock c = new ReentrantLock();
    public int d;
    public boolean e;
    public final um1[] f;
    public final el6 g;
    public final rs h;

    public cr5(int i, x83 x83Var) {
        this.a = i;
        this.b = x83Var;
        this.f = new um1[i];
        int i2 = fl6.a;
        this.g = new el6(i);
        this.h = new rs(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(sp1 sp1Var) {
        ar5 ar5Var;
        rs rsVar = this.h;
        if (sp1Var instanceof ar5) {
            ar5Var = (ar5) sp1Var;
            int i = ar5Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ar5Var.Z = i - Integer.MIN_VALUE;
            } else {
                ar5Var = new ar5(this, sp1Var);
            }
        } else {
            ar5Var = new ar5(this, sp1Var);
        }
        Object obj = ar5Var.X;
        int i2 = ar5Var.Z;
        el6 el6Var = this.g;
        if (i2 == 0) {
            fy9.e(obj);
            ar5Var.Z = 1;
            Object objA = el6Var.a(ar5Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        try {
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                if (this.e) {
                    dz9.d("Connection pool is closed", 21);
                    throw null;
                }
                if (rsVar.isEmpty() && this.d < this.a) {
                    um1 um1Var = new um1((l96) this.b.c());
                    um1[] um1VarArr = this.f;
                    int i3 = this.d;
                    this.d = i3 + 1;
                    um1VarArr[i3] = um1Var;
                    rsVar.addLast(um1Var);
                }
                um1 um1Var2 = (um1) rsVar.removeLast();
                reentrantLock.unlock();
                return um1Var2;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            el6Var.c();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x006d A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:30:0x0069, B:32:0x006d, B:36:0x0075, B:40:0x007c), top: B:45:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:30:0x0069, B:32:0x006d, B:36:0x0075, B:40:0x007c), top: B:45:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x007c A[Catch: all -> 0x0071, TRY_LEAVE, TryCatch #0 {all -> 0x0071, blocks: (B:30:0x0069, B:32:0x006d, B:36:0x0075, B:40:0x007c), top: B:45:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0056 -> B:25:0x0058). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x0056
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(long r8, defpackage.i71 r10, defpackage.sp1 r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof defpackage.br5
            if (r0 == 0) goto L13
            r0 = r11
            br5 r0 = (defpackage.br5) r0
            int r1 = r0.c0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c0 = r1
            goto L18
        L13:
            br5 r0 = new br5
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.a0
            int r1 = r0.c0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            long r8 = r0.X
            j26 r10 = r0.Z
            x83 r1 = r0.Y
            defpackage.fy9.e(r11)     // Catch: java.lang.Throwable -> L2c
            goto L58
        L2c:
            r11 = move-exception
            goto L64
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            return r3
        L34:
            defpackage.fy9.e(r11)
        L37:
            j26 r11 = new j26
            r11.<init>()
            cz1 r1 = new cz1     // Catch: java.lang.Throwable -> L62
            r1.<init>(r11, r7, r3)     // Catch: java.lang.Throwable -> L62
            r0.Y = r10     // Catch: java.lang.Throwable -> L62
            r0.Z = r11     // Catch: java.lang.Throwable -> L62
            r0.X = r8     // Catch: java.lang.Throwable -> L62
            r0.c0 = r2     // Catch: java.lang.Throwable -> L62
            long r4 = defpackage.u99.f(r8)     // Catch: java.lang.Throwable -> L62
            java.lang.Object r1 = defpackage.i70.g(r4, r1, r0)     // Catch: java.lang.Throwable -> L62
            hr1 r4 = defpackage.hr1.U
            if (r1 != r4) goto L56
            return r4
        L56:
            r1 = r10
            r10 = r11
        L58:
            r11 = r10
            r10 = r1
            r1 = r0
            r0 = r3
            goto L69
        L5d:
            r6 = r1
            r1 = r10
            r10 = r11
            r11 = r6
            goto L64
        L62:
            r1 = move-exception
            goto L5d
        L64:
            r6 = r11
            r11 = r10
            r10 = r1
            r1 = r0
            r0 = r6
        L69:
            boolean r4 = r0 instanceof defpackage.df7     // Catch: java.lang.Throwable -> L71
            if (r4 == 0) goto L73
            r10.c()     // Catch: java.lang.Throwable -> L71
            goto L7a
        L71:
            r8 = move-exception
            goto L7d
        L73:
            if (r0 != 0) goto L7c
            java.lang.Object r11 = r11.U     // Catch: java.lang.Throwable -> L71
            if (r11 == 0) goto L7a
            return r11
        L7a:
            r0 = r1
            goto L37
        L7c:
            throw r0     // Catch: java.lang.Throwable -> L71
        L7d:
            java.lang.Object r9 = r11.U
            um1 r9 = (defpackage.um1) r9
            if (r9 == 0) goto L86
            r7.e(r9)
        L86:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr5.b(long, i71, sp1):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.e = true;
            for (um1 um1Var : this.f) {
                if (um1Var != null) {
                    um1Var.close();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(StringBuilder sb) {
        rs rsVar = this.h;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            pd4 pd4VarG = qz8.g();
            int i = rsVar.W;
            for (int i2 = 0; i2 < i; i2++) {
                pd4VarG.add(rsVar.get(i2));
            }
            pd4 pd4VarF = qz8.f(pd4VarG);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.a + ", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("permits=");
            el6 el6Var = this.g;
            el6Var.getClass();
            sb2.append(Math.max(dl6.a0.get(el6Var), 0));
            sb2.append(", ");
            sb.append(sb2.toString());
            sb.append("queue=(size=" + pd4VarF.b() + ")[" + df1.O(pd4VarF, null, null, null, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            um1[] um1VarArr = this.f;
            int length = um1VarArr.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                um1 um1Var = um1VarArr[i4];
                i3++;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("\t\t[");
                sb3.append(i3);
                sb3.append("] - ");
                sb3.append(um1Var != null ? um1Var.U.toString() : null);
                sb.append(sb3.toString());
                sb.append('\n');
                if (um1Var != null) {
                    um1Var.m(sb);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e(um1 um1Var) {
        um1Var.getClass();
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.h.addLast(um1Var);
            reentrantLock.unlock();
            this.g.c();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
