package defpackage;

import android.os.Build;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sd2 implements z83 {
    public final /* synthetic */ int U;

    public /* synthetic */ sd2(int i) {
        this.U = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        rp1 rp1Var = null;
        switch (this.U) {
            case 0:
                tz4 tz4Var = (tz4) obj;
                tz4Var.getClass();
                tz4Var.a.W = f15.g;
                tz4Var.a(Boolean.TRUE);
                return mm7.a;
            case 1:
                tz4 tz4Var2 = (tz4) obj;
                tz4Var2.getClass();
                tz4Var2.a.W = f15.i;
                tz4Var2.a("ICON_DEFAULT");
                return mm7.a;
            case 2:
                tz4 tz4Var3 = (tz4) obj;
                tz4Var3.getClass();
                tz4Var3.a.W = f15.a;
                tz4Var3.a(0);
                return mm7.a;
            case 3:
                tz4 tz4Var4 = (tz4) obj;
                tz4Var4.getClass();
                tz4Var4.a.W = f15.a;
                tz4Var4.a(0);
                return mm7.a;
            case 4:
                return Boolean.valueOf(u69.b(obj));
            case 5:
                hc1 hc1Var = (hc1) obj;
                hc1Var.getClass();
                hc1Var.a.a0.f(ho3.g, new r8(3, rp1Var));
                return mm7.a;
            case 6:
                return Boolean.TRUE;
            case 7:
                ((mk) obj).getClass();
                vm0.a();
                ys2 ys2VarE = ts2.e(u2a.f(350, 0, null, 6), 2);
                vm0.a();
                return new bp1(ys2VarE, ts2.g(u2a.f(350, 0, null, 6), 2));
            case 8:
                y31 y31Var = (y31) obj;
                y31Var.getClass();
                k21 k21Var = y31Var.a;
                long j = k21Var.a;
                x31 x31Var = k21Var.c;
                StringBuilder sb = new StringBuilder();
                sb.append(j);
                sb.append(x31Var);
                return sb.toString();
            case 9:
                zk6 zk6Var = (zk6) obj;
                zk6Var.getClass();
                xk6.e(zk6Var, "screen_editing");
                return mm7.a;
            case 10:
                k21 k21Var2 = (k21) obj;
                k21Var2.getClass();
                List list = zk2.a;
                return hg9.g(k21Var2, zk2.a(Build.VERSION.SDK_INT >= 33, rz5.U));
            case 11:
                ((k21) obj).getClass();
                return kr2.U;
            case 12:
                ((Integer) obj).getClass();
                List list2 = uo2.a;
                return mm7.a;
            case 13:
                ((Integer) obj).getClass();
                List list3 = np2.a;
                return mm7.a;
            case 14:
                nv2 nv2Var = (nv2) obj;
                nv2Var.getClass();
                List list4 = zk2.a;
                return hg9.h(nv2Var, zk2.a(Build.VERSION.SDK_INT >= 33, rz5.U));
            case 15:
                ((nv2) obj).getClass();
                return kr2.U;
            case 16:
                bv2 bv2Var = (bv2) obj;
                bv2Var.getClass();
                return bv2Var.a;
            case 17:
                ((mk) obj).getClass();
                vm0.a();
                ys2 ys2VarE2 = ts2.e(u2a.f(350, 0, null, 6), 2);
                vm0.a();
                return new bp1(ys2VarE2, ts2.g(u2a.f(350, 0, null, 6), 2));
            case 18:
                ms1 ms1Var = (ms1) obj;
                ms1Var.getClass();
                return "[" + ms1Var + ']';
            case 19:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new ys6(absolutePath);
            case 20:
                float fB = xu9.b((((Float) obj).floatValue() - 0.15f) / 0.6f, 0.0f, 1.0f);
                return Float.valueOf(1.0f - ((3.0f - (fB * 2.0f)) * (fB * fB)));
            case 21:
                float fB2 = xu9.b((((Float) obj).floatValue() - 0.15f) / 0.6f, 0.0f, 1.0f);
                return Float.valueOf((3.0f - (fB2 * 2.0f)) * fB2 * fB2);
            case 22:
                xk6.k((zk6) obj, 0);
                return mm7.a;
            case 23:
                return obj;
            case 24:
                return mm7.a;
            case 25:
                mk mkVar = (mk) obj;
                mkVar.getClass();
                return mkVar.a(new bp1(ts2.e(u2a.f(120, 0, null, 6), 2).a(ts2.h(u2a.e(0.5f, 1500.0f, null, 4), 0.85f, 4)), ts2.g(u2a.f(80, 0, null, 6), 2)), new qt6(false, new xj1(19, (byte) (null == true ? 1 : 0))));
            case 26:
                ch5 ch5Var = (ch5) obj;
                if (ch5Var != null) {
                    return (Integer) ch5Var.V;
                }
                return null;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                synchronized (iw6.c) {
                    List list5 = iw6.i;
                    int size = list5.size();
                    for (int i = 0; i < size; i++) {
                        ((z83) list5.get(i)).n(obj);
                    }
                }
                return mm7.a;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                ((nl3) obj).getClass();
                return Boolean.TRUE;
            default:
                hc1 hc1Var2 = (hc1) obj;
                hc1Var2.getClass();
                tm3 tm3Var = (tm3) hc1Var2.b;
                List listC0 = df1.c0(tm3Var.a);
                List listC1 = df1.c0(tm3Var.b);
                hc1Var2.a(sv4.b0, new o5(tm3Var.c, null));
                hc1Var2.a(hu4.b0, new t23(listC0, rp1Var, 5));
                hc1Var2.a(fa6.f0, new vm3(listC1, rp1Var, null == true ? 1 : 0));
                hc1Var2.a(ro3.p0, new vm3(listC1, rp1Var, true ? 1 : 0));
                return mm7.a;
        }
    }

    public /* synthetic */ sd2(int i, Object obj) {
        this.U = i;
    }
}
