package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u4 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z83 V;

    public /* synthetic */ u4(int i, z83 z83Var) {
        this.U = i;
        this.V = z83Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        Object obj2;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        z83 z83Var = this.V;
        switch (i) {
            case 0:
                return z83Var.n(obj).toString();
            case 1:
                z83Var.n(h00.g0.get(((Integer) obj).intValue()));
                return mm7Var;
            case 2:
                z83Var.n(g70.Z.get(((Integer) obj).intValue()));
                return mm7Var;
            case 3:
                z83Var.n(cm.X.get(((Integer) obj).intValue()));
                return mm7Var;
            case 4:
                z83Var.n(Boolean.valueOf(((Integer) obj).intValue() == 1));
                return mm7Var;
            case 5:
                z83Var.n(p11.Y.get(((Integer) obj).intValue()));
                return mm7Var;
            case 6:
                z83Var.n(h21.Y.get(((Integer) obj).intValue()));
                return mm7Var;
            case 7:
                Integer num = (Integer) obj;
                num.intValue();
                z83Var.n(num);
                return mm7Var;
            case 8:
                z83Var.n(pr1.a0.get(((Integer) obj).intValue()));
                return mm7Var;
            case 9:
                z83Var.n(xo5.X.get(((Integer) obj).intValue()));
                return mm7Var;
            case 10:
                ow5 ow5Var = (ow5) df1.I(((Integer) obj).intValue(), m31.a);
                if (ow5Var != null) {
                    z83Var.n(ow5Var);
                }
                return mm7Var;
            case 11:
                z83Var.n(uu6.X.get(((Integer) obj).intValue()));
                return mm7Var;
            case 12:
                z83Var.n(ev6.a0.get(((Integer) obj).intValue()));
                return mm7Var;
            case 13:
                Integer num2 = (Integer) obj;
                num2.intValue();
                z83Var.n(num2);
                return mm7Var;
            case 14:
                z83Var.n(Integer.valueOf(((Integer) obj).intValue() - 1));
                return mm7Var;
            case 15:
                Integer num3 = (Integer) obj;
                num3.intValue();
                z83Var.n(num3);
                return mm7Var;
            case 16:
                Float f = (Float) obj;
                f.floatValue();
                if (z83Var != null) {
                    z83Var.n(f);
                }
                return mm7Var;
            case 17:
                z83Var.n(Boolean.valueOf(((Integer) obj).intValue() == 1));
                return mm7Var;
            case 18:
                Float f2 = (Float) obj;
                f2.floatValue();
                z83Var.n(f2);
                return mm7Var;
            case 19:
                z83Var.n(Float.valueOf(Float.intBitsToFloat((int) (((p95) obj).a >> 32))));
                return mm7Var;
            case 20:
                z83Var.n(vr4.Y.get(((Integer) obj).intValue()));
                return mm7Var;
            case 21:
                z83Var.n(mt0.Y.get(((Integer) obj).intValue()));
                return mm7Var;
            case 22:
                z83Var.n(bx2.X.get(((Integer) obj).intValue()));
                return mm7Var;
            case 23:
                xo1 xo1Var = (xo1) df1.I(((Integer) obj).intValue(), xo1.W);
                if (xo1Var != null) {
                    z83Var.n(xo1Var);
                }
                return mm7Var;
            case 24:
                z83Var.n(Boolean.valueOf(((Integer) obj).intValue() == 1));
                return mm7Var;
            case 25:
                z83Var.n(Boolean.valueOf(((Integer) obj).intValue() == 0));
                return mm7Var;
            case 26:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue >= 0) {
                    ft2 ft2Var = ur0.Z;
                    if (iIntValue < ft2Var.b()) {
                        obj2 = ft2Var.get(iIntValue);
                    } else {
                        obj2 = ur0.U;
                    }
                } else {
                    obj2 = ur0.U;
                }
                z83Var.n(obj2);
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                z83Var.n(j94Var);
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                oi7 oi7Var = (oi7) obj;
                if (!(oi7Var instanceof tc3)) {
                    ev2.r("Node is not a GestureNode instance");
                    return null;
                }
                rb3 rb3Var = ((tc3) oi7Var).i0;
                rb3 rb3Var2 = rb3Var != null ? rb3Var : null;
                return Boolean.valueOf(rb3Var2 != null ? ((Boolean) z83Var.n(rb3Var2)).booleanValue() : true);
            default:
                z83Var.n(gr3.Y.get(((Integer) obj).intValue()));
                return mm7Var;
        }
    }
}
