package defpackage;

import com.pryshedko.mtisland.notes.voice.VoiceNoteService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wu0 extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ u13 a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ qx0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wu0(int i, qx0 qx0Var, rp1 rp1Var) {
        super(3, rp1Var);
        this.Y = i;
        this.c0 = qx0Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        qx0 qx0Var = this.c0;
        u13 u13Var = (u13) obj;
        rp1 rp1Var = (rp1) obj3;
        switch (i) {
            case 0:
                wu0 wu0Var = new wu0(0, qx0Var, rp1Var);
                wu0Var.a0 = u13Var;
                wu0Var.b0 = obj2;
                return wu0Var.x(mm7Var);
            default:
                wu0 wu0Var2 = new wu0(1, qx0Var, rp1Var);
                wu0Var2.a0 = u13Var;
                wu0Var2.b0 = obj2;
                return wu0Var2.x(mm7Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01db  */
    /* JADX WARN: Failed to find 'out' block for switch in B:42:0x00d7. Please report as an issue. */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        mm7 mm7Var;
        rp1 rp1Var;
        int i;
        int i2;
        char c;
        t13 su0Var;
        gv0 gv0Var;
        int i3 = this.Y;
        mm7 mm7Var2 = mm7.a;
        kr2 kr2Var = kr2.U;
        hr1 hr1Var = hr1.U;
        qx0 qx0Var = this.c0;
        int i4 = 3;
        rp1 rp1Var2 = null;
        int i5 = 2;
        int i6 = 0;
        switch (i3) {
            case 0:
                g06 g06Var = qx0Var.g0;
                u13 u13Var = this.a0;
                Object obj2 = this.b0;
                int i7 = this.Z;
                if (i7 == 0) {
                    fy9.e(obj);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : (List) obj2) {
                        if (((y31) obj3).a.K) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj4 = arrayList.get(i8);
                        int i9 = i8 + 1;
                        y31 y31Var = (y31) obj4;
                        k21 k21Var = y31Var.a;
                        int iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == i5) {
                            mm7Var2 = mm7Var2;
                            arrayList = arrayList;
                            size = size;
                            i9 = i9;
                            tz6 tz6Var = qx0Var.P;
                            g06 g06Var2 = qx0Var.X;
                            g06 g06Var3 = qx0Var.o0;
                            long j = k21Var.x;
                            t13 t13VarI = pz9.i(new xv0(g06Var3, 1));
                            Boolean bool = Boolean.FALSE;
                            g06Var = g06Var;
                            qx0Var = qx0Var;
                            rp1Var = null;
                            z81 z81VarT = pz9.t(new x72(new ch5(bool, bool), t13VarI, new dw0(3, 0, null)), new ew0(j, null));
                            i = 1;
                            i2 = 2;
                            c = 3;
                            su0Var = new su0(8, new t13[]{tz6Var, g06Var2, g06Var3, g06Var, z81VarT}, new xu0(y31Var, null));
                        } else {
                            if (iOrdinal == 3) {
                                gv0Var = new gv0(qx0Var.l0, y31Var, 0);
                            } else if (iOrdinal == 4) {
                                mm7Var2 = mm7Var2;
                                arrayList = arrayList;
                                size = size;
                                i9 = i9;
                                tz6 tz6Var2 = qx0Var.P;
                                g06 g06Var4 = qx0Var.X;
                                g06 g06Var5 = qx0Var.o0;
                                long j2 = k21Var.x;
                                t13 t13VarI2 = pz9.i(new xv0(g06Var5, 1));
                                Boolean bool2 = Boolean.FALSE;
                                g06Var = g06Var;
                                qx0Var = qx0Var;
                                rp1Var = null;
                                z81 z81VarT2 = pz9.t(new x72(new ch5(bool2, bool2), t13VarI2, new dw0(3, 0, null)), new ew0(j2, null));
                                i = 1;
                                i2 = 2;
                                c = 3;
                                su0Var = new su0(8, new t13[]{tz6Var2, g06Var4, g06Var5, g06Var, z81VarT2}, new xu0(y31Var, null));
                            } else if (iOrdinal == 5) {
                                mm7Var2 = mm7Var2;
                                arrayList = arrayList;
                                size = size;
                                i9 = i9;
                                g06Var = g06Var;
                                qx0Var = qx0Var;
                                i = 1;
                                c = 3;
                                i2 = 2;
                                su0Var = new gv0(qx0Var.D, y31Var, 1);
                                rp1Var = null;
                            } else if (iOrdinal != 14) {
                                if (iOrdinal != 15) {
                                    switch (iOrdinal) {
                                        case 9:
                                            su0Var = new gv0(qx0Var.h0, y31Var, 4);
                                            break;
                                        case 10:
                                            su0Var = new gv0(qx0Var.E, y31Var, 2);
                                            g06Var = g06Var;
                                            mm7Var2 = mm7Var2;
                                            arrayList = arrayList;
                                            qx0Var = qx0Var;
                                            i2 = 2;
                                            size = size;
                                            i9 = i9;
                                            rp1Var = null;
                                            i = 1;
                                            c = 3;
                                            break;
                                        case 11:
                                            su0Var = new gv0(qx0Var.F, y31Var, 3);
                                            g06Var = g06Var;
                                            mm7Var2 = mm7Var2;
                                            arrayList = arrayList;
                                            qx0Var = qx0Var;
                                            c = 3;
                                            size = size;
                                            i9 = i9;
                                            rp1Var = null;
                                            i = 1;
                                            i2 = 2;
                                            break;
                                        default:
                                            su0Var = new tw0(7, new ch5(new Long(k21Var.a), Boolean.FALSE));
                                            break;
                                    }
                                } else {
                                    su0Var = new gv0(pz9.i(new xv0(VoiceNoteService.e0, 0)), y31Var, 6);
                                }
                                size = size;
                                i9 = i9;
                                rp1Var = null;
                                i = 1;
                                c = 3;
                                i2 = 2;
                            } else {
                                g06 g06Var6 = qx0Var.i0;
                                int i10 = k21Var.f1;
                                g06Var6.getClass();
                                if (i10 < 20) {
                                    i10 = 20;
                                }
                                gv0Var = new gv0(pz9.i(pz9.g(pz9.i(new tw0(8, new x72(new r25(7), g06Var6, new q25(i10, null)))), g06Var, new sv0(qx0Var.h.q().a(k21Var.a), 0), new yu0(4, null))), y31Var, 5);
                            }
                            g06Var = g06Var;
                            su0Var = gv0Var;
                            qx0Var = qx0Var;
                            rp1Var = null;
                            i = 1;
                            c = 3;
                            i2 = 2;
                        }
                        arrayList2.add(new e23(su0Var, new db(y31Var, rp1Var, i), i));
                        size = size;
                        i5 = i2;
                        i8 = i9;
                        mm7Var2 = mm7Var2;
                        arrayList = arrayList;
                        g06Var = g06Var;
                        qx0Var = qx0Var;
                    }
                    mm7Var = mm7Var2;
                    t13 tw0Var = arrayList2.isEmpty() ? new tw0(7, kr2Var) : new cv0((t13[]) df1.m0(arrayList2).toArray(new t13[0]), 0);
                    this.a0 = null;
                    this.b0 = null;
                    this.Z = 1;
                    if (pz9.j(u13Var, tw0Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i7 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    mm7Var = mm7Var2;
                }
                return mm7Var;
            default:
                u13 u13Var2 = this.a0;
                Object obj5 = this.b0;
                int i11 = this.Z;
                if (i11 != 0) {
                    if (i11 == 1) {
                        fy9.e(obj);
                        return mm7Var2;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                t13 tw0Var2 = !((Boolean) obj5).booleanValue() ? new tw0(7, kr2Var) : new x72(pz9.t(qx0Var.J0, new wu0(i6, qx0Var, rp1Var2)), qx0Var.O, new n5(i4, i5, rp1Var2), 2);
                this.a0 = null;
                this.b0 = null;
                this.Z = 1;
                return pz9.j(u13Var2, tw0Var2, this) == hr1Var ? hr1Var : mm7Var2;
        }
    }
}
