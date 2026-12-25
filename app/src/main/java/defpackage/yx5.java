package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yx5 {
    public final t66 a;
    public final xf0 b;
    public final zf0 c;
    public final gr1 d;
    public final xo e;
    public final LinkedHashSet f;
    public final ArrayList g;

    public yx5(nk5 nk5Var, t66 t66Var, xf0 xf0Var, zf0 zf0Var, he7 he7Var) {
        nk5Var.getClass();
        t66Var.getClass();
        xf0Var.getClass();
        zf0Var.getClass();
        he7Var.getClass();
        this.a = t66Var;
        this.b = xf0Var;
        this.c = zf0Var;
        gr1 gr1Var = he7Var.a;
        this.d = gr1Var;
        p pVar = new p(1, this, yx5.class, "prune", "prune$camera_camera2_pipe(Ljava/util/List;)V", 0, 0, 8);
        rp1 rp1Var = null;
        xi5 xi5Var = new xi5(this, rp1Var, 3);
        sn5 sn5Var = new sn5(19);
        xo xoVar = new xo();
        xoVar.a = pVar;
        xoVar.b = sn5Var;
        xoVar.c = xi5Var;
        xoVar.d = f4a.a(false);
        xoVar.e = d58.a(Integer.MAX_VALUE, null, new wv5(5, xoVar), 2);
        xoVar.f = new rs();
        gr1Var.getClass();
        if (!((ju) xoVar.d).a()) {
            ev2.r("PruningProcessingQueue cannot be re-started!");
            throw null;
        }
        if (t7a.e(gr1Var, null, null, new yk3(xoVar, rp1Var, 13), 3).isCancelled()) {
            xo.a(xoVar, null);
        }
        this.e = xoVar;
        this.f = new LinkedHashSet();
        this.g = new ArrayList();
    }

    public final void a(String str) {
        str.getClass();
        t46 t46Var = new t46(str);
        if (((o90) this.e.e).c(t46Var) instanceof b91) {
            Log.e("CXCP", "Camera close by ID request failed for " + ((Object) ii0.b(str)) + '!');
            t46Var.b.e0(mm7.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00db -> B:42:0x00de). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x00a5
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(java.util.Set r14, defpackage.sp1 r15) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx5.b(java.util.Set, sp1):java.lang.Object");
    }

    public final void c(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nx5 nx5Var = (nx5) obj;
            nx5Var.c.b();
            this.g.remove(nx5Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, List list, ye0 ye0Var, gr1 gr1Var, sp1 sp1Var) {
        sx5 sx5Var;
        if (sp1Var instanceof sx5) {
            sx5Var = (sx5) sp1Var;
            int i = sx5Var.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                sx5Var.c0 = i - Integer.MIN_VALUE;
            } else {
                sx5Var = new sx5(this, sp1Var);
            }
        } else {
            sx5Var = new sx5(this, sp1Var);
        }
        Object objA = sx5Var.a0;
        int i2 = sx5Var.c0;
        if (i2 == 0) {
            fy9.e(objA);
            Log.d("CXCP", "Opening " + ((Object) ii0.b(str)) + " with retries...");
            sx5Var.X = str;
            sx5Var.Y = list;
            sx5Var.Z = gr1Var;
            sx5Var.c0 = 1;
            objA = this.a.a(str, this.b, ye0Var, sx5Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gr1Var = sx5Var.Z;
            list = sx5Var.Y;
            str = sx5Var.X;
            fy9.e(objA);
        }
        cc5 cc5Var = (cc5) objA;
        xb xbVar = cc5Var.a;
        return xbVar == null ? new kx5(cc5Var.b) : new lx5(new s3(xbVar, df1.r0(df1.V(list, new ii0(str))), gr1Var, new wv5(4, this)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(r46 r46Var, sp1 sp1Var) {
        tx5 tx5Var;
        if (sp1Var instanceof tx5) {
            tx5Var = (tx5) sp1Var;
            int i = tx5Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                tx5Var.a0 = i - Integer.MIN_VALUE;
            } else {
                tx5Var = new tx5(this, sp1Var);
            }
        } else {
            tx5Var = new tx5(this, sp1Var);
        }
        Object obj = tx5Var.Y;
        int i2 = tx5Var.a0;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(obj);
            s3 s3Var = r46Var.a;
            Log.i("CXCP", "PruningCamera2DeviceManager#processRequestClose(" + ((Object) ii0.b(s3Var.a.a)) + ')');
            LinkedHashSet linkedHashSet = this.f;
            if (linkedHashSet.contains(s3Var)) {
                linkedHashSet.remove(s3Var);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = this.g;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                if (((nx5) obj2).b == s3Var) {
                    arrayList.add(obj2);
                }
            }
            tx5Var.X = r46Var;
            tx5Var.a0 = 1;
            c(arrayList);
            if (mm7Var != hr1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        r46Var = tx5Var.X;
        fy9.e(obj);
        r46Var.a.c();
        s3 s3Var2 = r46Var.a;
        tx5Var.X = null;
        tx5Var.a0 = 2;
        return s3Var2.b(tx5Var) == hr1Var ? hr1Var : mm7Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:0: B:24:0x006d->B:34:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        if (r2 == r6) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.s46 r8, defpackage.sp1 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.ux5
            if (r0 == 0) goto L13
            r0 = r9
            ux5 r0 = (defpackage.ux5) r0
            int r1 = r0.b0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b0 = r1
            goto L18
        L13:
            ux5 r0 = new ux5
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.Z
            int r1 = r0.b0
            mm7 r2 = defpackage.mm7.a
            r3 = 2
            r4 = 1
            java.util.LinkedHashSet r5 = r7.f
            hr1 r6 = defpackage.hr1.U
            if (r1 == 0) goto L3f
            if (r1 == r4) goto L39
            if (r1 != r3) goto L32
            java.util.Iterator r7 = r0.Y
            s46 r8 = r0.X
            defpackage.fy9.e(r9)
            goto L6d
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            r7 = 0
            return r7
        L39:
            s46 r8 = r0.X
            defpackage.fy9.e(r9)
            goto L55
        L3f:
            defpackage.fy9.e(r9)
            java.lang.String r9 = "CXCP"
            java.lang.String r1 = "PruningCamera2DeviceManager#processRequestCloseAll()"
            android.util.Log.i(r9, r1)
            r0.X = r8
            r0.b0 = r4
            java.util.ArrayList r9 = r7.g
            r7.c(r9)
            if (r2 != r6) goto L55
            goto L85
        L55:
            java.util.Iterator r7 = r5.iterator()
        L59:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L69
            java.lang.Object r9 = r7.next()
            s3 r9 = (defpackage.s3) r9
            r9.c()
            goto L59
        L69:
            java.util.Iterator r7 = r5.iterator()
        L6d:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L86
            java.lang.Object r9 = r7.next()
            s3 r9 = (defpackage.s3) r9
            r0.X = r8
            r0.Y = r7
            r0.b0 = r3
            java.lang.Object r9 = r9.b(r0)
            if (r9 != r6) goto L6d
        L85:
            return r6
        L86:
            r5.clear()
            ei1 r7 = r8.a
            r7.e0(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx5.f(s46, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(t46 t46Var, sp1 sp1Var) {
        vx5 vx5Var;
        t46 t46Var2;
        String str;
        Object next;
        t46 t46Var3;
        if (sp1Var instanceof vx5) {
            vx5Var = (vx5) sp1Var;
            int i = vx5Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                vx5Var.b0 = i - Integer.MIN_VALUE;
            } else {
                vx5Var = new vx5(this, sp1Var);
            }
        } else {
            vx5Var = new vx5(this, sp1Var);
        }
        Object obj = vx5Var.Z;
        int i2 = vx5Var.b0;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        if (i2 != 0) {
            if (i2 == 1) {
                str = vx5Var.Y;
                t46Var2 = vx5Var.X;
                fy9.e(obj);
            } else {
                if (i2 != 2) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                t46Var3 = vx5Var.X;
                fy9.e(obj);
            }
            t46Var2 = t46Var3;
            t46Var2.b.e0(mm7Var);
            return mm7Var;
        }
        fy9.e(obj);
        String str2 = t46Var.a;
        Log.i("CXCP", "PruningCamera2DeviceManager#processRequestCloseById(" + ((Object) ii0.b(t46Var.a)) + ')');
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.g;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            if (oz3.d(((nx5) obj2).a.a.a, str2)) {
                arrayList.add(obj2);
            }
        }
        vx5Var.X = t46Var;
        vx5Var.Y = str2;
        vx5Var.b0 = 1;
        c(arrayList);
        if (mm7Var != hr1Var) {
            t46Var2 = t46Var;
            str = str2;
        }
        return hr1Var;
        LinkedHashSet linkedHashSet = this.f;
        Iterator it = linkedHashSet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!oz3.d(((s3) next).a.a, str));
        s3 s3Var = (s3) next;
        if (s3Var != null) {
            linkedHashSet.remove(s3Var);
            s3Var.c();
            vx5Var.X = t46Var2;
            vx5Var.Y = null;
            vx5Var.b0 = 2;
            if (s3Var.b(vx5Var) != hr1Var) {
                t46Var3 = t46Var2;
                t46Var2 = t46Var3;
            }
            return hr1Var;
        }
        t46Var2.b.e0(mm7Var);
        return mm7Var;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x026f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0283  */
    /* JADX WARN: Code duplicated, block: B:113:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[LOOP:2: B:49:0x0146->B:123:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0138 A[LOOP:3: B:45:0x0132->B:47:0x0138, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x014c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0190  */
    /* JADX WARN: Code duplicated, block: B:66:0x019a  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:74:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:79:0x0202  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:82:0x020c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0218  */
    /* JADX WARN: Code duplicated, block: B:87:0x021f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0226  */
    /* JADX WARN: Code duplicated, block: B:97:0x0259  */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x027d, code lost:
    
        if (defpackage.mm7.a == r1) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0269, code lost:
    
        if (b(r13, r0) == r1) goto L105;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01a0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x01c8, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.b56 r13, defpackage.sp1 r14) {
        /*
            Method dump skipped, instruction units count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx5.h(b56, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:55:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[LOOP:0: B:17:0x004f->B:57:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0082 -> B:28:0x0084). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object i(java.lang.String r13, defpackage.b56 r14, defpackage.sp1 r15) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx5.i(java.lang.String, b56, sp1):java.lang.Object");
    }
}
