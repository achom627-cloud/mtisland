package defpackage;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.SystemClock;
import androidx.camera.camera2.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import com.pryshedko.mtisland.model.room.MIRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vu1 implements hx5 {
    public final /* synthetic */ int a;
    public final Object b;
    public final int c;
    public final Object d;

    public /* synthetic */ vu1(int i, Object obj, Object obj2, int i2) {
        this.a = i2;
        this.b = obj;
        this.d = obj2;
        this.c = i;
    }

    private final Object a() {
        zu1 zu1Var = (zu1) this.d;
        yu1 yu1Var = (yu1) this.b;
        int i = this.c;
        switch (i) {
            case 0:
                ra6 ra6Var = zu1Var.a;
                es esVar = (es) yu1Var.D.get();
                MIRepository mIRepository = (MIRepository) yu1Var.u.get();
                sd6 sd6Var = (sd6) yu1Var.E.get();
                dk5 dk5Var = (dk5) yu1Var.F.get();
                ra6Var.getClass();
                esVar.getClass();
                mIRepository.getClass();
                sd6Var.getClass();
                dk5Var.getClass();
                x4 x4Var = new x4();
                ws9.a(new l5());
                Object objA = ra6Var.a("card_id_argument");
                if (objA == null) {
                    ev2.r("Required value was null.");
                    throw null;
                }
                ((Number) objA).longValue();
                Object objA2 = ra6Var.a("shortcut_id_argument");
                if (objA2 != null) {
                    ((Number) objA2).longValue();
                    return x4Var;
                }
                ev2.r("Required value was null.");
                throw null;
            case 1:
                ra6 ra6Var2 = zu1Var.a;
                es esVar2 = (es) yu1Var.D.get();
                MIRepository mIRepository2 = (MIRepository) yu1Var.u.get();
                return new r5(esVar2, (dk5) yu1Var.F.get(), ra6Var2, (sd6) yu1Var.E.get(), mIRepository2);
            case 2:
                ra6 ra6Var3 = zu1Var.a;
                MIRepository mIRepository3 = (MIRepository) yu1Var.u.get();
                es esVar3 = (es) yu1Var.D.get();
                dk5 dk5Var2 = (dk5) yu1Var.F.get();
                fh1 fh1Var = (fh1) yu1Var.H.get();
                sd6 sd6Var2 = (sd6) yu1Var.E.get();
                h72 h72Var = (h72) yu1Var.t.get();
                return new e6(esVar3, fh1Var, (g32) yu1Var.x.get(), (b52) yu1Var.w.get(), (s62) yu1Var.I.get(), h72Var, dk5Var2, ra6Var3, sd6Var2, mIRepository3);
            case 3:
                ra6 ra6Var4 = zu1Var.a;
                MIRepository mIRepository4 = (MIRepository) yu1Var.u.get();
                es esVar4 = (es) yu1Var.D.get();
                fh1 fh1Var2 = (fh1) yu1Var.H.get();
                g32 g32Var = (g32) yu1Var.x.get();
                h72 h72Var2 = (h72) yu1Var.t.get();
                return new j6(esVar4, fh1Var2, g32Var, (b52) yu1Var.w.get(), (s62) yu1Var.I.get(), h72Var2, ra6Var4, mIRepository4);
            case 4:
                return new n6(zu1Var.a, (MIRepository) yu1Var.u.get(), (es) yu1Var.D.get(), (fh1) yu1Var.H.get(), (sd6) yu1Var.E.get(), (g32) yu1Var.x.get(), (h72) yu1Var.t.get(), (s62) yu1Var.I.get(), (b52) yu1Var.w.get());
            case 5:
                return new q6(zu1Var.a, (MIRepository) yu1Var.u.get(), (es) yu1Var.D.get(), (fh1) yu1Var.H.get(), (sd6) yu1Var.E.get(), (g32) yu1Var.x.get(), (h72) yu1Var.t.get(), (s62) yu1Var.I.get(), (b52) yu1Var.w.get());
            case 6:
                ra6 ra6Var5 = zu1Var.a;
                es esVar5 = (es) yu1Var.D.get();
                MIRepository mIRepository5 = (MIRepository) yu1Var.u.get();
                dk5 dk5Var3 = (dk5) yu1Var.F.get();
                sd6 sd6Var3 = (sd6) yu1Var.E.get();
                fh1 fh1Var3 = (fh1) yu1Var.H.get();
                g32 g32Var2 = (g32) yu1Var.x.get();
                h72 h72Var3 = (h72) yu1Var.t.get();
                return new x6(esVar5, fh1Var3, g32Var2, (b52) yu1Var.w.get(), (s62) yu1Var.I.get(), h72Var3, dk5Var3, ra6Var5, sd6Var3, mIRepository5);
            case 7:
                ra6 ra6Var6 = zu1Var.a;
                MIRepository mIRepository6 = (MIRepository) yu1Var.u.get();
                es esVar6 = (es) yu1Var.D.get();
                dk5 dk5Var4 = (dk5) yu1Var.F.get();
                fh1 fh1Var4 = (fh1) yu1Var.H.get();
                sd6 sd6Var4 = (sd6) yu1Var.E.get();
                g32 g32Var3 = (g32) yu1Var.x.get();
                h72 h72Var4 = (h72) yu1Var.t.get();
                return new z6(esVar6, fh1Var4, g32Var3, (b52) yu1Var.w.get(), (s62) yu1Var.I.get(), h72Var4, dk5Var4, ra6Var6, sd6Var4, mIRepository6);
            case 8:
                ra6 ra6Var7 = zu1Var.a;
                es esVar7 = (es) yu1Var.D.get();
                MIRepository mIRepository7 = (MIRepository) yu1Var.u.get();
                fh1 fh1Var5 = (fh1) yu1Var.H.get();
                g32 g32Var4 = (g32) yu1Var.x.get();
                h72 h72Var5 = (h72) yu1Var.t.get();
                return new j7(esVar7, fh1Var5, g32Var4, (b52) yu1Var.w.get(), (s62) yu1Var.I.get(), h72Var5, ra6Var7, mIRepository7);
            case 9:
                return new w7(zu1Var.a, (es) yu1Var.D.get(), (MIRepository) yu1Var.u.get(), (fh1) yu1Var.H.get(), (g32) yu1Var.x.get(), (v22) yu1Var.C.get(), (h72) yu1Var.t.get(), (s62) yu1Var.I.get(), (b52) yu1Var.w.get());
            case 10:
                ra6 ra6Var8 = zu1Var.a;
                MIRepository mIRepository8 = (MIRepository) yu1Var.u.get();
                es esVar8 = (es) yu1Var.D.get();
                dk5 dk5Var5 = (dk5) yu1Var.F.get();
                fh1 fh1Var6 = (fh1) yu1Var.H.get();
                sd6 sd6Var5 = (sd6) yu1Var.E.get();
                g32 g32Var5 = (g32) yu1Var.x.get();
                h72 h72Var6 = (h72) yu1Var.t.get();
                return new b8(esVar8, fh1Var6, g32Var5, (b52) yu1Var.w.get(), (s62) yu1Var.I.get(), h72Var6, dk5Var5, ra6Var8, sd6Var5, mIRepository8);
            case 11:
                return new l8(zu1Var.a, (MIRepository) yu1Var.u.get(), (es) yu1Var.D.get(), (fh1) yu1Var.H.get(), (sd6) yu1Var.E.get(), (g32) yu1Var.x.get(), (h72) yu1Var.t.get(), (s62) yu1Var.I.get(), (b52) yu1Var.w.get());
            case 12:
                return new k00();
            case 13:
                ((sd6) yu1Var.E.get()).getClass();
                wd0 wd0Var = new wd0();
                ws9.a(Boolean.FALSE);
                return wd0Var;
            case 14:
                return new bp0((sy1) yu1Var.s.get(), (b52) yu1Var.w.get(), (g32) yu1Var.x.get(), (be6) yu1Var.K.get());
            case 15:
                return new xx0((sy1) yu1Var.s.get(), (v22) yu1Var.C.get(), (b52) yu1Var.w.get(), (g32) yu1Var.x.get(), (c82) yu1Var.J.get(), (be6) yu1Var.K.get());
            case 16:
                return new h01((sy1) yu1Var.s.get(), (es) yu1Var.D.get());
            case 17:
                return new p51((es) yu1Var.D.get(), (MIRepository) yu1Var.u.get(), (fh1) yu1Var.H.get(), (dk5) yu1Var.F.get(), (h72) yu1Var.t.get(), (g32) yu1Var.x.get());
            case 18:
                return new p61(zu1Var.a, (fh1) yu1Var.H.get(), (dk5) yu1Var.F.get(), (MIRepository) yu1Var.u.get(), (es) yu1Var.D.get());
            case 19:
                return new c71(zu1Var.a, (MIRepository) yu1Var.u.get(), (es) yu1Var.D.get());
            case 20:
                return new k81((fh1) yu1Var.H.get(), (MIRepository) yu1Var.u.get(), (b52) yu1Var.w.get(), (s62) yu1Var.I.get(), (sy1) yu1Var.s.get());
            case 21:
                return new ya1(zu1Var.a, (sd6) yu1Var.E.get(), (es) yu1Var.D.get(), (h72) yu1Var.t.get());
            case 22:
                ra6 ra6Var9 = zu1Var.a;
                sd6 sd6Var6 = (sd6) yu1Var.E.get();
                return new cb1((es) yu1Var.D.get(), (dk5) yu1Var.F.get(), ra6Var9, sd6Var6, (MIRepository) yu1Var.u.get());
            case 23:
                return new cg1(zu1Var.a);
            case 24:
                return new xr1(zu1Var.a, (fh1) yu1Var.H.get(), (MIRepository) yu1Var.u.get(), (es) yu1Var.D.get());
            case 25:
                return new r82((v22) yu1Var.C.get());
            case 26:
                return new sl2((es) yu1Var.D.get(), (MIRepository) yu1Var.u.get(), (sy1) yu1Var.s.get(), (g32) yu1Var.x.get());
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return new ln2((s62) yu1Var.I.get(), (b52) yu1Var.w.get(), (MIRepository) yu1Var.u.get(), (es) yu1Var.D.get(), (g32) yu1Var.x.get());
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return new tn2((v22) yu1Var.C.get(), (c82) yu1Var.J.get(), (be6) yu1Var.K.get(), (AppWidgetManager) yu1Var.L.get());
            case 29:
                return new eo2((v22) yu1Var.C.get(), (b52) yu1Var.w.get(), (sd6) yu1Var.E.get(), zu1Var.a, (c82) yu1Var.J.get(), (yc2) yu1Var.o.get(), (be6) yu1Var.K.get());
            case 30:
                return new jo2(zu1Var.a, (v22) yu1Var.C.get(), (b52) yu1Var.w.get(), (c82) yu1Var.J.get());
            case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                return new zo2((MIRepository) yu1Var.u.get(), (s62) yu1Var.I.get(), (b52) yu1Var.w.get(), (g32) yu1Var.x.get());
            case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                return new av2(zu1Var.a, (g32) yu1Var.x.get(), (s62) yu1Var.I.get(), (b52) yu1Var.w.get(), (MIRepository) yu1Var.u.get(), (es) yu1Var.D.get(), (be6) yu1Var.K.get(), (sy1) yu1Var.s.get(), (v22) yu1Var.C.get());
            case 33:
                return new cw2((s62) yu1Var.I.get(), (g32) yu1Var.x.get());
            case 34:
                return new qc3(zu1Var.a, (sy1) yu1Var.s.get(), (sd6) yu1Var.E.get(), (g32) yu1Var.x.get(), (h72) yu1Var.t.get(), (sy1) yu1Var.s.get(), (MIRepository) yu1Var.u.get(), (AppWidgetHost) yu1Var.M.get(), (tx7) zu1Var.K.get(), (es) yu1Var.D.get());
            case 35:
                fa6 fa6Var = zu1Var.b;
                Context context = yu1Var.b.U;
                h72 h72Var7 = (h72) yu1Var.t.get();
                AppWidgetManager appWidgetManager = (AppWidgetManager) yu1Var.L.get();
                h72Var7.getClass();
                appWidgetManager.getClass();
                return new tx7(context, h72Var7, appWidgetManager);
            case 36:
                return new qd3((sy1) yu1Var.s.get(), (g32) yu1Var.x.get(), (h72) yu1Var.t.get(), (sy1) yu1Var.s.get());
            case 37:
                return new qh3(zu1Var.a);
            case 38:
                return new sh3(zu1Var.a);
            case 39:
                return new vi3((sy1) yu1Var.s.get());
            case 40:
                return new dr3(zu1Var.a);
            case 41:
                return new xj4((v22) yu1Var.C.get(), (b52) yu1Var.w.get(), (g32) yu1Var.x.get(), (fy3) yu1Var.R.get(), (x30) yu1Var.S.get(), (fh1) yu1Var.H.get());
            case 42:
                return new al4((MIRepository) yu1Var.u.get(), (h72) yu1Var.t.get(), (s62) yu1Var.I.get(), (d12) yu1Var.z.get(), (v22) yu1Var.C.get(), (g32) yu1Var.x.get());
            case 43:
                return new bx4((sy1) yu1Var.s.get(), (h72) yu1Var.t.get());
            case 44:
                return new q65(yu1Var.b.U, (j55) yu1Var.B.get(), (h72) yu1Var.t.get(), (sy1) yu1Var.s.get());
            case 45:
                return new m85((sy1) yu1Var.s.get(), (g32) yu1Var.x.get(), (d12) yu1Var.z.get(), (s62) yu1Var.I.get(), (b52) yu1Var.w.get(), (MIRepository) yu1Var.u.get(), (es) yu1Var.D.get(), (ir6) yu1Var.v.get());
            case 46:
                return new zb5(zu1Var.a, (fh1) yu1Var.H.get(), (MIRepository) yu1Var.u.get());
            case 47:
                return new bp5(zu1Var.a);
            case 48:
                return new et5((be6) yu1Var.K.get(), (sy1) yu1Var.s.get());
            case 49:
                return new tu5(zu1Var.a);
            case 50:
                return new yv5(zu1Var.a, (v22) yu1Var.C.get(), (c82) yu1Var.J.get(), (sy1) yu1Var.s.get(), (b52) yu1Var.w.get(), (be6) yu1Var.K.get());
            case 51:
                c82 c82Var = (c82) yu1Var.J.get();
                be6 be6Var = (be6) yu1Var.K.get();
                c82Var.getClass();
                be6Var.getClass();
                ce6 ce6Var = new ce6();
                es9.b(0, 7, null);
                return ce6Var;
            case 52:
                return new je6(zu1Var.a, (sd6) yu1Var.E.get(), (fh1) yu1Var.H.get(), (g32) yu1Var.x.get());
            case 53:
                return new wg6(zu1Var.a, (MIRepository) yu1Var.u.get(), (sd6) yu1Var.E.get(), (es) yu1Var.D.get());
            case 54:
                return new wn6(yu1Var.b.U, (v22) yu1Var.C.get(), (g32) yu1Var.x.get(), (be6) yu1Var.K.get(), (bn6) yu1Var.T.get());
            case 55:
                return new fo6((b52) yu1Var.w.get(), (ir6) yu1Var.v.get());
            case 56:
                return new c17((b52) yu1Var.w.get(), (ir6) yu1Var.v.get(), (sy1) yu1Var.s.get(), (be6) yu1Var.K.get());
            case 57:
                return new b47((x30) yu1Var.S.get());
            case 58:
                return new ne7(zu1Var.a, (fh1) yu1Var.H.get(), (MIRepository) yu1Var.u.get());
            case 59:
                return new uf7((v22) yu1Var.C.get(), (g32) yu1Var.x.get());
            case 60:
                return new en7((x30) yu1Var.S.get(), (g32) yu1Var.x.get(), (fy3) yu1Var.R.get());
            case 61:
                return new rx7(zu1Var.a, (sd6) yu1Var.E.get(), (tx7) zu1Var.K.get(), (h72) yu1Var.t.get(), (v22) yu1Var.C.get(), (dk5) yu1Var.F.get(), (AppWidgetManager) yu1Var.L.get(), (AppWidgetHost) yu1Var.M.get(), (fh1) yu1Var.H.get());
            default:
                throw new AssertionError(i);
        }
    }

    @Override // defpackage.ix5
    public final Object get() {
        Object qx0Var;
        Object pp4Var;
        Object qi0Var;
        Object xp7Var;
        Object gg3Var;
        Object h57Var;
        int i = 2;
        int i2 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                wu1 wu1Var = (wu1) this.d;
                yu1 yu1Var = (yu1) this.b;
                int i4 = this.c;
                switch (i4) {
                    case 0:
                        tm9 tm9Var = wu1Var.a;
                        y37 y37VarA = e7a.a();
                        da2 da2Var = af2.a;
                        return l69.a(e69.h(y37VarA, o92.W));
                    case 1:
                        k6a k6aVar = wu1Var.b;
                        gr1 gr1Var = (gr1) wu1Var.i.get();
                        pp4 pp4Var2 = (pp4) wu1Var.j.get();
                        n03 n03Var = (n03) wu1Var.k.get();
                        xv7 xv7Var = (xv7) wu1Var.l.get();
                        z70 z70Var = (z70) wu1Var.m.get();
                        sy1 sy1Var = (sy1) yu1Var.s.get();
                        h72 h72Var = (h72) yu1Var.t.get();
                        b52 b52Var = (b52) yu1Var.w.get();
                        g32 g32Var = (g32) yu1Var.x.get();
                        d12 d12Var = (d12) yu1Var.z.get();
                        MIRepository mIRepository = (MIRepository) yu1Var.u.get();
                        es esVar = (es) yu1Var.D.get();
                        w80 w80Var = (w80) wu1Var.n.get();
                        pw5 pw5Var = (pw5) yu1Var.U.get();
                        vd1 vd1Var = (vd1) yu1Var.V.get();
                        ce0 ce0Var = (ce0) yu1Var.W.get();
                        f85 f85Var = (f85) yu1Var.X.get();
                        fh1 fh1Var = (fh1) yu1Var.H.get();
                        be6 be6Var = (be6) yu1Var.K.get();
                        AppWidgetHost appWidgetHost = (AppWidgetHost) yu1Var.M.get();
                        AppWidgetManager appWidgetManager = (AppWidgetManager) yu1Var.L.get();
                        fx7 fx7Var = (fx7) wu1Var.o.get();
                        gr1Var.getClass();
                        pp4Var2.getClass();
                        n03Var.getClass();
                        xv7Var.getClass();
                        z70Var.getClass();
                        sy1Var.getClass();
                        h72Var.getClass();
                        b52Var.getClass();
                        g32Var.getClass();
                        d12Var.getClass();
                        mIRepository.getClass();
                        esVar.getClass();
                        w80Var.getClass();
                        pw5Var.getClass();
                        vd1Var.getClass();
                        ce0Var.getClass();
                        f85Var.getClass();
                        fh1Var.getClass();
                        be6Var.getClass();
                        appWidgetHost.getClass();
                        appWidgetManager.getClass();
                        fx7Var.getClass();
                        qx0Var = new qx0(gr1Var, pp4Var2, n03Var, xv7Var, z70Var, sy1Var, h72Var, b52Var, g32Var, d12Var, mIRepository, esVar, w80Var, pw5Var, vd1Var, ce0Var, f85Var, fh1Var, be6Var, appWidgetHost, appWidgetManager, fx7Var);
                        return qx0Var;
                    case 2:
                        tm9 tm9Var2 = wu1Var.c;
                        Context context = yu1Var.b.U;
                        MIRepository mIRepository2 = (MIRepository) yu1Var.u.get();
                        mIRepository2.getClass();
                        pp4Var = new pp4(context, mIRepository2);
                        return pp4Var;
                    case 3:
                        tm9 tm9Var3 = wu1Var.d;
                        return new n03(yu1Var.b.U);
                    case 4:
                        cn2 cn2Var = wu1Var.e;
                        return new xv7(yu1Var.b.U);
                    case 5:
                        tm9 tm9Var4 = wu1Var.f;
                        Context context2 = yu1Var.b.U;
                        v22 v22Var = (v22) yu1Var.C.get();
                        v22Var.getClass();
                        pp4Var = new z70(context2, v22Var);
                        return pp4Var;
                    case 6:
                        Context context3 = yu1Var.b.U;
                        gr1 gr1Var2 = (gr1) wu1Var.i.get();
                        s62 s62Var = (s62) yu1Var.I.get();
                        be6 be6Var2 = (be6) yu1Var.K.get();
                        gr1Var2.getClass();
                        s62Var.getClass();
                        be6Var2.getClass();
                        return new w80(context3, gr1Var2, s62Var, be6Var2);
                    case 7:
                        Context context4 = yu1Var.b.U;
                        gr1 gr1Var3 = (gr1) wu1Var.i.get();
                        h72 h72Var2 = (h72) yu1Var.t.get();
                        AppWidgetHost appWidgetHost2 = (AppWidgetHost) yu1Var.M.get();
                        AppWidgetManager appWidgetManager2 = (AppWidgetManager) yu1Var.L.get();
                        gr1Var3.getClass();
                        h72Var2.getClass();
                        appWidgetHost2.getClass();
                        appWidgetManager2.getClass();
                        qx0Var = new fx7(gr1Var3, context4, h72Var2, appWidgetHost2, appWidgetManager2);
                        return qx0Var;
                    case 8:
                        tm9 tm9Var5 = wu1Var.g;
                        return new dt7(yu1Var.b.U, false);
                    case 9:
                        return new ed0(yu1Var.b.U);
                    default:
                        throw new AssertionError(i4);
                }
            case 1:
                return a();
            case 2:
                av1 av1Var = (av1) this.b;
                bv1 bv1Var = (bv1) this.d;
                int i5 = this.c;
                switch (i5) {
                    case 0:
                        v2 v2Var = bv1Var.a;
                        v2Var.getClass();
                        qi0Var = new qi0(v2Var, (xp7) bv1Var.H.get(), (mi0) bv1Var.F.get(), (gh0) bv1Var.I.get(), (cq7) bv1Var.k.get(), (bk0) bv1Var.y.get());
                        return qi0Var;
                    case 1:
                        xo xoVar = av1Var.a;
                        xo xoVar2 = av1Var.a;
                        cj0 cj0Var = (cj0) xoVar.c;
                        xi9.c(cj0Var);
                        lh0 lh0Var = (lh0) xoVar2.e;
                        xi9.c(lh0Var);
                        ds1 ds1Var = new ds1(i2, av1Var, bv1Var);
                        f18 f18Var = (f18) bv1Var.f.get();
                        hj4 hj4Var = (hj4) bv1Var.n.get();
                        bj5 bj5Var = new bj5(2);
                        bj5Var.a(bv1Var.p.get());
                        bj5Var.a(bv1Var.r.get());
                        bj5Var.a(bv1Var.s.get());
                        bj5Var.a(bv1Var.l.get());
                        bj5Var.a(bv1Var.t.get());
                        bj5Var.a(bv1Var.q.get());
                        bj5Var.a(bv1Var.n.get());
                        bj5Var.a(bv1Var.u.get());
                        bj5Var.a(bv1Var.v.get());
                        ArrayList arrayList = bj5Var.a;
                        Set setSingleton = arrayList.isEmpty() ? Collections.EMPTY_SET : arrayList.size() == 1 ? Collections.singleton(arrayList.get(0)) : Collections.unmodifiableSet(new HashSet(arrayList));
                        we0 we0Var = (we0) bv1Var.x.get();
                        bk0 bk0Var = (bk0) bv1Var.y.get();
                        pb2 pb2Var = bv1Var.z;
                        hx5 hx5Var = bv1Var.k;
                        hx5 hx5Var2 = bv1Var.F;
                        yr2 yr2Var = (yr2) bv1Var.D.get();
                        bj0 bj0Var = (bj0) bv1Var.e.get();
                        ol0 ol0Var = (ol0) xoVar2.f;
                        zh0 zh0Var = (zh0) bv1Var.G.get();
                        Context context5 = (Context) xoVar2.a;
                        xp7Var = new xp7(cj0Var, lh0Var, ds1Var, f18Var, hj4Var, setSingleton, we0Var, bk0Var, pb2Var, hx5Var, hx5Var2, yr2Var, bj0Var, ol0Var, zh0Var, context5, cf2.g.r(context5));
                        return xp7Var;
                    case 2:
                        bj0 bj0Var2 = (bj0) bv1Var.e.get();
                        bj0Var2.getClass();
                        return new g18(bj0Var2);
                    case 3:
                        v2 v2Var2 = bv1Var.a;
                        v2Var2.getClass();
                        return new bj0(v2Var2, (vi0) bv1Var.d.get());
                    case 4:
                        cj0 cj0Var2 = (cj0) av1Var.a.c;
                        xi9.c(cj0Var2);
                        v2 v2Var3 = bv1Var.a;
                        v2Var3.getClass();
                        return oh0.b(cj0Var2.b(), v2Var3.b);
                    case 5:
                        return new hj4((vi0) bv1Var.d.get(), (pz6) bv1Var.l.get(), (cq7) bv1Var.k.get(), (yh1) bv1Var.m.get());
                    case 6:
                        bj0 bj0Var3 = (bj0) bv1Var.e.get();
                        tj0 tj0Var = (tj0) bv1Var.j.get();
                        tj0Var.getClass();
                        return new pz6(bj0Var3, (xc2.a().b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) == null && !tj0Var.a().a(ImageCaptureFailWithAutoFlashQuirk.class)) ? tm9.Z : fa6.V, (cq7) bv1Var.k.get());
                    case 7:
                        return new tj0((vi0) bv1Var.d.get(), (n17) bv1Var.i.get());
                    case 8:
                        return new n17((StreamConfigurationMap) bv1Var.g.get(), (ne5) bv1Var.h.get());
                    case 9:
                        vi0 vi0Var = (vi0) bv1Var.d.get();
                        if (vi0Var == null) {
                            return null;
                        }
                        CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key.getClass();
                        return (StreamConfigurationMap) ((if0) vi0Var).c(key);
                    case 10:
                        vi0 vi0Var2 = (vi0) bv1Var.d.get();
                        return new ne5(vi0Var2);
                    case 11:
                        v2 v2Var4 = bv1Var.a;
                        v2Var4.getClass();
                        Executor executor = ((cw) av1Var.a.b).a;
                        executor.getClass();
                        zq1 zq1VarB = jv9.b(executor);
                        xp7Var = new cq7(l69.a(e69.h(e7a.a(), zq1VarB).F(new cr1("CXCP-UseCase-" + v2Var4.b))), executor, zq1VarB);
                        return xp7Var;
                    case 12:
                        return new yh1();
                    case 13:
                        return new vt2((xt2) bv1Var.o.get());
                    case 14:
                        return new xt2((bj0) bv1Var.e.get(), (cq7) bv1Var.k.get(), (yh1) bv1Var.m.get());
                    case 15:
                        bj0 bj0Var4 = (bj0) bv1Var.e.get();
                        pz6 pz6Var = (pz6) bv1Var.l.get();
                        cq7 cq7Var = (cq7) bv1Var.k.get();
                        ch7 ch7Var = (ch7) bv1Var.q.get();
                        tj0 tj0Var2 = (tj0) bv1Var.j.get();
                        tj0Var2.getClass();
                        qi0Var = new l03(bj0Var4, pz6Var, cq7Var, ch7Var, tj0Var2.a().a(TorchFlashRequiredFor3aUpdateQuirk.class) ? z09.c0 : ro3.o0);
                        return qi0Var;
                    case 16:
                        return new ch7((bj0) bv1Var.e.get(), (pz6) bv1Var.l.get(), (cq7) bv1Var.k.get());
                    case 17:
                        bj0 bj0Var5 = (bj0) bv1Var.e.get();
                        tj0 tj0Var3 = (tj0) bv1Var.j.get();
                        tj0Var3.getClass();
                        xp7Var = new k43(bj0Var5, tj0Var3.a().a(AfRegionFlipHorizontallyQuirk.class) ? hu4.Y : m7a.e0, (pz6) bv1Var.l.get(), (cq7) bv1Var.k.get(), bv1Var.b());
                        return xp7Var;
                    case 18:
                        return new h17((l03) bv1Var.r.get(), (cq7) bv1Var.k.get());
                    case 19:
                        return new nt7();
                    case 20:
                        return new c18(bv1Var.b());
                    case 21:
                        xe0 xe0Var = (xe0) bv1Var.w.get();
                        cq7 cq7Var2 = (cq7) bv1Var.k.get();
                        yh1 yh1Var = (yh1) bv1Var.m.get();
                        xe0Var.getClass();
                        cq7Var2.getClass();
                        yh1Var.getClass();
                        xp7Var = new we0(xe0Var, cq7Var2, yh1Var);
                        return xp7Var;
                    case 22:
                        return new xe0();
                    case 23:
                        return new bk0();
                    case 24:
                        bj0 bj0Var6 = (bj0) bv1Var.e.get();
                        v2 v2Var5 = bv1Var.a;
                        v2Var5.getClass();
                        return new li0(bj0Var6, v2Var5, (bk0) bv1Var.y.get(), (hh0) bv1Var.A.get(), (pg0) bv1Var.B.get(), (k43) bv1Var.s.get(), (tj0) bv1Var.j.get(), (yr2) bv1Var.D.get(), (n17) bv1Var.i.get(), (mz3) bv1Var.E.get(), bv1Var.b);
                    case 25:
                        c18 c18Var = (c18) bv1Var.v.get();
                        vt2 vt2Var = (vt2) bv1Var.p.get();
                        ch7 ch7Var2 = (ch7) bv1Var.q.get();
                        hj4 hj4Var2 = (hj4) bv1Var.n.get();
                        c18Var.getClass();
                        vt2Var.getClass();
                        ch7Var2.getClass();
                        hj4Var2.getClass();
                        return new hh0();
                    case 26:
                        return new pg0();
                    case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                        String str = (String) bv1Var.C.get();
                        tj0 tj0Var4 = (tj0) bv1Var.j.get();
                        str.getClass();
                        tj0Var4.getClass();
                        return new zr2(str, tj0Var4.a());
                    case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                        v2 v2Var6 = bv1Var.a;
                        v2Var6.getClass();
                        String str2 = v2Var6.b;
                        xi9.c(str2);
                        return str2;
                    case 29:
                        av1Var.a().getClass();
                        return new mz3();
                    case 30:
                        pg0 pg0Var = (pg0) bv1Var.B.get();
                        yh1 yh1Var2 = (yh1) bv1Var.m.get();
                        v2 v2Var7 = bv1Var.a;
                        v2Var7.getClass();
                        tj0 tj0Var5 = (tj0) bv1Var.j.get();
                        f18 f18Var2 = (f18) bv1Var.f.get();
                        y87 y87VarA = bv1Var.a();
                        vi0 vi0Var3 = (vi0) bv1Var.d.get();
                        xo xoVar3 = av1Var.a;
                        ol0 ol0Var2 = (ol0) xoVar3.f;
                        fw3 fw3Var = (fw3) xoVar3.d;
                        xi9.c(fw3Var);
                        xp7Var = new zh0(pg0Var, yh1Var2, v2Var7, tj0Var5, f18Var2, y87VarA, vi0Var3, ol0Var2, fw3Var);
                        return xp7Var;
                    case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                        return new eh0((bj0) bv1Var.e.get(), (vt2) bv1Var.p.get(), (l03) bv1Var.r.get(), (k43) bv1Var.s.get(), (h17) bv1Var.t.get(), (ch7) bv1Var.q.get(), (hj4) bv1Var.n.get(), (c18) bv1Var.v.get(), (f18) bv1Var.f.get(), (we0) bv1Var.x.get(), (xp7) bv1Var.H.get(), (cq7) bv1Var.k.get(), (nt7) bv1Var.u.get());
                    default:
                        throw new AssertionError(i5);
                }
            case 3:
                gv1 gv1Var = (gv1) this.b;
                ev1 ev1Var = (ev1) this.d;
                xo xoVar4 = (xo) ev1Var.a;
                int i6 = this.c;
                switch (i6) {
                    case 0:
                        gr1 gr1Var4 = (gr1) ((hx5) ev1Var.c).get();
                        he7 he7Var = (he7) gv1Var.f.get();
                        h27 h27Var = (h27) gv1Var.o.get();
                        uh0 uh0Var = (uh0) xoVar4.b;
                        xi9.c(uh0Var);
                        gg3 gg3Var2 = (gg3) xoVar4.c;
                        h57 h57Var2 = (h57) xoVar4.e;
                        kf0 kf0Var = (kf0) ((hx5) ev1Var.d).get();
                        h11 h11Var = (h11) ((hx5) ev1Var.e).get();
                        gv1 gv1Var2 = (gv1) ev1Var.b;
                        he7 he7Var2 = (he7) gv1Var2.f.get();
                        uh0 uh0Var2 = (uh0) xoVar4.b;
                        xi9.c(uh0Var2);
                        return new cf0(gr1Var4, he7Var, h27Var, uh0Var, gg3Var2, h57Var2, kf0Var, h11Var, new kf1(he7Var2, uh0Var2, (t17) xoVar4.d, (dg0) gv1Var2.p.get(), (h27) gv1Var2.o.get()), (yx5) gv1Var.u.get(), (wk0) gv1Var.z.get(), (dg0) gv1Var.p.get(), (o77) gv1Var.m.get(), (ai0) xoVar4.a, (re0) xoVar4.f, (t17) xoVar4.d, (xl1) gv1Var.A.get());
                    case 1:
                        he7 he7Var3 = (he7) gv1Var.f.get();
                        t04 t04Var = (t04) gv1Var.d.get();
                        he7Var3.getClass();
                        t04Var.getClass();
                        return l69.a(e69.h(new y37(t04Var), e69.h(he7Var3.f, new cr1("CXCP-Camera2Controller"))));
                    case 2:
                        hx5 hx5Var3 = gv1Var.g;
                        he7 he7Var4 = (he7) gv1Var.f.get();
                        uh0 uh0Var3 = (uh0) xoVar4.b;
                        xi9.c(uh0Var3);
                        t04 t04Var2 = (t04) gv1Var.d.get();
                        hx5Var3.getClass();
                        he7Var4.getClass();
                        t04Var2.getClass();
                        return new kf0(hx5Var3, he7Var4, uh0Var3.a, t04Var2);
                    case 3:
                        vu1 vu1Var = (vu1) ev1Var.g;
                        vu1 vu1Var2 = (vu1) ev1Var.h;
                        vu1 vu1Var3 = (vu1) ev1Var.i;
                        vu1 vu1Var4 = (vu1) ev1Var.j;
                        vu1 vu1Var5 = (vu1) ev1Var.k;
                        uh0 uh0Var4 = (uh0) xoVar4.b;
                        xi9.c(uh0Var4);
                        vu1Var.getClass();
                        vu1Var2.getClass();
                        vu1Var3.getClass();
                        vu1Var4.getClass();
                        vu1Var5.getClass();
                        return uh0Var4.h == 2 ? (h11) vu1Var5.get() : (h11) vu1Var4.get();
                    case 4:
                        he7 he7Var5 = (he7) gv1Var.f.get();
                        t17 t17Var = (t17) xoVar4.d;
                        uh0 uh0Var5 = (uh0) xoVar4.b;
                        xi9.c(uh0Var5);
                        return new nf(he7Var5, t17Var, uh0Var5, 0);
                    case 5:
                        return new mf((t17) xoVar4.d, (he7) gv1Var.f.get());
                    case 6:
                        he7 he7Var6 = (he7) gv1Var.f.get();
                        t17 t17Var2 = (t17) xoVar4.d;
                        uh0 uh0Var6 = (uh0) xoVar4.b;
                        xi9.c(uh0Var6);
                        return new nf(he7Var6, t17Var2, uh0Var6, 1);
                    case 7:
                        he7 he7Var7 = (he7) gv1Var.f.get();
                        uh0 uh0Var7 = (uh0) xoVar4.b;
                        xi9.c(uh0Var7);
                        return new rf(he7Var7, uh0Var7, (t17) xoVar4.d);
                    case 8:
                        he7 he7Var8 = (he7) gv1Var.f.get();
                        uh0 uh0Var8 = (uh0) xoVar4.b;
                        xi9.c(uh0Var8);
                        return new le(he7Var8, uh0Var8, (t17) xoVar4.d, (cg0) gv1Var.n.get(), (h27) gv1Var.o.get());
                    default:
                        throw new AssertionError(i6);
                }
            default:
                int i7 = this.c;
                int i8 = 3;
                switch (i7) {
                    case 0:
                        uh0 uh0Var9 = (uh0) ((fv1) this.d).a.V;
                        xi9.c(uh0Var9);
                        vi0 vi0Var4 = (vi0) ((fv1) this.d).c.get();
                        gg3 gg3Var3 = (gg3) ((fv1) this.d).e.get();
                        gg3 gg3Var4 = (gg3) ((fv1) this.d).e.get();
                        t17 t17Var3 = (t17) ((fv1) this.d).f.get();
                        h57 h57Var3 = (h57) ((fv1) this.d).h.get();
                        cf0 cf0Var = (cf0) ((fv1) this.d).g.get();
                        f83 f83Var = (f83) ((fv1) this.d).k.get();
                        d83 d83Var = (d83) ((fv1) this.d).i.get();
                        qu quVar = (qu) ((gv1) this.b).r.get();
                        fv1 fv1Var = (fv1) this.d;
                        return new ci0(uh0Var9, vi0Var4, gg3Var3, gg3Var4, t17Var3, h57Var3, cf0Var, f83Var, d83Var, quVar, (ai0) fv1Var.a.W, (di0) fv1Var.o.get(), (ei0) ((fv1) this.d).p.get(), (jg3) ((fv1) this.d).m.get(), (gr1) ((fv1) this.d).n.get(), (tp1) ((fv1) this.d).r.get());
                    case 1:
                        uh0 uh0Var10 = (uh0) ((fv1) this.d).a.V;
                        xi9.c(uh0Var10);
                        re0 re0Var = (re0) ((fv1) this.d).b.get();
                        re0Var.getClass();
                        String str3 = uh0Var10.a;
                        str3.getClass();
                        return re0Var.c.d(str3);
                    case 2:
                        hg0 hg0Var = (hg0) ((gv1) this.b).w.get();
                        xi9.c((uh0) ((fv1) this.d).a.V);
                        jj0 jj0Var = (jj0) ((gv1) this.b).y.get();
                        hg0Var.getClass();
                        jj0Var.getClass();
                        re0 re0Var2 = hg0Var.d;
                        xi9.c(re0Var2);
                        return re0Var2;
                    case 3:
                        he7 he7Var9 = (he7) ((gv1) this.b).f.get();
                        fw3 fw3Var2 = ((fv1) this.d).a;
                        ai0 ai0Var = (ai0) fw3Var2.W;
                        uh0 uh0Var11 = (uh0) fw3Var2.V;
                        xi9.c(uh0Var11);
                        gg3Var = new gg3(he7Var9, ai0Var, uh0Var11, (me4) ((fv1) this.d).d.get(), (List) ((fv1) this.d).l.get(), (dg0) ((gv1) this.b).p.get());
                        return gg3Var;
                    case 4:
                        return new me4();
                    case 5:
                        uh0 uh0Var12 = (uh0) ((fv1) this.d).a.V;
                        xi9.c(uh0Var12);
                        me4 me4Var = (me4) ((fv1) this.d).d.get();
                        f83 f83Var2 = (f83) ((fv1) this.d).k.get();
                        me4Var.getClass();
                        f83Var2.getClass();
                        ArrayList arrayListM = qz8.m(me4Var);
                        arrayListM.add(me4Var);
                        arrayListM.add(f83Var2);
                        arrayListM.addAll(uh0Var12.k);
                        h57Var = arrayListM;
                        return h57Var;
                    case 6:
                        t17 t17Var4 = (t17) ((fv1) this.d).f.get();
                        d83 d83Var2 = (d83) ((fv1) this.d).i.get();
                        vi0 vi0Var5 = (vi0) ((fv1) this.d).c.get();
                        i77 i77Var = (i77) ((fv1) this.d).j.get();
                        t17Var4.getClass();
                        d83Var2.getClass();
                        vi0Var5.getClass();
                        i77Var.getClass();
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE;
                        key2.getClass();
                        Integer num = (Integer) ((if0) vi0Var5).c(key2);
                        if (num != null) {
                            num.intValue();
                        }
                        return new f83(t17Var4, d83Var2);
                    case 7:
                        vi0 vi0Var6 = (vi0) ((fv1) this.d).c.get();
                        uh0 uh0Var13 = (uh0) ((fv1) this.d).a.V;
                        xi9.c(uh0Var13);
                        ((he7) ((gv1) this.b).f.get()).getClass();
                        gg3Var = new t17(vi0Var6, uh0Var13, new sv4(17), ((fv1) this.d).g);
                        return gg3Var;
                    case 8:
                        fw3 fw3Var3 = ((fv1) this.d).a;
                        ai0 ai0Var2 = (ai0) fw3Var3.W;
                        uh0 uh0Var14 = (uh0) fw3Var3.V;
                        xi9.c(uh0Var14);
                        re0 re0Var3 = (re0) ((fv1) this.d).b.get();
                        jj0 jj0Var2 = (jj0) ((gv1) this.b).y.get();
                        gg3 gg3Var5 = (gg3) ((fv1) this.d).e.get();
                        t17 t17Var5 = (t17) ((fv1) this.d).f.get();
                        h57 h57Var4 = (h57) ((fv1) this.d).h.get();
                        re0Var3.getClass();
                        jj0Var2.getClass();
                        gg3Var5.getClass();
                        t17Var5.getClass();
                        h57Var4.getClass();
                        i86 i86Var = re0Var3.e;
                        uh0Var14.getClass();
                        xo xoVar5 = new xo();
                        xoVar5.a = ai0Var2;
                        xoVar5.b = uh0Var14;
                        xoVar5.c = gg3Var5;
                        xoVar5.d = t17Var5;
                        xoVar5.e = h57Var4;
                        xoVar5.f = re0Var3;
                        gv1 gv1Var3 = (gv1) i86Var.V;
                        ev1 ev1Var2 = new ev1();
                        ev1Var2.b = gv1Var3;
                        ev1Var2.a = xoVar5;
                        ev1Var2.c = ng2.a(new vu1(i2, gv1Var3, ev1Var2, i8));
                        ev1Var2.d = ng2.a(new vu1(i, gv1Var3, ev1Var2, i8));
                        ev1Var2.g = new vu1(4, gv1Var3, ev1Var2, i8);
                        ev1Var2.h = new vu1(5, gv1Var3, ev1Var2, i8);
                        ev1Var2.i = new vu1(6, gv1Var3, ev1Var2, i8);
                        ev1Var2.j = new vu1(7, gv1Var3, ev1Var2, i8);
                        ev1Var2.k = new vu1(8, gv1Var3, ev1Var2, i8);
                        ev1Var2.e = ng2.a(new vu1(i8, gv1Var3, ev1Var2, i8));
                        ev1Var2.f = ng2.a(new vu1(i3, gv1Var3, ev1Var2, i8));
                        cf0 cf0Var2 = (cf0) ((hx5) ev1Var2.f).get();
                        synchronized (re0Var3.f) {
                            re0Var3.g.add(cf0Var2);
                        }
                        xi9.c(cf0Var2);
                        return cf0Var2;
                    case 9:
                        t17 t17Var6 = (t17) ((fv1) this.d).f.get();
                        pb2 pb2Var2 = ((fv1) this.d).g;
                        wk0 wk0Var = (wk0) ((gv1) this.b).z.get();
                        t17Var6.getClass();
                        pb2Var2.getClass();
                        wk0Var.getClass();
                        h57Var = new h57(t17Var6, pb2Var2, wk0Var, t17Var6.Y);
                        return h57Var;
                    case 10:
                        return new d83();
                    case 11:
                        long j = Long.MAX_VALUE;
                        long j2 = Long.MAX_VALUE;
                        for (int i9 = 0; i9 < 3; i9++) {
                            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                            System.currentTimeMillis();
                            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
                            if (jElapsedRealtimeNanos2 < j2) {
                                j2 = jElapsedRealtimeNanos2;
                            }
                        }
                        while (i3 < 3) {
                            long jNanoTime = System.nanoTime();
                            SystemClock.elapsedRealtimeNanos();
                            long jNanoTime2 = System.nanoTime() - jNanoTime;
                            if (jNanoTime2 < j) {
                                j = jNanoTime2;
                            }
                            i3++;
                        }
                        return new i77();
                    case 12:
                        gg3Var = new di0((jg3) ((fv1) this.d).m.get(), (gg3) ((fv1) this.d).e.get(), (gr1) ((fv1) this.d).n.get());
                        return gg3Var;
                    case 13:
                        return new jg3();
                    case 14:
                        he7 he7Var10 = (he7) ((gv1) this.b).f.get();
                        t04 t04Var3 = (t04) ((gv1) this.b).d.get();
                        he7Var10.getClass();
                        t04Var3.getClass();
                        return l69.a(e69.h(new y37(t04Var3), e69.h(he7Var10.f, new cr1("CXCP-Graph"))));
                    case 15:
                        gg3Var = new ei0((jg3) ((fv1) this.d).m.get(), (gg3) ((fv1) this.d).e.get(), (gr1) ((fv1) this.d).n.get());
                        return gg3Var;
                    case 16:
                        gg3Var = new tp1((gg3) ((fv1) this.d).e.get(), (vi0) ((fv1) this.d).c.get(), (og3) ((fv1) this.d).q.get(), (me4) ((fv1) this.d).d.get());
                        return gg3Var;
                    case 17:
                        return new og3();
                    default:
                        throw new AssertionError(i7);
                }
        }
    }
}
