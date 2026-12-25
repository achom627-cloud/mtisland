package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e01 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ e01(ih1 ih1Var, oy4 oy4Var, qz6 qz6Var, Context context) {
        this.U = 12;
        this.V = ih1Var;
        this.X = oy4Var;
        this.W = qz6Var;
        this.Y = context;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        final vi3 vi3Var = (vi3) this.V;
        qz6 qz6Var = (qz6) this.W;
        qz6 qz6Var2 = (qz6) this.X;
        qz6 qz6Var3 = (qz6) this.Y;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((nl) obj).getClass();
        final int i = 0;
        final int i2 = 1;
        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
            lu4 lu4VarC = nt6.c(iu4.b, 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            boolean zG = ra3Var.g(((Boolean) qz6Var.getValue()).booleanValue()) | ra3Var.g(((Boolean) qz6Var2.getValue()).booleanValue()) | ra3Var.g(((Boolean) qz6Var3.getValue()).booleanValue());
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zG || objO == lo8Var) {
                final int i3 = 2;
                objO = qz8.l(new tm7(R.string.haptic_open_close_title, R.string.haptic_open_close_description, ((Boolean) qz6Var.getValue()).booleanValue(), true, true, new z83() { // from class: ri3
                    @Override // defpackage.z83
                    public final Object n(Object obj4) {
                        int i4 = i;
                        mm7 mm7Var = mm7.a;
                        vi3 vi3Var2 = vi3Var;
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                        switch (i4) {
                            case 0:
                                xq7.I(vi3Var2, new ui3(vi3Var2, zBooleanValue, null, 2));
                                break;
                            case 1:
                                xq7.I(vi3Var2, new ui3(vi3Var2, zBooleanValue, null, 0));
                                break;
                            default:
                                xq7.I(vi3Var2, new ui3(vi3Var2, zBooleanValue, null, 1));
                                break;
                        }
                        return mm7Var;
                    }
                }), new tm7(R.string.haptic_gestures_title, R.string.haptic_gestures_description, ((Boolean) qz6Var2.getValue()).booleanValue(), true, true, new z83() { // from class: ri3
                    @Override // defpackage.z83
                    public final Object n(Object obj4) {
                        int i4 = i2;
                        mm7 mm7Var = mm7.a;
                        vi3 vi3Var2 = vi3Var;
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                        switch (i4) {
                            case 0:
                                xq7.I(vi3Var2, new ui3(vi3Var2, zBooleanValue, null, 2));
                                break;
                            case 1:
                                xq7.I(vi3Var2, new ui3(vi3Var2, zBooleanValue, null, 0));
                                break;
                            default:
                                xq7.I(vi3Var2, new ui3(vi3Var2, zBooleanValue, null, 1));
                                break;
                        }
                        return mm7Var;
                    }
                }), new tm7(R.string.haptic_in_app_title, R.string.haptic_in_app_description, ((Boolean) qz6Var3.getValue()).booleanValue(), true, true, new z83() { // from class: ri3
                    @Override // defpackage.z83
                    public final Object n(Object obj4) {
                        int i4 = i3;
                        mm7 mm7Var = mm7.a;
                        vi3 vi3Var2 = vi3Var;
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                        switch (i4) {
                            case 0:
                                xq7.I(vi3Var2, new ui3(vi3Var2, zBooleanValue, null, 2));
                                break;
                            case 1:
                                xq7.I(vi3Var2, new ui3(vi3Var2, zBooleanValue, null, 0));
                                break;
                            default:
                                xq7.I(vi3Var2, new ui3(vi3Var2, zBooleanValue, null, 1));
                                break;
                        }
                        return mm7Var;
                    }
                }));
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            boolean zH = ra3Var.h(vi3Var);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new nz2(4, vi3Var);
                ra3Var.k0(objO2);
            }
            k58.e(R.string.haptic_groups_title, (x83) objO2, list, ra3Var, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        bx4 bx4Var = (bx4) this.V;
        qz6 qz6Var = (qz6) this.W;
        qz6 qz6Var2 = (qz6) this.X;
        qz6 qz6Var3 = (qz6) this.Y;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((nl) obj).getClass();
        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, iu4.b);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            ks6 ks6Var = (ks6) qz6Var.getValue();
            boolean zH = ra3Var.h(bx4Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new nw4(bx4Var, 4);
                ra3Var.k0(objO);
            }
            p09.g(ks6Var, (z83) objO, ra3Var, 0);
            boolean zBooleanValue = ((Boolean) qz6Var2.getValue()).booleanValue();
            boolean zH2 = ra3Var.h(bx4Var);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == lo8Var) {
                objO2 = new nw4(bx4Var, 5);
                ra3Var.k0(objO2);
            }
            p09.c(zBooleanValue, (z83) objO2, ra3Var, 0);
            int iIntValue2 = ((Number) qz6Var3.getValue()).intValue();
            boolean zBooleanValue2 = ((Boolean) qz6Var2.getValue()).booleanValue();
            boolean zH3 = ra3Var.h(bx4Var);
            Object objO3 = ra3Var.O();
            if (zH3 || objO3 == lo8Var) {
                objO3 = new nw4(bx4Var, 6);
                ra3Var.k0(objO3);
            }
            p09.b(iIntValue2, zBooleanValue2, (z83) objO3, ra3Var, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        mo6 mo6Var;
        List list = (List) this.V;
        qz6 qz6Var = (qz6) this.W;
        m85 m85Var = (m85) this.X;
        Context context = (Context) this.Y;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((q74) obj).getClass();
        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
            hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var, iu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            lu4 lu4VarE = ln8.e(ze9.m(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f, 8), t86.b(20.0f));
            i07 i07Var = jn4.a;
            long j = ((hn4) ra3Var.j(i07Var)).a.D;
            il3 il3Var = ej9.a;
            lu4 lu4VarD2 = r48.d(lu4VarE, j, il3Var);
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarD2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            Context context2 = context;
            nc7.b(p6a.c(R.string.notifications_small_tutorial, ra3Var), ze9.i(j33.e(ra3Var, lu4VarD3, xj1Var4, 1.0f, true), 16.0f), ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 0, 0, 130040);
            ra3Var.p(true);
            ra3Var.a0(2101356061);
            Iterator it = list.iterator();
            int i = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                lo8 lo8Var = wk1.a;
                if (!zHasNext) {
                    ra3Var.p(false);
                    Boolean bool = (Boolean) qz6Var.getValue();
                    boolean z2 = ((bool != null ? bool.booleanValue() : true) || list.isEmpty()) ? false : true;
                    lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 14.0f, 0.0f, 0.0f, 13);
                    boolean zG = ra3Var.g(z2) | ra3Var.h(m85Var);
                    Object objO = ra3Var.O();
                    if (zG || objO == lo8Var) {
                        objO = new xs4(z2, m85Var);
                        ra3Var.k0(objO);
                    }
                    r58.a(0, (x83) objO, ra3Var, lu4VarM, z2);
                    ra3Var.p(true);
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    qz8.q();
                    throw null;
                }
                oq3 oq3Var = (oq3) next;
                int size = list.size();
                if (i == 0 && size == 1) {
                    mo6Var = sq1.Y.U;
                } else if (i == 0) {
                    mo6Var = sq1.V.U;
                } else {
                    mo6Var = i == size + (-1) ? sq1.X.U : sq1.W.U;
                }
                lu4 lu4VarD4 = r48.d(ln8.e(nt6.p(nt6.c(ze9.l(iu4Var, 16.0f, i == 0 ? 14.0f : 2.0f, 16.0f, 0.0f), 1.0f), 3), mo6Var), ((hn4) ra3Var.j(jn4.a)).a.D, il3Var);
                boolean zH = ra3Var.h(m85Var) | ra3Var.h(oq3Var);
                Object objO2 = ra3Var.O();
                if (zH || objO2 == lo8Var) {
                    objO2 = new zy2(26, m85Var, oq3Var);
                    ra3Var.k0(objO2);
                }
                x83 x83Var = (x83) objO2;
                Context context3 = context2;
                boolean zH2 = ra3Var.h(context3) | ra3Var.h(oq3Var);
                Object objO3 = ra3Var.O();
                if (zH2 || objO3 == lo8Var) {
                    objO3 = new zy2(27, context3, oq3Var);
                    ra3Var.k0(objO3);
                }
                m69.a(u58.d(lu4VarD4, x83Var, (x83) objO3, 239), oq3Var, ra3Var, 64);
                i = i2;
                context2 = context3;
            }
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x032e  */
    private final Object i(Object obj, Object obj2, Object obj3) {
        lo8 lo8Var;
        int i;
        m85 m85Var = (m85) this.V;
        qz6 qz6Var = (qz6) this.W;
        qz6 qz6Var2 = (qz6) this.X;
        qz6 qz6Var3 = (qz6) this.Y;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        Integer numValueOf = Integer.valueOf(R.drawable.ic_delay_20s);
        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_delay_10s);
        Integer numValueOf3 = Integer.valueOf(R.drawable.ic_delay_5s);
        Integer numValueOf4 = Integer.valueOf(R.drawable.ic_delay_3s);
        ((q74) obj).getClass();
        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
            rt0 rt0Var = (rt0) qz6Var.getValue();
            c85 c85Var = rt0Var != null ? rt0Var.b : null;
            boolean zD = ra3Var.d(c85Var == null ? -1 : c85Var.ordinal());
            Object objO = ra3Var.O();
            c85 c85Var2 = c85.U;
            lo8 lo8Var2 = wk1.a;
            if (zD || objO == lo8Var2) {
                rt0 rt0Var2 = (rt0) qz6Var.getValue();
                c85 c85Var3 = rt0Var2 != null ? rt0Var2.b : null;
                kr2 kr2Var = kr2.U;
                if (c85Var3 == c85Var2) {
                    final s21 s21Var = new s21(m85Var, 19);
                    final int i2 = 0;
                    k04 k04Var = new k04(Integer.valueOf(R.drawable.ic_delay_1s), null, R.string.notifications_notification_collapsing_delay_1_sec, null, null, null, false, false, null, null, new x83() { // from class: yd2
                        @Override // defpackage.x83
                        public final Object c() {
                            int i3 = i2;
                            mm7 mm7Var = mm7.a;
                            s21 s21Var2 = s21Var;
                            switch (i3) {
                                case 0:
                                    s21Var2.n(1000L);
                                    break;
                                case 1:
                                    s21Var2.n(3000L);
                                    break;
                                case 2:
                                    s21Var2.n(5000L);
                                    break;
                                case 3:
                                    s21Var2.n(10000L);
                                    break;
                                case 4:
                                    s21Var2.n(20000L);
                                    break;
                                default:
                                    s21Var2.n(-1L);
                                    break;
                            }
                            return mm7Var;
                        }
                    }, 4085);
                    final int i3 = 1;
                    k04 k04Var2 = new k04(numValueOf4, null, R.string.notifications_notification_collapsing_delay_3_sec, null, null, null, false, false, null, null, new x83() { // from class: yd2
                        @Override // defpackage.x83
                        public final Object c() {
                            int i4 = i3;
                            mm7 mm7Var = mm7.a;
                            s21 s21Var2 = s21Var;
                            switch (i4) {
                                case 0:
                                    s21Var2.n(1000L);
                                    break;
                                case 1:
                                    s21Var2.n(3000L);
                                    break;
                                case 2:
                                    s21Var2.n(5000L);
                                    break;
                                case 3:
                                    s21Var2.n(10000L);
                                    break;
                                case 4:
                                    s21Var2.n(20000L);
                                    break;
                                default:
                                    s21Var2.n(-1L);
                                    break;
                            }
                            return mm7Var;
                        }
                    }, 4085);
                    final int i4 = 2;
                    final int i5 = 3;
                    k04 k04Var3 = new k04(numValueOf3, null, R.string.notifications_notification_collapsing_delay_5_sec, null, null, null, false, false, null, null, new x83() { // from class: yd2
                        @Override // defpackage.x83
                        public final Object c() {
                            int i6 = i4;
                            mm7 mm7Var = mm7.a;
                            s21 s21Var2 = s21Var;
                            switch (i6) {
                                case 0:
                                    s21Var2.n(1000L);
                                    break;
                                case 1:
                                    s21Var2.n(3000L);
                                    break;
                                case 2:
                                    s21Var2.n(5000L);
                                    break;
                                case 3:
                                    s21Var2.n(10000L);
                                    break;
                                case 4:
                                    s21Var2.n(20000L);
                                    break;
                                default:
                                    s21Var2.n(-1L);
                                    break;
                            }
                            return mm7Var;
                        }
                    }, 4085);
                    k04 k04Var4 = new k04(numValueOf2, null, R.string.notifications_notification_collapsing_delay_10_sec, null, null, null, false, false, null, null, new x83() { // from class: yd2
                        @Override // defpackage.x83
                        public final Object c() {
                            int i6 = i5;
                            mm7 mm7Var = mm7.a;
                            s21 s21Var2 = s21Var;
                            switch (i6) {
                                case 0:
                                    s21Var2.n(1000L);
                                    break;
                                case 1:
                                    s21Var2.n(3000L);
                                    break;
                                case 2:
                                    s21Var2.n(5000L);
                                    break;
                                case 3:
                                    s21Var2.n(10000L);
                                    break;
                                case 4:
                                    s21Var2.n(20000L);
                                    break;
                                default:
                                    s21Var2.n(-1L);
                                    break;
                            }
                            return mm7Var;
                        }
                    }, 4085);
                    final int i6 = 4;
                    lo8Var = lo8Var2;
                    final int i7 = 5;
                    objO = new n04(R.string.notifications_notification_collapsing_delay, qz8.l(k04Var, k04Var2, k04Var3, k04Var4, new k04(numValueOf, null, R.string.notifications_notification_collapsing_delay_20_sec, null, null, null, false, false, null, null, new x83() { // from class: yd2
                        @Override // defpackage.x83
                        public final Object c() {
                            int i8 = i6;
                            mm7 mm7Var = mm7.a;
                            s21 s21Var2 = s21Var;
                            switch (i8) {
                                case 0:
                                    s21Var2.n(1000L);
                                    break;
                                case 1:
                                    s21Var2.n(3000L);
                                    break;
                                case 2:
                                    s21Var2.n(5000L);
                                    break;
                                case 3:
                                    s21Var2.n(10000L);
                                    break;
                                case 4:
                                    s21Var2.n(20000L);
                                    break;
                                default:
                                    s21Var2.n(-1L);
                                    break;
                            }
                            return mm7Var;
                        }
                    }, 4085), new k04(Integer.valueOf(R.drawable.ic_tap_gesture), null, R.string.notifications_notification_collapsing_delay_until_open, null, null, null, false, false, null, null, new x83() { // from class: yd2
                        @Override // defpackage.x83
                        public final Object c() {
                            int i8 = i7;
                            mm7 mm7Var = mm7.a;
                            s21 s21Var2 = s21Var;
                            switch (i8) {
                                case 0:
                                    s21Var2.n(1000L);
                                    break;
                                case 1:
                                    s21Var2.n(3000L);
                                    break;
                                case 2:
                                    s21Var2.n(5000L);
                                    break;
                                case 3:
                                    s21Var2.n(10000L);
                                    break;
                                case 4:
                                    s21Var2.n(20000L);
                                    break;
                                default:
                                    s21Var2.n(-1L);
                                    break;
                            }
                            return mm7Var;
                        }
                    }, 4085)), kr2Var);
                } else {
                    lo8Var = lo8Var2;
                    final int i8 = 3;
                    final int i9 = 1;
                    final s21 s21Var2 = new s21(m85Var, 20);
                    final int i10 = 0;
                    final int i11 = 2;
                    objO = new n04(R.string.notifications_notification_collapsing_delay, qz8.l(new k04(numValueOf4, null, R.string.notifications_notification_collapsing_delay_3_sec, null, null, null, false, false, null, null, new x83() { // from class: zd2
                        @Override // defpackage.x83
                        public final Object c() {
                            int i12 = i10;
                            mm7 mm7Var = mm7.a;
                            s21 s21Var3 = s21Var2;
                            switch (i12) {
                                case 0:
                                    s21Var3.n(3000L);
                                    break;
                                case 1:
                                    s21Var3.n(5000L);
                                    break;
                                case 2:
                                    s21Var3.n(10000L);
                                    break;
                                default:
                                    s21Var3.n(20000L);
                                    break;
                            }
                            return mm7Var;
                        }
                    }, 4085), new k04(numValueOf3, null, R.string.notifications_notification_collapsing_delay_5_sec, null, null, null, false, false, null, null, new x83() { // from class: zd2
                        @Override // defpackage.x83
                        public final Object c() {
                            int i12 = i9;
                            mm7 mm7Var = mm7.a;
                            s21 s21Var3 = s21Var2;
                            switch (i12) {
                                case 0:
                                    s21Var3.n(3000L);
                                    break;
                                case 1:
                                    s21Var3.n(5000L);
                                    break;
                                case 2:
                                    s21Var3.n(10000L);
                                    break;
                                default:
                                    s21Var3.n(20000L);
                                    break;
                            }
                            return mm7Var;
                        }
                    }, 4085), new k04(numValueOf2, null, R.string.notifications_notification_collapsing_delay_10_sec, null, null, null, false, false, null, null, new x83() { // from class: zd2
                        @Override // defpackage.x83
                        public final Object c() {
                            int i12 = i11;
                            mm7 mm7Var = mm7.a;
                            s21 s21Var3 = s21Var2;
                            switch (i12) {
                                case 0:
                                    s21Var3.n(3000L);
                                    break;
                                case 1:
                                    s21Var3.n(5000L);
                                    break;
                                case 2:
                                    s21Var3.n(10000L);
                                    break;
                                default:
                                    s21Var3.n(20000L);
                                    break;
                            }
                            return mm7Var;
                        }
                    }, 4085), new k04(numValueOf, null, R.string.notifications_notification_collapsing_delay_20_sec, null, null, null, false, false, null, null, new x83() { // from class: zd2
                        @Override // defpackage.x83
                        public final Object c() {
                            int i12 = i8;
                            mm7 mm7Var = mm7.a;
                            s21 s21Var3 = s21Var2;
                            switch (i12) {
                                case 0:
                                    s21Var3.n(3000L);
                                    break;
                                case 1:
                                    s21Var3.n(5000L);
                                    break;
                                case 2:
                                    s21Var3.n(10000L);
                                    break;
                                default:
                                    s21Var3.n(20000L);
                                    break;
                            }
                            return mm7Var;
                        }
                    }, 4085)), kr2Var);
                }
                ra3Var.k0(objO);
            } else {
                qz6Var = qz6Var;
                lo8Var = lo8Var2;
            }
            n04 n04Var = (n04) objO;
            rt0 rt0Var3 = (rt0) qz6Var.getValue();
            boolean zF = ra3Var.f(rt0Var3 != null ? Long.valueOf(rt0Var3.d) : null);
            Object objO2 = ra3Var.O();
            lo8 lo8Var3 = lo8Var;
            if (zF || objO2 == lo8Var3) {
                rt0 rt0Var4 = (rt0) qz6Var.getValue();
                Long lValueOf = rt0Var4 != null ? Long.valueOf(rt0Var4.d) : null;
                int i12 = R.string.notifications_notification_collapsing_delay_1_sec;
                if (lValueOf == null || lValueOf.longValue() != 1000) {
                    if (lValueOf != null && lValueOf.longValue() == 3000) {
                        i12 = R.string.notifications_notification_collapsing_delay_3_sec;
                    } else if (lValueOf != null && lValueOf.longValue() == 5000) {
                        i12 = R.string.notifications_notification_collapsing_delay_5_sec;
                    } else if (lValueOf != null && lValueOf.longValue() == 10000) {
                        i12 = R.string.notifications_notification_collapsing_delay_10_sec;
                    } else if (lValueOf != null && lValueOf.longValue() == 20000) {
                        i12 = R.string.notifications_notification_collapsing_delay_20_sec;
                    } else if (lValueOf != null && lValueOf.longValue() == -1) {
                        i12 = R.string.notifications_notification_collapsing_delay_until_open;
                    }
                }
                objO2 = Integer.valueOf(i12);
                ra3Var.k0(objO2);
            }
            int iIntValue2 = ((Number) objO2).intValue();
            j21 j21Var = (j21) qz6Var2.getValue();
            if (j21Var == null) {
                j21Var = j21.U;
            } else {
                if (j21Var == j21.X) {
                    j21Var = null;
                }
                if (j21Var == null) {
                    j21Var = j21.U;
                }
            }
            boolean zF2 = ra3Var.f((Boolean) qz6Var3.getValue());
            Object objO3 = ra3Var.O();
            if (zF2 || objO3 == lo8Var3) {
                objO3 = lb9.d((Boolean) qz6Var3.getValue(), new s21(m85Var, 21));
                ra3Var.k0(objO3);
            }
            n04 n04Var2 = (n04) objO3;
            int iOrdinal = j21Var.ordinal();
            if (iOrdinal == 1) {
                i = R.string.gesture_long_press_title;
            } else if (iOrdinal == 2) {
                i = R.string.gesture_double_tap_title;
            } else if (iOrdinal != 4) {
                i = iOrdinal != 5 ? R.string.gesture_tap_title : R.string.gesture_swipe_right_title;
            } else {
                i = R.string.gesture_swipe_left_title;
            }
            int i13 = i;
            rt0 rt0Var5 = (rt0) qz6Var.getValue();
            Long lValueOf2 = rt0Var5 != null ? Long.valueOf(rt0Var5.d) : null;
            rt0 rt0Var6 = (rt0) qz6Var.getValue();
            Boolean boolValueOf = rt0Var6 != null ? Boolean.valueOf(rt0Var6.c) : null;
            rt0 rt0Var7 = (rt0) qz6Var.getValue();
            c85 c85Var4 = rt0Var7 != null ? rt0Var7.b : null;
            rt0 rt0Var8 = (rt0) qz6Var.getValue();
            boolean zF3 = ra3Var.f(lValueOf2) | ra3Var.f(boolValueOf) | ra3Var.d(c85Var4 != null ? c85Var4.ordinal() : -1) | ra3Var.f(rt0Var8 != null ? Boolean.valueOf(rt0Var8.e) : null) | ra3Var.d(j21Var.ordinal()) | ra3Var.f(n04Var2);
            Object objO4 = ra3Var.O();
            if (zF3 || objO4 == lo8Var3) {
                pd4 pd4VarG = qz8.g();
                rt0 rt0Var9 = (rt0) qz6Var.getValue();
                pd4VarG.add(new rm7(R.string.notifications_notification_collapsing_delay, R.string.notifications_notification_collapsing_delay_description, n04Var, 3000, rt0Var9 != null ? (int) rt0Var9.d : 3000, iIntValue2));
                pd4VarG.add(new rm7(R.string.notifications_open_gesture, R.string.notifications_open_gesture_description, n04Var2, 0, j21Var.ordinal(), i13));
                rt0 rt0Var10 = (rt0) qz6Var.getValue();
                boolean z = rt0Var10 != null ? rt0Var10.c : false;
                rt0 rt0Var11 = (rt0) qz6Var.getValue();
                pd4VarG.add(new tm7(R.string.notification_remove_notification_from_panel_after_view, R.string.notification_remove_notification_from_panel_after_view_description, z, false, (rt0Var11 != null ? rt0Var11.b : null) == c85Var2, new s21(m85Var, 15)));
                rt0 rt0Var12 = (rt0) qz6Var.getValue();
                pd4VarG.add(new tm7(R.string.notifications_show_on_lockscreen, R.string.notifications_show_on_lockscreen_description, rt0Var12 != null ? rt0Var12.e : true, true, true, new s21(m85Var, 16)));
                objO4 = qz8.f(pd4VarG);
                ra3Var.k0(objO4);
            }
            List list = (List) objO4;
            boolean zH = ra3Var.h(m85Var);
            Object objO5 = ra3Var.O();
            if (zH || objO5 == lo8Var3) {
                objO5 = new t21(m85Var, 12);
                ra3Var.k0(objO5);
            }
            k58.e(R.string.notifications_notifications_settings_title, (x83) objO5, list, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    private final Object j(Object obj, Object obj2, Object obj3) {
        gi5 gi5Var = (gi5) this.W;
        vd6 vd6Var = (vd6) this.X;
        yv5 yv5Var = (yv5) this.Y;
        q05 q05Var = (q05) this.V;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((q74) obj).getClass();
        int i = 1;
        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
            ln4.b(Integer.valueOf(gi5Var.a()), nt6.c(iu4.b, 1.0f), new g1(27), null, "profileTab", null, i29.c(1349084188, new es1(i, vd6Var, yv5Var, q05Var), ra3Var), ra3Var, 1597488, 40);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        ih1 ih1Var = (ih1) this.V;
        oy4 oy4Var = (oy4) this.X;
        qz6 qz6Var = (qz6) this.W;
        Context context = (Context) this.Y;
        q74 q74Var = (q74) obj;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        q74Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ra3Var.f(q74Var) ? 4 : 2;
        }
        if (ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
            do4.b(ih1Var, ((Boolean) oy4Var.getValue()).booleanValue(), null, null, null, null, i29.c(1457531916, new v21(12, q74Var, qz6Var, context), ra3Var), ra3Var, 1572864, 30);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        fo6 fo6Var = (fo6) this.Y;
        q05 q05Var = (q05) this.V;
        qz6 qz6Var = (qz6) this.W;
        qz6 qz6Var2 = (qz6) this.X;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ih1) obj).getClass();
        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            int i = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarE);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, f96VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            lu4 lu4VarF = j33.f(ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14));
            boolean zH = ra3Var.h(q05Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new ak4(q05Var, 18);
                ra3Var.k0(objO);
            }
            kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO, ra3Var, 0);
            lu4 lu4VarP = nt6.p(ze9.m(nt6.b(nt6.c(iu4Var, 1.0f).c(new k74(1.0f, true)), 1.0f), 20.0f, 0.0f, 16.0f, 0.0f, 10), 2);
            String strC = p6a.c(R.string.shade_block_title, ra3Var);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarP, ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 2, false, 2, 0, ((hn4) ra3Var.j(i07Var)).b.g, ra3Var, 1572864, 24960, 110520);
            ra3Var.p(true);
            er6 er6Var = (er6) qz6Var.getValue();
            boolean zH2 = ra3Var.h(fo6Var);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == lo8Var) {
                objO2 = new co6(fo6Var, 1);
                ra3Var.k0(objO2);
            }
            p3a.a(er6Var, false, (x83) objO2, ra3Var, 0, 2);
            Boolean bool = (Boolean) qz6Var2.getValue();
            i69.a(bool != null, 0, i29.c(-1598273215, new ud0(3, bool, fo6Var), ra3Var), ra3Var, 384);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    private final Object q(Object obj, Object obj2, Object obj3) {
        Object objD;
        ex6 ex6Var = (ex6) this.V;
        hb4 hb4Var = (hb4) this.W;
        ac7 ac7Var = (ac7) this.X;
        s95 s95Var = (s95) this.Y;
        lu4 lu4Var = (lu4) obj;
        ra3 ra3Var = (ra3) obj2;
        ((Integer) obj3).getClass();
        ra3Var.a0(-84507373);
        boolean zBooleanValue = ((Boolean) ra3Var.j(ol1.y)).booleanValue();
        boolean zG = ra3Var.g(zBooleanValue);
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (zG || objO == lo8Var) {
            objO = new ts1(zBooleanValue);
            ra3Var.k0(objO);
        }
        ts1 ts1Var = (ts1) objO;
        boolean z = ex6Var.a != 16;
        if (((ab4) ((dy7) ra3Var.j(ol1.u))).b() && hb4Var.b() && ad7.c(ac7Var.b) && z) {
            ra3Var.a0(-707487962);
            nm nmVar = ac7Var.a;
            ad7 ad7Var = new ad7(ac7Var.b);
            boolean zH = ra3Var.h(ts1Var);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new yk3(ts1Var, null, 23);
                ra3Var.k0(objO2);
            }
            f79.d(nmVar, ad7Var, (n93) objO2, ra3Var);
            boolean zH2 = ra3Var.h(ts1Var) | ra3Var.h(s95Var) | ra3Var.f(ac7Var) | ra3Var.h(hb4Var) | ra3Var.f(ex6Var);
            Object objO3 = ra3Var.O();
            if (zH2 || objO3 == lo8Var) {
                i4 i4Var = new i4(ts1Var, s95Var, ac7Var, hb4Var, ex6Var, 11);
                ra3Var.k0(i4Var);
                objO3 = i4Var;
            }
            objD = d79.d(lu4Var, (z83) objO3);
            ra3Var.p(false);
        } else {
            ra3Var.a0(-705473241);
            ra3Var.p(false);
            objD = iu4.b;
        }
        ra3Var.p(false);
        return objD;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        qz6 qz6Var = (qz6) this.W;
        String str = (String) this.V;
        dt7 dt7Var = (dt7) this.X;
        en7 en7Var = (en7) this.Y;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((q74) obj).getClass();
        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
            lu4 lu4VarM = ze9.m(iu4.b, 8.0f, 21.0f, 8.0f, 0.0f, 8);
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, f96VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            ra3Var.a0(-1778759763);
            for (om7 om7Var : (Iterable) qz6Var.getValue()) {
                boolean zD = oz3.d(str, om7Var.a);
                float fFloatValue = ((Number) wj.b(zD ? 1.1f : 1.0f, mn1.p, null, ra3Var, 0, 28).getValue()).floatValue();
                if (fFloatValue <= 0.0d) {
                    tv3.a("invalid weight; must be greater than zero");
                }
                if (fFloatValue > Float.MAX_VALUE) {
                    fFloatValue = Float.MAX_VALUE;
                }
                lu4 lu4VarE = nt6.e(new k74(fFloatValue, true), 86.0f);
                boolean zH = ra3Var.h(dt7Var) | ra3Var.h(en7Var) | ra3Var.h(om7Var);
                Object objO = ra3Var.O();
                if (zH || objO == wk1.a) {
                    objO = new sm5(dt7Var, en7Var, om7Var, 11);
                    ra3Var.k0(objO);
                }
                ra3 ra3Var2 = ra3Var;
                cn7.d(lu4VarE, om7Var, zD, 0, (x83) objO, ra3Var2, 0, 8);
                ra3Var = ra3Var2;
            }
            ra3Var.p(false);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:186:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:187:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:190:0x0820  */
    /* JADX WARN: Code duplicated, block: B:191:0x0824  */
    /* JADX WARN: Code duplicated, block: B:194:0x0837  */
    /* JADX WARN: Code duplicated, block: B:196:0x0844  */
    /* JADX WARN: Code duplicated, block: B:236:0x0997  */
    /* JADX WARN: Code duplicated, block: B:240:0x09b0  */
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        lu4 lu4VarC;
        Object obj4;
        boolean z;
        lo8 lo8Var;
        Object objO;
        boolean zH;
        Object objO2;
        lo8 lo8Var2;
        xj1 xj1Var;
        ra3 ra3Var;
        xj1 xj1Var2;
        z83 z83Var;
        dt7 dt7Var;
        z20 z20Var;
        js jsVar;
        float f;
        lo8 lo8Var3;
        Drawable drawable;
        float f2;
        boolean z2;
        int i;
        int i2 = this.U;
        e04 e04Var = u64.M0;
        lo8 lo8Var4 = wk1.a;
        mm7 mm7Var = mm7.a;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        Object obj7 = this.V;
        Object obj8 = this.W;
        switch (i2) {
            case 0:
                q05 q05Var = (q05) obj7;
                qz6 qz6Var = (qz6) obj8;
                qz6 qz6Var2 = (qz6) obj6;
                h01 h01Var = (h01) obj5;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ih1) obj).getClass();
                if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarC2 = nt6.c(iu4Var, 1.0f);
                    int i3 = st6.a;
                    lu4 lu4VarE = nt6.e(lu4VarC2, 56.0f);
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, lu4VarE);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    xj1 xj1Var3 = m7a.a0;
                    t58.e(xj1Var3, ra3Var2, f96VarA);
                    xj1 xj1Var4 = m7a.Z;
                    t58.e(xj1Var4, ra3Var2, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var5 = m7a.b0;
                    t58.e(xj1Var5, ra3Var2, numValueOf);
                    t58.d(ra3Var2);
                    xj1 xj1Var6 = m7a.Y;
                    t58.e(xj1Var6, ra3Var2, lu4VarD);
                    lu4 lu4VarF = j33.f(ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                    boolean zH2 = ra3Var2.h(q05Var);
                    Object objO3 = ra3Var2.O();
                    if (zH2 || objO3 == lo8Var4) {
                        objO3 = new u5(q05Var, 4);
                        ra3Var2.k0(objO3);
                    }
                    kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO3, ra3Var2, 0);
                    lu4 lu4VarP = nt6.p(ze9.m(nt6.b(nt6.c(iu4Var, 1.0f).c(new k74(1.0f, true)), 1.0f), 20.0f, 0.0f, 16.0f, 0.0f, 10), 2);
                    String strC = p6a.c(R.string.capsule_visibility_title, ra3Var2);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarP, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 2, false, 2, 0, ((hn4) ra3Var2.j(i07Var)).b.g, ra3Var2, 1572864, 24960, 110520);
                    ra3Var2.p(true);
                    v94 v94VarA = y94.a(0, 0, 3, ra3Var2);
                    int i4 = ln4.i(((dc2) ra3Var2.j(ol1.h)).C(st6.m));
                    Object obj9 = (List) qz6Var.getValue();
                    if (obj9 == null) {
                        obj9 = kr2.U;
                    }
                    xz2 xz2Var = nt6.c;
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD2 = x29.d(ra3Var2, xz2Var);
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var3, ra3Var2, sn4VarD);
                    t58.e(xj1Var4, ra3Var2, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var2, xj1Var5, ra3Var2);
                    t58.e(xj1Var6, ra3Var2, lu4VarD2);
                    lu4 lu4VarO = x79.o(xz2Var, st6.d / 2.0f);
                    wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var2) + 22.0f, 7);
                    boolean zF = ra3Var2.f(qz6Var2) | ra3Var2.h(h01Var) | ra3Var2.h(obj9) | ra3Var2.d(i4);
                    Object objO4 = ra3Var2.O();
                    if (zF || objO4 == lo8Var4) {
                        objO4 = new f01(i4, 0, obj9, h01Var, qz6Var2);
                        ra3Var2.k0(objO4);
                    }
                    s8a.a(lu4VarO, v94VarA, wf5VarD, null, null, null, false, null, (z83) objO4, ra3Var2, 0, 504);
                    ze9.a(v94VarA, ze9.m(nt6.b(t70.a.a(iu4Var, ro3.a0), 1.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), ((hn4) ra3Var2.j(i07Var)).a.a, ra3Var2, 0);
                    ra3Var2.p(true);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 1:
                w84 w84Var = (w84) obj7;
                lu4 lu4Var = (lu4) obj8;
                m84 m84Var = (m84) obj6;
                oy4 oy4Var = (oy4) obj5;
                ha6 ha6Var = (ha6) obj;
                ra3 ra3Var3 = (ra3) obj2;
                ((Integer) obj3).getClass();
                Object objO5 = ra3Var3.O();
                Object obj10 = objO5;
                if (objO5 == lo8Var4) {
                    j84 j84Var = new j84(ha6Var, new l84(oy4Var, 0));
                    ra3Var3.k0(j84Var);
                    obj10 = j84Var;
                }
                j84 j84Var2 = (j84) obj10;
                Object objO6 = ra3Var3.O();
                Object obj11 = objO6;
                if (objO6 == lo8Var4) {
                    m37 m37Var = new m37(new ds1(j84Var2));
                    ra3Var3.k0(m37Var);
                    obj11 = m37Var;
                }
                m37 m37Var2 = (m37) obj11;
                if (w84Var != null) {
                    ra3Var3.a0(1743490539);
                    ra3Var3.a0(887527095);
                    String str = Build.FINGERPRINT;
                    if (str == null || !str.equals("robolectric")) {
                        ra3Var3.a0(1345729441);
                        View view = (View) ra3Var3.j(id.f);
                        boolean zF2 = ra3Var3.f(view);
                        Object objO7 = ra3Var3.O();
                        if (zF2 || objO7 == lo8Var4) {
                            Object tag = view.getTag(R.id.compose_prefetch_scheduler);
                            objO7 = tag instanceof os5 ? (os5) tag : null;
                            if (objO7 == null) {
                                objO7 = new sg(view);
                                view.setTag(R.id.compose_prefetch_scheduler, objO7);
                            }
                            ra3Var3.k0(objO7);
                        }
                        obj4 = (os5) objO7;
                        z = false;
                        ra3Var3.p(false);
                    } else {
                        ra3Var3.a0(1345548711);
                        Object objO8 = ra3Var3.O();
                        if (objO8 == lo8Var4) {
                            objO8 = new ps5();
                            ra3Var3.k0(objO8);
                        }
                        obj4 = (ps5) objO8;
                        ra3Var3.p(false);
                        z = false;
                    }
                    Object obj12 = obj4;
                    ra3Var3.p(z);
                    Object[] objArr = {w84Var, j84Var2, m37Var2, obj12};
                    boolean zF3 = ra3Var3.f(w84Var) | ra3Var3.h(j84Var2) | ra3Var3.h(m37Var2) | ra3Var3.h(obj12);
                    Object objO9 = ra3Var3.O();
                    Object obj13 = objO9;
                    if (zF3 || objO9 == lo8Var4) {
                        n7 n7Var = new n7(w84Var, j84Var2, m37Var2, obj12, 14);
                        ra3Var3.k0(n7Var);
                        obj13 = n7Var;
                    }
                    z83 z83Var2 = (z83) obj13;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, 4);
                    boolean zD = ra3Var3.d(objArrCopyOf.length);
                    for (Object obj14 : objArrCopyOf) {
                        zD |= ra3Var3.f(obj14);
                    }
                    Object objO10 = ra3Var3.O();
                    if (zD || objO10 == lo8Var4) {
                        ra3Var3.k0(new if2(z83Var2));
                    }
                    ra3Var3.p(false);
                } else {
                    ra3Var3.a0(1744076749);
                    ra3Var3.p(false);
                }
                int i5 = x84.a;
                if (w84Var != null && (lu4VarC = lu4Var.c(new pi7(w84Var))) != null) {
                    lu4Var = lu4VarC;
                }
                boolean zF4 = ra3Var3.f(j84Var2) | ra3Var3.f(m84Var);
                Object objO11 = ra3Var3.O();
                Object obj15 = objO11;
                if (zF4 || objO11 == lo8Var4) {
                    yn2 yn2Var = new yn2(22, j84Var2, m84Var);
                    ra3Var3.k0(yn2Var);
                    obj15 = yn2Var;
                }
                at9.b(m37Var2, lu4Var, (n93) obj15, ra3Var3, 8);
                return mm7Var;
            case 2:
                qz6 qz6Var3 = (qz6) obj8;
                qz6 qz6Var4 = (qz6) obj6;
                pg1 pg1Var = (pg1) obj7;
                e6 e6Var = (e6) obj5;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    boolean zBooleanValue = ((Boolean) qz6Var3.getValue()).booleanValue();
                    long j = ((y31) qz6Var4.getValue()).a.I;
                    boolean z3 = ((y31) qz6Var4.getValue()).a.J;
                    boolean zH3 = ra3Var4.h(e6Var);
                    Object objO12 = ra3Var4.O();
                    if (zH3 || objO12 == lo8Var4) {
                        objO12 = new t5(e6Var, 5);
                        ra3Var4.k0(objO12);
                    }
                    x83 x83Var = (x83) objO12;
                    boolean zH4 = ra3Var4.h(e6Var);
                    Object objO13 = ra3Var4.O();
                    if (zH4 || objO13 == lo8Var4) {
                        objO13 = new a0(2, e6Var);
                        ra3Var4.k0(objO13);
                    }
                    n93 n93Var = (n93) objO13;
                    boolean zH5 = ra3Var4.h(e6Var);
                    Object objO14 = ra3Var4.O();
                    if (zH5 || objO14 == lo8Var4) {
                        objO14 = new x5(e6Var, 3);
                        ra3Var4.k0(objO14);
                    }
                    z83 z83Var3 = (z83) objO14;
                    boolean zH6 = ra3Var4.h(e6Var);
                    Object objO15 = ra3Var4.O();
                    if (zH6 || objO15 == lo8Var4) {
                        objO15 = new x5(e6Var, 4);
                        ra3Var4.k0(objO15);
                    }
                    i1a.a(iu4.b, zBooleanValue, 0L, j, z3, pg1Var, R.string.add_barcode_label_colors, x83Var, n93Var, z83Var3, (z83) objO15, ra3Var4, 390);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 3:
                bp0 bp0Var = (bp0) obj6;
                q05 q05Var2 = (q05) obj7;
                qz6 qz6Var5 = (qz6) obj8;
                oy4 oy4Var2 = (oy4) obj5;
                s70 s70Var = (s70) obj;
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                s70Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ra3Var5.f(s70Var) ? 4 : 2;
                }
                if (ra3Var5.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    cp0 cp0Var = (cp0) qz6Var5.getValue();
                    cp0Var.getClass();
                    boolean z4 = (cp0Var.b == cm.U && cp0Var.f == 0.0f && cp0Var.d == g70.V && !cp0Var.e) ? false : true;
                    boolean zH7 = ra3Var5.h(bp0Var);
                    Object objO16 = ra3Var5.O();
                    if (zH7) {
                        lo8Var = lo8Var4;
                    } else {
                        lo8Var = lo8Var4;
                        if (objO16 == lo8Var) {
                        }
                        x83 x83Var2 = (x83) objO16;
                        objO = ra3Var5.O();
                        if (objO == lo8Var) {
                            objO = new rh(oy4Var2, 5);
                            ra3Var5.k0(objO);
                        }
                        x83 x83Var3 = (x83) objO;
                        zH = ra3Var5.h(q05Var2);
                        objO2 = ra3Var5.O();
                        if (zH || objO2 == lo8Var) {
                            objO2 = new u5(q05Var2, 1);
                            ra3Var5.k0(objO2);
                        }
                        mt9.e(s70Var, z4, true, R.string.capsule_animations_animate, x83Var2, x83Var3, (x83) objO2, ra3Var5, (iIntValue3 & 14) | 196992);
                    }
                    objO16 = new to0(bp0Var, oy4Var2, 0);
                    ra3Var5.k0(objO16);
                    x83 x83Var4 = (x83) objO16;
                    objO = ra3Var5.O();
                    if (objO == lo8Var) {
                        objO = new rh(oy4Var2, 5);
                        ra3Var5.k0(objO);
                    }
                    x83 x83Var5 = (x83) objO;
                    zH = ra3Var5.h(q05Var2);
                    objO2 = ra3Var5.O();
                    if (zH) {
                        objO2 = new u5(q05Var2, 1);
                        ra3Var5.k0(objO2);
                    } else {
                        objO2 = new u5(q05Var2, 1);
                        ra3Var5.k0(objO2);
                    }
                    mt9.e(s70Var, z4, true, R.string.capsule_animations_animate, x83Var4, x83Var5, (x83) objO2, ra3Var5, (iIntValue3 & 14) | 196992);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            case 4:
                xj1 xj1Var7 = m7a.Y;
                xj1 xj1Var8 = m7a.b0;
                xj1 xj1Var9 = m7a.Z;
                xj1 xj1Var10 = m7a.a0;
                mo6 mo6Var = (mo6) obj7;
                sx7 sx7Var = (sx7) obj8;
                final dt7 dt7Var2 = (dt7) obj6;
                final z83 z83Var4 = (z83) obj5;
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                z20 z20Var2 = ro3.i0;
                b30 b30Var = ro3.Z;
                ((nl) obj).getClass();
                if (!ra3Var6.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    ra3Var6.U();
                    return mm7Var;
                }
                iu4 iu4Var2 = iu4.b;
                z20 z20Var3 = z20Var2;
                lu4 lu4VarJ = ze9.j(r48.d(ze9.m(nt6.c(iu4Var2, 1.0f), 0.0f, 2.0f, 0.0f, 0.0f, 13), ((hn4) ra3Var6.j(jn4.a)).a.D, mo6Var), 16.0f, 16.0f);
                z20 z20Var4 = ro3.h0;
                js jsVar2 = i18.c;
                hh1 hh1VarA = gh1.a(jsVar2, z20Var4, ra3Var6, 0);
                int iHashCode3 = Long.hashCode(ra3Var6.T);
                qk5 qk5VarL3 = ra3Var6.l();
                lu4 lu4VarD3 = x29.d(ra3Var6, lu4VarJ);
                qk1.h.getClass();
                ra3Var6.e0();
                if (ra3Var6.S) {
                    ra3Var6.k(e04Var);
                } else {
                    ra3Var6.n0();
                }
                t58.e(xj1Var10, ra3Var6, hh1VarA);
                t58.e(xj1Var9, ra3Var6, qk5VarL3);
                hi0.r(iHashCode3, ra3Var6, xj1Var8, ra3Var6);
                t58.e(xj1Var7, ra3Var6, lu4VarD3);
                ra3Var6.a0(-433882136);
                ArrayList arrayListX = df1.x(sx7Var.d, 2);
                int size = arrayListX.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj16 = arrayListX.get(i6);
                    int i7 = i6 + 1;
                    List list = (List) obj16;
                    ArrayList arrayList = arrayListX;
                    int i8 = size;
                    if (list.size() == 1) {
                        ra3Var6.a0(-1380647178);
                        final ex7 ex7Var = (ex7) df1.F(list);
                        int i9 = ex7Var.d;
                        int i10 = ex7Var.c;
                        if (i9 == 3 && i10 == 3) {
                            f2 = 100.0f;
                        } else if (i9 == 2 && i10 == 2) {
                            f2 = 85.0f;
                        } else {
                            f2 = i9 >= 2 ? 145.0f : 70.0f;
                        }
                        lu4 lu4VarC3 = nt6.c(iu4Var2, 1.0f);
                        int i11 = st6.a;
                        lu4 lu4VarE2 = ln8.e(lu4VarC3, t86.b(16.0f));
                        boolean zH8 = ra3Var6.h(dt7Var2) | ra3Var6.f(z83Var4) | ra3Var6.h(ex7Var);
                        Object objO17 = ra3Var6.O();
                        if (zH8 || objO17 == lo8Var4) {
                            z2 = false;
                            final boolean z5 = false ? 1 : 0;
                            objO17 = new x83() { // from class: db1
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i12 = z5;
                                    mm7 mm7Var2 = mm7.a;
                                    ex7 ex7Var2 = ex7Var;
                                    z83 z83Var5 = z83Var4;
                                    dt7 dt7Var3 = dt7Var2;
                                    switch (i12) {
                                        case 0:
                                            dt7Var3.e();
                                            z83Var5.n(ex7Var2);
                                            break;
                                        default:
                                            dt7Var3.e();
                                            z83Var5.n(ex7Var2);
                                            break;
                                    }
                                    return mm7Var2;
                                }
                            };
                            ra3Var6.k0(objO17);
                        } else {
                            z2 = false;
                        }
                        lo8Var2 = lo8Var4;
                        lu4 lu4VarI = ze9.i(u58.b(lu4VarE2, false, null, null, (x83) objO17, 15), 16.0f);
                        z83 z83Var5 = z83Var4;
                        sn4 sn4VarD2 = o70.d(b30Var, z2);
                        xj1 xj1Var11 = xj1Var9;
                        int iHashCode4 = Long.hashCode(ra3Var6.T);
                        qk5 qk5VarL4 = ra3Var6.l();
                        lu4 lu4VarD4 = x29.d(ra3Var6, lu4VarI);
                        qk1.h.getClass();
                        ra3Var6.e0();
                        if (ra3Var6.S) {
                            ra3Var6.k(e04Var);
                        } else {
                            ra3Var6.n0();
                        }
                        t58.e(xj1Var10, ra3Var6, sn4VarD2);
                        xj1Var = xj1Var11;
                        t58.e(xj1Var, ra3Var6, qk5VarL4);
                        hi0.r(iHashCode4, ra3Var6, xj1Var8, ra3Var6);
                        t58.e(xj1Var7, ra3Var6, lu4VarD4);
                        lu4 lu4VarN = nt6.n(iu4Var2, 145.0f);
                        hh1 hh1VarA2 = gh1.a(jsVar2, z20Var3, ra3Var6, 48);
                        float f3 = f2;
                        int iHashCode5 = Long.hashCode(ra3Var6.T);
                        qk5 qk5VarL5 = ra3Var6.l();
                        lu4 lu4VarD5 = x29.d(ra3Var6, lu4VarN);
                        ra3Var6.e0();
                        if (ra3Var6.S) {
                            ra3Var6.k(e04Var);
                        } else {
                            ra3Var6.n0();
                        }
                        t58.e(xj1Var10, ra3Var6, hh1VarA2);
                        t58.e(xj1Var, ra3Var6, qk5VarL5);
                        hi0.r(iHashCode5, ra3Var6, xj1Var8, ra3Var6);
                        t58.e(xj1Var7, ra3Var6, lu4VarD5);
                        Drawable drawable2 = ex7Var.l;
                        if (drawable2 == null) {
                            ra3Var6.a0(-604548722);
                            ra3Var6.p(false);
                        } else {
                            ra3Var6.a0(-604548721);
                            d4a.a(drawable2, nt6.e(nt6.c(iu4Var2, 1.0f), f3), ra3Var6);
                            ra3Var6.p(false);
                        }
                        h5a.b(ra3Var6, nt6.e(iu4Var2, 6.0f));
                        String str2 = i10 + "x" + ex7Var.d;
                        i07 i07Var2 = jn4.a;
                        ra3 ra3Var7 = ra3Var6;
                        nc7.b(str2, null, ((hn4) ra3Var6.j(i07Var2)).a.s, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var6.j(i07Var2)).b.k, ra3Var7, 0, 0, 131066);
                        ra3Var = ra3Var7;
                        uq1.s(ra3Var, true, true, false);
                        xj1Var2 = xj1Var10;
                        z83Var = z83Var5;
                        dt7Var = dt7Var2;
                        z20Var = z20Var3;
                        jsVar = jsVar2;
                    } else {
                        lo8Var2 = lo8Var4;
                        z83 z83Var6 = z83Var4;
                        xj1Var = xj1Var9;
                        String str3 = "x";
                        ra3Var = ra3Var6;
                        ra3Var.a0(-1378428198);
                        lu4 lu4VarC4 = nt6.c(iu4Var2, 1.0f);
                        f96 f96VarA2 = e96.a(new ls(12.0f, true, new ev2(2)), ro3.f0, ra3Var, 54);
                        int iHashCode6 = Long.hashCode(ra3Var.T);
                        qk5 qk5VarL6 = ra3Var.l();
                        lu4 lu4VarD6 = x29.d(ra3Var, lu4VarC4);
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(e04Var);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(xj1Var10, ra3Var, f96VarA2);
                        t58.e(xj1Var, ra3Var, qk5VarL6);
                        hi0.r(iHashCode6, ra3Var, xj1Var8, ra3Var);
                        t58.e(xj1Var7, ra3Var, lu4VarD6);
                        ra3Var.a0(1094818068);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            final ex7 ex7Var2 = (ex7) it.next();
                            int i12 = ex7Var2.d;
                            int i13 = ex7Var2.c;
                            if (i12 == 3 && i13 == 3) {
                                f = 100.0f;
                            } else if (i12 == 2 && i13 == 2) {
                                f = 85.0f;
                            } else {
                                f = i12 >= 2 ? 145.0f : 70.0f;
                            }
                            Iterator it2 = it;
                            k74 k74Var = new k74(1.0f, true);
                            int i14 = st6.a;
                            lu4 lu4VarE3 = ln8.e(k74Var, t86.b(16.0f));
                            final z83 z83Var7 = z83Var6;
                            boolean zH9 = ra3Var.h(dt7Var2) | ra3Var.f(z83Var7) | ra3Var.h(ex7Var2);
                            Object objO18 = ra3Var.O();
                            if (zH9) {
                                lo8Var3 = lo8Var2;
                            } else {
                                lo8Var3 = lo8Var2;
                                if (objO18 != lo8Var3) {
                                    lo8Var2 = lo8Var3;
                                }
                                lu4 lu4VarI2 = ze9.i(u58.b(lu4VarE3, false, null, null, (x83) objO18, 15), 16.0f);
                                dt7 dt7Var3 = dt7Var2;
                                sn4 sn4VarD3 = o70.d(b30Var, false);
                                int iHashCode7 = Long.hashCode(ra3Var.T);
                                qk5 qk5VarL7 = ra3Var.l();
                                lu4 lu4VarD7 = x29.d(ra3Var, lu4VarI2);
                                qk1.h.getClass();
                                ra3Var.e0();
                                String str4 = str3;
                                if (ra3Var.S) {
                                    ra3Var.k(e04Var);
                                } else {
                                    ra3Var.n0();
                                }
                                t58.e(xj1Var10, ra3Var, sn4VarD3);
                                t58.e(xj1Var, ra3Var, qk5VarL7);
                                hi0.r(iHashCode7, ra3Var, xj1Var8, ra3Var);
                                t58.e(xj1Var7, ra3Var, lu4VarD7);
                                lu4 lu4VarN2 = nt6.n(iu4Var2, 145.0f);
                                z20 z20Var5 = z20Var3;
                                hh1 hh1VarA3 = gh1.a(jsVar2, z20Var5, ra3Var, 48);
                                xj1 xj1Var12 = xj1Var10;
                                int iHashCode8 = Long.hashCode(ra3Var.T);
                                qk5 qk5VarL8 = ra3Var.l();
                                lu4 lu4VarD8 = x29.d(ra3Var, lu4VarN2);
                                ra3Var.e0();
                                js jsVar3 = jsVar2;
                                if (ra3Var.S) {
                                    ra3Var.k(e04Var);
                                } else {
                                    ra3Var.n0();
                                }
                                t58.e(xj1Var12, ra3Var, hh1VarA3);
                                t58.e(xj1Var, ra3Var, qk5VarL8);
                                hi0.r(iHashCode8, ra3Var, xj1Var8, ra3Var);
                                t58.e(xj1Var7, ra3Var, lu4VarD8);
                                drawable = ex7Var2.l;
                                if (drawable == null) {
                                    ra3Var.a0(687403142);
                                    ra3Var.p(false);
                                } else {
                                    ra3Var.a0(687403143);
                                    d4a.a(drawable, nt6.e(nt6.c(iu4Var2, 1.0f), f), ra3Var);
                                    ra3Var.p(false);
                                }
                                h5a.b(ra3Var, nt6.e(iu4Var2, 6.0f));
                                String str5 = i13 + str4 + ex7Var2.d;
                                i07 i07Var3 = jn4.a;
                                nc7.b(str5, null, ((hn4) ra3Var.j(i07Var3)).a.s, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var3)).b.k, ra3Var, 0, 0, 131066);
                                ra3Var.p(true);
                                ra3Var.p(true);
                                jsVar2 = jsVar3;
                                str3 = str4;
                                z20Var3 = z20Var5;
                                xj1Var10 = xj1Var12;
                                it = it2;
                                dt7Var2 = dt7Var3;
                                z83Var6 = z83Var7;
                            }
                            lo8Var2 = lo8Var3;
                            final int i15 = 1;
                            objO18 = new x83() { // from class: db1
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i16 = i15;
                                    mm7 mm7Var2 = mm7.a;
                                    ex7 ex7Var3 = ex7Var2;
                                    z83 z83Var8 = z83Var7;
                                    dt7 dt7Var4 = dt7Var2;
                                    switch (i16) {
                                        case 0:
                                            dt7Var4.e();
                                            z83Var8.n(ex7Var3);
                                            break;
                                        default:
                                            dt7Var4.e();
                                            z83Var8.n(ex7Var3);
                                            break;
                                    }
                                    return mm7Var2;
                                }
                            };
                            ra3Var.k0(objO18);
                            lu4 lu4VarI3 = ze9.i(u58.b(lu4VarE3, false, null, null, (x83) objO18, 15), 16.0f);
                            dt7 dt7Var4 = dt7Var2;
                            sn4 sn4VarD4 = o70.d(b30Var, false);
                            int iHashCode9 = Long.hashCode(ra3Var.T);
                            qk5 qk5VarL9 = ra3Var.l();
                            lu4 lu4VarD9 = x29.d(ra3Var, lu4VarI3);
                            qk1.h.getClass();
                            ra3Var.e0();
                            String str6 = str3;
                            if (ra3Var.S) {
                                ra3Var.k(e04Var);
                            } else {
                                ra3Var.n0();
                            }
                            t58.e(xj1Var10, ra3Var, sn4VarD4);
                            t58.e(xj1Var, ra3Var, qk5VarL9);
                            hi0.r(iHashCode9, ra3Var, xj1Var8, ra3Var);
                            t58.e(xj1Var7, ra3Var, lu4VarD9);
                            lu4 lu4VarN3 = nt6.n(iu4Var2, 145.0f);
                            z20 z20Var6 = z20Var3;
                            hh1 hh1VarA4 = gh1.a(jsVar2, z20Var6, ra3Var, 48);
                            xj1 xj1Var13 = xj1Var10;
                            int iHashCode10 = Long.hashCode(ra3Var.T);
                            qk5 qk5VarL10 = ra3Var.l();
                            lu4 lu4VarD10 = x29.d(ra3Var, lu4VarN3);
                            ra3Var.e0();
                            js jsVar4 = jsVar2;
                            if (ra3Var.S) {
                                ra3Var.k(e04Var);
                            } else {
                                ra3Var.n0();
                            }
                            t58.e(xj1Var13, ra3Var, hh1VarA4);
                            t58.e(xj1Var, ra3Var, qk5VarL10);
                            hi0.r(iHashCode10, ra3Var, xj1Var8, ra3Var);
                            t58.e(xj1Var7, ra3Var, lu4VarD10);
                            drawable = ex7Var2.l;
                            if (drawable == null) {
                                ra3Var.a0(687403142);
                                ra3Var.p(false);
                            } else {
                                ra3Var.a0(687403143);
                                d4a.a(drawable, nt6.e(nt6.c(iu4Var2, 1.0f), f), ra3Var);
                                ra3Var.p(false);
                            }
                            h5a.b(ra3Var, nt6.e(iu4Var2, 6.0f));
                            String str7 = i13 + str6 + ex7Var2.d;
                            i07 i07Var4 = jn4.a;
                            nc7.b(str7, null, ((hn4) ra3Var.j(i07Var4)).a.s, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var4)).b.k, ra3Var, 0, 0, 131066);
                            ra3Var.p(true);
                            ra3Var.p(true);
                            jsVar2 = jsVar4;
                            str3 = str6;
                            z20Var3 = z20Var6;
                            xj1Var10 = xj1Var13;
                            it = it2;
                            dt7Var2 = dt7Var4;
                            z83Var6 = z83Var7;
                        }
                        xj1Var2 = xj1Var10;
                        z83Var = z83Var6;
                        dt7Var = dt7Var2;
                        z20Var = z20Var3;
                        jsVar = jsVar2;
                        uq1.s(ra3Var, false, true, false);
                    }
                    h5a.b(ra3Var, nt6.e(iu4Var2, 12.0f));
                    jsVar2 = jsVar;
                    xj1Var9 = xj1Var;
                    z20Var3 = z20Var;
                    xj1Var10 = xj1Var2;
                    size = i8;
                    i6 = i7;
                    lo8Var4 = lo8Var2;
                    dt7Var2 = dt7Var;
                    z83Var4 = z83Var;
                    ra3Var6 = ra3Var;
                    arrayListX = arrayList;
                }
                ra3 ra3Var8 = ra3Var6;
                ra3Var8.p(false);
                ra3Var8.p(true);
                return mm7Var;
            case 5:
                n93 n93Var2 = (n93) obj7;
                mp1 mp1Var = (mp1) obj8;
                o93 o93Var = (o93) obj6;
                x83 x83Var6 = (x83) obj5;
                lp1 lp1Var = (lp1) obj;
                ra3 ra3Var9 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ra3Var9.f(lp1Var) ? 4 : 2;
                }
                if (ra3Var9.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    String str8 = (String) n93Var2.k(ra3Var9, 0);
                    if (r27.G(str8)) {
                        yv3.c("Label must not be blank");
                    }
                    mp1Var.getClass();
                    tp8.a.d(str8, Boolean.TRUE, lp1Var, o93Var, x83Var6, ra3Var9, Integer.valueOf((iIntValue5 << 9) & 7168));
                } else {
                    ra3Var9.U();
                }
                return mm7Var;
            case 6:
                return a(obj, obj2, obj3);
            case 7:
                return b(obj, obj2, obj3);
            case 8:
                return f(obj, obj2, obj3);
            case 9:
                oy4 oy4Var3 = (oy4) obj7;
                nx4 nx4Var = (nx4) obj8;
                ma7 ma7Var = (ma7) obj6;
                b75 b75Var = (b75) obj5;
                n93 n93Var3 = (n93) obj;
                ra3 ra3Var10 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                n93Var3.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ra3Var10.h(n93Var3) ? 4 : 2;
                }
                if (ra3Var10.R(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    cn2.d0.g((String) oy4Var3.getValue(), n93Var3, true, true, k6a.e0, nx4Var, i29.c(-219636314, new aw4(4, b75Var), ra3Var10), null, null, ma7Var, ze9.b(1, 0.0f), x29.a, ra3Var10, ((iIntValue6 << 3) & 112) | 100887936, 114819072, 32448);
                } else {
                    ra3Var10.U();
                }
                return mm7Var;
            case 10:
                return i(obj, obj2, obj3);
            case 11:
                return j(obj, obj2, obj3);
            case 12:
                return l(obj, obj2, obj3);
            case 13:
                return p(obj, obj2, obj3);
            case 14:
                return q(obj, obj2, obj3);
            case 15:
                return r(obj, obj2, obj3);
            default:
                qz6 qz6Var6 = (qz6) obj8;
                Activity activity = (Activity) obj7;
                en7 en7Var = (en7) obj6;
                dt7 dt7Var5 = (dt7) obj5;
                ra3 ra3Var11 = (ra3) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var11.R(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    iu4 iu4Var3 = iu4.b;
                    lu4 lu4VarC5 = nt6.c(iu4Var3, 1.0f);
                    z20 z20Var7 = ro3.i0;
                    hh1 hh1VarA5 = gh1.a(i18.c, z20Var7, ra3Var11, 48);
                    int iHashCode11 = Long.hashCode(ra3Var11.T);
                    qk5 qk5VarL11 = ra3Var11.l();
                    lu4 lu4VarD11 = x29.d(ra3Var11, lu4VarC5);
                    qk1.h.getClass();
                    ra3Var11.e0();
                    if (ra3Var11.S) {
                        ra3Var11.k(e04Var);
                    } else {
                        ra3Var11.n0();
                    }
                    xj1 xj1Var14 = m7a.a0;
                    t58.e(xj1Var14, ra3Var11, hh1VarA5);
                    xj1 xj1Var15 = m7a.Z;
                    t58.e(xj1Var15, ra3Var11, qk5VarL11);
                    Integer numValueOf2 = Integer.valueOf(iHashCode11);
                    xj1 xj1Var16 = m7a.b0;
                    t58.e(xj1Var16, ra3Var11, numValueOf2);
                    t58.d(ra3Var11);
                    xj1 xj1Var17 = m7a.Y;
                    t58.e(xj1Var17, ra3Var11, lu4VarD11);
                    String strC2 = p6a.c(R.string.dialog_unlock_toast_no_purchase_selected, ra3Var11);
                    lu4 lu4VarD12 = r48.d(ln8.e(nt6.e(nt6.c(ze9.m(iu4Var3, 16.0f, 16.0f, 16.0f, 0.0f, 8), 1.0f), st6.E), t86.a(100)), p58.f(ra3Var11).a, ej9.a);
                    boolean zF5 = ra3Var11.f(qz6Var6) | ra3Var11.h(activity) | ra3Var11.h(en7Var) | ra3Var11.f(strC2);
                    Object objO19 = ra3Var11.O();
                    if (zF5 || objO19 == lo8Var4) {
                        objO19 = new xd(qz6Var6, activity, en7Var, strC2, 13);
                        ra3Var11.k0(objO19);
                    }
                    lu4 lu4VarB = u58.b(lu4VarD12, false, null, null, (x83) objO19, 15);
                    sn4 sn4VarD5 = o70.d(ro3.V, false);
                    int iHashCode12 = Long.hashCode(ra3Var11.T);
                    qk5 qk5VarL12 = ra3Var11.l();
                    lu4 lu4VarD13 = x29.d(ra3Var11, lu4VarB);
                    ra3Var11.e0();
                    if (ra3Var11.S) {
                        ra3Var11.k(e04Var);
                    } else {
                        ra3Var11.n0();
                    }
                    t58.e(xj1Var14, ra3Var11, sn4VarD5);
                    t58.e(xj1Var15, ra3Var11, qk5VarL12);
                    hi0.r(iHashCode12, ra3Var11, xj1Var16, ra3Var11);
                    t58.e(xj1Var17, ra3Var11, lu4VarD13);
                    om7 om7Var = (om7) qz6Var6.getValue();
                    String str9 = om7Var != null ? om7Var.e : null;
                    if (oz3.d(str9, "subscription")) {
                        om7 om7Var2 = (om7) qz6Var6.getValue();
                        i = om7Var2 != null ? om7Var2.h : false ? R.string.unlock_start_free_trial : R.string.unlock_start_start_subscription;
                    } else {
                        i = oz3.d(str9, "inapp") ? R.string.unlock_start_get_lifetime : R.string.dialog_unlock_continue;
                    }
                    Integer numValueOf3 = Integer.valueOf(i);
                    Object objO20 = ra3Var11.O();
                    if (objO20 == lo8Var4) {
                        objO20 = new wa7(11);
                        ra3Var11.k0(objO20);
                    }
                    ln4.b(numValueOf3, null, (z83) objO20, null, null, null, r59.a, ra3Var11, 1573248, 58);
                    ra3Var11.p(true);
                    if (((Boolean) a5a.c(en7Var.e, ra3Var11).getValue()).booleanValue()) {
                        ra3Var11.a0(-1755352281);
                        lu4 lu4VarK = ze9.k(ze9.m(new bl3(z20Var7), 0.0f, 16.0f, 0.0f, 16.0f, 5), 16.0f, 0.0f, 2);
                        boolean zH10 = ra3Var11.h(dt7Var5) | ra3Var11.h(en7Var);
                        Object objO21 = ra3Var11.O();
                        if (zH10 || objO21 == lo8Var4) {
                            objO21 = new aa0(5, dt7Var5, en7Var);
                            ra3Var11.k0(objO21);
                        }
                        nc7.b(p6a.c(R.string.restore_purchase_error_message, ra3Var11), h67.a(lu4VarK, mm7Var, (PointerInputEventHandler) objO21), p58.f(ra3Var11).f, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, p58.g(ra3Var11).m, ra3Var11, 0, 0, 130040);
                        ra3Var11.p(false);
                    } else {
                        ra3Var11.a0(-1754120527);
                        lu4 lu4VarE4 = ln8.e(ze9.m(new bl3(z20Var7), 0.0f, 16.0f, 0.0f, 16.0f, 5), t86.b(16.0f));
                        boolean zH11 = ra3Var11.h(en7Var) | ra3Var11.h(dt7Var5);
                        Object objO22 = ra3Var11.O();
                        if (zH11 || objO22 == lo8Var4) {
                            objO22 = new ga5(26, en7Var, dt7Var5);
                            ra3Var11.k0(objO22);
                        }
                        nc7.b(p6a.c(R.string.dialog_unlock_restore_purchase, ra3Var11), ze9.k(u58.b(lu4VarE4, false, null, null, (x83) objO22, 15), 16.0f, 0.0f, 2), p58.f(ra3Var11).f, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, p58.g(ra3Var11).m, ra3Var11, 0, 0, 130040);
                        ra3Var11.p(false);
                    }
                    rc9.b(2.0f, 0, 0, p58.f(ra3Var11).B, ra3Var11, hi0.d(z20Var7, ze9.m(nt6.n(iu4Var3, 128.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7)));
                    nc7.b(p6a.c(R.string.dialog_unlock_small_text, ra3Var11), ze9.m(new bl3(z20Var7), 16.0f, 0.0f, 16.0f, 16.0f, 2), p58.f(ra3Var11).A, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, p58.g(ra3Var11).l, ra3Var11, 0, 0, 130040);
                    ra3Var11.p(true);
                } else {
                    ra3Var11.U();
                }
                return mm7Var;
        }
    }

    public /* synthetic */ e01(bp0 bp0Var, q05 q05Var, qz6 qz6Var, oy4 oy4Var) {
        this.U = 3;
        this.X = bp0Var;
        this.V = q05Var;
        this.W = qz6Var;
        this.Y = oy4Var;
    }

    public /* synthetic */ e01(n93 n93Var, mp1 mp1Var, o93 o93Var, x83 x83Var) {
        this.U = 5;
        this.V = n93Var;
        this.W = mp1Var;
        this.X = o93Var;
        this.Y = x83Var;
    }

    public /* synthetic */ e01(gi5 gi5Var, vd6 vd6Var, yv5 yv5Var, q05 q05Var) {
        this.U = 11;
        this.W = gi5Var;
        this.X = vd6Var;
        this.Y = yv5Var;
        this.V = q05Var;
    }

    public /* synthetic */ e01(fo6 fo6Var, q05 q05Var, oy4 oy4Var, oy4 oy4Var2) {
        this.U = 13;
        this.Y = fo6Var;
        this.V = q05Var;
        this.W = oy4Var;
        this.X = oy4Var2;
    }

    public /* synthetic */ e01(qz6 qz6Var, qz6 qz6Var2, pg1 pg1Var, e6 e6Var) {
        this.U = 2;
        this.W = qz6Var;
        this.X = qz6Var2;
        this.V = pg1Var;
        this.Y = e6Var;
    }

    public /* synthetic */ e01(qz6 qz6Var, Object obj, Object obj2, Object obj3, int i) {
        this.U = i;
        this.W = qz6Var;
        this.V = obj;
        this.X = obj2;
        this.Y = obj3;
    }

    public /* synthetic */ e01(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
    }
}
