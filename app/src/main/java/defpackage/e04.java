package defpackage;

import android.os.Build;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e04 implements x83 {
    public final /* synthetic */ int U;

    public /* synthetic */ e04(int i) {
        this.U = i;
    }

    @Override // defpackage.x83
    public final Object c() {
        switch (this.U) {
            case 0:
                return mm7.a;
            case 1:
                return t24.b;
            case 2:
                return m24.b;
            case 3:
                return j24.b;
            case 4:
                return q24.b;
            case 5:
                return m14.b;
            case 6:
                return Boolean.valueOf(Build.BRAND.equals("google"));
            case 7:
                return new u64(3);
            case 8:
                return new va4(new int[]{0}, new int[]{0});
            case 9:
                ql1 ql1Var = ze4.a;
                return null;
            case 10:
                i07 i07Var = af4.a;
                return null;
            case 11:
                i07 i07Var2 = bf4.a;
                return st.a;
            case 12:
                return bu.a;
            case 13:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 14:
                ql1 ql1Var2 = ef4.a;
                return null;
            case 15:
                ql1 ql1Var3 = ff4.a;
                return null;
            case 16:
                i07 i07Var3 = gf4.a;
                return z09.X;
            case 17:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 18:
                return Float.valueOf(1.0f);
            case 19:
                return new hn4(hg1.f(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535), new ck7(null, null, null, null, null, null, null, null, null, 32767), new tp6(), fv4.a);
            case 20:
                return new gi5(1);
            case 21:
                return new gi5(1);
            case 22:
                return a5a.k(Boolean.FALSE);
            case 23:
                return UUID.randomUUID();
            case 24:
                return new bb6();
            case 25:
                qv3 qv3Var = new qv3(0);
                qv3Var.a(m26.a(vz4.class), new ib4(18));
                return qv3Var.b();
            case 26:
                lc0 lc0VarA = l69.a(gr2.U);
                l69.c(lc0VarA, null);
                return lc0VarA;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return tc0.a;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return bm7.a;
            default:
                c37 c37Var = c37.e;
                rl6[] rl6VarArr = new rl6[0];
                if (r27.G("kotlin.Unit")) {
                    ev2.o("Blank serial names are prohibited");
                    return null;
                }
                if (c37Var == c37.b) {
                    ev2.o("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
                    return null;
                }
                qb1 qb1Var = new qb1("kotlin.Unit");
                return new tl6("kotlin.Unit", c37Var, qb1Var.b.size(), bt.I(rl6VarArr), qb1Var);
        }
    }

    public /* synthetic */ e04(int i, Object obj) {
        this.U = i;
    }
}
