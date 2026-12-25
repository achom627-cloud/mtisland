package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g12 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ v22 W;

    public /* synthetic */ g12(u13 u13Var, v22 v22Var, int i) {
        this.U = i;
        this.V = u13Var;
        this.W = v22Var;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0221  */
    /* JADX WARN: Code duplicated, block: B:143:0x02be  */
    /* JADX WARN: Code duplicated, block: B:161:0x0308  */
    /* JADX WARN: Code duplicated, block: B:179:0x0352  */
    /* JADX WARN: Code duplicated, block: B:197:0x039c  */
    /* JADX WARN: Code duplicated, block: B:215:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:237:0x043d  */
    /* JADX WARN: Code duplicated, block: B:255:0x0488  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:71:0x0143  */
    /* JADX WARN: Code duplicated, block: B:89:0x018d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6, types: [kr2] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [u13] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        f12 f12Var;
        j12 j12Var;
        l12 l12Var;
        n12 n12Var;
        p12 p12Var;
        r12 r12Var;
        t12 t12Var;
        w12 w12Var;
        y12 y12Var;
        a22 a22Var;
        c22 c22Var;
        e22 e22Var;
        g22 g22Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = 0;
        int i3 = 0;
        v22 v22Var = this.W;
        ?? r5 = this.V;
        hr1 hr1Var = hr1.U;
        ?? arrayList = 0;
        switch (i) {
            case 0:
                if (rp1Var instanceof f12) {
                    f12Var = (f12) rp1Var;
                    int i4 = f12Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        f12Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        f12Var = new f12(this, rp1Var);
                    }
                } else {
                    f12Var = new f12(this, rp1Var);
                }
                Object obj2 = f12Var.X;
                int i5 = f12Var.Y;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj2);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj2);
                Integer num = (Integer) ((dy4) obj).c(v22Var.b.c);
                Integer num2 = new Integer(num != null ? num.intValue() : 0);
                f12Var.Y = 1;
                return r5.b(num2, f12Var) == hr1Var ? hr1Var : mm7Var;
            case 1:
                if (rp1Var instanceof j12) {
                    j12Var = (j12) rp1Var;
                    int i6 = j12Var.Y;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        j12Var.Y = i6 - Integer.MIN_VALUE;
                    } else {
                        j12Var = new j12(this, rp1Var);
                    }
                } else {
                    j12Var = new j12(this, rp1Var);
                }
                Object obj3 = j12Var.X;
                int i7 = j12Var.Y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        fy9.e(obj3);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj3);
                Integer num3 = (Integer) ((dy4) obj).c(v22Var.b.a);
                Integer num4 = new Integer(num3 != null ? num3.intValue() : 0);
                j12Var.Y = 1;
                return r5.b(num4, j12Var) == hr1Var ? hr1Var : mm7Var;
            case 2:
                if (rp1Var instanceof l12) {
                    l12Var = (l12) rp1Var;
                    int i8 = l12Var.Y;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        l12Var.Y = i8 - Integer.MIN_VALUE;
                    } else {
                        l12Var = new l12(this, rp1Var);
                    }
                } else {
                    l12Var = new l12(this, rp1Var);
                }
                Object obj4 = l12Var.X;
                int i9 = l12Var.Y;
                if (i9 != 0) {
                    if (i9 == 1) {
                        fy9.e(obj4);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj4);
                Integer num5 = (Integer) ((dy4) obj).c(v22Var.b.f);
                Integer num6 = new Integer(num5 != null ? num5.intValue() : Build.VERSION.SDK_INT >= 33 ? 90 : 255);
                l12Var.Y = 1;
                return r5.b(num6, l12Var) == hr1Var ? hr1Var : mm7Var;
            case 3:
                if (rp1Var instanceof n12) {
                    n12Var = (n12) rp1Var;
                    int i10 = n12Var.Y;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        n12Var.Y = i10 - Integer.MIN_VALUE;
                    } else {
                        n12Var = new n12(this, rp1Var);
                    }
                } else {
                    n12Var = new n12(this, rp1Var);
                }
                Object obj5 = n12Var.X;
                int i11 = n12Var.Y;
                if (i11 != 0) {
                    if (i11 == 1) {
                        fy9.e(obj5);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj5);
                Boolean bool = (Boolean) ((dy4) obj).c(v22Var.b.g);
                Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                n12Var.Y = 1;
                return r5.b(boolValueOf, n12Var) == hr1Var ? hr1Var : mm7Var;
            case 4:
                if (rp1Var instanceof p12) {
                    p12Var = (p12) rp1Var;
                    int i12 = p12Var.Y;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        p12Var.Y = i12 - Integer.MIN_VALUE;
                    } else {
                        p12Var = new p12(this, rp1Var);
                    }
                } else {
                    p12Var = new p12(this, rp1Var);
                }
                Object obj6 = p12Var.X;
                int i13 = p12Var.Y;
                if (i13 != 0) {
                    if (i13 == 1) {
                        fy9.e(obj6);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj6);
                Boolean bool2 = (Boolean) ((dy4) obj).c(v22Var.b.h);
                Boolean boolValueOf2 = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                p12Var.Y = 1;
                return r5.b(boolValueOf2, p12Var) == hr1Var ? hr1Var : mm7Var;
            case 5:
                if (rp1Var instanceof r12) {
                    r12Var = (r12) rp1Var;
                    int i14 = r12Var.Y;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        r12Var.Y = i14 - Integer.MIN_VALUE;
                    } else {
                        r12Var = new r12(this, rp1Var);
                    }
                } else {
                    r12Var = new r12(this, rp1Var);
                }
                Object obj7 = r12Var.X;
                int i15 = r12Var.Y;
                if (i15 != 0) {
                    if (i15 == 1) {
                        fy9.e(obj7);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj7);
                Boolean bool3 = (Boolean) ((dy4) obj).c(v22Var.b.r);
                Boolean boolValueOf3 = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false);
                r12Var.Y = 1;
                return r5.b(boolValueOf3, r12Var) == hr1Var ? hr1Var : mm7Var;
            case 6:
                if (rp1Var instanceof t12) {
                    t12Var = (t12) rp1Var;
                    int i16 = t12Var.Y;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        t12Var.Y = i16 - Integer.MIN_VALUE;
                    } else {
                        t12Var = new t12(this, rp1Var);
                    }
                } else {
                    t12Var = new t12(this, rp1Var);
                }
                Object obj8 = t12Var.X;
                int i17 = t12Var.Y;
                if (i17 != 0) {
                    if (i17 == 1) {
                        fy9.e(obj8);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj8);
                Boolean bool4 = (Boolean) ((dy4) obj).c(v22Var.b.q);
                Boolean boolValueOf4 = Boolean.valueOf(bool4 != null ? bool4.booleanValue() : false);
                t12Var.Y = 1;
                return r5.b(boolValueOf4, t12Var) == hr1Var ? hr1Var : mm7Var;
            case 7:
                if (rp1Var instanceof w12) {
                    w12Var = (w12) rp1Var;
                    int i18 = w12Var.Y;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        w12Var.Y = i18 - Integer.MIN_VALUE;
                    } else {
                        w12Var = new w12(this, rp1Var);
                    }
                } else {
                    w12Var = new w12(this, rp1Var);
                }
                Object obj9 = w12Var.X;
                int i19 = w12Var.Y;
                if (i19 != 0) {
                    if (i19 == 1) {
                        fy9.e(obj9);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj9);
                dy4 dy4Var = (dy4) obj;
                Set setKeySet = dy4Var.a().keySet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj10 : setKeySet) {
                    bs5 bs5Var = (bs5) obj10;
                    if (y27.t(bs5Var.a, v22Var.b.t, false) && oz3.d(dy4Var.c(bs5Var), Boolean.TRUE)) {
                        arrayList2.add(obj10);
                    }
                }
                ArrayList arrayList3 = new ArrayList(ye1.r(arrayList2, 10));
                int size = arrayList2.size();
                while (i3 < size) {
                    Object obj11 = arrayList2.get(i3);
                    i3++;
                    arrayList3.add(r27.O(v22Var.b.t, ((bs5) obj11).a));
                }
                Set setR0 = df1.r0(arrayList3);
                w12Var.Y = 1;
                return r5.b(setR0, w12Var) == hr1Var ? hr1Var : mm7Var;
            case 8:
                if (rp1Var instanceof y12) {
                    y12Var = (y12) rp1Var;
                    int i20 = y12Var.Y;
                    if ((i20 & Integer.MIN_VALUE) != 0) {
                        y12Var.Y = i20 - Integer.MIN_VALUE;
                    } else {
                        y12Var = new y12(this, rp1Var);
                    }
                } else {
                    y12Var = new y12(this, rp1Var);
                }
                Object obj12 = y12Var.X;
                int i21 = y12Var.Y;
                if (i21 != 0) {
                    if (i21 == 1) {
                        fy9.e(obj12);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj12);
                String str = (String) ((dy4) obj).c(v22Var.b.p);
                if (str != null) {
                    List listQ = r27.Q(str, new char[]{','});
                    ArrayList arrayList4 = new ArrayList(ye1.r(listQ, 10));
                    Iterator it = listQ.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(r27.Z((String) it.next()).toString());
                    }
                    arrayList = new ArrayList();
                    int size2 = arrayList4.size();
                    while (i2 < size2) {
                        Object obj13 = arrayList4.get(i2);
                        i2++;
                        if (((String) obj13).length() > 0) {
                            arrayList.add(obj13);
                        }
                    }
                }
                if (arrayList == 0) {
                    arrayList = kr2.U;
                }
                y12Var.Y = 1;
                return r5.b(arrayList, y12Var) == hr1Var ? hr1Var : mm7Var;
            case 9:
                if (rp1Var instanceof a22) {
                    a22Var = (a22) rp1Var;
                    int i22 = a22Var.Y;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        a22Var.Y = i22 - Integer.MIN_VALUE;
                    } else {
                        a22Var = new a22(this, rp1Var);
                    }
                } else {
                    a22Var = new a22(this, rp1Var);
                }
                Object obj14 = a22Var.X;
                int i23 = a22Var.Y;
                if (i23 != 0) {
                    if (i23 == 1) {
                        fy9.e(obj14);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj14);
                Boolean bool5 = (Boolean) ((dy4) obj).c(v22Var.b.s);
                Boolean boolValueOf5 = Boolean.valueOf(bool5 != null ? bool5.booleanValue() : false);
                a22Var.Y = 1;
                return r5.b(boolValueOf5, a22Var) == hr1Var ? hr1Var : mm7Var;
            case 10:
                if (rp1Var instanceof c22) {
                    c22Var = (c22) rp1Var;
                    int i24 = c22Var.Y;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        c22Var.Y = i24 - Integer.MIN_VALUE;
                    } else {
                        c22Var = new c22(this, rp1Var);
                    }
                } else {
                    c22Var = new c22(this, rp1Var);
                }
                Object obj15 = c22Var.X;
                int i25 = c22Var.Y;
                if (i25 != 0) {
                    if (i25 == 1) {
                        fy9.e(obj15);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj15);
                Boolean bool6 = (Boolean) ((dy4) obj).c(v22Var.b.o);
                Boolean boolValueOf6 = Boolean.valueOf(bool6 != null ? bool6.booleanValue() : false);
                c22Var.Y = 1;
                return r5.b(boolValueOf6, c22Var) == hr1Var ? hr1Var : mm7Var;
            case 11:
                if (rp1Var instanceof e22) {
                    e22Var = (e22) rp1Var;
                    int i26 = e22Var.Y;
                    if ((i26 & Integer.MIN_VALUE) != 0) {
                        e22Var.Y = i26 - Integer.MIN_VALUE;
                    } else {
                        e22Var = new e22(this, rp1Var);
                    }
                } else {
                    e22Var = new e22(this, rp1Var);
                }
                Object obj16 = e22Var.X;
                int i27 = e22Var.Y;
                if (i27 != 0) {
                    if (i27 == 1) {
                        fy9.e(obj16);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj16);
                Map mapA = ((dy4) obj).a();
                ArrayList arrayList5 = new ArrayList();
                for (Map.Entry entry : mapA.entrySet()) {
                    bs5 bs5Var2 = (bs5) entry.getKey();
                    Object value = entry.getValue();
                    ch5 ch5Var = (y27.t(bs5Var2.a, v22Var.b.d, false) && (value instanceof Integer)) ? new ch5(r27.O(v22Var.b.d, bs5Var2.a), value) : null;
                    if (ch5Var != null) {
                        arrayList5.add(ch5Var);
                    }
                }
                Map mapI = xl4.i(arrayList5);
                e22Var.Y = 1;
                return r5.b(mapI, e22Var) == hr1Var ? hr1Var : mm7Var;
            default:
                if (rp1Var instanceof g22) {
                    g22Var = (g22) rp1Var;
                    int i28 = g22Var.Y;
                    if ((i28 & Integer.MIN_VALUE) != 0) {
                        g22Var.Y = i28 - Integer.MIN_VALUE;
                    } else {
                        g22Var = new g22(this, rp1Var);
                    }
                } else {
                    g22Var = new g22(this, rp1Var);
                }
                Object obj17 = g22Var.X;
                int i29 = g22Var.Y;
                if (i29 != 0) {
                    if (i29 == 1) {
                        fy9.e(obj17);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj17);
                Boolean bool7 = (Boolean) ((dy4) obj).c(v22Var.b.i);
                Boolean boolValueOf7 = Boolean.valueOf(bool7 != null ? bool7.booleanValue() : false);
                g22Var.Y = 1;
                return r5.b(boolValueOf7, g22Var) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
