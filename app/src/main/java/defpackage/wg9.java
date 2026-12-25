package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import android.view.View;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wg9 {
    public static final void a(bp5 bp5Var, q05 q05Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        q05Var.getClass();
        ra3Var.c0(-1421967503);
        int i2 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                bp5Var = (bp5) fz8.c(m26.a(bp5.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
            }
            int i4 = i2 & (-15);
            ra3Var.q();
            xl4.b(bp5Var.c, q05Var, ra3Var, i4 & 112);
            boolean zH = ra3Var.h(bp5Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new yo5(bp5Var, i3);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(680435196, new zo5(bp5Var, i3), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ap5(bp5Var, q05Var, i, i3);
        }
    }

    public static final void b(int i, float f, ra3 ra3Var, int i2) {
        ra3Var.c0(1581995557);
        int i3 = (ra3Var.d(i) ? 4 : 2) | i2;
        int i4 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            s86 s86VarC = t86.c(40.0f, 40.0f, 40.0f, 40.0f);
            lu4 lu4VarB = t18.b(f, nt6.c(iu4.b, 1.0f), false);
            float f2 = et1.b;
            lu4 lu4VarD = s27.d(ln8.e(ze9.m(lu4VarB, f2, 0.0f, f2, 0.0f, 10), s86VarC), 2.0f, ((hn4) ra3Var.j(jn4.a)).a.A, s86VarC);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            e5a.b(r89.b(i, ra3Var, i3 & 14), "", nt6.c, null, null, 0.0f, null, ra3Var, 440, 120);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new oh3(i, f, i2, i4);
        }
    }

    public static i86 c(vi0 vi0Var) {
        vi0Var.getClass();
        int i = Build.VERSION.SDK_INT;
        i86 i86Var = null;
        if (i >= 33) {
            CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES;
            key.getClass();
            DynamicRangeProfiles dynamicRangeProfilesD = vl2.d(((if0) vi0Var).c(key));
            if (dynamicRangeProfilesD != null) {
                if (i < 33) {
                    e83.f(j33.m(i, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher. is not supported on API ", " (requires API 33)"));
                    return null;
                }
                i86Var = new i86(24, new zl2(dynamicRangeProfilesD));
            }
        }
        return i86Var == null ? am2.a : i86Var;
    }

    public static final lr5 d(View view) {
        lr5 lr5Var = (lr5) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (lr5Var != null) {
            return lr5Var;
        }
        lr5 lr5Var2 = new lr5();
        view.setTag(R.id.pooling_container_listener_holder_tag, lr5Var2);
        return lr5Var2;
    }
}
