package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xd4 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z83 V;

    public /* synthetic */ xd4(int i, z83 z83Var) {
        this.U = i;
        this.V = z83Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        z83 z83Var = this.V;
        switch (i) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                z83Var.n(bool);
                return mm7.a;
            case 1:
                ls6 ls6Var = (ls6) df1.I(((Integer) obj).intValue(), ls6.Z);
                if (ls6Var != null) {
                    z83Var.n(ls6Var);
                }
                return mm7.a;
            case 2:
                ks6 ks6Var = (ks6) df1.I(((Integer) obj).intValue(), ks6.Y);
                if (ks6Var != null) {
                    z83Var.n(ks6Var);
                }
                return mm7.a;
            case 3:
                Integer num = (Integer) obj;
                num.intValue();
                z83Var.n(num);
                return mm7.a;
            case 4:
                z83Var.n(Integer.valueOf(((Integer) obj).intValue() + 1));
                return mm7.a;
            case 5:
                z83Var.n(Boolean.valueOf(((Integer) obj).intValue() == 0));
                return mm7.a;
            case 6:
                c85 c85Var = (c85) df1.I(((Integer) obj).intValue(), c85.W);
                if (c85Var != null) {
                    z83Var.n(c85Var);
                }
                return mm7.a;
            case 7:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                z83Var.n(j94Var);
                return mm7.a;
            case 8:
                z83Var.n(fp5.X.get(((Integer) obj).intValue()));
                return mm7.a;
            case 9:
                Integer num2 = (Integer) obj;
                num2.intValue();
                z83Var.n(num2);
                return mm7.a;
            case 10:
                Float f = (Float) obj;
                f.floatValue();
                z83Var.n(f);
                return mm7.a;
            case 11:
                Integer num3 = (Integer) obj;
                int iIntValue = num3.intValue();
                return z83Var.n(num3) + "_" + iIntValue;
            case 12:
                Integer num4 = (Integer) obj;
                int iIntValue2 = num4.intValue();
                return z83Var.n(num4) + "_" + iIntValue2;
            case 13:
                z83Var.n(ns4.a.get(((Integer) obj).intValue()));
                return mm7.a;
            case 14:
                Float f2 = (Float) obj;
                f2.floatValue();
                z83Var.n(f2);
                return mm7.a;
            case 15:
                z83Var.n(((Integer) obj).intValue() == 0 ? jr3.U : jr3.V);
                return mm7.a;
            case 16:
                z83Var.n(Boolean.valueOf(((Integer) obj).intValue() == 1));
                return mm7.a;
            case 17:
                Float f3 = (Float) obj;
                f3.floatValue();
                if (z83Var != null) {
                    z83Var.n(f3);
                }
                return mm7.a;
            case 18:
                dw6 dw6Var = (dw6) z83Var.n((hw6) obj);
                synchronized (iw6.c) {
                    iw6.d = iw6.d.i(dw6Var.g());
                }
                return dw6Var;
            case 19:
                Long l = (Long) obj;
                l.getClass();
                return z83Var.n(l);
            default:
                z83Var.n(Boolean.valueOf(((Integer) obj).intValue() == 1));
                return mm7.a;
        }
    }
}
