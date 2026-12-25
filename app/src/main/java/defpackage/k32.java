package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k32 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ b52 W;

    public /* synthetic */ k32(u13 u13Var, b52 b52Var, int i) {
        this.U = i;
        this.V = u13Var;
        this.W = b52Var;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:133:0x0231  */
    /* JADX WARN: Code duplicated, block: B:151:0x027d  */
    /* JADX WARN: Code duplicated, block: B:169:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:187:0x031a  */
    /* JADX WARN: Code duplicated, block: B:224:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:239:0x0407  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:257:0x0457  */
    /* JADX WARN: Code duplicated, block: B:296:0x051a  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:78:0x014b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0199  */
    /* JADX WARN: Code duplicated, block: B:9:0x002b  */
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
        j32 j32Var;
        n32 n32Var;
        p32 p32Var;
        r32 r32Var;
        t32 t32Var;
        v32 v32Var;
        x32 x32Var;
        z32 z32Var;
        b42 b42Var;
        d42 d42Var;
        f42 f42Var;
        h42 h42Var;
        j42 j42Var;
        l42 l42Var;
        n42 n42Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        b52 b52Var = this.W;
        u13 u13Var = this.V;
        Object obj2 = hr1.U;
        switch (i) {
            case 0:
                if (rp1Var instanceof j32) {
                    j32Var = (j32) rp1Var;
                    int i2 = j32Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        j32Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        j32Var = new j32(this, rp1Var);
                    }
                } else {
                    j32Var = new j32(this, rp1Var);
                }
                Object obj3 = j32Var.X;
                int i3 = j32Var.Y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj3);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj3);
                Integer num = (Integer) ((dy4) obj).c(b52Var.b.c);
                Object num2 = new Integer(num != null ? num.intValue() : 0);
                j32Var.Y = 1;
                return u13Var.b(num2, j32Var) == obj2 ? obj2 : mm7Var;
            case 1:
                ty1 ty1Var = b52Var.b;
                if (rp1Var instanceof n32) {
                    n32Var = (n32) rp1Var;
                    int i4 = n32Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        n32Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        n32Var = new n32(this, rp1Var);
                    }
                } else {
                    n32Var = new n32(this, rp1Var);
                }
                Object obj4 = n32Var.X;
                int i5 = n32Var.Y;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj4);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj4);
                dy4 dy4Var = (dy4) obj;
                Integer num3 = (Integer) dy4Var.c(ty1Var.k0);
                int iIntValue = num3 != null ? num3.intValue() : -1;
                Integer num4 = (Integer) dy4Var.c(ty1Var.l0);
                long jIntValue = (((long) (num4 != null ? num4.intValue() : -1)) & 4294967295L) | (((long) iIntValue) << 32);
                Float f = (Float) dy4Var.c(ty1Var.m0);
                float fFloatValue = f != null ? f.floatValue() : -1.0f;
                Float f2 = (Float) dy4Var.c(ty1Var.n0);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(f2 != null ? f2.floatValue() : -1.0f)) & 4294967295L);
                Float f3 = (Float) dy4Var.c(ty1Var.o0);
                float fFloatValue2 = f3 != null ? f3.floatValue() : -1.0f;
                Integer num5 = (Integer) dy4Var.c(ty1Var.p0);
                Object xj0Var = new xj0(fFloatValue2, num5 != null ? num5.intValue() : -1, jIntValue, jFloatToRawIntBits);
                n32Var.Y = 1;
                return u13Var.b(xj0Var, n32Var) == obj2 ? obj2 : mm7Var;
            case 2:
                if (rp1Var instanceof p32) {
                    p32Var = (p32) rp1Var;
                    int i6 = p32Var.Y;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        p32Var.Y = i6 - Integer.MIN_VALUE;
                    } else {
                        p32Var = new p32(this, rp1Var);
                    }
                } else {
                    p32Var = new p32(this, rp1Var);
                }
                Object obj5 = p32Var.X;
                int i7 = p32Var.Y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        fy9.e(obj5);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj5);
                Integer num6 = (Integer) ((dy4) obj).c(b52Var.b.r0);
                Object obj6 = vr4.Y.get(num6 != null ? num6.intValue() : 0);
                p32Var.Y = 1;
                return u13Var.b(obj6, p32Var) == obj2 ? obj2 : mm7Var;
            case 3:
                if (rp1Var instanceof r32) {
                    r32Var = (r32) rp1Var;
                    int i8 = r32Var.Y;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        r32Var.Y = i8 - Integer.MIN_VALUE;
                    } else {
                        r32Var = new r32(this, rp1Var);
                    }
                } else {
                    r32Var = new r32(this, rp1Var);
                }
                Object obj7 = r32Var.X;
                int i9 = r32Var.Y;
                if (i9 != 0) {
                    if (i9 == 1) {
                        fy9.e(obj7);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj7);
                dy4 dy4Var2 = (dy4) obj;
                Object dp0Var = new dp0(b52.a(b52Var, dy4Var2, false), b52.a(b52Var, dy4Var2, true));
                r32Var.Y = 1;
                return u13Var.b(dp0Var, r32Var) == obj2 ? obj2 : mm7Var;
            case 4:
                ty1 ty1Var2 = b52Var.b;
                if (rp1Var instanceof t32) {
                    t32Var = (t32) rp1Var;
                    int i10 = t32Var.Y;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        t32Var.Y = i10 - Integer.MIN_VALUE;
                    } else {
                        t32Var = new t32(this, rp1Var);
                    }
                } else {
                    t32Var = new t32(this, rp1Var);
                }
                Object obj8 = t32Var.X;
                int i11 = t32Var.Y;
                if (i11 != 0) {
                    if (i11 == 1) {
                        fy9.e(obj8);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj8);
                dy4 dy4Var3 = (dy4) obj;
                Boolean bool = (Boolean) dy4Var3.c(ty1Var2.s0);
                boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                Boolean bool2 = (Boolean) dy4Var3.c(ty1Var2.t0);
                boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
                Long l = (Long) dy4Var3.c(ty1Var2.w0);
                long jLongValue = l != null ? l.longValue() : 0L;
                Long l2 = (Long) dy4Var3.c(ty1Var2.x0);
                long jLongValue2 = l2 != null ? l2.longValue() : 0L;
                Float f4 = (Float) dy4Var3.c(ty1Var2.u0);
                float fFloatValue3 = f4 != null ? f4.floatValue() : 0.0f;
                Float f5 = (Float) dy4Var3.c(ty1Var2.v0);
                Object kp0Var = new kp0(zBooleanValue, zBooleanValue2, jLongValue, jLongValue2, fFloatValue3, f5 != null ? f5.floatValue() : 0.0f);
                t32Var.Y = 1;
                return u13Var.b(kp0Var, t32Var) == obj2 ? obj2 : mm7Var;
            case 5:
                if (rp1Var instanceof v32) {
                    v32Var = (v32) rp1Var;
                    int i12 = v32Var.Y;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        v32Var.Y = i12 - Integer.MIN_VALUE;
                    } else {
                        v32Var = new v32(this, rp1Var);
                    }
                } else {
                    v32Var = new v32(this, rp1Var);
                }
                Object obj9 = v32Var.X;
                int i13 = v32Var.Y;
                if (i13 != 0) {
                    if (i13 == 1) {
                        fy9.e(obj9);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj9);
                Integer num7 = (Integer) ((dy4) obj).c(b52Var.b.q0);
                Object obj10 = hf5.Z.get(num7 != null ? num7.intValue() : 0);
                v32Var.Y = 1;
                return u13Var.b(obj10, v32Var) == obj2 ? obj2 : mm7Var;
            case 6:
                if (rp1Var instanceof x32) {
                    x32Var = (x32) rp1Var;
                    int i14 = x32Var.Y;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        x32Var.Y = i14 - Integer.MIN_VALUE;
                    } else {
                        x32Var = new x32(this, rp1Var);
                    }
                } else {
                    x32Var = new x32(this, rp1Var);
                }
                Object obj11 = x32Var.X;
                int i15 = x32Var.Y;
                if (i15 != 0) {
                    if (i15 == 1) {
                        fy9.e(obj11);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj11);
                Float f6 = (Float) ((dy4) obj).c(b52Var.b.j0);
                Object f7 = new Float(f6 != null ? f6.floatValue() : -1.0f);
                x32Var.Y = 1;
                return u13Var.b(f7, x32Var) == obj2 ? obj2 : mm7Var;
            case 7:
                if (rp1Var instanceof z32) {
                    z32Var = (z32) rp1Var;
                    int i16 = z32Var.Y;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        z32Var.Y = i16 - Integer.MIN_VALUE;
                    } else {
                        z32Var = new z32(this, rp1Var);
                    }
                } else {
                    z32Var = new z32(this, rp1Var);
                }
                Object obj12 = z32Var.X;
                int i17 = z32Var.Y;
                if (i17 != 0) {
                    if (i17 == 1) {
                        fy9.e(obj12);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj12);
                Boolean bool3 = (Boolean) ((dy4) obj).c(b52Var.b.G);
                Object objValueOf = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false);
                z32Var.Y = 1;
                return u13Var.b(objValueOf, z32Var) == obj2 ? obj2 : mm7Var;
            case 8:
                if (rp1Var instanceof b42) {
                    b42Var = (b42) rp1Var;
                    int i18 = b42Var.Y;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        b42Var.Y = i18 - Integer.MIN_VALUE;
                    } else {
                        b42Var = new b42(this, rp1Var);
                    }
                } else {
                    b42Var = new b42(this, rp1Var);
                }
                Object obj13 = b42Var.X;
                int i19 = b42Var.Y;
                if (i19 != 0) {
                    if (i19 == 1) {
                        fy9.e(obj13);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj13);
                Boolean bool4 = (Boolean) ((dy4) obj).c(b52Var.b.C);
                Object objValueOf2 = Boolean.valueOf(bool4 != null ? bool4.booleanValue() : false);
                b42Var.Y = 1;
                return u13Var.b(objValueOf2, b42Var) == obj2 ? obj2 : mm7Var;
            case 9:
                if (rp1Var instanceof d42) {
                    d42Var = (d42) rp1Var;
                    int i20 = d42Var.Y;
                    if ((i20 & Integer.MIN_VALUE) != 0) {
                        d42Var.Y = i20 - Integer.MIN_VALUE;
                    } else {
                        d42Var = new d42(this, rp1Var);
                    }
                } else {
                    d42Var = new d42(this, rp1Var);
                }
                Object obj14 = d42Var.X;
                int i21 = d42Var.Y;
                if (i21 != 0) {
                    if (i21 == 1) {
                        fy9.e(obj14);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj14);
                Boolean bool5 = (Boolean) ((dy4) obj).c(b52Var.b.B);
                Object objValueOf3 = Boolean.valueOf(bool5 != null ? bool5.booleanValue() : false);
                d42Var.Y = 1;
                return u13Var.b(objValueOf3, d42Var) == obj2 ? obj2 : mm7Var;
            case 10:
                if (rp1Var instanceof f42) {
                    f42Var = (f42) rp1Var;
                    int i22 = f42Var.Y;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        f42Var.Y = i22 - Integer.MIN_VALUE;
                    } else {
                        f42Var = new f42(this, rp1Var);
                    }
                } else {
                    f42Var = new f42(this, rp1Var);
                }
                Object obj15 = f42Var.X;
                int i23 = f42Var.Y;
                if (i23 != 0) {
                    if (i23 == 1) {
                        fy9.e(obj15);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj15);
                Boolean bool6 = (Boolean) ((dy4) obj).c(b52Var.b.y);
                Object objValueOf4 = Boolean.valueOf(bool6 != null ? bool6.booleanValue() : true);
                f42Var.Y = 1;
                return u13Var.b(objValueOf4, f42Var) == obj2 ? obj2 : mm7Var;
            case 11:
                if (rp1Var instanceof h42) {
                    h42Var = (h42) rp1Var;
                    int i24 = h42Var.Y;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        h42Var.Y = i24 - Integer.MIN_VALUE;
                    } else {
                        h42Var = new h42(this, rp1Var);
                    }
                } else {
                    h42Var = new h42(this, rp1Var);
                }
                Object obj16 = h42Var.X;
                int i25 = h42Var.Y;
                if (i25 != 0) {
                    if (i25 == 1) {
                        fy9.e(obj16);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj16);
                Boolean bool7 = (Boolean) ((dy4) obj).c(b52Var.b.A);
                Object objValueOf5 = Boolean.valueOf(bool7 != null ? bool7.booleanValue() : false);
                h42Var.Y = 1;
                return u13Var.b(objValueOf5, h42Var) == obj2 ? obj2 : mm7Var;
            case 12:
                if (rp1Var instanceof j42) {
                    j42Var = (j42) rp1Var;
                    int i26 = j42Var.Y;
                    if ((i26 & Integer.MIN_VALUE) != 0) {
                        j42Var.Y = i26 - Integer.MIN_VALUE;
                    } else {
                        j42Var = new j42(this, rp1Var);
                    }
                } else {
                    j42Var = new j42(this, rp1Var);
                }
                Object obj17 = j42Var.X;
                int i27 = j42Var.Y;
                if (i27 != 0) {
                    if (i27 == 1) {
                        fy9.e(obj17);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj17);
                Boolean bool8 = (Boolean) ((dy4) obj).c(b52Var.b.x);
                Object objValueOf6 = Boolean.valueOf(bool8 != null ? bool8.booleanValue() : false);
                j42Var.Y = 1;
                return u13Var.b(objValueOf6, j42Var) == obj2 ? obj2 : mm7Var;
            case 13:
                if (rp1Var instanceof l42) {
                    l42Var = (l42) rp1Var;
                    int i28 = l42Var.Y;
                    if ((i28 & Integer.MIN_VALUE) != 0) {
                        l42Var.Y = i28 - Integer.MIN_VALUE;
                    } else {
                        l42Var = new l42(this, rp1Var);
                    }
                } else {
                    l42Var = new l42(this, rp1Var);
                }
                Object obj18 = l42Var.X;
                int i29 = l42Var.Y;
                if (i29 != 0) {
                    if (i29 == 1) {
                        fy9.e(obj18);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj18);
                Boolean bool9 = (Boolean) ((dy4) obj).c(b52Var.b.z);
                Object objValueOf7 = Boolean.valueOf(bool9 != null ? bool9.booleanValue() : false);
                l42Var.Y = 1;
                return u13Var.b(objValueOf7, l42Var) == obj2 ? obj2 : mm7Var;
            default:
                if (rp1Var instanceof n42) {
                    n42Var = (n42) rp1Var;
                    int i30 = n42Var.Y;
                    if ((i30 & Integer.MIN_VALUE) != 0) {
                        n42Var.Y = i30 - Integer.MIN_VALUE;
                    } else {
                        n42Var = new n42(this, rp1Var);
                    }
                } else {
                    n42Var = new n42(this, rp1Var);
                }
                Object obj19 = n42Var.X;
                int i31 = n42Var.Y;
                if (i31 == 0) {
                    fy9.e(obj19);
                    Object objB = b52.b(b52Var, (dy4) obj);
                    n42Var.Y = 1;
                    return u13Var.b(objB, n42Var) == obj2 ? obj2 : mm7Var;
                }
                if (i31 == 1) {
                    fy9.e(obj19);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
