package defpackage;

import android.media.session.MediaController;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tz extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tz(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = obj;
        this.a0 = obj2;
        this.b0 = obj3;
        this.c0 = obj4;
        this.d0 = obj5;
        this.e0 = obj6;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((tz) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((tz) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 2:
                ((tz) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 3:
                ((tz) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((tz) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.e0;
        Object obj3 = this.d0;
        Object obj4 = this.c0;
        Object obj5 = this.b0;
        Object obj6 = this.a0;
        switch (i) {
            case 0:
                tz tzVar = new tz((k21) obj6, (j26) obj5, (z83) obj3, (j26) obj4, (z83) obj2, rp1Var);
                tzVar.Z = obj;
                return tzVar;
            case 1:
                tz tzVar2 = new tz((lj) obj6, (List) obj5, (gi5) obj4, (fi5) obj3, (lj) obj2, rp1Var);
                tzVar2.Z = obj;
                return tzVar2;
            case 2:
                return new tz((MediaController) this.Z, (oo4) obj6, (List) obj5, (pp4) obj4, (co4) obj3, (xo4) obj2, rp1Var, 2);
            case 3:
                return new tz((MediaController) this.Z, (gp4) obj6, (List) obj5, (pp4) obj4, (co4) obj3, (np4) obj2, rp1Var, 3);
            default:
                return new tz((fi7) this.Z, (q05) obj6, (uz4) obj5, (tx4) obj4, (qz6) obj3, (ek1) obj2, rp1Var, 4);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        char c;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.c0;
        Object obj3 = this.e0;
        Object obj4 = this.d0;
        Object obj5 = this.b0;
        Object obj6 = this.a0;
        switch (i) {
            case 0:
                j26 j26Var = (j26) obj2;
                gr1 gr1Var = (gr1) this.Z;
                fy9.e(obj);
                k21 k21Var = (k21) obj6;
                if (k21Var == null || k21Var.a != -1) {
                    pz9.p(new g23(pz9.i(pz9.h(a5a.o(new rz(0, (j26) obj5)), 300L)), new sz((z83) obj4, (rp1) null, 0), 3), gr1Var);
                    pz9.p(new g23(pz9.i(pz9.h(a5a.o(new rz(1, j26Var)), 300L)), new p5((z83) obj3, j26Var, null, 21), 3), gr1Var);
                }
                return mm7Var;
            case 1:
                fy9.e(obj);
                gr1 gr1Var2 = (gr1) this.Z;
                lj ljVar = (lj) obj6;
                List list = (List) obj5;
                gi5 gi5Var = (gi5) obj2;
                fi5 fi5Var = (fi5) obj4;
                lj ljVar2 = (lj) obj3;
                if (gr1Var2.g().Q(tm9.Y) != null) {
                    e83.s();
                    return null;
                }
                t7a.e(gr1Var2, null, null, new dr0(ljVar, list, gi5Var, fi5Var, (rp1) null), 3);
                t7a.e(gr1Var2, null, null, new dr(ljVar2, null, 17), 3);
                return mm7Var;
            case 2:
                fy9.e(obj);
                MediaController mediaController = (MediaController) this.Z;
                if (mediaController != null) {
                    mediaController.unregisterCallback((oo4) obj6);
                }
                xo4 xo4Var = (xo4) obj3;
                Iterator it = ((List) obj5).iterator();
                while (it.hasNext()) {
                    ((MediaController) it.next()).unregisterCallback(xo4Var);
                }
                xq7.Y(((pp4) obj2).a, (co4) obj4);
                return mm7Var;
            case 3:
                fy9.e(obj);
                MediaController mediaController2 = (MediaController) this.Z;
                if (mediaController2 != null) {
                    mediaController2.unregisterCallback((gp4) obj6);
                }
                np4 np4Var = (np4) obj3;
                Iterator it2 = ((List) obj5).iterator();
                while (it2.hasNext()) {
                    ((MediaController) it2.next()).unregisterCallback(np4Var);
                }
                xq7.Y(((pp4) obj2).a, (co4) obj4);
                return mm7Var;
            default:
                fy9.e(obj);
                fi7 fi7Var = (fi7) this.Z;
                Object objU = fi7Var.a.u();
                ji5 ji5Var = fi7Var.d;
                if (oz3.d(objU, ji5Var.getValue()) && (((q05) obj6).b.g() == null || oz3.d(ji5Var.getValue(), (uz4) obj5))) {
                    ek1 ek1Var = (ek1) obj3;
                    Iterator it3 = ((List) ((qz6) obj4).getValue()).iterator();
                    while (it3.hasNext()) {
                        ek1Var.b().c((uz4) it3.next());
                    }
                    tx4 tx4Var = (tx4) obj2;
                    long[] jArr = tx4Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            char c2 = 7;
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                int i4 = 0;
                                while (i4 < i3) {
                                    if ((j & 255) < 128) {
                                        int i5 = (i2 << 3) + i4;
                                        c = c2;
                                        Object obj7 = tx4Var.b[i5];
                                        float f = tx4Var.c[i5];
                                        if (!oz3.d((String) obj7, ((uz4) ji5Var.getValue()).Z)) {
                                            tx4Var.e--;
                                            long[] jArr2 = tx4Var.a;
                                            int i6 = tx4Var.d;
                                            int i7 = i5 >> 3;
                                            int i8 = (i5 & 7) << 3;
                                            long j2 = (jArr2[i7] & (~(255 << i8))) | (254 << i8);
                                            jArr2[i7] = j2;
                                            jArr2[(((i5 - 7) & i6) + (i6 & 7)) >> 3] = j2;
                                            tx4Var.b[i5] = null;
                                        }
                                        j >>= 8;
                                        i4++;
                                        c2 = c;
                                    } else {
                                        c = c2;
                                    }
                                    j >>= 8;
                                    i4++;
                                    c2 = c;
                                }
                                if (i3 == 8) {
                                }
                            }
                            if (i2 != length) {
                                i2++;
                            }
                        }
                    }
                }
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz(k21 k21Var, j26 j26Var, z83 z83Var, j26 j26Var2, z83 z83Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.a0 = k21Var;
        this.b0 = j26Var;
        this.d0 = z83Var;
        this.c0 = j26Var2;
        this.e0 = z83Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz(lj ljVar, List list, gi5 gi5Var, fi5 fi5Var, lj ljVar2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 1;
        this.a0 = ljVar;
        this.b0 = list;
        this.c0 = gi5Var;
        this.d0 = fi5Var;
        this.e0 = ljVar2;
    }
}
