package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r89 {
    public static d82 a(String str, yl6 yl6Var) {
        ta1 ta1Var = new ta1(22);
        da2 da2Var = af2.a;
        o92 o92Var = o92.W;
        y37 y37VarA = e7a.a();
        o92Var.getClass();
        return new d82(str, new zm4(yl6Var), ta1Var, l69.a(e69.h(o92Var, y37VarA)));
    }

    public static final zg5 b(int i, ra3 ra3Var, int i2) {
        TypedValue typedValue;
        boolean z;
        Context context = (Context) ra3Var.j(id.b);
        Resources resources = (Resources) ra3Var.j(id.c);
        n56 n56Var = (n56) ra3Var.j(id.e);
        synchronized (n56Var) {
            typedValue = (TypedValue) n56Var.a.b(i);
            z = true;
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources.getValue(i, typedValue, true);
                lx4 lx4Var = n56Var.a;
                int iD = lx4Var.d(i);
                Object[] objArr = lx4Var.c;
                Object obj = objArr[iD];
                lx4Var.b[iD] = i;
                objArr[iD] = typedValue;
            }
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence == null || !r27.z(charSequence, ".xml")) {
            ra3Var.a0(-1771643000);
            Object theme = context.getTheme();
            boolean zF = ra3Var.f(charSequence);
            if ((((i2 & 14) ^ 6) <= 4 || !ra3Var.d(i)) && (i2 & 6) != 4) {
                z = false;
            }
            boolean zF2 = zF | z | ra3Var.f(theme);
            Object objO = ra3Var.O();
            if (zF2 || objO == wk1.a) {
                try {
                    Drawable drawable = resources.getDrawable(i, null);
                    drawable.getClass();
                    objO = new ye(((BitmapDrawable) drawable).getBitmap());
                    ra3Var.k0(objO);
                } catch (Exception e) {
                    throw new ii1("Error attempting to load resource: " + ((Object) charSequence), e);
                }
            }
            m40 m40Var = new m40((ye) objO);
            ra3Var.p(false);
            return m40Var;
        }
        ra3Var.a0(-1771798434);
        Resources.Theme theme2 = context.getTheme();
        int i3 = typedValue.changingConfigurations;
        nt3 nt3Var = (nt3) ra3Var.j(id.d);
        mt3 mt3Var = new mt3(theme2, i);
        WeakReference weakReference = (WeakReference) nt3Var.a.get(mt3Var);
        lt3 lt3VarD = weakReference != null ? (lt3) weakReference.get() : null;
        if (lt3VarD == null) {
            XmlResourceParser xml = resources.getXml(i);
            int next = xml.next();
            while (next != 2 && next != 1) {
                next = xml.next();
            }
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (!oz3.d(xml.getName(), "vector")) {
                ev2.o("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
                return null;
            }
            lt3VarD = no8.d(theme2, resources, xml, i3);
            nt3Var.a.put(mt3Var, new WeakReference(lt3VarD));
        }
        cs7 cs7VarD = do8.d(lt3VarD.a, ra3Var);
        ra3Var.p(false);
        return cs7VarD;
    }

    public static int c(byte[] bArr, int i, qs qsVar) throws d49 {
        int iH = h(bArr, i, qsVar);
        int i2 = qsVar.a;
        if (i2 < 0) {
            b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - iH) {
            b66.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i2 == 0) {
            qsVar.c = kz8.V;
            return iH;
        }
        qsVar.c = kz8.m(bArr, iH, i2);
        return iH + i2;
    }

    public static int d(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int e(e79 e79Var, int i, byte[] bArr, int i2, int i3, c39 c39Var, qs qsVar) throws d49 {
        n29 n29VarD = e79Var.d();
        e79 e79Var2 = e79Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        qs qsVar2 = qsVar;
        int iM = m(n29VarD, e79Var2, bArr2, i2, i4, qsVar2);
        e79Var2.a(n29VarD);
        qsVar2.c = n29VarD;
        c39Var.add(n29VarD);
        while (iM < i4) {
            qs qsVar3 = qsVar2;
            int i5 = i4;
            int iH = h(bArr2, iM, qsVar3);
            if (i != qsVar3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            e79 e79Var3 = e79Var2;
            n29 n29VarD2 = e79Var3.d();
            iM = m(n29VarD2, e79Var3, bArr3, iH, i5, qsVar3);
            e79Var2 = e79Var3;
            bArr2 = bArr3;
            i4 = i5;
            qsVar2 = qsVar3;
            e79Var2.a(n29VarD2);
            qsVar2.c = n29VarD2;
            c39Var.add(n29VarD2);
        }
        return iM;
    }

    public static int f(byte[] bArr, int i, c39 c39Var, qs qsVar) throws d49 {
        q29 q29Var = (q29) c39Var;
        int iH = h(bArr, i, qsVar);
        int i2 = qsVar.a;
        if (i2 < 0) {
            b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - iH) {
            b66.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i3 = i2 + iH;
        while (iH < i3) {
            iH = h(bArr, iH, qsVar);
            q29Var.h(qsVar.a);
        }
        if (iH == i3) {
            return iH;
        }
        b66.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int g(int i, byte[] bArr, int i2, int i3, z89 z89Var, qs qsVar) throws d49 {
        if ((i >>> 3) == 0) {
            b66.q("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iK = k(bArr, i2, qsVar);
            z89Var.c(i, Long.valueOf(qsVar.b));
            return iK;
        }
        if (i4 == 1) {
            z89Var.c(i, Long.valueOf(n(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iH = h(bArr, i2, qsVar);
            int i5 = qsVar.a;
            if (i5 < 0) {
                b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i5 > bArr.length - iH) {
                b66.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i5 == 0) {
                z89Var.c(i, kz8.V);
            } else {
                z89Var.c(i, kz8.m(bArr, iH, i5));
            }
            return iH + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                z89Var.c(i, Integer.valueOf(d(i2, bArr)));
                return i2 + 4;
            }
            b66.q("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        z89 z89VarB = z89.b();
        int i7 = qsVar.d + 1;
        qsVar.d = i7;
        o(i7);
        int i8 = 0;
        while (i2 < i3) {
            int iH2 = h(bArr, i2, qsVar);
            int i9 = qsVar.a;
            if (i9 == i6) {
                i8 = i9;
                i2 = iH2;
                break;
            }
            i2 = g(i9, bArr, iH2, i3, z89VarB, qsVar);
            i8 = i9;
        }
        qsVar.d--;
        if (i2 > i3 || i8 != i6) {
            b66.q("Failed to parse the message.");
            return 0;
        }
        z89Var.c(i, z89VarB);
        return i2;
    }

    public static int h(byte[] bArr, int i, qs qsVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return i(b, bArr, i2, qsVar);
        }
        qsVar.a = b;
        return i2;
    }

    public static int i(int i, byte[] bArr, int i2, qs qsVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            qsVar.a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            qsVar.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            qsVar.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            qsVar.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                qsVar.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int j(int i, byte[] bArr, int i2, int i3, c39 c39Var, qs qsVar) {
        q29 q29Var = (q29) c39Var;
        int iH = h(bArr, i2, qsVar);
        q29Var.h(qsVar.a);
        while (iH < i3) {
            int iH2 = h(bArr, iH, qsVar);
            if (i != qsVar.a) {
                break;
            }
            iH = h(bArr, iH2, qsVar);
            q29Var.h(qsVar.a);
        }
        return iH;
    }

    public static int k(byte[] bArr, int i, qs qsVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            qsVar.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        qsVar.b = j2;
        return i3;
    }

    public static int l(Object obj, e79 e79Var, byte[] bArr, int i, int i2, int i3, qs qsVar) throws d49 {
        int i4 = qsVar.d + 1;
        qsVar.d = i4;
        o(i4);
        int iT = ((b69) e79Var).t(obj, bArr, i, i2, i3, qsVar);
        qsVar.d--;
        qsVar.c = obj;
        return iT;
    }

    public static int m(Object obj, e79 e79Var, byte[] bArr, int i, int i2, qs qsVar) throws d49 {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = i(i4, bArr, i3, qsVar);
            i4 = qsVar.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            b66.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i6 = qsVar.d + 1;
        qsVar.d = i6;
        o(i6);
        int i7 = i5 + i4;
        e79Var.i(obj, bArr, i5, i7, qsVar);
        qsVar.d--;
        qsVar.c = obj;
        return i7;
    }

    public static long n(int i, byte[] bArr) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public static void o(int i) throws d49 {
        if (i < 100) {
            return;
        }
        b66.q("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}
