package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class sv4 implements wq1, dc1, x00, tr2, wh7, fm2 {
    public static final sv4 V = new sv4(1);
    public static final /* synthetic */ sv4 W = new sv4(2);
    public static final sv4 X = new sv4(3);
    public static final /* synthetic */ sv4 Y = new sv4(4);
    public static final sv4 Z = new sv4(5);
    public static final sv4 a0 = new sv4(6);
    public static final sv4 b0 = new sv4(7);
    public static final sv4 c0 = new sv4(8);
    public static final sv4 d0 = new sv4(9);
    public static final /* synthetic */ sv4 e0 = new sv4(27);
    public final /* synthetic */ int U;

    public sv4(Set set) {
        this.U = 0;
        new HashMap();
        new HashMap();
        Iterator it = set.iterator();
        if (it.hasNext()) {
            throw uq1.h(it);
        }
    }

    public static long g(ms1 ms1Var, float f) {
        float[] fArr = ms1Var.a;
        int i = 1;
        long jA = f13.a(fArr[0], fArr[1]);
        float f2 = 0.0f;
        float f3 = f;
        while (true) {
            float f4 = i / 3.0f;
            long jC = ms1Var.c(f4);
            float fC = xf9.c(xf9.g(jC, jA));
            if (fC >= f3) {
                return f13.a(f4 - ((1.0f - (f3 / fC)) / 3.0f), f);
            }
            f3 -= fC;
            f2 += fC;
            if (i == 3) {
                return f13.a(1.0f, f2);
            }
            i++;
            jA = jC;
        }
    }

    public static Font k(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iQ = q(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int iQ2 = q(fontStyle, font2.getStyle());
            if (iQ2 < iQ) {
                font = font2;
                iQ = iQ2;
            }
        }
        return font;
    }

    public static aj5 l(String str, boolean z) {
        str.getClass();
        ic0 ic0Var = c.a;
        c90 c90Var = new c90();
        c90Var.u0(str);
        return c.d(c90Var, z);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    public static FontFamily n(p63[] p63VarArr, ContentResolver contentResolver) {
        Font fontBuild;
        FontFamily.Builder builder = null;
        for (p63 p63Var : p63VarArr) {
            boolean zEquals = Objects.equals(p63Var.a.getScheme(), "systemfont");
            Uri uri = p63Var.a;
            String str = p63Var.e;
            if (zEquals) {
                String authority = Objects.equals(uri.getScheme(), "systemfont") ? uri.getAuthority() : null;
                if (authority == null) {
                    fontBuild = null;
                } else {
                    Typeface typefaceCreate = Typeface.create(authority, 0);
                    Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                    if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                        typefaceCreate = null;
                    }
                    if (typefaceCreate == null || (fontBuild = tj7.f(typefaceCreate)) == null) {
                        fontBuild = null;
                    } else if (!TextUtils.isEmpty(str)) {
                        try {
                            fontBuild = new Font.Builder(fontBuild).setFontVariationSettings(str).build();
                        } catch (IOException unused) {
                            Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                            fontBuild = null;
                        }
                    }
                }
            } else {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                        fontBuild = null;
                    } else {
                        try {
                            Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(p63Var.c).setSlant(p63Var.d ? 1 : 0).setTtcIndex(p63Var.b);
                            if (!TextUtils.isEmpty(str)) {
                                ttcIndex.setFontVariationSettings(str);
                            }
                            fontBuild = ttcIndex.build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                }
            }
            if (fontBuild != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontBuild);
                } else {
                    builder.addFont(fontBuild);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public static int q(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    public static i86 s(mi0 mi0Var, ra4 ra4Var) {
        uy2 uy2VarM;
        i86 i86Var = new i86(21, mi0Var);
        List list = (List) ra4Var.f;
        cba.b("ResolvedFeatureGroup", "resolveFeatureGroup: sessionConfig = " + ra4Var + ", lensFacing = " + mi0Var.e());
        Set set = (Set) ra4Var.e;
        if (set.isEmpty() && list.isEmpty()) {
            return null;
        }
        List list2 = (List) ra4Var.g;
        if (set.isEmpty() && list.isEmpty()) {
            ev2.o("Must have at least one required or preferred feature");
            return null;
        }
        Iterator it = list2.iterator();
        while (true) {
            if (it.hasNext()) {
                to7 to7Var = (to7) it.next();
                dq7.V.getClass();
                if (lo8.f(to7Var) == dq7.UNDEFINED) {
                    uy2VarM = new sy2(to7Var);
                    break;
                }
            } else {
                Iterator it2 = set.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            ty2 ty2VarO = i86.o((jh3) obj, list2);
                            if (ty2VarO != null) {
                                cba.b("DefaultFeatureGroupResolver", "resolveFeatureGroup: filtered out preferred feature due to " + ty2VarO);
                            } else {
                                ty2VarO = null;
                            }
                            if (ty2VarO == null) {
                                arrayList.add(obj);
                            }
                        }
                        cba.b("DefaultFeatureGroupResolver", "resolveFeatureGroup: filteredPreferredFeatures = " + arrayList);
                        uy2VarM = i86Var.m(ra4Var, arrayList, 0, kr2.U);
                        break;
                    }
                    ty2 ty2VarO2 = i86.o((jh3) it2.next(), list2);
                    if (ty2VarO2 != null) {
                        uy2VarM = ty2VarO2;
                        break;
                    }
                }
            }
        }
        if (uy2VarM instanceof qy2) {
            i86 i86Var2 = ((qy2) uy2VarM).a;
            cba.b("ResolvedFeatureGroup", "resolvedFeatureGroup = " + i86Var2);
            return i86Var2;
        }
        if (uy2VarM instanceof ry2) {
            ev2.o("Feature group is not supported");
            return null;
        }
        if (uy2VarM instanceof sy2) {
            throw new IllegalArgumentException(((sy2) uy2VarM).a + " is not supported");
        }
        if (!(uy2VarM instanceof ty2)) {
            ev2.m();
            return null;
        }
        ty2 ty2Var = (ty2) uy2VarM;
        throw new IllegalArgumentException(ty2Var.a + " must be added for " + ty2Var.b);
    }

    public static void t(xr2 xr2Var, StringBuilder sb) {
        int iCharAt = sb.charAt(2) + (sb.charAt(1) * '(') + (sb.charAt(0) * 1600) + 1;
        xr2Var.c.append(new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)}));
        sb.delete(0, 3);
    }

    @Override // defpackage.x00
    public float a() {
        return 1.0f;
    }

    @Override // defpackage.wh7, defpackage.v93
    public /* synthetic */ Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.x00
    public boolean b(float f) {
        throw new IllegalStateException("not implemented");
    }

    @Override // defpackage.x00
    public float c() {
        return 0.0f;
    }

    @Override // defpackage.x00
    public l44 d() {
        throw new IllegalStateException("not implemented");
    }

    @Override // defpackage.x00
    public boolean e(float f) {
        return false;
    }

    @Override // defpackage.fm2
    public em2 f(Context context, String str, dm2 dm2Var) {
        int iD;
        em2 em2Var = new em2();
        int iE = dm2Var.e(context, str);
        em2Var.a = iE;
        int i = 1;
        int i2 = 0;
        if (iE != 0) {
            iD = dm2Var.d(context, str, false);
            em2Var.b = iD;
        } else {
            iD = dm2Var.d(context, str, true);
            em2Var.b = iD;
        }
        int i3 = em2Var.a;
        if (i3 == 0) {
            if (iD == 0) {
                i = 0;
            }
            em2Var.c = i;
            return em2Var;
        }
        i2 = i3;
        if (i2 >= iD) {
            i = -1;
        }
        em2Var.c = i;
        return em2Var;
    }

    public void h(wr2 wr2Var) {
        wr2Var.b(w99.class, ex8.a);
        wr2Var.b(lh9.class, b39.a);
        wr2Var.b(z99.class, gx8.a);
        wr2Var.b(pa9.class, ix8.a);
        wr2Var.b(ia9.class, hx8.a);
        wr2Var.b(la9.class, kx8.a);
        wr2Var.b(o69.class, ov8.a);
        wr2Var.b(l69.class, mv8.a);
        wr2Var.b(l89.class, ow8.a);
        wr2Var.b(lg9.class, e29.a);
        wr2Var.b(i69.class, jv8.a);
        wr2Var.b(e69.class, gv8.a);
        wr2Var.b(sb9.class, ny8.a);
        wr2Var.b(ak9.class, dw8.a);
        wr2Var.b(c89.class, hw8.a);
        wr2Var.b(u79.class, cw8.a);
        wr2Var.b(wb9.class, qy8.a);
        wr2Var.b(ag9.class, w19.a);
        wr2Var.b(eg9.class, y19.a);
        wr2Var.b(xf9.class, s19.a);
        wr2Var.b(cb9.class, zx8.a);
        wr2Var.b(xj9.class, st8.a);
        wr2Var.b(fb9.class, by8.a);
        wr2Var.b(xc9.class, jz8.a);
        wr2Var.b(hd9.class, rz8.a);
        wr2Var.b(ed9.class, pz8.a);
        wr2Var.b(bd9.class, lz8.a);
        wr2Var.b(pe9.class, q09.a);
        wr2Var.b(te9.class, t09.a);
        wr2Var.b(ze9.class, c19.a);
        wr2Var.b(we9.class, a19.a);
        wr2Var.b(za9.class, wx8.a);
        wr2Var.b(df9.class, e19.a);
        wr2Var.b(gf9.class, i19.a);
        wr2Var.b(jf9.class, l19.a);
        wr2Var.b(mf9.class, m19.a);
        wr2Var.b(uf9.class, p19.a);
        wr2Var.b(qf9.class, q19.a);
        wr2Var.b(me9.class, i09.a);
        wr2Var.b(f99.class, yw8.a);
        wr2Var.b(ee9.class, m09.a);
        wr2Var.b(be9.class, k09.a);
        wr2Var.b(ie9.class, o09.a);
        wr2Var.b(hg9.class, a29.a);
        wr2Var.b(gi9.class, y39.a);
        wr2Var.b(y49.class, hu8.a);
        wr2Var.b(u49.class, du8.a);
        wr2Var.b(s49.class, au8.a);
        wr2Var.b(x49.class, fu8.a);
        wr2Var.b(d59.class, lu8.a);
        wr2Var.b(b59.class, ku8.a);
        wr2Var.b(g59.class, mu8.a);
        wr2Var.b(i59.class, ou8.a);
        wr2Var.b(l59.class, ru8.a);
        wr2Var.b(o59.class, tu8.a);
        wr2Var.b(q59.class, wu8.a);
        wr2Var.b(tp8.class, dt8.a);
        wr2Var.b(xp8.class, mt8.a);
        wr2Var.b(vp8.class, jt8.a);
        wr2Var.b(l81.class, tw8.a);
        wr2Var.b(s69.class, qv8.a);
        wr2Var.b(tg8.class, zp8.a);
        wr2Var.b(bg8.class, cq8.a);
        wr2Var.b(o79.class, wv8.a);
        wr2Var.b(jq7.class, eq8.a);
        wr2Var.b(qh8.class, gq8.a);
        wr2Var.b(xl8.class, br8.a);
        wr2Var.b(cl8.class, cr8.a);
        wr2Var.b(aj8.class, jq8.a);
        wr2Var.b(kq7.class, nq8.a);
        wr2Var.b(ro8.class, pr8.a);
        wr2Var.b(po8.class, rr8.a);
        wr2Var.b(bp8.class, zr8.a);
        wr2Var.b(ap8.class, es8.a);
        wr2Var.b(sp8.class, vs8.a);
        wr2Var.b(op8.class, xs8.a);
        wr2Var.b(gp8.class, hs8.a);
        wr2Var.b(ep8.class, ks8.a);
        wr2Var.b(lp8.class, os8.a);
        wr2Var.b(ip8.class, rs8.a);
        wr2Var.b(ij9.class, m29.a);
        wr2Var.b(ki9.class, rv8.a);
        wr2Var.b(xi9.class, vx8.a);
        wr2Var.b(ti9.class, sx8.a);
        wr2Var.b(ni9.class, ew8.a);
        wr2Var.b(ej9.class, j29.a);
        wr2Var.b(bj9.class, g29.a);
        wr2Var.b(lj9.class, p29.a);
        wr2Var.b(qi9.class, qw8.a);
        wr2Var.b(uj9.class, f49.a);
        wr2Var.b(rj9.class, i49.a);
        wr2Var.b(oj9.class, c49.a);
        wr2Var.b(pg9.class, s29.a);
        wr2Var.b(w89.class, rw8.a);
        wr2Var.b(j99.class, bx8.a);
        wr2Var.b(p49.class, ut8.a);
        wr2Var.b(f89.class, kw8.a);
        wr2Var.b(c99.class, vw8.a);
        wr2Var.b(r79.class, xv8.a);
        wr2Var.b(d79.class, tv8.a);
        wr2Var.b(h79.class, uv8.a);
        wr2Var.b(z69.class, sv8.a);
        wr2Var.b(l79.class, vv8.a);
        wr2Var.b(wa9.class, px8.a);
        wr2Var.b(ta9.class, nx8.a);
        wr2Var.b(lf8.class, yp8.a);
        wr2Var.b(vh9.class, l39.a);
        wr2Var.b(di9.class, r39.a);
        wr2Var.b(zh9.class, o39.a);
        wr2Var.b(m49.class, pt8.a);
        wr2Var.b(a69.class, cv8.a);
        wr2Var.b(w59.class, av8.a);
        wr2Var.b(t59.class, zu8.a);
        wr2Var.b(ib9.class, gy8.a);
        wr2Var.b(pb9.class, ly8.a);
        wr2Var.b(lb9.class, iy8.a);
        wr2Var.b(kk8.class, vq8.a);
        wr2Var.b(sj8.class, yq8.a);
        wr2Var.b(zb9.class, sy8.a);
        wr2Var.b(kc9.class, zy8.a);
        wr2Var.b(dc9.class, vy8.a);
        wr2Var.b(gc9.class, xy8.a);
        wr2Var.b(ln8.class, dr8.a);
        wr2Var.b(wm8.class, er8.a);
        wr2Var.b(wg9.class, y29.a);
        wr2Var.b(sg9.class, v29.a);
        wr2Var.b(ph9.class, f39.a);
        wr2Var.b(sh9.class, i39.a);
        wr2Var.b(ld9.class, tz8.a);
        wr2Var.b(yd9.class, g09.a);
        wr2Var.b(od9.class, uz8.a);
        wr2Var.b(ud9.class, yz8.a);
        wr2Var.b(xo8.class, ur8.a);
        wr2Var.b(uo8.class, xr8.a);
        wr2Var.b(i89.class, mw8.a);
        wr2Var.b(x79.class, fw8.a);
        wr2Var.b(oc9.class, az8.a);
        wr2Var.b(uc9.class, gz8.a);
        wr2Var.b(rc9.class, dz8.a);
        wr2Var.b(no8.class, ir8.a);
        wr2Var.b(do8.class, lr8.a);
    }

    public Typeface i(Context context, List list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyN = n((p63[]) list.get(0), contentResolver);
            if (fontFamilyN == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyN);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily fontFamilyN2 = n((p63[]) list.get(i2), contentResolver);
                if (fontFamilyN2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyN2);
                }
            }
            return customFallbackBuilder.setStyle(k(fontFamilyN, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // defpackage.x00
    public boolean isEmpty() {
        return true;
    }

    public int j(char c, StringBuilder sb) {
        if (c == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
            return 1;
        }
        if (c >= 'A' && c <= 'Z') {
            sb.append((char) (c - '3'));
            return 1;
        }
        if (c < ' ') {
            sb.append((char) 0);
            sb.append(c);
            return 2;
        }
        if (c <= '/') {
            sb.append((char) 1);
            sb.append((char) (c - '!'));
            return 2;
        }
        if (c <= '@') {
            sb.append((char) 1);
            sb.append((char) (c - '+'));
            return 2;
        }
        if (c <= '_') {
            sb.append((char) 1);
            sb.append((char) (c - 'E'));
            return 2;
        }
        if (c > 127) {
            sb.append("\u0001\u001e");
            return j((char) (c - 128), sb) + 2;
        }
        sb.append((char) 2);
        sb.append((char) (c - '`'));
        return 2;
    }

    public int m() {
        return 1;
    }

    public void o(xr2 xr2Var) {
        StringBuilder sb = new StringBuilder();
        while (xr2Var.b()) {
            char cA = xr2Var.a();
            xr2Var.d++;
            int iJ = j(cA, sb);
            int length = xr2Var.c.length() + ((sb.length() / 3) * 2);
            xr2Var.c(length);
            int i = xr2Var.f.b - length;
            if (!xr2Var.b()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && i != 2) {
                    int length2 = sb.length();
                    sb.delete(length2 - iJ, length2);
                    xr2Var.d--;
                    iJ = j(xr2Var.a(), sb2);
                    xr2Var.f = null;
                }
                while (sb.length() % 3 == 1 && (iJ > 3 || i != 1)) {
                    int length3 = sb.length();
                    sb.delete(length3 - iJ, length3);
                    xr2Var.d--;
                    iJ = j(xr2Var.a(), sb2);
                    xr2Var.f = null;
                }
                break;
            }
            if (sb.length() % 3 == 0 && l3a.h(xr2Var.a, xr2Var.d, m()) != m()) {
                xr2Var.e = 0;
                break;
            }
        }
        r(xr2Var, sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dc1
    public void p(cn3 cn3Var, e67 e67Var) {
        rp1 rp1Var = null;
        switch (this.U) {
            case 6:
                cn3Var.getClass();
                cn3Var.X.f(ho3.m, new s8((o93) e67Var, rp1Var, 1));
                break;
            case 7:
                cn3Var.getClass();
                cn3Var.X.f(ho3.j, new db((n93) e67Var, rp1Var, 6));
                break;
            default:
                cn3Var.getClass();
                cn3Var.Y.f(ho3.q, new r8((q93) e67Var, rp1Var, 8));
                break;
        }
    }

    public void r(xr2 xr2Var, StringBuilder sb) {
        int length = (sb.length() / 3) * 2;
        int length2 = sb.length() % 3;
        int length3 = xr2Var.c.length() + length;
        xr2Var.c(length3);
        int i = xr2Var.f.b - length3;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                t(xr2Var, sb);
            }
            if (xr2Var.b()) {
                xr2Var.d((char) 254);
            }
        } else if (i == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                t(xr2Var, sb);
            }
            if (xr2Var.b()) {
                xr2Var.d((char) 254);
            }
            xr2Var.d--;
        } else {
            if (length2 != 0) {
                ev2.r("Unexpected case. Please report!");
                return;
            }
            while (sb.length() >= 3) {
                t(xr2Var, sb);
            }
            if (i > 0 || xr2Var.b()) {
                xr2Var.d((char) 254);
            }
        }
        xr2Var.e = 0;
    }

    public /* synthetic */ sv4(int i) {
        this.U = i;
    }
}
