package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hf extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public Object a0;
    public Object b0;
    public Object c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf(kq6 kq6Var, t13 t13Var, ly4 ly4Var, Object obj, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 13;
        this.b0 = kq6Var;
        this.c0 = t13Var;
        this.d0 = ly4Var;
        this.a0 = obj;
    }

    private final Object A(Object obj) {
        int i = this.Z;
        mm7 mm7Var = mm7.a;
        if (i == 0) {
            fy9.e(obj);
            t13 t13VarI = pz9.i(a5a.o(new fa5(21, (cu4) this.a0)));
            hl hlVar = new hl(9, (oy4) this.c0, this.b0, this.d0);
            this.Z = 1;
            Object objA = t13VarI.a(new gr(10, new h26(), hlVar), this);
            hr1 hr1Var = hr1.U;
            if (objA != hr1Var) {
                objA = mm7Var;
            }
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7Var;
    }

    private final Object B(Object obj) {
        int i = this.Z;
        if (i == 0) {
            fy9.e(obj);
            e06 e06Var = ((b47) this.a0).d;
            hl hlVar = new hl(10, (Context) this.b0, (String) this.c0, (String) this.d0);
            this.Z = 1;
            Object objA = e06Var.U.a(hlVar, this);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        ev2.q();
        return null;
    }

    private final Object C(Object obj) throws Throwable {
        bv5 bv5Var = (bv5) this.a0;
        int i = this.Z;
        rp1 rp1Var = null;
        if (i == 0) {
            fy9.e(obj);
            da2 da2Var = af2.a;
            o92 o92Var = o92.W;
            un6 un6Var = new un6((td7) this.c0, (Context) this.d0, rp1Var, 6);
            this.a0 = null;
            this.b0 = bv5Var;
            this.Z = 1;
            obj = t7a.g(o92Var, un6Var, this);
            hr1 hr1Var = hr1.U;
            if (obj == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bv5Var = (bv5) this.b0;
            fy9.e(obj);
        }
        bv5Var.setValue(obj);
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:7:0x0015, B:17:0x0039, B:19:0x0043, B:23:0x005c, B:14:0x002e), top: B:31:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x006d -> B:17:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object D(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.d0
            ih7 r0 = (defpackage.ih7) r0
            int r1 = r8.Z
            r2 = 2
            r3 = 1
            r4 = 0
            hr1 r5 = defpackage.hr1.U
            if (r1 == 0) goto L32
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1c
            java.lang.Object r1 = r8.a0
            gr1 r1 = (defpackage.gr1) r1
            defpackage.fy9.e(r9)     // Catch: java.lang.Throwable -> L1a
            r9 = r1
            goto L39
        L1a:
            r8 = move-exception
            goto L74
        L1c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r8)
            return r4
        L22:
            java.lang.Object r1 = r8.c0
            wf6 r1 = (defpackage.wf6) r1
            java.lang.Object r6 = r8.b0
            ih7 r6 = (defpackage.ih7) r6
            java.lang.Object r7 = r8.a0
            gr1 r7 = (defpackage.gr1) r7
            defpackage.fy9.e(r9)     // Catch: java.lang.Throwable -> L1a
            goto L5c
        L32:
            defpackage.fy9.e(r9)
            java.lang.Object r9 = r8.a0
            gr1 r9 = (defpackage.gr1) r9
        L39:
            xq1 r1 = r9.g()     // Catch: java.lang.Throwable -> L1a
            boolean r1 = defpackage.u6a.g(r1)     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L6f
            wf6 r1 = r0.a     // Catch: java.lang.Throwable -> L1a
            o90 r6 = r0.f     // Catch: java.lang.Throwable -> L1a
            r8.a0 = r9     // Catch: java.lang.Throwable -> L1a
            r8.b0 = r0     // Catch: java.lang.Throwable -> L1a
            r8.c0 = r1     // Catch: java.lang.Throwable -> L1a
            r8.Z = r3     // Catch: java.lang.Throwable -> L1a
            r6.getClass()     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r6 = defpackage.o90.L(r6, r8)     // Catch: java.lang.Throwable -> L1a
            if (r6 != r5) goto L59
            goto L6c
        L59:
            r7 = r9
            r9 = r6
            r6 = r0
        L5c:
            gh7 r9 = (defpackage.gh7) r9     // Catch: java.lang.Throwable -> L1a
            r8.a0 = r7     // Catch: java.lang.Throwable -> L1a
            r8.b0 = r4     // Catch: java.lang.Throwable -> L1a
            r8.c0 = r4     // Catch: java.lang.Throwable -> L1a
            r8.Z = r2     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r9 = defpackage.ih7.c(r6, r1, r9, r8)     // Catch: java.lang.Throwable -> L1a
            if (r9 != r5) goto L6d
        L6c:
            return r5
        L6d:
            r9 = r7
            goto L39
        L6f:
            r0.g = r4
            mm7 r8 = defpackage.mm7.a
            return r8
        L74:
            r0.g = r4
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf.D(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        if (defpackage.t7a.g((defpackage.xq1) r5, r6, r24) == r3) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object E(java.lang.Object r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf.E(java.lang.Object):java.lang.Object");
    }

    private final Object z(Object obj) throws Throwable {
        nm6 nm6Var;
        Throwable th;
        nm6 nm6Var2;
        n93 n93Var;
        AtomicReference atomicReference = (AtomicReference) this.c0;
        int i = this.Z;
        hr1 hr1Var = hr1.U;
        try {
            try {
                if (i == 0) {
                    fy9.e(obj);
                    gr1 gr1Var = (gr1) this.a0;
                    nm6Var = new nm6(u6a.e(gr1Var.g()), ((z83) this.b0).n(gr1Var));
                    nm6 nm6Var3 = (nm6) atomicReference.getAndSet(nm6Var);
                    if (nm6Var3 != null) {
                        t04 t04Var = nm6Var3.a;
                        this.a0 = nm6Var;
                        this.Z = 1;
                        if (u6a.b(t04Var, this) != hr1Var) {
                        }
                    }
                    return hr1Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    nm6Var2 = (nm6) this.a0;
                    try {
                        fy9.e(obj);
                        while (!atomicReference.compareAndSet(nm6Var2, null) && atomicReference.get() == nm6Var2) {
                        }
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        while (!atomicReference.compareAndSet(nm6Var2, null) && atomicReference.get() == nm6Var2) {
                        }
                        throw th;
                    }
                }
                nm6Var = (nm6) this.a0;
                fy9.e(obj);
                Object obj2 = nm6Var.b;
                this.a0 = nm6Var;
                this.Z = 2;
                obj = n93Var.k(obj2, this);
                if (obj != hr1Var) {
                    nm6Var2 = nm6Var;
                    while (!atomicReference.compareAndSet(nm6Var2, null)) {
                    }
                    return obj;
                }
                return hr1Var;
            } catch (Throwable th3) {
                th = th3;
                nm6Var2 = nm6Var;
                while (!atomicReference.compareAndSet(nm6Var2, null)) {
                }
                throw th;
            }
            n93Var = (n93) this.d0;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) throws Throwable {
        int i = this.Y;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((hf) v((rp1) obj2, (eg) obj)).x(mm7Var);
                return hr1Var;
            case 1:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 3:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 4:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 5:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 6:
                return ((hf) v((rp1) obj2, (eb) obj)).x(mm7Var);
            case 7:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 8:
                return ((hf) v((rp1) obj2, (ch5) obj)).x(mm7Var);
            case 9:
                ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return hr1Var;
            case 10:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 11:
                Object obj3 = ((c91) obj).a;
                hf hfVar = new hf((j26) this.c0, (u13) this.d0, (rp1) obj2, 11);
                hfVar.a0 = obj3;
                return hfVar.x(mm7Var);
            case 12:
                return ((hf) v((rp1) obj2, (iq6) obj)).x(mm7Var);
            case 13:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 14:
                ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return hr1Var;
            case 15:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 16:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 17:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 18:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 19:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 20:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 21:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 22:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 23:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 24:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 25:
                ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return hr1Var;
            case 26:
                return ((hf) v((rp1) obj2, (bv5) obj)).x(mm7Var);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                ((hf) v((rp1) obj2, (u13) obj)).x(mm7Var);
                return hr1Var;
            default:
                ((hf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return hr1Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.d0;
        switch (i) {
            case 0:
                hf hfVar = new hf((z83) this.b0, (jf) this.c0, (cb4) obj2, rp1Var, 0);
                hfVar.a0 = obj;
                return hfVar;
            case 1:
                return new hf(this.a0, (lj) this.b0, (oy4) this.c0, (oy4) obj2, rp1Var, 1);
            case 2:
                hf hfVar2 = new hf((ArrayList) this.b0, (zq1) this.c0, (PackageManager) obj2, rp1Var, 2);
                hfVar2.a0 = obj;
                return hfVar2;
            case 3:
                return new hf((oy4) this.a0, (oy4) this.b0, (oy4) this.c0, (gi5) obj2, rp1Var, 3);
            case 4:
                return new hf((lk1) this.a0, (ScrollCaptureSession) this.b0, (Rect) this.c0, (Consumer) obj2, rp1Var, 4);
            case 5:
                return new hf((lb2) this.a0, rp1Var, (Map) this.b0, (ap7) this.c0, (yl1) obj2);
            case 6:
                hf hfVar3 = new hf((mi2) this.b0, (ej2) this.c0, (vd5) obj2, rp1Var, 6);
                hfVar3.a0 = obj;
                return hfVar3;
            case 7:
                hf hfVar4 = new hf((ej2) this.b0, (sh2) this.c0, (vd5) obj2, rp1Var, 7);
                hfVar4.a0 = obj;
                return hfVar4;
            case 8:
                hf hfVar5 = new hf((lj) this.b0, (yp2) this.c0, (lj) obj2, rp1Var, 8);
                hfVar5.a0 = obj;
                return hfVar5;
            case 9:
                return new hf((oy4) this.b0, (qz6) this.c0, (fi5) obj2, rp1Var, 9);
            case 10:
                return new hf((av2) obj2, rp1Var, 10);
            case 11:
                hf hfVar6 = new hf((j26) this.c0, (u13) obj2, rp1Var, 11);
                hfVar6.a0 = ((c91) obj).a;
                return hfVar6;
            case 12:
                hf hfVar7 = new hf((t13) this.b0, (ly4) this.c0, this.d0, rp1Var, 12);
                hfVar7.a0 = obj;
                return hfVar7;
            case 13:
                return new hf((kq6) this.b0, (t13) this.c0, (ly4) obj2, this.a0, rp1Var);
            case 14:
                hf hfVar8 = new hf((oy4) this.c0, (lv3) obj2, rp1Var, 14);
                hfVar8.a0 = obj;
                return hfVar8;
            case 15:
                return new hf((ch5) this.a0, (ly4) this.b0, (wr0) this.c0, (oy4) obj2, rp1Var, 15);
            case 16:
                hf hfVar9 = new hf((i36) this.c0, (n93) obj2, rp1Var, 16);
                hfVar9.a0 = obj;
                return hfVar9;
            case 17:
                hf hfVar10 = new hf((jg6) this.b0, (uz4) this.c0, (fi7) obj2, rp1Var, 17);
                hfVar10.a0 = obj;
                return hfVar10;
            case 18:
                hf hfVar11 = new hf((bx6) this.b0, (dy7) this.c0, (r43) obj2, rp1Var, 18);
                hfVar11.a0 = obj;
                return hfVar11;
            case 19:
                return new hf((ArrayList) this.c0, (q65) obj2, rp1Var, 19);
            case 20:
                return new hf((hm5) this.c0, (n93) obj2, rp1Var, 20);
            case 21:
                return new hf((dc2) this.a0, (ze6) this.b0, (oy4) this.c0, (oy4) obj2, rp1Var, 21);
            case 22:
                hf hfVar12 = new hf((c86) this.b0, (wl0) this.c0, (xi5) obj2, rp1Var, 22);
                hfVar12.a0 = obj;
                return hfVar12;
            case 23:
                hf hfVar13 = new hf((z83) this.b0, (AtomicReference) this.c0, (n93) obj2, rp1Var, 23);
                hfVar13.a0 = obj;
                return hfVar13;
            case 24:
                return new hf((cu4) this.a0, (uz4) this.b0, (oy4) this.c0, (oy4) obj2, rp1Var, 24);
            case 25:
                return new hf((b47) this.a0, (Context) this.b0, (String) this.c0, (String) obj2, rp1Var, 25);
            case 26:
                hf hfVar14 = new hf((td7) this.c0, (Context) obj2, rp1Var, 26);
                hfVar14.a0 = obj;
                return hfVar14;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                hf hfVar15 = new hf((ih7) obj2, rp1Var, 27);
                hfVar15.a0 = obj;
                return hfVar15;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                hf hfVar16 = new hf((gj7) this.b0, (int[]) this.c0, (String[]) obj2, rp1Var, 28);
                hfVar16.a0 = obj;
                return hfVar16;
            default:
                return new hf((aq6) this.a0, (q05) this.b0, (Context) this.c0, (dt7) obj2, rp1Var, 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:179:0x0425  */
    /* JADX WARN: Code duplicated, block: B:182:0x0431  */
    /* JADX WARN: Code duplicated, block: B:289:0x06af  */
    /* JADX WARN: Code duplicated, block: B:293:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:297:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:301:0x0712 A[PHI: r2 r11 r15
      0x0712: PHI (r2v47 er3) = (r2v44 er3), (r2v50 er3) binds: [B:299:0x070e, B:277:0x05f6] A[DONT_GENERATE, DONT_INLINE]
      0x0712: PHI (r11v24 java.lang.Object) = (r11v22 java.lang.Object), (r11v25 java.lang.Object) binds: [B:299:0x070e, B:277:0x05f6] A[DONT_GENERATE, DONT_INLINE]
      0x0712: PHI (r15v14 rv2) = (r15v12 rv2), (r15v15 rv2) binds: [B:299:0x070e, B:277:0x05f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:304:0x0727 A[PHI: r11 r15
      0x0727: PHI (r11v26 java.lang.Object) = (r11v24 java.lang.Object), (r11v27 java.lang.Object) binds: [B:302:0x0723, B:276:0x05ef] A[DONT_GENERATE, DONT_INLINE]
      0x0727: PHI (r15v16 rv2) = (r15v14 rv2), (r15v17 rv2) binds: [B:302:0x0723, B:276:0x05ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:307:0x0739 A[PHI: r1 r11 r15
      0x0739: PHI (r1v84 int) = (r1v83 int), (r1v86 int) binds: [B:305:0x0735, B:275:0x05e7] A[DONT_GENERATE, DONT_INLINE]
      0x0739: PHI (r11v28 java.lang.Object) = (r11v26 java.lang.Object), (r11v29 java.lang.Object) binds: [B:305:0x0735, B:275:0x05e7] A[DONT_GENERATE, DONT_INLINE]
      0x0739: PHI (r15v18 rv2) = (r15v16 rv2), (r15v19 rv2) binds: [B:305:0x0735, B:275:0x05e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:310:0x074b A[PHI: r11 r15
      0x074b: PHI (r11v30 java.lang.Object) = (r11v28 java.lang.Object), (r11v31 java.lang.Object) binds: [B:308:0x0747, B:274:0x05e0] A[DONT_GENERATE, DONT_INLINE]
      0x074b: PHI (r15v20 rv2) = (r15v18 rv2), (r15v21 rv2) binds: [B:308:0x0747, B:274:0x05e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:313:0x075d A[PHI: r11 r15
      0x075d: PHI (r11v32 java.lang.Object) = (r11v30 java.lang.Object), (r11v33 java.lang.Object) binds: [B:311:0x0759, B:273:0x05d9] A[DONT_GENERATE, DONT_INLINE]
      0x075d: PHI (r15v22 rv2) = (r15v20 rv2), (r15v23 rv2) binds: [B:311:0x0759, B:273:0x05d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:316:0x076f A[PHI: r11 r15
      0x076f: PHI (r11v34 java.lang.Object) = (r11v32 java.lang.Object), (r11v35 java.lang.Object) binds: [B:314:0x076b, B:272:0x05d2] A[DONT_GENERATE, DONT_INLINE]
      0x076f: PHI (r15v24 rv2) = (r15v22 rv2), (r15v25 rv2) binds: [B:314:0x076b, B:272:0x05d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:319:0x0781 A[PHI: r11 r15
      0x0781: PHI (r11v36 java.lang.Object) = (r11v34 java.lang.Object), (r11v37 java.lang.Object) binds: [B:317:0x077d, B:271:0x05cb] A[DONT_GENERATE, DONT_INLINE]
      0x0781: PHI (r15v26 rv2) = (r15v24 rv2), (r15v27 rv2) binds: [B:317:0x077d, B:271:0x05cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:322:0x0793 A[PHI: r11 r15
      0x0793: PHI (r11v38 java.lang.Object) = (r11v36 java.lang.Object), (r11v39 java.lang.Object) binds: [B:320:0x078f, B:270:0x05c4] A[DONT_GENERATE, DONT_INLINE]
      0x0793: PHI (r15v28 rv2) = (r15v26 rv2), (r15v29 rv2) binds: [B:320:0x078f, B:270:0x05c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:325:0x07a8 A[PHI: r3 r11 r15
      0x07a8: PHI (r3v39 float) = (r3v38 float), (r3v40 float) binds: [B:323:0x07a4, B:269:0x05bb] A[DONT_GENERATE, DONT_INLINE]
      0x07a8: PHI (r11v40 java.lang.Object) = (r11v38 java.lang.Object), (r11v41 java.lang.Object) binds: [B:323:0x07a4, B:269:0x05bb] A[DONT_GENERATE, DONT_INLINE]
      0x07a8: PHI (r15v30 rv2) = (r15v28 rv2), (r15v31 rv2) binds: [B:323:0x07a4, B:269:0x05bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:328:0x07bb A[PHI: r1 r11 r15
      0x07bb: PHI (r1v98 boolean) = (r1v97 boolean), (r1v99 boolean) binds: [B:326:0x07b7, B:268:0x05b3] A[DONT_GENERATE, DONT_INLINE]
      0x07bb: PHI (r11v42 java.lang.Object) = (r11v40 java.lang.Object), (r11v43 java.lang.Object) binds: [B:326:0x07b7, B:268:0x05b3] A[DONT_GENERATE, DONT_INLINE]
      0x07bb: PHI (r15v32 rv2) = (r15v30 rv2), (r15v33 rv2) binds: [B:326:0x07b7, B:268:0x05b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:331:0x07ce A[PHI: r1 r11 r15
      0x07ce: PHI (r1v100 boolean) = (r1v98 boolean), (r1v102 boolean) binds: [B:329:0x07ca, B:267:0x05ab] A[DONT_GENERATE, DONT_INLINE]
      0x07ce: PHI (r11v44 java.lang.Object) = (r11v42 java.lang.Object), (r11v45 java.lang.Object) binds: [B:329:0x07ca, B:267:0x05ab] A[DONT_GENERATE, DONT_INLINE]
      0x07ce: PHI (r15v34 rv2) = (r15v32 rv2), (r15v35 rv2) binds: [B:329:0x07ca, B:267:0x05ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:334:0x07df A[PHI: r11 r15
      0x07df: PHI (r11v46 java.lang.Object) = (r11v44 java.lang.Object), (r11v47 java.lang.Object) binds: [B:332:0x07dc, B:266:0x05a4] A[DONT_GENERATE, DONT_INLINE]
      0x07df: PHI (r15v36 rv2) = (r15v34 rv2), (r15v37 rv2) binds: [B:332:0x07dc, B:266:0x05a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:337:0x07f2 A[PHI: r11 r15
      0x07f2: PHI (r11v48 java.lang.Object) = (r11v46 java.lang.Object), (r11v49 java.lang.Object) binds: [B:335:0x07ef, B:265:0x059d] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r15v38 rv2) = (r15v36 rv2), (r15v39 rv2) binds: [B:335:0x07ef, B:265:0x059d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:340:0x0805 A[PHI: r11 r15
      0x0805: PHI (r11v50 java.lang.Object) = (r11v48 java.lang.Object), (r11v51 java.lang.Object) binds: [B:338:0x0802, B:264:0x0596] A[DONT_GENERATE, DONT_INLINE]
      0x0805: PHI (r15v40 rv2) = (r15v38 rv2), (r15v41 rv2) binds: [B:338:0x0802, B:264:0x0596] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:343:0x081c A[PHI: r11 r15
      0x081c: PHI (r11v52 java.lang.Object) = (r11v50 java.lang.Object), (r11v53 java.lang.Object) binds: [B:341:0x0819, B:263:0x058f] A[DONT_GENERATE, DONT_INLINE]
      0x081c: PHI (r15v42 rv2) = (r15v40 rv2), (r15v43 rv2) binds: [B:341:0x0819, B:263:0x058f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:346:0x0833 A[PHI: r11 r15
      0x0833: PHI (r11v54 java.lang.Object) = (r11v52 java.lang.Object), (r11v55 java.lang.Object) binds: [B:344:0x0830, B:262:0x0588] A[DONT_GENERATE, DONT_INLINE]
      0x0833: PHI (r15v44 rv2) = (r15v42 rv2), (r15v45 rv2) binds: [B:344:0x0830, B:262:0x0588] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:529:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:530:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:547:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v86, types: [java.lang.Object, t13] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v152, types: [cz4] */
    /* JADX WARN: Type inference failed for: r1v155, types: [cz4] */
    /* JADX WARN: Type inference failed for: r1v185 */
    /* JADX WARN: Type inference failed for: r1v186 */
    /* JADX WARN: Type inference failed for: r2v10, types: [eb2[]] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, ly4, u13] */
    /* JADX WARN: Type inference failed for: r8v3, types: [t04] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:181:0x042f -> B:185:0x044e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:183:0x044b -> B:185:0x044e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf(lb2 lb2Var, rp1 rp1Var, Map map, ap7 ap7Var, yl1 yl1Var) {
        super(2, rp1Var);
        this.Y = 5;
        this.a0 = lb2Var;
        this.b0 = map;
        this.c0 = ap7Var;
        this.d0 = yl1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hf(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.d0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hf(Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = obj;
        this.d0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hf(Object obj, Object obj2, Object obj3, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = obj;
        this.c0 = obj2;
        this.d0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hf(Object obj, Object obj2, Object obj3, Object obj4, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
        this.b0 = obj2;
        this.c0 = obj3;
        this.d0 = obj4;
    }
}
