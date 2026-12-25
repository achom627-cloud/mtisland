package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uf1 extends f66 implements n93 {
    public final /* synthetic */ int W = 1;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf1(aj2 aj2Var, bj2 bj2Var, bj2 bj2Var2, n93 n93Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = aj2Var;
        this.a0 = bj2Var;
        this.b0 = bj2Var2;
        this.c0 = n93Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.W;
        mm7 mm7Var = mm7.a;
        k67 k67Var = (k67) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((uf1) v(rp1Var, k67Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.W;
        Object obj2 = this.c0;
        Object obj3 = this.b0;
        Object obj4 = this.a0;
        Object obj5 = this.Z;
        switch (i) {
            case 0:
                uf1 uf1Var = new uf1((oy4) obj5, (oy4) obj4, (pq5) obj2, (oy4) obj3, rp1Var);
                uf1Var.Y = obj;
                return uf1Var;
            default:
                uf1 uf1Var2 = new uf1((aj2) obj5, (bj2) obj4, (bj2) obj3, (n93) obj2, rp1Var);
                uf1Var2.Y = obj;
                return uf1Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0077 A[Catch: CancellationException -> 0x0033, TryCatch #0 {CancellationException -> 0x0033, blocks: (B:10:0x0029, B:33:0x00c1, B:35:0x00c9, B:37:0x00d6, B:39:0x00e2, B:40:0x00e5, B:41:0x00e8, B:42:0x00f0, B:16:0x0040, B:28:0x0073, B:30:0x0077, B:19:0x004a, B:25:0x0063, B:22:0x0057), top: B:62:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9 A[Catch: CancellationException -> 0x0033, TryCatch #0 {CancellationException -> 0x0033, blocks: (B:10:0x0029, B:33:0x00c1, B:35:0x00c9, B:37:0x00d6, B:39:0x00e2, B:40:0x00e5, B:41:0x00e8, B:42:0x00f0, B:16:0x0040, B:28:0x0073, B:30:0x0077, B:19:0x004a, B:25:0x0063, B:22:0x0057), top: B:62:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d6 A[Catch: CancellationException -> 0x0033, TryCatch #0 {CancellationException -> 0x0033, blocks: (B:10:0x0029, B:33:0x00c1, B:35:0x00c9, B:37:0x00d6, B:39:0x00e2, B:40:0x00e5, B:41:0x00e8, B:42:0x00f0, B:16:0x0040, B:28:0x0073, B:30:0x0077, B:19:0x004a, B:25:0x0063, B:22:0x0057), top: B:62:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2 A[Catch: CancellationException -> 0x0033, TryCatch #0 {CancellationException -> 0x0033, blocks: (B:10:0x0029, B:33:0x00c1, B:35:0x00c9, B:37:0x00d6, B:39:0x00e2, B:40:0x00e5, B:41:0x00e8, B:42:0x00f0, B:16:0x0040, B:28:0x0073, B:30:0x0077, B:19:0x004a, B:25:0x0063, B:22:0x0057), top: B:62:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f0 A[Catch: CancellationException -> 0x0033, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0033, blocks: (B:10:0x0029, B:33:0x00c1, B:35:0x00c9, B:37:0x00d6, B:39:0x00e2, B:40:0x00e5, B:41:0x00e8, B:42:0x00f0, B:16:0x0040, B:28:0x0073, B:30:0x0077, B:19:0x004a, B:25:0x0063, B:22:0x0057), top: B:62:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5 A[SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objB;
        k67 k67Var;
        Object objB2;
        Object objD;
        lq5 lq5Var;
        Object objH;
        List list;
        int size;
        int i;
        lq5 lq5Var2;
        int i2 = this.W;
        Object obj2 = this.a0;
        Object obj3 = this.c0;
        Object obj4 = this.Z;
        hr1 hr1Var = hr1.U;
        Object obj5 = this.b0;
        mm7 mm7Var = mm7.a;
        switch (i2) {
            case 0:
                oy4 oy4Var = (oy4) obj5;
                pq5 pq5Var = (pq5) obj3;
                oy4 oy4Var2 = (oy4) obj4;
                k67 k67Var2 = (k67) this.Y;
                int i3 = this.X;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        objB = obj;
                    } else {
                        if (i3 != 2) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fy9.e(obj);
                    }
                    xy6 xy6Var = vf1.a;
                    oy4Var2.setValue(Boolean.FALSE);
                    return mm7Var;
                }
                fy9.e(obj);
                this.Y = k67Var2;
                this.X = 1;
                objB = i87.b(k67Var2, this, 3);
                if (objB == hr1Var) {
                    return hr1Var;
                }
                lq5 lq5Var3 = (lq5) objB;
                xy6 xy6Var2 = vf1.a;
                oy4Var2.setValue(Boolean.TRUE);
                ((x83) ((oy4) obj2).getValue()).c();
                ot0.a(pq5Var, oy4Var, lq5Var3.c);
                long j = lq5Var3.a;
                tf1 tf1Var = new tf1(pq5Var, oy4Var, 0);
                this.Y = null;
                this.X = 2;
                if (hi2.h(k67Var2, j, tf1Var, this) == hr1Var) {
                    return hr1Var;
                }
                xy6 xy6Var3 = vf1.a;
                oy4Var2.setValue(Boolean.FALSE);
                return mm7Var;
            default:
                bj2 bj2Var = (bj2) obj5;
                int i4 = this.X;
                try {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            k67Var = (k67) this.Y;
                            fy9.e(obj);
                            objB2 = obj;
                        } else {
                            if (i4 == 2) {
                                k67Var = (k67) this.Y;
                                fy9.e(obj);
                                objD = obj;
                                lq5Var = (lq5) objD;
                                if (lq5Var != null) {
                                    aj2 aj2Var = (aj2) obj4;
                                    long j2 = lq5Var.c;
                                    ((oy4) aj2Var.W).setValue(Boolean.TRUE);
                                    oy4 oy4Var3 = (oy4) aj2Var.Y;
                                    pi2 pi2Var = new pi2();
                                    t7a.e((gr1) aj2Var.X, null, null, new yi2(pi2Var, null, 1), 3);
                                    oy4Var3.setValue(pi2Var);
                                    ((z83) aj2Var.Z).n(new p95(j2));
                                    long j3 = lq5Var.a;
                                    ci2 ci2Var = new ci2(0, (n93) obj3);
                                    this.Y = k67Var;
                                    this.X = 3;
                                    objH = hi2.h(k67Var, j3, ci2Var, this);
                                    if (objH == hr1Var) {
                                        return hr1Var;
                                    }
                                }
                                return mm7Var;
                            }
                            if (i4 != 3) {
                                ev2.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            k67 k67Var3 = (k67) this.Y;
                            fy9.e(obj);
                            k67Var = k67Var3;
                            objH = obj;
                        }
                        if (((Boolean) objH).booleanValue()) {
                            list = k67Var.Z.n0.a;
                            size = list.size();
                            for (i = 0; i < size; i++) {
                                lq5Var2 = (lq5) list.get(i);
                                if (ag9.d(lq5Var2)) {
                                    lq5Var2.a();
                                }
                            }
                            ((bj2) obj2).c();
                        } else {
                            bj2Var.c();
                        }
                        return mm7Var;
                    }
                    fy9.e(obj);
                    k67Var = (k67) this.Y;
                    this.Y = k67Var;
                    this.X = 1;
                    objB2 = i87.b(k67Var, this, 2);
                    if (objB2 == hr1Var) {
                        return hr1Var;
                    }
                    long j4 = ((lq5) objB2).a;
                    this.Y = k67Var;
                    this.X = 2;
                    objD = hi2.d(k67Var, j4, this);
                    if (objD == hr1Var) {
                        return hr1Var;
                    }
                    lq5Var = (lq5) objD;
                    if (lq5Var != null) {
                        aj2 aj2Var2 = (aj2) obj4;
                        long j5 = lq5Var.c;
                        ((oy4) aj2Var2.W).setValue(Boolean.TRUE);
                        oy4 oy4Var4 = (oy4) aj2Var2.Y;
                        pi2 pi2Var2 = new pi2();
                        t7a.e((gr1) aj2Var2.X, null, null, new yi2(pi2Var2, null, 1), 3);
                        oy4Var4.setValue(pi2Var2);
                        ((z83) aj2Var2.Z).n(new p95(j5));
                        long j6 = lq5Var.a;
                        ci2 ci2Var2 = new ci2(0, (n93) obj3);
                        this.Y = k67Var;
                        this.X = 3;
                        objH = hi2.h(k67Var, j6, ci2Var2, this);
                        if (objH == hr1Var) {
                            return hr1Var;
                        }
                        if (((Boolean) objH).booleanValue()) {
                            list = k67Var.Z.n0.a;
                            size = list.size();
                            while (i < size) {
                                lq5Var2 = (lq5) list.get(i);
                                if (ag9.d(lq5Var2)) {
                                    lq5Var2.a();
                                }
                            }
                            ((bj2) obj2).c();
                        } else {
                            bj2Var.c();
                        }
                    }
                    return mm7Var;
                } catch (CancellationException e) {
                    bj2Var.c();
                    throw e;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf1(oy4 oy4Var, oy4 oy4Var2, pq5 pq5Var, oy4 oy4Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = oy4Var;
        this.a0 = oy4Var2;
        this.c0 = pq5Var;
        this.b0 = oy4Var3;
    }
}
