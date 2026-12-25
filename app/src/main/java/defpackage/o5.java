package defpackage;

import android.os.Build;
import android.util.Log;
import android.view.Window;
import com.pryshedko.mtisland.service.NotificationService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o5 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ boolean Z;
    public /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(rp1 rp1Var, yo7 yo7Var, boolean z) {
        super(2, rp1Var);
        this.Y = 16;
        this.a0 = yo7Var;
        this.Z = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 1:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 2:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 3:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 4:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 5:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 6:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((o5) v((rp1) obj2, bool)).x(mm7Var);
                break;
            case 7:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 8:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 9:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 10:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 11:
                ((o5) v((rp1) obj2, (no3) obj)).x(mm7Var);
                break;
            case 12:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 13:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                ((o5) v((rp1) obj2, bool2)).x(mm7Var);
                break;
            case 14:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 15:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 16:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            default:
                ((o5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new o5((r5) this.a0, this.Z, rp1Var, 0);
            case 1:
                return new o5((j6) this.a0, this.Z, rp1Var, 1);
            case 2:
                return new o5((q6) this.a0, this.Z, rp1Var, 2);
            case 3:
                return new o5((z6) this.a0, this.Z, rp1Var, 3);
            case 4:
                return new o5((b8) this.a0, this.Z, rp1Var, 4);
            case 5:
                return new o5((l8) this.a0, this.Z, rp1Var, 5);
            case 6:
                o5 o5Var = new o5((xg7) this.a0, rp1Var, 6);
                o5Var.Z = ((Boolean) obj).booleanValue();
                return o5Var;
            case 7:
                return new o5((ya1) this.a0, this.Z, rp1Var, 7);
            case 8:
                return new o5((cb1) this.a0, this.Z, rp1Var, 8);
            case 9:
                return new o5((zo2) this.a0, this.Z, rp1Var, 9);
            case 10:
                return new o5((ln2) this.a0, this.Z, rp1Var, 10);
            case 11:
                o5 o5Var2 = new o5(this.Z, rp1Var);
                o5Var2.a0 = obj;
                return o5Var2;
            case 12:
                return new o5((x55) this.a0, this.Z, rp1Var, 12);
            case 13:
                o5 o5Var3 = new o5((NotificationService) this.a0, rp1Var, 13);
                o5Var3.Z = ((Boolean) obj).booleanValue();
                return o5Var3;
            case 14:
                return new o5((wg6) this.a0, this.Z, rp1Var, 14);
            case 15:
                return new o5((Window) this.a0, this.Z, rp1Var, 15);
            case 16:
                return new o5(rp1Var, (yo7) this.a0, this.Z);
            default:
                return new o5((rx7) this.a0, this.Z, rp1Var, 17);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object value;
        Object value2;
        int i = 1;
        switch (this.Y) {
            case 0:
                fy9.e(obj);
                tz6 tz6Var = ((r5) this.a0).f;
                l5 l5VarA = l5.a((l5) tz6Var.getValue(), this.Z, null, 2);
                tz6Var.getClass();
                tz6Var.l(null, l5VarA);
                return mm7.a;
            case 1:
                fy9.e(obj);
                j6 j6Var = (j6) this.a0;
                j6Var.e.m().j0(j6Var.w, this.Z);
                return mm7.a;
            case 2:
                fy9.e(obj);
                q6 q6Var = (q6) this.a0;
                q6Var.e.m().j0(q6Var.w, this.Z);
                return mm7.a;
            case 3:
                fy9.e(obj);
                z6 z6Var = (z6) this.a0;
                z6Var.e.m().j0(z6Var.w, this.Z);
                return mm7.a;
            case 4:
                fy9.e(obj);
                b8 b8Var = (b8) this.a0;
                b8Var.e.m().j0(b8Var.w, this.Z);
                return mm7.a;
            case 5:
                fy9.e(obj);
                l8 l8Var = (l8) this.a0;
                l8Var.e.m().j0(l8Var.w, this.Z);
                return mm7.a;
            case 6:
                fy9.e(obj);
                if (!this.Z) {
                    ((xg7) this.a0).a();
                }
                return mm7.a;
            case 7:
                fy9.e(obj);
                tz6 tz6Var2 = ((ya1) this.a0).g;
                xa1 xa1VarA = xa1.a((xa1) tz6Var2.getValue(), this.Z, null, 2);
                tz6Var2.getClass();
                tz6Var2.l(null, xa1VarA);
                return mm7.a;
            case 8:
                fy9.e(obj);
                tz6 tz6Var3 = ((cb1) this.a0).g;
                ab1 ab1VarA = ab1.a((ab1) tz6Var3.getValue(), this.Z, null, 2);
                tz6Var3.getClass();
                tz6Var3.l(null, ab1VarA);
                return mm7.a;
            case 9:
                fy9.e(obj);
                zo2 zo2Var = (zo2) this.a0;
                boolean z = this.Z;
                tz6 tz6Var4 = zo2Var.h;
                do {
                    value = tz6Var4.getValue();
                } while (!tz6Var4.j(value, ru2.a((ru2) value, z, 0, 0, null, 14)));
                return mm7.a;
            case 10:
                fy9.e(obj);
                ln2 ln2Var = (ln2) this.a0;
                boolean z2 = this.Z;
                tz6 tz6Var5 = ln2Var.h;
                do {
                    value2 = tz6Var5.getValue();
                } while (!tz6Var5.j(value2, ru2.a((ru2) value2, z2, 0, 0, null, 14)));
                return mm7.a;
            case 11:
                no3 no3Var = (no3) this.a0;
                fy9.e(obj);
                no3Var.f.a(zm3.c, new so0(i, this.Z));
                return mm7.a;
            case 12:
                fy9.e(obj);
                ((x55) this.a0).n(Boolean.valueOf(this.Z));
                return mm7.a;
            case 13:
                boolean z3 = this.Z;
                fy9.e(obj);
                ((NotificationService) this.a0).m0 = z3;
                return mm7.a;
            case 14:
                fy9.e(obj);
                tz6 tz6Var6 = ((wg6) this.a0).e;
                vg6 vg6VarA = vg6.a((vg6) tz6Var6.getValue(), this.Z, null, 2);
                tz6Var6.getClass();
                tz6Var6.l(null, vg6VarA);
                return mm7.a;
            case 15:
                fy9.e(obj);
                Window window = (Window) this.a0;
                window.getDecorView().getClass();
                e26 bz7Var = Build.VERSION.SDK_INT >= 35 ? new bz7(window) : new e26(window);
                boolean z4 = !this.Z;
                bz7Var.x(z4);
                bz7Var.w(z4);
                return mm7.a;
            case 16:
                fy9.e(obj);
                if (!((yo7) this.a0).h.b()) {
                    ci0 ci0VarA = ((yo7) this.a0).a.a();
                    boolean z5 = this.Z;
                    cf0 cf0Var = ci0VarA.Y;
                    synchronized (cf0Var.q) {
                        cf0Var.r = z5;
                    }
                } else if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "UseCaseCamera is closed before setActiveResumeMode, skipping setup.");
                }
                return mm7.a;
            default:
                fy9.e(obj);
                tz6 tz6Var7 = ((rx7) this.a0).j;
                eb1 eb1VarA = eb1.a((eb1) tz6Var7.getValue(), this.Z, null, 5);
                tz6Var7.getClass();
                tz6Var7.l(null, eb1VarA);
                return mm7.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o5(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o5(Object obj, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
        this.Z = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(boolean z, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 11;
        this.Z = z;
    }
}
