package defpackage;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Log;
import android.util.Rational;
import android.util.Size;
import android.view.MenuItem;
import android.widget.Magnifier;
import androidx.appcompat.widget.Toolbar;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class zm4 implements ov1, ys5, lv5, e13, m96, aa3, up4, fq7, im, hs7 {
    public Object U;

    public zm4(int i) {
        switch (i) {
            case 11:
                this.U = new LinkedHashSet();
                break;
            case 12:
                this.U = new Region();
                break;
            case 21:
                this.U = new g77(new cm6(this));
                break;
            default:
                cz5 cz5Var = xc2.a;
                this.U = (ExtraCroppingQuirk) xc2.a().b(ExtraCroppingQuirk.class);
                break;
        }
    }

    public long A(int i, Size size) {
        size.getClass();
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.U;
        if (streamConfigurationMap != null) {
            return streamConfigurationMap.getOutputMinFrameDuration(i, size);
        }
        return 0L;
    }

    public Size[] B(int i) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.U;
        if (streamConfigurationMap != null) {
            return streamConfigurationMap.getOutputSizes(i);
        }
        return null;
    }

    public ke6 C(xe1 xe1Var) {
        long jI;
        xe1Var.getClass();
        float f = xe1Var.a;
        float f2 = xe1Var.b;
        o94 o94Var = (o94) this.U;
        int iOrdinal = o94Var.p.ordinal();
        if (iOrdinal == 0) {
            jI = o94Var.i() & 4294967295L;
        } else {
            if (iOrdinal != 1) {
                ev2.m();
                return null;
            }
            jI = o94Var.i() >> 32;
        }
        return new ke6(f, ((int) jI) - f2);
    }

    public long D() {
        Magnifier magnifier = (Magnifier) this.U;
        return (((long) magnifier.getWidth()) << 32) | (((long) magnifier.getHeight()) & 4294967295L);
    }

    public ArrayList E() {
        o94 o94Var = (o94) this.U;
        List list = o94Var.l;
        ArrayList arrayList = new ArrayList(ye1.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new a46((p94) it.next(), o94Var.p));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a5  */
    public rp4 F(ct3 ct3Var, Object obj, sd5 sd5Var, sv4 sv4Var) {
        String str;
        String strC;
        qc0 qc0Var = ct3Var.i;
        Map map = ct3Var.d;
        if (qc0Var != qc0.DISABLED) {
            List list = ((w06) this.U).d.c;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    ch5 ch5Var = (ch5) list.get(i);
                    ug ugVar = (ug) ch5Var.U;
                    if (((pb1) ch5Var.V).e(obj)) {
                        ugVar.getClass();
                        switch (ugVar.a) {
                            case 0:
                                ko7 ko7Var = (ko7) obj;
                                if (!oz3.d(ko7Var.c, "android.resource")) {
                                    str = null;
                                } else {
                                    Configuration configuration = sd5Var.a.getResources().getConfiguration();
                                    Bitmap.Config[] configArr = ar7.a;
                                    str = ko7Var + ":" + (configuration.uiMode & 48);
                                }
                                break;
                            case 1:
                                ko7 ko7Var2 = (ko7) obj;
                                String str2 = ko7Var2.c;
                                if (!(str2 == null || str2.equals("file")) || ko7Var2.e == null) {
                                    str = null;
                                } else {
                                    Bitmap.Config[] configArr2 = ar7.a;
                                    if ((oz3.d(ko7Var2.c, "file") && oz3.d(df1.H(w58.e(ko7Var2)), "android_asset")) || !((Boolean) gx9.c(sd5Var, et3.c)).booleanValue() || (strC = w58.c(ko7Var2)) == null) {
                                        str = null;
                                    } else {
                                        tz2 tz2Var = sd5Var.f;
                                        String str3 = aj5.V;
                                        str = ko7Var2 + "-" + ((Long) tz2Var.F(sv4.l(strC, false)).g);
                                    }
                                }
                                break;
                            default:
                                str = ((ko7) obj).a;
                                break;
                        }
                        if (str != null) {
                        }
                    }
                    i++;
                } else {
                    str = null;
                }
            }
            if (str != null) {
                if (((List) gx9.b(ct3Var, et3.a)).isEmpty()) {
                    return new rp4(str, map);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put("coil#size", sd5Var.b.toString());
                return new rp4(str, linkedHashMap);
            }
        }
        return null;
    }

    public void G() {
        ou ouVar = (ou) this.U;
        ouVar.getClass();
        if (ou.b.getAndSet(ouVar, pm6.W) == pm6.V) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096 A[LOOP:0: B:22:0x0051->B:34:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0099 A[EDGE_INSN: B:53:0x0099->B:35:0x0099 BREAK  A[LOOP:0: B:22:0x0051->B:34:0x0096], SYNTHETIC] */
    public Object H(q81 q81Var, x83 x83Var) {
        zs6 zs6Var;
        il6 il6Var;
        if (((p00) this.U) == null) {
            wr5.b("Called runAndWatch on a manager that has been disposed of");
        }
        p00 p00Var = (p00) this.U;
        if ((p00Var instanceof zs6) && (il6Var = (zs6Var = (zs6) p00Var).g) != null && !il6Var.equals(q81Var)) {
            ew4 ew4Var = new ew4();
            il6 il6Var2 = zs6Var.g;
            if (il6Var2 == null) {
                wr5.b("promote must only be called when a manager is managing subscriptions for one channel and needs to start managing them for a second");
            }
            iy4 iy4Var = zs6Var.e;
            ArrayList arrayList = ew4Var.d;
            if (iy4Var != null) {
                Object[] objArr = iy4Var.b;
                long[] jArr = iy4Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8;
                            int i3 = 8 - ((~(i - length)) >>> 31);
                            int i4 = 0;
                            while (i4 < i3) {
                                if ((j & 255) < 128) {
                                    arrayList.add(new bw4(il6Var2, objArr[(i << 3) + i4]));
                                }
                                j >>= i2;
                                i4++;
                                i2 = i2;
                            }
                            if (i3 != i2) {
                                break;
                            }
                            if (i != length) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else {
                Object obj = zs6Var.c;
                obj.getClass();
                arrayList.add(new bw4(il6Var2, obj));
            }
            ew4Var.m();
            zs6Var.p();
            this.U = ew4Var;
        }
        p00 p00Var2 = (p00) this.U;
        p00Var2.getClass();
        dw6 dw6VarU = iw6.j().u(p00Var2.A(q81Var));
        p00Var2.l(q81Var);
        try {
            dw6 dw6VarJ = dw6VarU.j();
            try {
                Object objC = x83Var.c();
                dw6.q(dw6VarJ);
                dw6VarU.c();
                p00Var2.m();
                return objC;
            } catch (Throwable th) {
                dw6.q(dw6VarJ);
                throw th;
            }
        } catch (Throwable th2) {
            dw6VarU.c();
            throw th2;
        }
    }

    public void I(px3 px3Var) {
        ((Region) this.U).set(px3Var.a, px3Var.b, px3Var.c, px3Var.d);
    }

    @Override // defpackage.hs7, defpackage.es7
    public boolean a() {
        ((gh5) this.U).getClass();
        return false;
    }

    @Override // defpackage.es7
    public long b(hm hmVar, hm hmVar2, hm hmVar3) {
        return ((gh5) this.U).b(hmVar, hmVar2, hmVar3);
    }

    @Override // defpackage.ys5
    public void c(t57 t57Var) {
        cu5 y57Var;
        if (!saa.c()) {
            ((bu5) this.U).getContext().getMainExecutor().execute(new kd(28, this, t57Var));
            return;
        }
        cba.b("PreviewView", "Surface requested by Preview.");
        oi0 oi0Var = t57Var.d;
        ((bu5) this.U).f0 = oi0Var.m();
        du5 du5Var = ((bu5) this.U).e0;
        Rect rectW = oi0Var.m().w();
        du5Var.getClass();
        new Rational(rectW.width(), rectW.height());
        synchronized (du5Var) {
            du5Var.b = rectW;
        }
        t57Var.b(((bu5) this.U).getContext().getMainExecutor(), new ca2(1, this, oi0Var, t57Var));
        bu5 bu5Var = (bu5) this.U;
        cu5 cu5Var = bu5Var.V;
        yt5 yt5Var = bu5Var.U;
        if (!(cu5Var instanceof y57) || bu5.b(t57Var, yt5Var)) {
            bu5 bu5Var2 = (bu5) this.U;
            boolean zB = bu5.b(t57Var, bu5Var2.U);
            bu5 bu5Var3 = (bu5) this.U;
            wt5 wt5Var = bu5Var3.a0;
            if (zB) {
                nd7 nd7Var = new nd7(bu5Var3, wt5Var);
                nd7Var.i = false;
                nd7Var.k = new AtomicReference();
                y57Var = nd7Var;
            } else {
                y57Var = new y57(bu5Var3, wt5Var);
            }
            bu5Var2.V = y57Var;
        }
        mi0 mi0VarM = oi0Var.m();
        bu5 bu5Var4 = (bu5) this.U;
        ut5 ut5Var = new ut5(mi0VarM, bu5Var4.c0, bu5Var4.V);
        ((bu5) this.U).d0.set(ut5Var);
        oi0Var.c().c(((bu5) this.U).getContext().getMainExecutor(), ut5Var);
        ((bu5) this.U).V.e(t57Var, new ca2(2, this, ut5Var, oi0Var));
        bu5 bu5Var5 = (bu5) this.U;
        if (bu5Var5.indexOfChild(bu5Var5.W) == -1) {
            bu5 bu5Var6 = (bu5) this.U;
            bu5Var6.addView(bu5Var6.W);
        }
    }

    @Override // defpackage.m96
    public l96 d(String str) {
        str.getClass();
        i47 i47Var = (i47) this.U;
        String databaseName = i47Var.getDatabaseName();
        if (databaseName == null) {
            if (!str.equals(":memory:")) {
                ev2.g(kq5.o("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested."));
                return null;
            }
        } else if (!databaseName.equals(str) && !r27.U('/', databaseName, databaseName).equals(r27.U('/', str, str))) {
            b66.h("This driver is configured to open a database named '", i47Var.getDatabaseName(), "' but '", str, "' was requested.");
            return null;
        }
        return new h47(i47Var.p0());
    }

    @Override // defpackage.aa3
    public void e(Object obj) {
        ((a57) this.U).run();
    }

    @Override // defpackage.up4
    public boolean f(wp4 wp4Var, MenuItem menuItem) {
        return false;
    }

    @Override // defpackage.e13
    public long g(float f) {
        return ((long) (Math.exp(((vr) this.U).b(f) / (((double) x03.a) - 1.0d)) * 1000.0d)) * 1000000;
    }

    @Override // defpackage.im
    public a13 get(int i) {
        return (j13) this.U;
    }

    @Override // defpackage.e13
    public float h() {
        return 0.0f;
    }

    @Override // defpackage.e13
    public float i(float f, float f2) {
        vr vrVar = (vr) this.U;
        double dB = vrVar.b(f2);
        double d = x03.a;
        return (Math.signum(f2) * ((float) (Math.exp((d / (d - 1.0d)) * dB) * ((double) (vrVar.U * vrVar.V))))) + f;
    }

    @Override // defpackage.up4
    public void j(wp4 wp4Var) {
        Toolbar toolbar = (Toolbar) this.U;
        j3 j3Var = toolbar.U.q0;
        if (j3Var == null || !j3Var.h()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.D0.W).iterator();
            while (it.hasNext()) {
                ((l73) it.next()).a.s();
            }
        }
    }

    @Override // defpackage.es7
    public hm l(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        return ((gh5) this.U).l(j, hmVar, hmVar2, hmVar3);
    }

    @Override // defpackage.lv5
    public void m() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.lv5
    public void n(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.U).setResultCode(i);
    }

    @Override // defpackage.es7
    public hm p(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        return ((gh5) this.U).p(j, hmVar, hmVar2, hmVar3);
    }

    @Override // defpackage.es7
    public hm q(hm hmVar, hm hmVar2, hm hmVar3) {
        return ((gh5) this.U).q(hmVar, hmVar2, hmVar3);
    }

    @Override // defpackage.ov1
    public Object r(n93 n93Var, sp1 sp1Var) {
        return ((ov1) this.U).r(new po0(n93Var, null, 2), sp1Var);
    }

    @Override // defpackage.m96
    public boolean s() {
        return true;
    }

    @Override // defpackage.e13
    public float t(float f, long j) {
        long j2 = j / 1000000;
        w03 w03VarA = ((vr) this.U).a(f);
        long j3 = w03VarA.c;
        return (((Math.signum(w03VarA.a) * pe.a(j3 > 0 ? j2 / j3 : 1.0f).b) * w03VarA.b) / j3) * 1000.0f;
    }

    @Override // defpackage.ov1
    public t13 v() {
        return ((ov1) this.U).v();
    }

    @Override // defpackage.e13
    public float w(float f, float f2, long j) {
        long j2 = j / 1000000;
        w03 w03VarA = ((vr) this.U).a(f2);
        long j3 = w03VarA.c;
        return (Math.signum(w03VarA.a) * w03VarA.b * pe.a(j3 > 0 ? j2 / j3 : 1.0f).a) + f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object x(sp1 sp1Var) {
        qm6 qm6Var;
        if (sp1Var instanceof qm6) {
            qm6Var = (qm6) sp1Var;
            int i = qm6Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                qm6Var.Z = i - Integer.MIN_VALUE;
            } else {
                qm6Var = new qm6(this, sp1Var);
            }
        } else {
            qm6Var = new qm6(this, sp1Var);
        }
        Object obj = qm6Var.X;
        int i2 = qm6Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            throw null;
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        if (((ou) this.U).a(pm6.U, pm6.V)) {
            return mm7.a;
        }
        throw null;
    }

    public sp4 y(ct3 ct3Var, rp4 rp4Var, gt6 gt6Var, kb6 kb6Var) {
        sp4 sp4Var;
        boolean zP;
        int iAbs;
        sp4 sp4Var2;
        qc0 qc0Var = ct3Var.i;
        rr5 rr5Var = ct3Var.q;
        if (qc0Var.U) {
            b16 b16VarC = ((w06) this.U).c();
            if (b16VarC != null) {
                synchronized (b16VarC.c) {
                    try {
                        g16 g16Var = (g16) ((LinkedHashMap) ((h16) b16VarC.a.W).W).get(rp4Var);
                        sp4Var = g16Var != null ? new sp4(g16Var.a, g16Var.b) : null;
                        if (sp4Var == null) {
                            ts8 ts8Var = b16VarC.b;
                            ArrayList arrayList = (ArrayList) ((LinkedHashMap) ts8Var.c).get(rp4Var);
                            if (arrayList == null) {
                                sp4Var = null;
                            } else {
                                int size = arrayList.size();
                                int i = 0;
                                while (true) {
                                    if (i >= size) {
                                        sp4Var2 = null;
                                        break;
                                    }
                                    j16 j16Var = (j16) arrayList.get(i);
                                    lr3 lr3Var = (lr3) j16Var.a.get();
                                    sp4Var2 = lr3Var != null ? new sp4(lr3Var, j16Var.b) : null;
                                    if (sp4Var2 != null) {
                                        break;
                                    }
                                    i++;
                                }
                                ts8Var.b();
                                sp4Var = sp4Var2;
                            }
                        }
                        if (sp4Var != null && !sp4Var.a.d()) {
                            synchronized (b16VarC.c) {
                                h16 h16Var = (h16) b16VarC.a.W;
                                Object objRemove = ((LinkedHashMap) h16Var.W).remove(rp4Var);
                                if (objRemove != null) {
                                    h16Var.V = h16Var.d() - h16Var.g(rp4Var, objRemove);
                                    h16Var.c(rp4Var, objRemove, null);
                                }
                                if (objRemove != null) {
                                }
                                if (((LinkedHashMap) b16VarC.b.c).remove(rp4Var) != null) {
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                sp4Var = null;
            }
            if (sp4Var != null) {
                lr3 lr3Var2 = sp4Var.a;
                j40 j40Var = lr3Var2 instanceof j40 ? (j40) lr3Var2 : null;
                if (j40Var == null) {
                    zP = true;
                } else {
                    Bitmap.Config config = j40Var.a.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    zP = i86.p(ct3Var, config);
                }
                if (zP) {
                    String str = (String) rp4Var.b.get("coil#size");
                    if (str == null) {
                        Object obj = sp4Var.b.get("coil#is_sampled");
                        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                        if ((bool != null ? bool.booleanValue() : false) || (!oz3.d(gt6Var, gt6.c) && rr5Var != rr5.V)) {
                            int iC = lr3Var2.c();
                            int iB = lr3Var2.b();
                            gt6 gt6Var2 = lr3Var2 instanceof j40 ? (gt6) gx9.b(ct3Var, et3.b) : gt6.c;
                            he2 he2Var = gt6Var.a;
                            int i2 = he2Var instanceof fe2 ? ((fe2) he2Var).a : Integer.MAX_VALUE;
                            he2 he2Var2 = gt6Var2.a;
                            int iMin = Math.min(i2, he2Var2 instanceof fe2 ? ((fe2) he2Var2).a : Integer.MAX_VALUE);
                            he2 he2Var3 = gt6Var.b;
                            int i3 = he2Var3 instanceof fe2 ? ((fe2) he2Var3).a : Integer.MAX_VALUE;
                            he2 he2Var4 = gt6Var2.b;
                            int iMin2 = Math.min(i3, he2Var4 instanceof fe2 ? ((fe2) he2Var4).a : Integer.MAX_VALUE);
                            double d = ((double) iMin) / ((double) iC);
                            double d2 = ((double) iMin2) / ((double) iB);
                            int iOrdinal = ((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? kb6.V : kb6Var).ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal != 1) {
                                    ev2.m();
                                    return null;
                                }
                                if (d < d2) {
                                    iAbs = Math.abs(iMin - iC);
                                } else {
                                    iAbs = Math.abs(iMin2 - iB);
                                    d = d2;
                                }
                            } else if (d > d2) {
                                iAbs = Math.abs(iMin - iC);
                            } else {
                                iAbs = Math.abs(iMin2 - iB);
                                d = d2;
                            }
                            if (iAbs > 1) {
                                int iOrdinal2 = rr5Var.ordinal();
                                if (iOrdinal2 != 0) {
                                    if (iOrdinal2 != 1) {
                                        ev2.m();
                                        return null;
                                    }
                                    if (d <= 1.0d) {
                                    }
                                } else if (d == 1.0d) {
                                }
                            }
                        }
                        return sp4Var;
                    }
                    if (str.equals(gt6Var.toString())) {
                        return sp4Var;
                    }
                }
            }
        }
        return null;
    }

    public Integer[] z() {
        int[] outputFormats;
        try {
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.U;
            outputFormats = streamConfigurationMap != null ? streamConfigurationMap.getOutputFormats() : null;
        } catch (IllegalArgumentException e) {
            cba.h("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e);
        } catch (NullPointerException e2) {
            cba.h("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e2);
        }
        if (outputFormats != null) {
            return bt.L(outputFormats);
        }
        return null;
    }

    public /* synthetic */ zm4(Object obj) {
        this.U = obj;
    }

    public zm4(dc2 dc2Var) {
        float f = sy6.a;
        vr vrVar = new vr();
        vrVar.U = f;
        float fB = dc2Var.b();
        float f2 = x03.a;
        vrVar.V = fB * 386.0878f * 160.0f * 0.84f;
        this.U = vrVar;
    }

    @Override // defpackage.aa3
    public void u(Throwable th) {
    }
}
