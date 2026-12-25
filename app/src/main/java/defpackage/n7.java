package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.pryshedko.mtisland.R;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n7 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ n7(uz4 uz4Var, lj ljVar, ey eyVar, oy4 oy4Var) {
        this.U = 26;
        this.X = uz4Var;
        this.Y = ljVar;
        this.W = eyVar;
        this.V = oy4Var;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x02cb  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        xb4 xb4Var;
        le4 le4VarG;
        Object g66Var;
        int i = 14;
        int i2 = 2;
        int i3 = 0;
        int i4 = 1;
        switch (this.U) {
            case 0:
                dv6 dv6Var = dv6.V;
                final qz6 qz6Var = (qz6) this.V;
                final w7 w7Var = (w7) this.Y;
                final qz6 qz6Var2 = (qz6) this.X;
                final pg1 pg1Var = (pg1) this.W;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                if (((y31) qz6Var.getValue()).a.c == x31.X) {
                    j94.g(j94Var, null, new ij1(986247802, true, new o7(qz6Var, w7Var, i3)), 3);
                }
                boolean z = Build.VERSION.SDK_INT >= 33 && ((y31) qz6Var.getValue()).a.e == dv6Var;
                iu4 iu4Var = iu4.b;
                q6a.c(j94Var, z, x79.f(iu4Var, 22.0f, 0.0f, 0.0f, 14), new ij1(683275139, true, new p7(w7Var, i3)));
                q6a.c(j94Var, ((y31) qz6Var.getValue()).a.e == dv6Var, x79.f(iu4Var, 22.0f, 0.0f, 0.0f, 14), new ij1(2022984570, true, new p7(w7Var, i4)));
                j94.g(j94Var, null, new ij1(-1792225697, true, new o7(qz6Var, w7Var, i4)), 3);
                final int i5 = 0;
                j94.g(j94Var, null, new ij1(-1816404138, true, new o93() { // from class: q7
                    @Override // defpackage.o93
                    public final Object h(Object obj2, Object obj3, Object obj4) {
                        int i6 = i5;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        w7 w7Var2 = w7Var;
                        qz6 qz6Var3 = qz6Var;
                        qz6 qz6Var4 = qz6Var2;
                        switch (i6) {
                            case 0:
                                ra3 ra3Var = (ra3) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j = ((y31) qz6Var3.getValue()).a.k;
                                    boolean z2 = ((y31) qz6Var3.getValue()).a.l;
                                    boolean zH = ra3Var.h(w7Var2);
                                    Object objO = ra3Var.O();
                                    if (zH || objO == lo8Var) {
                                        objO = new k7(w7Var2, 11);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH2 = ra3Var.h(w7Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new p7(w7Var2, 4);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    boolean zH3 = ra3Var.h(w7Var2);
                                    Object objO3 = ra3Var.O();
                                    if (zH3 || objO3 == lo8Var) {
                                        objO3 = new r7(w7Var2, 9);
                                        ra3Var.k0(objO3);
                                    }
                                    z83 z83Var = (z83) objO3;
                                    boolean zH4 = ra3Var.h(w7Var2);
                                    Object objO4 = ra3Var.O();
                                    if (zH4 || objO4 == lo8Var) {
                                        objO4 = new r7(w7Var2, 10);
                                        ra3Var.k0(objO4);
                                    }
                                    i1a.a(iu4.b, zBooleanValue, 9L, j, z2, pg1Var, R.string.add_slider_slider_colors, x83Var, n93Var, z83Var, (z83) objO4, ra3Var, 390);
                                }
                                break;
                            default:
                                ra3 ra3Var2 = (ra3) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    boolean zBooleanValue2 = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j2 = ((y31) qz6Var3.getValue()).a.j;
                                    Object objO5 = ra3Var2.O();
                                    int i7 = 2;
                                    if (objO5 == lo8Var) {
                                        objO5 = new gg1(2);
                                        ra3Var2.k0(objO5);
                                    }
                                    x83 x83Var2 = (x83) objO5;
                                    boolean zH5 = ra3Var2.h(w7Var2);
                                    Object objO6 = ra3Var2.O();
                                    if (zH5 || objO6 == lo8Var) {
                                        objO6 = new p7(w7Var2, i7);
                                        ra3Var2.k0(objO6);
                                    }
                                    n93 n93Var2 = (n93) objO6;
                                    Object objO7 = ra3Var2.O();
                                    if (objO7 == lo8Var) {
                                        objO7 = new ib4(5);
                                        ra3Var2.k0(objO7);
                                    }
                                    g1a.b(zBooleanValue2, 2L, j2, pg1Var, R.string.add_slider_slider_track_color, x83Var2, n93Var2, (z83) objO7, ra3Var2, 817914246);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                final int i6 = 1;
                j94.g(j94Var, null, new ij1(1217755031, true, new o93() { // from class: q7
                    @Override // defpackage.o93
                    public final Object h(Object obj2, Object obj3, Object obj4) {
                        int i7 = i6;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        w7 w7Var2 = w7Var;
                        qz6 qz6Var3 = qz6Var;
                        qz6 qz6Var4 = qz6Var2;
                        switch (i7) {
                            case 0:
                                ra3 ra3Var = (ra3) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j = ((y31) qz6Var3.getValue()).a.k;
                                    boolean z2 = ((y31) qz6Var3.getValue()).a.l;
                                    boolean zH = ra3Var.h(w7Var2);
                                    Object objO = ra3Var.O();
                                    if (zH || objO == lo8Var) {
                                        objO = new k7(w7Var2, 11);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH2 = ra3Var.h(w7Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new p7(w7Var2, 4);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    boolean zH3 = ra3Var.h(w7Var2);
                                    Object objO3 = ra3Var.O();
                                    if (zH3 || objO3 == lo8Var) {
                                        objO3 = new r7(w7Var2, 9);
                                        ra3Var.k0(objO3);
                                    }
                                    z83 z83Var = (z83) objO3;
                                    boolean zH4 = ra3Var.h(w7Var2);
                                    Object objO4 = ra3Var.O();
                                    if (zH4 || objO4 == lo8Var) {
                                        objO4 = new r7(w7Var2, 10);
                                        ra3Var.k0(objO4);
                                    }
                                    i1a.a(iu4.b, zBooleanValue, 9L, j, z2, pg1Var, R.string.add_slider_slider_colors, x83Var, n93Var, z83Var, (z83) objO4, ra3Var, 390);
                                }
                                break;
                            default:
                                ra3 ra3Var2 = (ra3) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    boolean zBooleanValue2 = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j2 = ((y31) qz6Var3.getValue()).a.j;
                                    Object objO5 = ra3Var2.O();
                                    int i8 = 2;
                                    if (objO5 == lo8Var) {
                                        objO5 = new gg1(2);
                                        ra3Var2.k0(objO5);
                                    }
                                    x83 x83Var2 = (x83) objO5;
                                    boolean zH5 = ra3Var2.h(w7Var2);
                                    Object objO6 = ra3Var2.O();
                                    if (zH5 || objO6 == lo8Var) {
                                        objO6 = new p7(w7Var2, i8);
                                        ra3Var2.k0(objO6);
                                    }
                                    n93 n93Var2 = (n93) objO6;
                                    Object objO7 = ra3Var2.O();
                                    if (objO7 == lo8Var) {
                                        objO7 = new ib4(5);
                                        ra3Var2.k0(objO7);
                                    }
                                    g1a.b(zBooleanValue2, 2L, j2, pg1Var, R.string.add_slider_slider_track_color, x83Var2, n93Var2, (z83) objO7, ra3Var2, 817914246);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                j94.g(j94Var, null, new ij1(-43053096, true, new o7(qz6Var, w7Var, 2)), 3);
                q6a.c(j94Var, ((y31) qz6Var.getValue()).a.f != cv6.U, x79.f(iu4Var, 22.0f, 0.0f, 0.0f, 14), new ij1(762176443, true, new vq3(qz6Var2, qz6Var, pg1Var, w7Var, 3)));
                j94.g(j94Var, null, new ij1(-1303861223, true, new o7(qz6Var, w7Var, 3)), 3);
                return mm7.a;
            case 1:
                final qz6 qz6Var3 = (qz6) this.V;
                final k21 k21Var = (k21) this.X;
                final pg1 pg1Var2 = (pg1) this.W;
                final l8 l8Var = (l8) this.Y;
                j94 j94Var2 = (j94) obj;
                j94Var2.getClass();
                final int i7 = 0;
                j94.g(j94Var2, null, new ij1(1966181351, true, new o93() { // from class: f8
                    @Override // defpackage.o93
                    public final Object h(Object obj2, Object obj3, Object obj4) {
                        int i8 = i7;
                        int i9 = 2;
                        int i10 = 7;
                        iu4 iu4Var2 = iu4.b;
                        int i11 = 5;
                        mm7 mm7Var = mm7.a;
                        int i12 = 3;
                        lo8 lo8Var = wk1.a;
                        l8 l8Var2 = l8Var;
                        k21 k21Var2 = k21Var;
                        qz6 qz6Var4 = qz6Var3;
                        switch (i8) {
                            case 0:
                                ra3 ra3Var = (ra3) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j = ((k21) k21.j1.getValue()).Y;
                                    long j2 = k21Var2.Y;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(l8Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new c8(l8Var2, i11);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var2, R.string.card_time_color, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    lu4 lu4VarA = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue2 = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j3 = ((k21) k21.j1.getValue()).Z;
                                    long j4 = k21Var2.Z;
                                    boolean z2 = k21Var2.a0;
                                    boolean zH2 = ra3Var2.h(l8Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH2 || objO4 == lo8Var) {
                                        objO4 = new d8(l8Var2, 7);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH3 = ra3Var2.h(l8Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH3 || objO5 == lo8Var) {
                                        objO5 = new c8(l8Var2, 8);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    boolean zH4 = ra3Var2.h(l8Var2);
                                    Object objO6 = ra3Var2.O();
                                    if (zH4 || objO6 == lo8Var) {
                                        objO6 = new h8(l8Var2, 4);
                                        ra3Var2.k0(objO6);
                                    }
                                    z83 z83Var = (z83) objO6;
                                    boolean zH5 = ra3Var2.h(l8Var2);
                                    Object objO7 = ra3Var2.O();
                                    if (zH5 || objO7 == lo8Var) {
                                        objO7 = new h8(l8Var2, i11);
                                        ra3Var2.k0(objO7);
                                    }
                                    i1a.a(lu4VarA, zBooleanValue2, j3, j4, z2, pg1Var2, R.string.card_left_button_color, x83Var2, n93Var2, z83Var, (z83) objO7, ra3Var2, 0);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj3;
                                int iIntValue3 = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    lu4 lu4VarA2 = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue3 = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j5 = ((k21) k21.j1.getValue()).b0;
                                    long j6 = k21Var2.b0;
                                    boolean z3 = k21Var2.c0;
                                    boolean zH6 = ra3Var3.h(l8Var2);
                                    Object objO8 = ra3Var3.O();
                                    if (zH6 || objO8 == lo8Var) {
                                        objO8 = new d8(l8Var2, 6);
                                        ra3Var3.k0(objO8);
                                    }
                                    x83 x83Var3 = (x83) objO8;
                                    boolean zH7 = ra3Var3.h(l8Var2);
                                    Object objO9 = ra3Var3.O();
                                    if (zH7 || objO9 == lo8Var) {
                                        objO9 = new c8(l8Var2, i10);
                                        ra3Var3.k0(objO9);
                                    }
                                    n93 n93Var3 = (n93) objO9;
                                    boolean zH8 = ra3Var3.h(l8Var2);
                                    Object objO10 = ra3Var3.O();
                                    if (zH8 || objO10 == lo8Var) {
                                        objO10 = new h8(l8Var2, i9);
                                        ra3Var3.k0(objO10);
                                    }
                                    z83 z83Var2 = (z83) objO10;
                                    boolean zH9 = ra3Var3.h(l8Var2);
                                    Object objO11 = ra3Var3.O();
                                    if (zH9 || objO11 == lo8Var) {
                                        objO11 = new h8(l8Var2, i12);
                                        ra3Var3.k0(objO11);
                                    }
                                    i1a.a(lu4VarA2, zBooleanValue3, j5, j6, z3, pg1Var2, R.string.card_right_button_color, x83Var3, n93Var3, z83Var2, (z83) objO11, ra3Var3, 0);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                final int i8 = 1;
                j94.g(j94Var2, null, new ij1(-402688290, true, new o93() { // from class: f8
                    @Override // defpackage.o93
                    public final Object h(Object obj2, Object obj3, Object obj4) {
                        int i9 = i8;
                        int i10 = 2;
                        int i11 = 7;
                        iu4 iu4Var2 = iu4.b;
                        int i12 = 5;
                        mm7 mm7Var = mm7.a;
                        int i13 = 3;
                        lo8 lo8Var = wk1.a;
                        l8 l8Var2 = l8Var;
                        k21 k21Var2 = k21Var;
                        qz6 qz6Var4 = qz6Var3;
                        switch (i9) {
                            case 0:
                                ra3 ra3Var = (ra3) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j = ((k21) k21.j1.getValue()).Y;
                                    long j2 = k21Var2.Y;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(l8Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new c8(l8Var2, i12);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var2, R.string.card_time_color, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    lu4 lu4VarA = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue2 = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j3 = ((k21) k21.j1.getValue()).Z;
                                    long j4 = k21Var2.Z;
                                    boolean z2 = k21Var2.a0;
                                    boolean zH2 = ra3Var2.h(l8Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH2 || objO4 == lo8Var) {
                                        objO4 = new d8(l8Var2, 7);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH3 = ra3Var2.h(l8Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH3 || objO5 == lo8Var) {
                                        objO5 = new c8(l8Var2, 8);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    boolean zH4 = ra3Var2.h(l8Var2);
                                    Object objO6 = ra3Var2.O();
                                    if (zH4 || objO6 == lo8Var) {
                                        objO6 = new h8(l8Var2, 4);
                                        ra3Var2.k0(objO6);
                                    }
                                    z83 z83Var = (z83) objO6;
                                    boolean zH5 = ra3Var2.h(l8Var2);
                                    Object objO7 = ra3Var2.O();
                                    if (zH5 || objO7 == lo8Var) {
                                        objO7 = new h8(l8Var2, i12);
                                        ra3Var2.k0(objO7);
                                    }
                                    i1a.a(lu4VarA, zBooleanValue2, j3, j4, z2, pg1Var2, R.string.card_left_button_color, x83Var2, n93Var2, z83Var, (z83) objO7, ra3Var2, 0);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj3;
                                int iIntValue3 = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    lu4 lu4VarA2 = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue3 = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j5 = ((k21) k21.j1.getValue()).b0;
                                    long j6 = k21Var2.b0;
                                    boolean z3 = k21Var2.c0;
                                    boolean zH6 = ra3Var3.h(l8Var2);
                                    Object objO8 = ra3Var3.O();
                                    if (zH6 || objO8 == lo8Var) {
                                        objO8 = new d8(l8Var2, 6);
                                        ra3Var3.k0(objO8);
                                    }
                                    x83 x83Var3 = (x83) objO8;
                                    boolean zH7 = ra3Var3.h(l8Var2);
                                    Object objO9 = ra3Var3.O();
                                    if (zH7 || objO9 == lo8Var) {
                                        objO9 = new c8(l8Var2, i11);
                                        ra3Var3.k0(objO9);
                                    }
                                    n93 n93Var3 = (n93) objO9;
                                    boolean zH8 = ra3Var3.h(l8Var2);
                                    Object objO10 = ra3Var3.O();
                                    if (zH8 || objO10 == lo8Var) {
                                        objO10 = new h8(l8Var2, i10);
                                        ra3Var3.k0(objO10);
                                    }
                                    z83 z83Var2 = (z83) objO10;
                                    boolean zH9 = ra3Var3.h(l8Var2);
                                    Object objO11 = ra3Var3.O();
                                    if (zH9 || objO11 == lo8Var) {
                                        objO11 = new h8(l8Var2, i13);
                                        ra3Var3.k0(objO11);
                                    }
                                    i1a.a(lu4VarA2, zBooleanValue3, j5, j6, z3, pg1Var2, R.string.card_right_button_color, x83Var3, n93Var3, z83Var2, (z83) objO11, ra3Var3, 0);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                final int i9 = 2;
                j94.g(j94Var2, null, new ij1(-226360033, true, new o93() { // from class: f8
                    @Override // defpackage.o93
                    public final Object h(Object obj2, Object obj3, Object obj4) {
                        int i10 = i9;
                        int i11 = 2;
                        int i12 = 7;
                        iu4 iu4Var2 = iu4.b;
                        int i13 = 5;
                        mm7 mm7Var = mm7.a;
                        int i14 = 3;
                        lo8 lo8Var = wk1.a;
                        l8 l8Var2 = l8Var;
                        k21 k21Var2 = k21Var;
                        qz6 qz6Var4 = qz6Var3;
                        switch (i10) {
                            case 0:
                                ra3 ra3Var = (ra3) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j = ((k21) k21.j1.getValue()).Y;
                                    long j2 = k21Var2.Y;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(l8Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new c8(l8Var2, i13);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var2, R.string.card_time_color, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    lu4 lu4VarA = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue2 = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j3 = ((k21) k21.j1.getValue()).Z;
                                    long j4 = k21Var2.Z;
                                    boolean z2 = k21Var2.a0;
                                    boolean zH2 = ra3Var2.h(l8Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH2 || objO4 == lo8Var) {
                                        objO4 = new d8(l8Var2, 7);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH3 = ra3Var2.h(l8Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH3 || objO5 == lo8Var) {
                                        objO5 = new c8(l8Var2, 8);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    boolean zH4 = ra3Var2.h(l8Var2);
                                    Object objO6 = ra3Var2.O();
                                    if (zH4 || objO6 == lo8Var) {
                                        objO6 = new h8(l8Var2, 4);
                                        ra3Var2.k0(objO6);
                                    }
                                    z83 z83Var = (z83) objO6;
                                    boolean zH5 = ra3Var2.h(l8Var2);
                                    Object objO7 = ra3Var2.O();
                                    if (zH5 || objO7 == lo8Var) {
                                        objO7 = new h8(l8Var2, i13);
                                        ra3Var2.k0(objO7);
                                    }
                                    i1a.a(lu4VarA, zBooleanValue2, j3, j4, z2, pg1Var2, R.string.card_left_button_color, x83Var2, n93Var2, z83Var, (z83) objO7, ra3Var2, 0);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj3;
                                int iIntValue3 = ((Integer) obj4).intValue();
                                ((q74) obj2).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    lu4 lu4VarA2 = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue3 = ((Boolean) qz6Var4.getValue()).booleanValue();
                                    long j5 = ((k21) k21.j1.getValue()).b0;
                                    long j6 = k21Var2.b0;
                                    boolean z3 = k21Var2.c0;
                                    boolean zH6 = ra3Var3.h(l8Var2);
                                    Object objO8 = ra3Var3.O();
                                    if (zH6 || objO8 == lo8Var) {
                                        objO8 = new d8(l8Var2, 6);
                                        ra3Var3.k0(objO8);
                                    }
                                    x83 x83Var3 = (x83) objO8;
                                    boolean zH7 = ra3Var3.h(l8Var2);
                                    Object objO9 = ra3Var3.O();
                                    if (zH7 || objO9 == lo8Var) {
                                        objO9 = new c8(l8Var2, i12);
                                        ra3Var3.k0(objO9);
                                    }
                                    n93 n93Var3 = (n93) objO9;
                                    boolean zH8 = ra3Var3.h(l8Var2);
                                    Object objO10 = ra3Var3.O();
                                    if (zH8 || objO10 == lo8Var) {
                                        objO10 = new h8(l8Var2, i11);
                                        ra3Var3.k0(objO10);
                                    }
                                    z83 z83Var2 = (z83) objO10;
                                    boolean zH9 = ra3Var3.h(l8Var2);
                                    Object objO11 = ra3Var3.O();
                                    if (zH9 || objO11 == lo8Var) {
                                        objO11 = new h8(l8Var2, i14);
                                        ra3Var3.k0(objO11);
                                    }
                                    i1a.a(lu4VarA2, zBooleanValue3, j5, j6, z3, pg1Var2, R.string.card_right_button_color, x83Var3, n93Var3, z83Var2, (z83) objO11, ra3Var3, 0);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                j94.g(j94Var2, null, new ij1(-50031776, true, new d71(5, k21Var, l8Var)), 3);
                return mm7.a;
            case 2:
                lj ljVar = (lj) this.V;
                bm bmVar = (bm) this.X;
                z83 z83Var = (z83) this.Y;
                f26 f26Var = (f26) this.W;
                wl wlVar = (wl) obj;
                bm bmVar2 = ljVar.c;
                p7a.k(wlVar, bmVar2);
                ji5 ji5Var = wlVar.e;
                Object objD = ljVar.d(ji5Var.getValue());
                if (!oz3.d(objD, ji5Var.getValue())) {
                    bmVar2.V.setValue(objD);
                    bmVar.V.setValue(objD);
                    if (z83Var != null) {
                        z83Var.n(ljVar);
                    }
                    wlVar.a();
                    f26Var.U = true;
                } else if (z83Var != null) {
                    z83Var.n(ljVar);
                }
                return mm7.a;
            case 3:
                Context context = (Context) this.V;
                fc4 fc4Var = (fc4) this.X;
                bu5 bu5Var = (bu5) this.Y;
                lz lzVar = (lz) this.W;
                kf2 kf2Var = (kf2) obj;
                kf2Var.getClass();
                uu5 uu5Var = uu5.b;
                context.getClass();
                kk0 kk0Var = uu5.b.a;
                synchronized (kk0Var.a) {
                    Object obj2 = qp1.a;
                    int iF = Build.VERSION.SDK_INT >= 34 ? w1.f(context) : 0;
                    LinkedHashMap linkedHashMap = vb4.a;
                    synchronized (linkedHashMap) {
                        try {
                            Integer numValueOf = Integer.valueOf(iF);
                            Object xb4Var2 = linkedHashMap.get(numValueOf);
                            if (xb4Var2 == null) {
                                xb4Var2 = new xb4();
                                linkedHashMap.put(numValueOf, xb4Var2);
                            }
                            xb4Var = (xb4) xb4Var2;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    kk0Var.e = xb4Var;
                    le4VarG = (ba3) kk0Var.b;
                    if (le4VarG == null) {
                        ml0 ml0Var = new ml0(context, null);
                        le4 le4Var = (le4) kk0Var.c;
                        c61 c61VarI = d89.i(d89.i(le4Var instanceof ba3 ? (ba3) le4Var : new ba3(le4Var), new tq1(8, new h84(7, ml0Var)), faa.c()), new o83(new tq1(9, new ni(23, kk0Var, ml0Var, context))), faa.c());
                        kk0Var.b = c61VarI;
                        c61VarI.a(new ca3(i3, c61VarI, new i36(28, kk0Var)), faa.c());
                        le4VarG = d89.g(c61VarI);
                    }
                }
                new sn5(13);
                c61 c61VarI2 = d89.i(le4VarG, new o83(new e83()), faa.c());
                Executor mainExecutor = context.getMainExecutor();
                mainExecutor.getClass();
                c61VarI2.a(new d00(c61VarI2, fc4Var, bu5Var, mainExecutor, lzVar, 0), mainExecutor);
                return new j4(kf2Var, c61VarI2);
            case 4:
                final pg1 pg1Var3 = (pg1) this.W;
                final j6 j6Var = (j6) this.Y;
                final qz6 qz6Var4 = (qz6) this.V;
                final qz6 qz6Var5 = (qz6) this.X;
                j94 j94Var3 = (j94) obj;
                j94Var3.getClass();
                final int i10 = 0;
                j94.g(j94Var3, null, new ij1(-347561530, true, new o93() { // from class: be0
                    @Override // defpackage.o93
                    public final Object h(Object obj3, Object obj4, Object obj5) {
                        int i11 = i10;
                        int i12 = 5;
                        int i13 = 6;
                        iu4 iu4Var2 = iu4.b;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        qz6 qz6Var6 = qz6Var5;
                        qz6 qz6Var7 = qz6Var4;
                        j6 j6Var2 = j6Var;
                        switch (i11) {
                            case 0:
                                ra3 ra3Var = (ra3) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var7.getValue()).booleanValue();
                                    g77 g77Var = k21.h1;
                                    long j = v90.a().Y;
                                    long j2 = ((y31) qz6Var6.getValue()).a.Y;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(j6Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new f6(j6Var2, 8);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var3, R.string.card_time_color, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    lu4 lu4VarA = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue2 = ((Boolean) qz6Var7.getValue()).booleanValue();
                                    g77 g77Var2 = k21.h1;
                                    long j3 = v90.a().Z;
                                    long j4 = ((y31) qz6Var6.getValue()).a.Z;
                                    boolean z2 = ((y31) qz6Var6.getValue()).a.a0;
                                    boolean zH2 = ra3Var2.h(j6Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH2 || objO4 == lo8Var) {
                                        objO4 = new yd0(j6Var2, 3);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH3 = ra3Var2.h(j6Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH3 || objO5 == lo8Var) {
                                        objO5 = new f6(j6Var2, i13);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    boolean zH4 = ra3Var2.h(j6Var2);
                                    Object objO6 = ra3Var2.O();
                                    if (zH4 || objO6 == lo8Var) {
                                        objO6 = new zd0(j6Var2, 4);
                                        ra3Var2.k0(objO6);
                                    }
                                    z83 z83Var2 = (z83) objO6;
                                    boolean zH5 = ra3Var2.h(j6Var2);
                                    Object objO7 = ra3Var2.O();
                                    if (zH5 || objO7 == lo8Var) {
                                        objO7 = new zd0(j6Var2, i12);
                                        ra3Var2.k0(objO7);
                                    }
                                    i1a.a(lu4VarA, zBooleanValue2, j3, j4, z2, pg1Var3, R.string.card_left_button_color, x83Var2, n93Var2, z83Var2, (z83) objO7, ra3Var2, 0);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj4;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    lu4 lu4VarA2 = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue3 = ((Boolean) qz6Var7.getValue()).booleanValue();
                                    g77 g77Var3 = k21.h1;
                                    long j5 = v90.a().b0;
                                    long j6 = ((y31) qz6Var6.getValue()).a.b0;
                                    boolean z3 = ((y31) qz6Var6.getValue()).a.c0;
                                    boolean zH6 = ra3Var3.h(j6Var2);
                                    Object objO8 = ra3Var3.O();
                                    if (zH6 || objO8 == lo8Var) {
                                        objO8 = new yd0(j6Var2, 4);
                                        ra3Var3.k0(objO8);
                                    }
                                    x83 x83Var3 = (x83) objO8;
                                    boolean zH7 = ra3Var3.h(j6Var2);
                                    Object objO9 = ra3Var3.O();
                                    int i14 = 7;
                                    if (zH7 || objO9 == lo8Var) {
                                        objO9 = new f6(j6Var2, i14);
                                        ra3Var3.k0(objO9);
                                    }
                                    n93 n93Var3 = (n93) objO9;
                                    boolean zH8 = ra3Var3.h(j6Var2);
                                    Object objO10 = ra3Var3.O();
                                    if (zH8 || objO10 == lo8Var) {
                                        objO10 = new zd0(j6Var2, i13);
                                        ra3Var3.k0(objO10);
                                    }
                                    z83 z83Var3 = (z83) objO10;
                                    boolean zH9 = ra3Var3.h(j6Var2);
                                    Object objO11 = ra3Var3.O();
                                    if (zH9 || objO11 == lo8Var) {
                                        objO11 = new zd0(j6Var2, i14);
                                        ra3Var3.k0(objO11);
                                    }
                                    i1a.a(lu4VarA2, zBooleanValue3, j5, j6, z3, pg1Var3, R.string.card_right_button_color, x83Var3, n93Var3, z83Var3, (z83) objO11, ra3Var3, 0);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                final int i11 = 1;
                j94.g(j94Var3, null, new ij1(-2005896259, true, new o93() { // from class: be0
                    @Override // defpackage.o93
                    public final Object h(Object obj3, Object obj4, Object obj5) {
                        int i12 = i11;
                        int i13 = 5;
                        int i14 = 6;
                        iu4 iu4Var2 = iu4.b;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        qz6 qz6Var6 = qz6Var5;
                        qz6 qz6Var7 = qz6Var4;
                        j6 j6Var2 = j6Var;
                        switch (i12) {
                            case 0:
                                ra3 ra3Var = (ra3) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var7.getValue()).booleanValue();
                                    g77 g77Var = k21.h1;
                                    long j = v90.a().Y;
                                    long j2 = ((y31) qz6Var6.getValue()).a.Y;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(j6Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new f6(j6Var2, 8);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var3, R.string.card_time_color, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    lu4 lu4VarA = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue2 = ((Boolean) qz6Var7.getValue()).booleanValue();
                                    g77 g77Var2 = k21.h1;
                                    long j3 = v90.a().Z;
                                    long j4 = ((y31) qz6Var6.getValue()).a.Z;
                                    boolean z2 = ((y31) qz6Var6.getValue()).a.a0;
                                    boolean zH2 = ra3Var2.h(j6Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH2 || objO4 == lo8Var) {
                                        objO4 = new yd0(j6Var2, 3);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH3 = ra3Var2.h(j6Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH3 || objO5 == lo8Var) {
                                        objO5 = new f6(j6Var2, i14);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    boolean zH4 = ra3Var2.h(j6Var2);
                                    Object objO6 = ra3Var2.O();
                                    if (zH4 || objO6 == lo8Var) {
                                        objO6 = new zd0(j6Var2, 4);
                                        ra3Var2.k0(objO6);
                                    }
                                    z83 z83Var2 = (z83) objO6;
                                    boolean zH5 = ra3Var2.h(j6Var2);
                                    Object objO7 = ra3Var2.O();
                                    if (zH5 || objO7 == lo8Var) {
                                        objO7 = new zd0(j6Var2, i13);
                                        ra3Var2.k0(objO7);
                                    }
                                    i1a.a(lu4VarA, zBooleanValue2, j3, j4, z2, pg1Var3, R.string.card_left_button_color, x83Var2, n93Var2, z83Var2, (z83) objO7, ra3Var2, 0);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj4;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    lu4 lu4VarA2 = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue3 = ((Boolean) qz6Var7.getValue()).booleanValue();
                                    g77 g77Var3 = k21.h1;
                                    long j5 = v90.a().b0;
                                    long j6 = ((y31) qz6Var6.getValue()).a.b0;
                                    boolean z3 = ((y31) qz6Var6.getValue()).a.c0;
                                    boolean zH6 = ra3Var3.h(j6Var2);
                                    Object objO8 = ra3Var3.O();
                                    if (zH6 || objO8 == lo8Var) {
                                        objO8 = new yd0(j6Var2, 4);
                                        ra3Var3.k0(objO8);
                                    }
                                    x83 x83Var3 = (x83) objO8;
                                    boolean zH7 = ra3Var3.h(j6Var2);
                                    Object objO9 = ra3Var3.O();
                                    int i15 = 7;
                                    if (zH7 || objO9 == lo8Var) {
                                        objO9 = new f6(j6Var2, i15);
                                        ra3Var3.k0(objO9);
                                    }
                                    n93 n93Var3 = (n93) objO9;
                                    boolean zH8 = ra3Var3.h(j6Var2);
                                    Object objO10 = ra3Var3.O();
                                    if (zH8 || objO10 == lo8Var) {
                                        objO10 = new zd0(j6Var2, i14);
                                        ra3Var3.k0(objO10);
                                    }
                                    z83 z83Var3 = (z83) objO10;
                                    boolean zH9 = ra3Var3.h(j6Var2);
                                    Object objO11 = ra3Var3.O();
                                    if (zH9 || objO11 == lo8Var) {
                                        objO11 = new zd0(j6Var2, i15);
                                        ra3Var3.k0(objO11);
                                    }
                                    i1a.a(lu4VarA2, zBooleanValue3, j5, j6, z3, pg1Var3, R.string.card_right_button_color, x83Var3, n93Var3, z83Var3, (z83) objO11, ra3Var3, 0);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                final int i12 = 2;
                j94.g(j94Var3, null, new ij1(157405950, true, new o93() { // from class: be0
                    @Override // defpackage.o93
                    public final Object h(Object obj3, Object obj4, Object obj5) {
                        int i13 = i12;
                        int i14 = 5;
                        int i15 = 6;
                        iu4 iu4Var2 = iu4.b;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        qz6 qz6Var6 = qz6Var5;
                        qz6 qz6Var7 = qz6Var4;
                        j6 j6Var2 = j6Var;
                        switch (i13) {
                            case 0:
                                ra3 ra3Var = (ra3) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var7.getValue()).booleanValue();
                                    g77 g77Var = k21.h1;
                                    long j = v90.a().Y;
                                    long j2 = ((y31) qz6Var6.getValue()).a.Y;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(j6Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new f6(j6Var2, 8);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var3, R.string.card_time_color, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    lu4 lu4VarA = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue2 = ((Boolean) qz6Var7.getValue()).booleanValue();
                                    g77 g77Var2 = k21.h1;
                                    long j3 = v90.a().Z;
                                    long j4 = ((y31) qz6Var6.getValue()).a.Z;
                                    boolean z2 = ((y31) qz6Var6.getValue()).a.a0;
                                    boolean zH2 = ra3Var2.h(j6Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH2 || objO4 == lo8Var) {
                                        objO4 = new yd0(j6Var2, 3);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH3 = ra3Var2.h(j6Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH3 || objO5 == lo8Var) {
                                        objO5 = new f6(j6Var2, i15);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    boolean zH4 = ra3Var2.h(j6Var2);
                                    Object objO6 = ra3Var2.O();
                                    if (zH4 || objO6 == lo8Var) {
                                        objO6 = new zd0(j6Var2, 4);
                                        ra3Var2.k0(objO6);
                                    }
                                    z83 z83Var2 = (z83) objO6;
                                    boolean zH5 = ra3Var2.h(j6Var2);
                                    Object objO7 = ra3Var2.O();
                                    if (zH5 || objO7 == lo8Var) {
                                        objO7 = new zd0(j6Var2, i14);
                                        ra3Var2.k0(objO7);
                                    }
                                    i1a.a(lu4VarA, zBooleanValue2, j3, j4, z2, pg1Var3, R.string.card_left_button_color, x83Var2, n93Var2, z83Var2, (z83) objO7, ra3Var2, 0);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj4;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    lu4 lu4VarA2 = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue3 = ((Boolean) qz6Var7.getValue()).booleanValue();
                                    g77 g77Var3 = k21.h1;
                                    long j5 = v90.a().b0;
                                    long j6 = ((y31) qz6Var6.getValue()).a.b0;
                                    boolean z3 = ((y31) qz6Var6.getValue()).a.c0;
                                    boolean zH6 = ra3Var3.h(j6Var2);
                                    Object objO8 = ra3Var3.O();
                                    if (zH6 || objO8 == lo8Var) {
                                        objO8 = new yd0(j6Var2, 4);
                                        ra3Var3.k0(objO8);
                                    }
                                    x83 x83Var3 = (x83) objO8;
                                    boolean zH7 = ra3Var3.h(j6Var2);
                                    Object objO9 = ra3Var3.O();
                                    int i16 = 7;
                                    if (zH7 || objO9 == lo8Var) {
                                        objO9 = new f6(j6Var2, i16);
                                        ra3Var3.k0(objO9);
                                    }
                                    n93 n93Var3 = (n93) objO9;
                                    boolean zH8 = ra3Var3.h(j6Var2);
                                    Object objO10 = ra3Var3.O();
                                    if (zH8 || objO10 == lo8Var) {
                                        objO10 = new zd0(j6Var2, i15);
                                        ra3Var3.k0(objO10);
                                    }
                                    z83 z83Var3 = (z83) objO10;
                                    boolean zH9 = ra3Var3.h(j6Var2);
                                    Object objO11 = ra3Var3.O();
                                    if (zH9 || objO11 == lo8Var) {
                                        objO11 = new zd0(j6Var2, i16);
                                        ra3Var3.k0(objO11);
                                    }
                                    i1a.a(lu4VarA2, zBooleanValue3, j5, j6, z3, pg1Var3, R.string.card_right_button_color, x83Var3, n93Var3, z83Var3, (z83) objO11, ra3Var3, 0);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                j94.g(j94Var3, null, new ij1(-1974259137, true, new ae0(j6Var, qz6Var5, i4)), 3);
                j94.g(j94Var3, null, new ij1(189043072, true, new ae0(j6Var, qz6Var5, i2)), 3);
                return mm7.a;
            case 5:
                final qz6 qz6Var6 = (qz6) this.V;
                final qz6 qz6Var7 = (qz6) this.X;
                final pg1 pg1Var4 = (pg1) this.W;
                final n6 n6Var = (n6) this.Y;
                j94 j94Var4 = (j94) obj;
                j94Var4.getClass();
                final int i13 = 0;
                j94.g(j94Var4, null, new ij1(1917714216, true, new o93() { // from class: s11
                    @Override // defpackage.o93
                    public final Object h(Object obj3, Object obj4, Object obj5) {
                        int i14 = i13;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        n6 n6Var2 = n6Var;
                        qz6 qz6Var8 = qz6Var7;
                        qz6 qz6Var9 = qz6Var6;
                        switch (i14) {
                            case 0:
                                ra3 ra3Var = (ra3) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var9.getValue()).booleanValue();
                                    g77 g77Var = k21.h1;
                                    long j = v90.a().U;
                                    long j2 = ((y31) qz6Var8.getValue()).a.U;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(n6Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new k6(n6Var2, 3);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var4, R.string.card_left_color, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            default:
                                ra3 ra3Var2 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    boolean zBooleanValue2 = ((Boolean) qz6Var9.getValue()).booleanValue();
                                    g77 g77Var2 = k21.h1;
                                    long j3 = v90.a().V;
                                    long j4 = ((y31) qz6Var8.getValue()).a.V;
                                    Object objO4 = ra3Var2.O();
                                    if (objO4 == lo8Var) {
                                        objO4 = new gg1(2);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH2 = ra3Var2.h(n6Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH2 || objO5 == lo8Var) {
                                        objO5 = new k6(n6Var2, 4);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    Object objO6 = ra3Var2.O();
                                    if (objO6 == lo8Var) {
                                        objO6 = new ib4(5);
                                        ra3Var2.k0(objO6);
                                    }
                                    g1a.b(zBooleanValue2, j3, j4, pg1Var4, R.string.card_right_color, x83Var2, n93Var2, (z83) objO6, ra3Var2, 817913862);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                final int i14 = 1;
                j94.g(j94Var4, null, new ij1(-1138286511, true, new o93() { // from class: s11
                    @Override // defpackage.o93
                    public final Object h(Object obj3, Object obj4, Object obj5) {
                        int i15 = i14;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        n6 n6Var2 = n6Var;
                        qz6 qz6Var8 = qz6Var7;
                        qz6 qz6Var9 = qz6Var6;
                        switch (i15) {
                            case 0:
                                ra3 ra3Var = (ra3) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var9.getValue()).booleanValue();
                                    g77 g77Var = k21.h1;
                                    long j = v90.a().U;
                                    long j2 = ((y31) qz6Var8.getValue()).a.U;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(n6Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new k6(n6Var2, 3);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var4, R.string.card_left_color, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            default:
                                ra3 ra3Var2 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    boolean zBooleanValue2 = ((Boolean) qz6Var9.getValue()).booleanValue();
                                    g77 g77Var2 = k21.h1;
                                    long j3 = v90.a().V;
                                    long j4 = ((y31) qz6Var8.getValue()).a.V;
                                    Object objO4 = ra3Var2.O();
                                    if (objO4 == lo8Var) {
                                        objO4 = new gg1(2);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH2 = ra3Var2.h(n6Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH2 || objO5 == lo8Var) {
                                        objO5 = new k6(n6Var2, 4);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    Object objO6 = ra3Var2.O();
                                    if (objO6 == lo8Var) {
                                        objO6 = new ib4(5);
                                        ra3Var2.k0(objO6);
                                    }
                                    g1a.b(zBooleanValue2, j3, j4, pg1Var4, R.string.card_right_color, x83Var2, n93Var2, (z83) objO6, ra3Var2, 817913862);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                j94.g(j94Var4, null, new ij1(-2106247440, true, new t11(qz6Var7, n6Var)), 3);
                return mm7.a;
            case 6:
                final qz6 qz6Var8 = (qz6) this.V;
                final k21 k21Var2 = (k21) this.X;
                final pg1 pg1Var5 = (pg1) this.W;
                final q6 q6Var = (q6) this.Y;
                j94 j94Var5 = (j94) obj;
                j94Var5.getClass();
                final int i15 = 0;
                j94.g(j94Var5, null, new ij1(-880304540, true, new o93() { // from class: q21
                    @Override // defpackage.o93
                    public final Object h(Object obj3, Object obj4, Object obj5) {
                        int i16 = i15;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        q6 q6Var2 = q6Var;
                        k21 k21Var3 = k21Var2;
                        qz6 qz6Var9 = qz6Var8;
                        switch (i16) {
                            case 0:
                                ra3 ra3Var = (ra3) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var9.getValue()).booleanValue();
                                    g77 g77Var = k21.h1;
                                    long j = v90.a().U;
                                    long j2 = k21Var3.U;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(q6Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new o6(q6Var2, 4);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var5, R.string.net_speed_download, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            default:
                                ra3 ra3Var2 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    boolean zBooleanValue2 = ((Boolean) qz6Var9.getValue()).booleanValue();
                                    g77 g77Var2 = k21.h1;
                                    long j3 = v90.a().V;
                                    long j4 = k21Var3.V;
                                    Object objO4 = ra3Var2.O();
                                    if (objO4 == lo8Var) {
                                        objO4 = new gg1(2);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH2 = ra3Var2.h(q6Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH2 || objO5 == lo8Var) {
                                        objO5 = new o6(q6Var2, 3);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    Object objO6 = ra3Var2.O();
                                    if (objO6 == lo8Var) {
                                        objO6 = new ib4(5);
                                        ra3Var2.k0(objO6);
                                    }
                                    g1a.b(zBooleanValue2, j3, j4, pg1Var5, R.string.net_speed_upload, x83Var2, n93Var2, (z83) objO6, ra3Var2, 817913862);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                final int i16 = 1;
                j94.g(j94Var5, null, new ij1(358662029, true, new o93() { // from class: q21
                    @Override // defpackage.o93
                    public final Object h(Object obj3, Object obj4, Object obj5) {
                        int i17 = i16;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        q6 q6Var2 = q6Var;
                        k21 k21Var3 = k21Var2;
                        qz6 qz6Var9 = qz6Var8;
                        switch (i17) {
                            case 0:
                                ra3 ra3Var = (ra3) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var9.getValue()).booleanValue();
                                    g77 g77Var = k21.h1;
                                    long j = v90.a().U;
                                    long j2 = k21Var3.U;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(q6Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new o6(q6Var2, 4);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var5, R.string.net_speed_download, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            default:
                                ra3 ra3Var2 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    boolean zBooleanValue2 = ((Boolean) qz6Var9.getValue()).booleanValue();
                                    g77 g77Var2 = k21.h1;
                                    long j3 = v90.a().V;
                                    long j4 = k21Var3.V;
                                    Object objO4 = ra3Var2.O();
                                    if (objO4 == lo8Var) {
                                        objO4 = new gg1(2);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH2 = ra3Var2.h(q6Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH2 || objO5 == lo8Var) {
                                        objO5 = new o6(q6Var2, 3);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    Object objO6 = ra3Var2.O();
                                    if (objO6 == lo8Var) {
                                        objO6 = new ib4(5);
                                        ra3Var2.k0(objO6);
                                    }
                                    g1a.b(zBooleanValue2, j3, j4, pg1Var5, R.string.net_speed_upload, x83Var2, n93Var2, (z83) objO6, ra3Var2, 817913862);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                j94.g(j94Var5, null, new ij1(-609298900, true, new d71(12, k21Var2, q6Var)), 3);
                return mm7.a;
            case 7:
                final pg1 pg1Var6 = (pg1) this.W;
                final b8 b8Var = (b8) this.Y;
                final qz6 qz6Var9 = (qz6) this.V;
                final qz6 qz6Var10 = (qz6) this.X;
                j94 j94Var6 = (j94) obj;
                j94Var6.getClass();
                final int i17 = 0;
                j94.g(j94Var6, null, new ij1(770070243, true, new o93() { // from class: v31
                    @Override // defpackage.o93
                    public final Object h(Object obj3, Object obj4, Object obj5) {
                        int i18 = i17;
                        int i19 = 2;
                        int i20 = 5;
                        iu4 iu4Var2 = iu4.b;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        qz6 qz6Var11 = qz6Var10;
                        qz6 qz6Var12 = qz6Var9;
                        b8 b8Var2 = b8Var;
                        boolean z2 = false;
                        switch (i18) {
                            case 0:
                                ra3 ra3Var = (ra3) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var12.getValue()).booleanValue();
                                    g77 g77Var = k21.h1;
                                    long j = v90.a().Y;
                                    long j2 = ((y31) qz6Var11.getValue()).a.Y;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(b8Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new a8(b8Var2, 3);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var6, R.string.card_time_color, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    lu4 lu4VarA = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue2 = ((Boolean) qz6Var12.getValue()).booleanValue();
                                    g77 g77Var2 = k21.h1;
                                    long j3 = v90.a().Z;
                                    long j4 = ((y31) qz6Var11.getValue()).a.Z;
                                    boolean z3 = ((y31) qz6Var11.getValue()).a.a0;
                                    boolean zH2 = ra3Var2.h(b8Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH2 || objO4 == lo8Var) {
                                        objO4 = new t31(b8Var2, 0);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH3 = ra3Var2.h(b8Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH3 || objO5 == lo8Var) {
                                        objO5 = new a8(b8Var2, 4);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    boolean zH4 = ra3Var2.h(b8Var2);
                                    Object objO6 = ra3Var2.O();
                                    if (zH4 || objO6 == lo8Var) {
                                        objO6 = new u31(b8Var2, z2 ? 1 : 0);
                                        ra3Var2.k0(objO6);
                                    }
                                    z83 z83Var2 = (z83) objO6;
                                    boolean zH5 = ra3Var2.h(b8Var2);
                                    Object objO7 = ra3Var2.O();
                                    if (zH5 || objO7 == lo8Var) {
                                        objO7 = new u31(b8Var2, 1);
                                        ra3Var2.k0(objO7);
                                    }
                                    i1a.a(lu4VarA, zBooleanValue2, j3, j4, z3, pg1Var6, R.string.card_left_button_color, x83Var2, n93Var2, z83Var2, (z83) objO7, ra3Var2, 0);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj4;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    lu4 lu4VarA2 = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue3 = ((Boolean) qz6Var12.getValue()).booleanValue();
                                    g77 g77Var3 = k21.h1;
                                    long j5 = v90.a().b0;
                                    long j6 = ((y31) qz6Var11.getValue()).a.b0;
                                    boolean z4 = ((y31) qz6Var11.getValue()).a.c0;
                                    boolean zH6 = ra3Var3.h(b8Var2);
                                    Object objO8 = ra3Var3.O();
                                    if (zH6 || objO8 == lo8Var) {
                                        objO8 = new t31(b8Var2, 1);
                                        ra3Var3.k0(objO8);
                                    }
                                    x83 x83Var3 = (x83) objO8;
                                    boolean zH7 = ra3Var3.h(b8Var2);
                                    Object objO9 = ra3Var3.O();
                                    if (zH7 || objO9 == lo8Var) {
                                        objO9 = new a8(b8Var2, i20);
                                        ra3Var3.k0(objO9);
                                    }
                                    n93 n93Var3 = (n93) objO9;
                                    boolean zH8 = ra3Var3.h(b8Var2);
                                    Object objO10 = ra3Var3.O();
                                    if (zH8 || objO10 == lo8Var) {
                                        objO10 = new u31(b8Var2, i19);
                                        ra3Var3.k0(objO10);
                                    }
                                    z83 z83Var3 = (z83) objO10;
                                    boolean zH9 = ra3Var3.h(b8Var2);
                                    Object objO11 = ra3Var3.O();
                                    if (zH9 || objO11 == lo8Var) {
                                        objO11 = new u31(b8Var2, 3);
                                        ra3Var3.k0(objO11);
                                    }
                                    i1a.a(lu4VarA2, zBooleanValue3, j5, j6, z4, pg1Var6, R.string.card_right_button_color, x83Var3, n93Var3, z83Var3, (z83) objO11, ra3Var3, 0);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                final int i18 = 1;
                j94.g(j94Var6, null, new ij1(-1966002804, true, new o93() { // from class: v31
                    @Override // defpackage.o93
                    public final Object h(Object obj3, Object obj4, Object obj5) {
                        int i19 = i18;
                        int i110 = 2;
                        int i20 = 5;
                        iu4 iu4Var2 = iu4.b;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        qz6 qz6Var11 = qz6Var10;
                        qz6 qz6Var12 = qz6Var9;
                        b8 b8Var2 = b8Var;
                        boolean z2 = false;
                        switch (i19) {
                            case 0:
                                ra3 ra3Var = (ra3) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var12.getValue()).booleanValue();
                                    g77 g77Var = k21.h1;
                                    long j = v90.a().Y;
                                    long j2 = ((y31) qz6Var11.getValue()).a.Y;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(b8Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new a8(b8Var2, 3);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var6, R.string.card_time_color, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    lu4 lu4VarA = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue2 = ((Boolean) qz6Var12.getValue()).booleanValue();
                                    g77 g77Var2 = k21.h1;
                                    long j3 = v90.a().Z;
                                    long j4 = ((y31) qz6Var11.getValue()).a.Z;
                                    boolean z3 = ((y31) qz6Var11.getValue()).a.a0;
                                    boolean zH2 = ra3Var2.h(b8Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH2 || objO4 == lo8Var) {
                                        objO4 = new t31(b8Var2, 0);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH3 = ra3Var2.h(b8Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH3 || objO5 == lo8Var) {
                                        objO5 = new a8(b8Var2, 4);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    boolean zH4 = ra3Var2.h(b8Var2);
                                    Object objO6 = ra3Var2.O();
                                    if (zH4 || objO6 == lo8Var) {
                                        objO6 = new u31(b8Var2, z2 ? 1 : 0);
                                        ra3Var2.k0(objO6);
                                    }
                                    z83 z83Var2 = (z83) objO6;
                                    boolean zH5 = ra3Var2.h(b8Var2);
                                    Object objO7 = ra3Var2.O();
                                    if (zH5 || objO7 == lo8Var) {
                                        objO7 = new u31(b8Var2, 1);
                                        ra3Var2.k0(objO7);
                                    }
                                    i1a.a(lu4VarA, zBooleanValue2, j3, j4, z3, pg1Var6, R.string.card_left_button_color, x83Var2, n93Var2, z83Var2, (z83) objO7, ra3Var2, 0);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj4;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    lu4 lu4VarA2 = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue3 = ((Boolean) qz6Var12.getValue()).booleanValue();
                                    g77 g77Var3 = k21.h1;
                                    long j5 = v90.a().b0;
                                    long j6 = ((y31) qz6Var11.getValue()).a.b0;
                                    boolean z4 = ((y31) qz6Var11.getValue()).a.c0;
                                    boolean zH6 = ra3Var3.h(b8Var2);
                                    Object objO8 = ra3Var3.O();
                                    if (zH6 || objO8 == lo8Var) {
                                        objO8 = new t31(b8Var2, 1);
                                        ra3Var3.k0(objO8);
                                    }
                                    x83 x83Var3 = (x83) objO8;
                                    boolean zH7 = ra3Var3.h(b8Var2);
                                    Object objO9 = ra3Var3.O();
                                    if (zH7 || objO9 == lo8Var) {
                                        objO9 = new a8(b8Var2, i20);
                                        ra3Var3.k0(objO9);
                                    }
                                    n93 n93Var3 = (n93) objO9;
                                    boolean zH8 = ra3Var3.h(b8Var2);
                                    Object objO10 = ra3Var3.O();
                                    if (zH8 || objO10 == lo8Var) {
                                        objO10 = new u31(b8Var2, i110);
                                        ra3Var3.k0(objO10);
                                    }
                                    z83 z83Var3 = (z83) objO10;
                                    boolean zH9 = ra3Var3.h(b8Var2);
                                    Object objO11 = ra3Var3.O();
                                    if (zH9 || objO11 == lo8Var) {
                                        objO11 = new u31(b8Var2, 3);
                                        ra3Var3.k0(objO11);
                                    }
                                    i1a.a(lu4VarA2, zBooleanValue3, j5, j6, z4, pg1Var6, R.string.card_right_button_color, x83Var3, n93Var3, z83Var3, (z83) objO11, ra3Var3, 0);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                final int i19 = 2;
                j94.g(j94Var6, null, new ij1(-1014170965, true, new o93() { // from class: v31
                    @Override // defpackage.o93
                    public final Object h(Object obj3, Object obj4, Object obj5) {
                        int i110 = i19;
                        int i111 = 2;
                        int i20 = 5;
                        iu4 iu4Var2 = iu4.b;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        qz6 qz6Var11 = qz6Var10;
                        qz6 qz6Var12 = qz6Var9;
                        b8 b8Var2 = b8Var;
                        boolean z2 = false;
                        switch (i110) {
                            case 0:
                                ra3 ra3Var = (ra3) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    boolean zBooleanValue = ((Boolean) qz6Var12.getValue()).booleanValue();
                                    g77 g77Var = k21.h1;
                                    long j = v90.a().Y;
                                    long j2 = ((y31) qz6Var11.getValue()).a.Y;
                                    Object objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = new gg1(2);
                                        ra3Var.k0(objO);
                                    }
                                    x83 x83Var = (x83) objO;
                                    boolean zH = ra3Var.h(b8Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH || objO2 == lo8Var) {
                                        objO2 = new a8(b8Var2, 3);
                                        ra3Var.k0(objO2);
                                    }
                                    n93 n93Var = (n93) objO2;
                                    Object objO3 = ra3Var.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new ib4(5);
                                        ra3Var.k0(objO3);
                                    }
                                    g1a.b(zBooleanValue, j, j2, pg1Var6, R.string.card_time_color, x83Var, n93Var, (z83) objO3, ra3Var, 817913862);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    lu4 lu4VarA = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue2 = ((Boolean) qz6Var12.getValue()).booleanValue();
                                    g77 g77Var2 = k21.h1;
                                    long j3 = v90.a().Z;
                                    long j4 = ((y31) qz6Var11.getValue()).a.Z;
                                    boolean z3 = ((y31) qz6Var11.getValue()).a.a0;
                                    boolean zH2 = ra3Var2.h(b8Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH2 || objO4 == lo8Var) {
                                        objO4 = new t31(b8Var2, 0);
                                        ra3Var2.k0(objO4);
                                    }
                                    x83 x83Var2 = (x83) objO4;
                                    boolean zH3 = ra3Var2.h(b8Var2);
                                    Object objO5 = ra3Var2.O();
                                    if (zH3 || objO5 == lo8Var) {
                                        objO5 = new a8(b8Var2, 4);
                                        ra3Var2.k0(objO5);
                                    }
                                    n93 n93Var2 = (n93) objO5;
                                    boolean zH4 = ra3Var2.h(b8Var2);
                                    Object objO6 = ra3Var2.O();
                                    if (zH4 || objO6 == lo8Var) {
                                        objO6 = new u31(b8Var2, z2 ? 1 : 0);
                                        ra3Var2.k0(objO6);
                                    }
                                    z83 z83Var2 = (z83) objO6;
                                    boolean zH5 = ra3Var2.h(b8Var2);
                                    Object objO7 = ra3Var2.O();
                                    if (zH5 || objO7 == lo8Var) {
                                        objO7 = new u31(b8Var2, 1);
                                        ra3Var2.k0(objO7);
                                    }
                                    i1a.a(lu4VarA, zBooleanValue2, j3, j4, z3, pg1Var6, R.string.card_left_button_color, x83Var2, n93Var2, z83Var2, (z83) objO7, ra3Var2, 0);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj4;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    lu4 lu4VarA2 = rv4.a(iu4Var2, null, 3);
                                    boolean zBooleanValue3 = ((Boolean) qz6Var12.getValue()).booleanValue();
                                    g77 g77Var3 = k21.h1;
                                    long j5 = v90.a().b0;
                                    long j6 = ((y31) qz6Var11.getValue()).a.b0;
                                    boolean z4 = ((y31) qz6Var11.getValue()).a.c0;
                                    boolean zH6 = ra3Var3.h(b8Var2);
                                    Object objO8 = ra3Var3.O();
                                    if (zH6 || objO8 == lo8Var) {
                                        objO8 = new t31(b8Var2, 1);
                                        ra3Var3.k0(objO8);
                                    }
                                    x83 x83Var3 = (x83) objO8;
                                    boolean zH7 = ra3Var3.h(b8Var2);
                                    Object objO9 = ra3Var3.O();
                                    if (zH7 || objO9 == lo8Var) {
                                        objO9 = new a8(b8Var2, i20);
                                        ra3Var3.k0(objO9);
                                    }
                                    n93 n93Var3 = (n93) objO9;
                                    boolean zH8 = ra3Var3.h(b8Var2);
                                    Object objO10 = ra3Var3.O();
                                    if (zH8 || objO10 == lo8Var) {
                                        objO10 = new u31(b8Var2, i111);
                                        ra3Var3.k0(objO10);
                                    }
                                    z83 z83Var3 = (z83) objO10;
                                    boolean zH9 = ra3Var3.h(b8Var2);
                                    Object objO11 = ra3Var3.O();
                                    if (zH9 || objO11 == lo8Var) {
                                        objO11 = new u31(b8Var2, 3);
                                        ra3Var3.k0(objO11);
                                    }
                                    i1a.a(lu4VarA2, zBooleanValue3, j5, j6, z4, pg1Var6, R.string.card_right_button_color, x83Var3, n93Var3, z83Var3, (z83) objO11, ra3Var3, 0);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                j94.g(j94Var6, null, new ij1(-62339126, true, new w31(b8Var, qz6Var10, i3)), 3);
                j94.g(j94Var6, null, new ij1(889492713, true, new w31(b8Var, qz6Var10, i4)), 3);
                return mm7.a;
            case 8:
                hb4 hb4Var = (hb4) this.V;
                fc7 fc7Var = (fc7) this.X;
                ac7 ac7Var = (ac7) this.Y;
                qt3 qt3Var = (qt3) this.W;
                if (hb4Var.b()) {
                    ds1 ds1Var = hb4Var.d;
                    bq1 bq1Var = hb4Var.v;
                    bq1 bq1Var2 = hb4Var.w;
                    j26 j26Var = new j26();
                    u45 u45Var = new u45(i, ds1Var, bq1Var, j26Var);
                    nm5 nm5Var = fc7Var.a;
                    nm5Var.b(ac7Var, qt3Var, u45Var, bq1Var2);
                    jc7 jc7Var = new jc7(fc7Var, nm5Var);
                    fc7Var.b.set(jc7Var);
                    j26Var.U = jc7Var;
                    hb4Var.e = jc7Var;
                }
                return new lg(1);
            case 9:
                x83 x83Var = (x83) this.V;
                fy6 fy6Var = (fy6) this.X;
                x83 x83Var2 = (x83) this.Y;
                n93 n93Var = (n93) this.W;
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                rs1 rs1Var = (rs1) x83Var.c();
                if (((Number) x83Var2.c()).floatValue() <= 0.0f || !pt0.e(rs1Var) || (fy6Var.c.isEmpty() && (((Boolean) fy6Var.w.getValue()).booleanValue() || ((Number) fy6Var.n.e()).floatValue() <= 0.0f))) {
                    w64Var.a();
                } else {
                    x16 x16VarA = pt0.a(rs1Var);
                    float fFloatValue = ((Number) n93Var.k(w64Var, rs1Var)).floatValue() + 2.0f;
                    float fFloor = (float) Math.floor(x16VarA.a - fFloatValue);
                    float fFloor2 = (float) Math.floor(x16VarA.b - fFloatValue);
                    float fCeil = (float) Math.ceil(x16VarA.c + fFloatValue);
                    float fCeil2 = (float) Math.ceil(x16VarA.d + fFloatValue);
                    ic1 ic1Var = w64Var.U.V;
                    long jY = ic1Var.y();
                    ic1Var.q().m();
                    try {
                        ((i36) ic1Var.V).F(fFloor, fFloor2, fCeil, fCeil2, 1);
                        w64Var.a();
                    } finally {
                        uq1.r(ic1Var, jY);
                    }
                }
                return mm7.a;
            case 10:
                i26 i26Var = (i26) this.X;
                oy4 oy4Var = (oy4) this.Y;
                qz6 qz6Var11 = (qz6) this.V;
                fi5 fi5Var = (fi5) this.W;
                long jLongValue = ((Long) obj).longValue();
                long j = i26Var.U;
                if (j != 0) {
                    String str = jt2.a;
                    fi5Var.k((((Number) oy4Var.getValue()).floatValue() * ((jLongValue - j) / 1.0E9f) * ((((Number) qz6Var11.getValue()).floatValue() * 0.4f) + 0.6f)) + fi5Var.i());
                }
                i26Var.U = jLongValue;
                return mm7.a;
            case 11:
                x83 x83Var3 = (x83) this.V;
                uk3 uk3Var = (uk3) this.X;
                oy4 oy4Var2 = (oy4) this.Y;
                fi5 fi5Var2 = (fi5) this.W;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                float fFloatValue2 = ((Number) x83Var3.c()).floatValue();
                float fB = xu9.b(fFloatValue2, 0.0f, 1.0f);
                v66Var.c(fB);
                v66Var.j(2);
                v66Var.t(v66Var.n0.b() * rk3.s * fB * fB);
                v66Var.u(t86.b(rk3.p));
                v66Var.i(false);
                float f = (fFloatValue2 * 0.39999998f) + 0.6f;
                v66Var.r(f);
                v66Var.s(f);
                long jH = p95.h(((p95) uk3Var.f.getValue()).a, ((p95) uk3Var.g.e()).a);
                v66Var.F(Float.intBitsToFloat((int) (jH >> 32)));
                v66Var.I(Float.intBitsToFloat((int) (jH & 4294967295L)) + (v66Var.n0.b() * rk3.h * (1.0f - fB) * (((Boolean) oy4Var2.getValue()).booleanValue() ? 1.0f : -1.0f)));
                v66Var.D(hz4.b(fi5Var2.i(), ((Boolean) oy4Var2.getValue()).booleanValue() ? 1.0f : 0.0f));
                return mm7.a;
            case 12:
                er3 er3Var = (er3) this.V;
                z83 z83Var2 = (z83) this.X;
                er3 er3Var2 = (er3) this.Y;
                z83 z83Var3 = (z83) this.W;
                gr3 gr3Var = (gr3) obj;
                gr3Var.getClass();
                if (gr3Var != gr3.W && er3Var == er3.U) {
                    z83Var2.n(er3Var2);
                }
                z83Var3.n(gr3Var);
                return mm7.a;
            case 13:
                oy4 oy4Var3 = (oy4) this.V;
                lv3 lv3Var = (lv3) this.X;
                g26 g26Var = (g26) this.Y;
                gr1 gr1Var = (gr1) this.W;
                long jLongValue2 = ((Long) obj).longValue();
                qz6 qz6Var12 = (qz6) oy4Var3.getValue();
                long jLongValue3 = qz6Var12 != null ? ((Number) qz6Var12.getValue()).longValue() : jLongValue2;
                long j2 = lv3Var.c;
                ty4 ty4Var = lv3Var.a;
                if (j2 == Long.MIN_VALUE || g26Var.U != p7a.i(gr1Var.g())) {
                    lv3Var.c = jLongValue2;
                    Object[] objArr = ty4Var.U;
                    int i20 = ty4Var.W;
                    for (int i21 = 0; i21 < i20; i21++) {
                        ((jv3) objArr[i21]).Z = true;
                    }
                    g26Var.U = p7a.i(gr1Var.g());
                }
                float f2 = g26Var.U;
                if (f2 == 0.0f) {
                    Object[] objArr2 = ty4Var.U;
                    int i22 = ty4Var.W;
                    while (i3 < i22) {
                        jv3 jv3Var = (jv3) objArr2[i3];
                        jv3Var.W.setValue(jv3Var.X.c);
                        jv3Var.Z = true;
                        i3++;
                    }
                } else {
                    long j3 = (long) ((jLongValue3 - lv3Var.c) / f2);
                    Object[] objArr3 = ty4Var.U;
                    int i23 = ty4Var.W;
                    boolean z2 = true;
                    for (int i24 = 0; i24 < i23; i24++) {
                        jv3 jv3Var2 = (jv3) objArr3[i24];
                        if (!jv3Var2.Y) {
                            jv3Var2.b0.b.setValue(Boolean.FALSE);
                            if (jv3Var2.Z) {
                                jv3Var2.Z = false;
                                jv3Var2.a0 = j3;
                            }
                            long j4 = j3 - jv3Var2.a0;
                            jv3Var2.W.setValue(jv3Var2.X.b(j4));
                            jv3Var2.Y = jv3Var2.X.g(j4);
                        }
                        if (!jv3Var2.Y) {
                            z2 = false;
                        }
                    }
                    lv3Var.d.setValue(Boolean.valueOf(!z2));
                }
                return mm7.a;
            case 14:
                w84 w84Var = (w84) this.V;
                w84Var.c = new j30((j84) this.X, (m37) this.Y, (os5) this.W);
                return new j4(11, w84Var);
            case 15:
                g26 g26Var2 = (g26) this.V;
                mv4 mv4Var = (mv4) this.X;
                vf6 vf6Var = (vf6) this.Y;
                i4 i4Var = (i4) this.W;
                wl wlVar2 = (wl) obj;
                mm7 mm7Var = mm7.a;
                float fFloatValue3 = ((Number) wlVar2.e.getValue()).floatValue() - g26Var2.U;
                if (nz8.a(fFloatValue3)) {
                    if (((Boolean) i4Var.n(Float.valueOf(g26Var2.U))).booleanValue()) {
                        wlVar2.a();
                    }
                } else if (nz8.a(fFloatValue3 - mv4Var.e(vf6Var, fFloatValue3))) {
                    g26Var2.U += fFloatValue3;
                    if (((Boolean) i4Var.n(Float.valueOf(g26Var2.U))).booleanValue()) {
                        wlVar2.a();
                    }
                } else {
                    wlVar2.a();
                }
                return mm7Var;
            case 16:
                f26 f26Var2 = (f26) this.V;
                b05 b05Var = (b05) this.X;
                j05 j05Var = (j05) this.Y;
                Bundle bundle = (Bundle) this.W;
                uz4 uz4Var = (uz4) obj;
                uz4Var.getClass();
                f26Var2.U = true;
                b05Var.a(j05Var, bundle, uz4Var, kr2.U);
                return mm7.a;
            case 17:
                z83 z83Var4 = (z83) this.V;
                Context context2 = (Context) this.X;
                oy4 oy4Var4 = (oy4) this.Y;
                oy4 oy4Var5 = (oy4) this.W;
                ((Boolean) obj).booleanValue();
                Boolean bool = (Boolean) z83Var4.n(context2);
                bool.booleanValue();
                oy4Var4.setValue(bool);
                oy4Var5.setValue(Boolean.TRUE);
                return mm7.a;
            case 18:
                String str2 = (String) this.V;
                z83 z83Var5 = (z83) this.X;
                cl4 cl4Var = (cl4) this.Y;
                oy4 oy4Var6 = (oy4) this.W;
                Context context3 = (Context) obj;
                context3.getClass();
                Activity activity = context3 instanceof Activity ? (Activity) context3 : null;
                if (str2 == null || !(!((Boolean) oy4Var6.getValue()).booleanValue() || activity == null || activity.shouldShowRequestPermissionRationale(str2))) {
                    z83Var5.n(context3);
                } else {
                    cl4Var.d(str2, null);
                }
                return mm7.a;
            case 19:
                List list = (List) this.X;
                qz6 qz6Var13 = (qz6) this.V;
                m85 m85Var = (m85) this.Y;
                Context context4 = (Context) this.W;
                j94 j94Var7 = (j94) obj;
                j94Var7.getClass();
                j94.g(j94Var7, null, new ij1(-822059510, true, new e01(list, qz6Var13, m85Var, context4, 8)), 3);
                return mm7.a;
            case 20:
                a75 a75Var = (a75) this.V;
                Context context5 = (Context) this.X;
                oy4 oy4Var7 = (oy4) this.Y;
                x83 x83Var4 = (x83) this.W;
                ((g44) obj).getClass();
                a75Var.a(context5, (String) oy4Var7.getValue());
                x83Var4.c();
                return mm7.a;
            case 21:
                h26 h26Var = (h26) this.V;
                s90 s90Var = (s90) this.X;
                uw uwVar = (uw) this.Y;
                xq1 xq1Var = (xq1) this.W;
                try {
                    h26Var.U = s90Var.read((ByteBuffer) obj);
                    return mm7.a;
                } catch (Throwable th2) {
                    Object obj3 = th2;
                    try {
                        g66Var = u6a.e(xq1Var).U();
                        break;
                    } catch (Throwable th3) {
                        g66Var = new g66(th3);
                    }
                    if (!(g66Var instanceof g66)) {
                        obj3 = g66Var;
                    }
                    Throwable th4 = (Throwable) obj3;
                    if (th4 instanceof SocketTimeoutException) {
                        throw mp3.a(uwVar, (IOException) th4);
                    }
                    throw th4;
                }
            case 22:
                cp5 cp5Var = (cp5) this.V;
                oy4 oy4Var8 = (oy4) this.X;
                oy4 oy4Var9 = (oy4) this.Y;
                oy4 oy4Var10 = (oy4) this.W;
                if (!((Boolean) obj).booleanValue() && ((Boolean) oy4Var8.getValue()).booleanValue()) {
                    oy4Var8.setValue(Boolean.FALSE);
                    long jLongValue4 = ((Number) oy4Var9.getValue()).longValue();
                    oy4Var10.setValue(Long.valueOf(jLongValue4));
                    cp5Var.c.n(Long.valueOf(jLongValue4));
                }
                return mm7.a;
            case 23:
                z83 z83Var6 = (z83) this.V;
                dt7 dt7Var = (dt7) this.X;
                oy4 oy4Var11 = (oy4) this.Y;
                oy4 oy4Var12 = (oy4) this.W;
                fh7 fh7Var = (fh7) obj;
                fh7Var.getClass();
                int iOrdinal = fh7Var.ordinal();
                if (iOrdinal == 0) {
                    oy4Var11.setValue(Boolean.FALSE);
                    z83Var6.n(0);
                } else {
                    if (iOrdinal != 1) {
                        ev2.m();
                        return null;
                    }
                    oy4Var12.setValue(Boolean.FALSE);
                    z83Var6.n(1);
                }
                dt7Var.e();
                return mm7.a;
            case 24:
                gi5 gi5Var = (gi5) this.V;
                vd6 vd6Var = (vd6) this.X;
                yv5 yv5Var = (yv5) this.Y;
                q05 q05Var = (q05) this.W;
                j94 j94Var8 = (j94) obj;
                j94Var8.getClass();
                j94.g(j94Var8, null, new ij1(-661941466, true, new e01(gi5Var, vd6Var, yv5Var, q05Var)), 3);
                return mm7.a;
            case 25:
                oy4 oy4Var13 = (oy4) this.V;
                oy4 oy4Var14 = (oy4) this.X;
                oy4 oy4Var15 = (oy4) this.Y;
                j55 j55Var = (j55) this.W;
                ((kf2) obj).getClass();
                return new zi2(oy4Var13, oy4Var14, oy4Var15, j55Var);
            default:
                uz4 uz4Var2 = (uz4) this.X;
                lj ljVar2 = (lj) this.Y;
                ey eyVar = (ey) this.W;
                qz6 qz6Var14 = (qz6) this.V;
                w64 w64Var2 = (w64) obj;
                w64Var2.getClass();
                uz4 uz4Var3 = (uz4) qz6Var14.getValue();
                if (oz3.d(uz4Var3 != null ? uz4Var3.Z : null, uz4Var2.Z) || ((Number) ljVar2.e()).floatValue() >= 1.0f) {
                    w64Var2.a();
                } else {
                    tg3 tg3Var = eyVar.f;
                    bm4 bm4Var = new bm4(w64Var2, 1);
                    long jD = w64Var2.U.d();
                    w64Var2.e((4294967295L & ((long) ((int) Float.intBitsToFloat((int) (jD & 4294967295L))))) | (((long) ((int) Float.intBitsToFloat((int) (jD >> 32)))) << 32), bm4Var, tg3Var);
                    g2a.b(w64Var2, eyVar.f);
                }
                return mm7.a;
        }
    }

    public /* synthetic */ n7(oy4 oy4Var, Object obj, pg1 pg1Var, u10 u10Var, int i) {
        this.U = i;
        this.V = oy4Var;
        this.X = obj;
        this.W = pg1Var;
        this.Y = u10Var;
    }

    public /* synthetic */ n7(pg1 pg1Var, u10 u10Var, oy4 oy4Var, oy4 oy4Var2, int i) {
        this.U = i;
        this.W = pg1Var;
        this.Y = u10Var;
        this.V = oy4Var;
        this.X = oy4Var2;
    }

    public /* synthetic */ n7(h26 h26Var, s90 s90Var, o08 o08Var, uw uwVar, xq1 xq1Var) {
        this.U = 21;
        this.V = h26Var;
        this.X = s90Var;
        this.Y = uwVar;
        this.W = xq1Var;
    }

    public /* synthetic */ n7(i26 i26Var, oy4 oy4Var, qz6 qz6Var, fi5 fi5Var) {
        this.U = 10;
        this.X = i26Var;
        this.Y = oy4Var;
        this.V = qz6Var;
        this.W = fi5Var;
    }

    public /* synthetic */ n7(qz6 qz6Var, w7 w7Var, qz6 qz6Var2, pg1 pg1Var) {
        this.U = 0;
        this.V = qz6Var;
        this.Y = w7Var;
        this.X = qz6Var2;
        this.W = pg1Var;
    }

    public /* synthetic */ n7(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.U = i;
        this.V = obj;
        this.X = obj2;
        this.Y = obj3;
        this.W = obj4;
    }

    public /* synthetic */ n7(List list, qz6 qz6Var, m85 m85Var, Context context) {
        this.U = 19;
        this.X = list;
        this.V = qz6Var;
        this.Y = m85Var;
        this.W = context;
    }
}
