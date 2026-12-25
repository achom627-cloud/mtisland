package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.Parcel;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.MotionEvent;
import android.widget.ImageView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cf implements gg8 {
    public final /* synthetic */ int U;
    public int V;
    public Object W;
    public Object X;

    /* JADX WARN: Code duplicated, block: B:30:0x00de  */
    public cf(ox3 ox3Var, d9a d9aVar) {
        Object p92Var;
        this.U = 8;
        cf cfVarE = d9aVar.e();
        int i = ox3Var.U;
        if (i < 0) {
            yv3.c("negative nearestRange.first");
        }
        int iMin = Math.min(ox3Var.V, cfVarE.V - 1);
        if (iMin < i) {
            ux4 ux4Var = z85.a;
            ux4Var.getClass();
            this.W = ux4Var;
            this.X = new Object[0];
            this.V = 0;
            return;
        }
        int i2 = (iMin - i) + 1;
        this.X = new Object[i2];
        this.V = i;
        ux4 ux4Var2 = new ux4(i2);
        ty4 ty4Var = (ty4) cfVarE.W;
        if (i < 0 || i >= cfVarE.V) {
            yv3.e("Index " + i + ", size " + cfVarE.V);
        }
        if (iMin < 0 || iMin >= cfVarE.V) {
            yv3.e("Index " + iMin + ", size " + cfVarE.V);
        }
        if (iMin < i) {
            yv3.a("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i + ")");
        }
        int iA = n6a.a(i, ty4Var);
        int i3 = ((cz3) ty4Var.U[iA]).a;
        while (i3 <= iMin) {
            cz3 cz3Var = (cz3) ty4Var.U[iA];
            z83 key = cz3Var.c.getKey();
            int i4 = cz3Var.a;
            int iMax = Math.max(i, i4);
            int iMin2 = Math.min(iMin, (cz3Var.b + i4) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    if (key != null) {
                        p92Var = key.n(Integer.valueOf(iMax - i4));
                        p92Var = p92Var == null ? new p92(iMax) : p92Var;
                    }
                    ux4Var2.g(iMax, p92Var);
                    ((Object[]) this.X)[iMax - this.V] = p92Var;
                    iMax = iMax != iMin2 ? iMax + 1 : iMax;
                }
            }
            i3 += cz3Var.b;
            iA++;
        }
        this.W = ux4Var2;
    }

    public static cf e(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        float f;
        float f2;
        Shader.TileMode tileMode;
        Shader radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = lg1.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new cf((Shader) null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayD = z48.d(resources, theme, attributeSetAsAttributeSet, ez5.e);
        float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayD.getFloat(8, 0.0f) : 0.0f;
        float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayD.getFloat(9, 0.0f) : 0.0f;
        float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayD.getFloat(10, 0.0f) : 0.0f;
        float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayD.getFloat(11, 0.0f) : 0.0f;
        float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayD.getFloat(3, 0.0f) : 0.0f;
        float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayD.getFloat(4, 0.0f) : 0.0f;
        int i2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayD.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayD.getColor(0, 0) : 0;
        boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayD.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayD.getColor(1, 0) : 0;
        int i3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayD.getInt(6, 0) : 0;
        float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayD.getFloat(5, 0.0f) : 0.0f;
        typedArrayD.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f10 = f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f5;
            if (next2 == 1) {
                f2 = f6;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f6;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayD2 = z48.d(resources, theme, attributeSetAsAttributeSet, ez5.f);
                boolean zHasValue = typedArrayD2.hasValue(0);
                boolean zHasValue2 = typedArrayD2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayD2.getColor(0, 0);
                float f11 = typedArrayD2.getFloat(1, 0.0f);
                typedArrayD2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f11));
            }
            f5 = f;
            f6 = f2;
        }
        ds1 ds1Var = arrayList2.size() > 0 ? new ds1(arrayList2, arrayList) : null;
        if (ds1Var == null) {
            ds1Var = z ? new ds1(color, color2, color3) : new ds1(color, color3);
        }
        if (i2 != 1) {
            if (i2 != 2) {
                int[] iArr = (int[]) ds1Var.V;
                float[] fArr = (float[]) ds1Var.W;
                if (i3 != 1) {
                    tileMode2 = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f3, f4, f, f2, iArr, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(f7, f8, (int[]) ds1Var.V, (float[]) ds1Var.W);
            }
        } else {
            if (f10 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr2 = (int[]) ds1Var.V;
            float[] fArr2 = (float[]) ds1Var.W;
            if (i3 != 1) {
                tileMode = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f7, f8, f10, iArr2, fArr2, tileMode);
        }
        return new cf(radialGradient, (ColorStateList) null, 0);
    }

    public static int t(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int i4 = ((ia4) list.get(i3)).a - i;
            if (i4 < 0) {
                i2 = i3 + 1;
            } else {
                if (i4 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public void a(int i, z74 z74Var) {
        if (i < 0) {
            yv3.a("size should be >=0");
        }
        if (i == 0) {
            return;
        }
        cz3 cz3Var = new cz3(this.V, i, z74Var);
        this.V += i;
        ((ty4) this.W).c(cz3Var);
    }

    public void b() {
        pm1 pm1Var;
        ImageView imageView = (ImageView) this.W;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            int i = wj2.a;
        }
        if (drawable == null || (pm1Var = (pm1) this.X) == null) {
            return;
        }
        yo.d(drawable, pm1Var, imageView.getDrawableState());
    }

    public boolean c(int i, int i2) {
        int iN = n(i);
        return iN == i2 || iN == -1 || iN == -2;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e7 A[PHI: r5 r16 r17
      0x00e7: PHI (r5v6 ??) = (r5v2 ??), (r5v4 short[]), (r5v8 ??) binds: [B:78:0x01a9, B:60:0x0147, B:42:0x00db] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r16v1 int) = (r16v0 int), (r16v0 int), (r16v2 int) binds: [B:78:0x01a9, B:60:0x0147, B:42:0x00db] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r17v1 char) = (r17v0 char), (r17v0 char), (r17v2 char) binds: [B:78:0x01a9, B:60:0x0147, B:42:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v8 */
    public w26 d() {
        int iHighestOneBit;
        int i;
        char c;
        short[] sArr;
        ?? r6;
        int i2;
        char c2;
        w26 w26Var;
        au3 au3Var = (au3) this.X;
        if (au3Var != null) {
            throw au3Var.a();
        }
        int i3 = this.V;
        Object[] objArrCopyOf = (Object[]) this.W;
        if (i3 == 0) {
            w26Var = w26.b0;
        } else {
            au3 au3Var2 = null;
            ?? r3 = 0;
            au3 au3Var3 = null;
            au3 au3Var4 = null;
            int i4 = 0;
            int i5 = 1;
            if (i3 == 1) {
                Objects.requireNonNull(objArrCopyOf[0]);
                Objects.requireNonNull(objArrCopyOf[1]);
                w26Var = new w26(i5, i4, au3Var2, objArrCopyOf);
            } else {
                qi9.e(i3, objArrCopyOf.length >> 1);
                int i6 = bu3.a0;
                char c3 = 2;
                int iMax = Math.max(i3, 2);
                if (iMax < 751619276) {
                    iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
                    while (((double) iHighestOneBit) * 0.7d < iMax) {
                        iHighestOneBit <<= 1;
                    }
                } else {
                    iHighestOneBit = 1073741824;
                    if (!(iMax < 1073741824)) {
                        ev2.o("collection too large");
                        return null;
                    }
                }
                if (i3 == 1) {
                    Objects.requireNonNull(objArrCopyOf[0]);
                    Objects.requireNonNull(objArrCopyOf[1]);
                    i = 1;
                    c = 2;
                } else {
                    int i7 = iHighestOneBit - 1;
                    byte b = -1;
                    if (iHighestOneBit <= 128) {
                        byte[] bArr = new byte[iHighestOneBit];
                        Arrays.fill(bArr, (byte) -1);
                        int i8 = 0;
                        int i9 = 0;
                        while (i8 < i3) {
                            int i10 = i8 * 2;
                            int i11 = i9 * 2;
                            Object obj = objArrCopyOf[i10];
                            Objects.requireNonNull(obj);
                            Object obj2 = objArrCopyOf[i10 ^ i5];
                            Objects.requireNonNull(obj2);
                            int iE = a3a.e(obj.hashCode());
                            while (true) {
                                int i12 = iE & i7;
                                i2 = i5;
                                c2 = c3;
                                int i13 = bArr[i12] & 255;
                                if (i13 == 255) {
                                    bArr[i12] = (byte) i11;
                                    if (i9 < i8) {
                                        objArrCopyOf[i11] = obj;
                                        objArrCopyOf[i11 ^ 1] = obj2;
                                    }
                                    i9++;
                                    break;
                                }
                                if (obj.equals(objArrCopyOf[i13 == true ? 1 : 0])) {
                                    int i14 = ~i13;
                                    Object obj3 = objArrCopyOf[i14 == true ? 1 : 0];
                                    Objects.requireNonNull(obj3);
                                    au3Var3 = new au3(obj, obj2, obj3);
                                    objArrCopyOf[i14 == true ? 1 : 0] = obj2;
                                    break;
                                }
                                iE = i12 + 1;
                                i5 = i2;
                                c3 = c2;
                            }
                            i8++;
                            i5 = i2;
                            c3 = c2;
                        }
                        i = i5;
                        c = c3;
                        if (i9 == i3) {
                            r3 = bArr;
                        } else {
                            sArr = new Object[3];
                            sArr[0] = bArr;
                            sArr[i] = Integer.valueOf(i9);
                            sArr[c] = au3Var3;
                            r3 = sArr;
                        }
                    } else {
                        i = 1;
                        c = 2;
                        if (iHighestOneBit <= 32768) {
                            sArr = new short[iHighestOneBit];
                            Arrays.fill(sArr, (short) -1);
                            int i15 = 0;
                            for (int i16 = 0; i16 < i3; i16++) {
                                int i17 = i16 * 2;
                                int i18 = i15 * 2;
                                Object obj4 = objArrCopyOf[i17];
                                Objects.requireNonNull(obj4);
                                Object obj5 = objArrCopyOf[i17 ^ 1];
                                Objects.requireNonNull(obj5);
                                int iE2 = a3a.e(obj4.hashCode());
                                while (true) {
                                    int i19 = iE2 & i7;
                                    int i20 = sArr[i19] & 65535;
                                    if (i20 == 65535) {
                                        sArr[i19] = (short) i18;
                                        if (i15 < i16) {
                                            objArrCopyOf[i18] = obj4;
                                            objArrCopyOf[i18 ^ 1] = obj5;
                                        }
                                        i15++;
                                        break;
                                    }
                                    if (obj4.equals(objArrCopyOf[i20 == true ? 1 : 0])) {
                                        int i21 = ~i20;
                                        Object obj6 = objArrCopyOf[i21 == true ? 1 : 0];
                                        Objects.requireNonNull(obj6);
                                        au3Var4 = new au3(obj4, obj5, obj6);
                                        objArrCopyOf[i21 == true ? 1 : 0] = obj5;
                                        break;
                                    }
                                    iE2 = i19 + 1;
                                }
                            }
                            if (i15 == i3) {
                                r3 = sArr;
                            } else {
                                r6 = new Object[]{sArr, Integer.valueOf(i15), au3Var4};
                                r3 = r6;
                            }
                        } else {
                            sArr = new int[iHighestOneBit];
                            Arrays.fill((int[]) sArr, -1);
                            int i22 = 0;
                            int i23 = 0;
                            while (i22 < i3) {
                                int i24 = i22 * 2;
                                int i25 = i23 * 2;
                                Object obj7 = objArrCopyOf[i24];
                                Objects.requireNonNull(obj7);
                                Object obj8 = objArrCopyOf[i24 ^ 1];
                                Objects.requireNonNull(obj8);
                                int iE3 = a3a.e(obj7.hashCode());
                                while (true) {
                                    int i26 = iE3 & i7;
                                    ?? r15 = sArr[i26];
                                    if (r15 == b) {
                                        sArr[i26] = i25;
                                        if (i23 < i22) {
                                            objArrCopyOf[i25] = obj7;
                                            objArrCopyOf[i25 ^ 1] = obj8;
                                        }
                                        i23++;
                                        break;
                                    }
                                    if (obj7.equals(objArrCopyOf[r15])) {
                                        int i27 = r15 ^ 1;
                                        Object obj9 = objArrCopyOf[i27 == true ? 1 : 0];
                                        Objects.requireNonNull(obj9);
                                        au3Var2 = new au3(obj7, obj8, obj9);
                                        objArrCopyOf[i27 == true ? 1 : 0] = obj8;
                                        break;
                                    }
                                    iE3 = i26 + 1;
                                    b = -1;
                                }
                                i22++;
                                b = -1;
                            }
                            if (i23 == i3) {
                                r3 = sArr;
                            } else {
                                r6 = new Object[]{sArr, Integer.valueOf(i23), au3Var2};
                                r3 = r6;
                            }
                        }
                    }
                }
                boolean z = r3 instanceof Object[];
                ?? r4 = r3;
                if (z) {
                    Object[] objArr = (Object[]) r3;
                    this.X = (au3) objArr[c];
                    Object obj10 = objArr[0];
                    int iIntValue = ((Integer) objArr[i]).intValue();
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue * 2);
                    r4 = obj10;
                    i3 = iIntValue;
                }
                w26Var = new w26(i3, i4, r4, objArrCopyOf);
            }
        }
        au3 au3Var5 = (au3) this.X;
        if (au3Var5 == null) {
            return w26Var;
        }
        throw au3Var5.a();
    }

    public void f(int i, int i2) {
        if (i > 131072) {
            yv3.a("Requested item capacity " + i + " is larger than max supported: 131072!");
        }
        int[] iArr = (int[]) this.W;
        if (iArr.length < i) {
            int length = iArr.length;
            while (length < i) {
                length *= 2;
            }
            int[] iArr2 = new int[length];
            bt.n(i2, 0, 12, (int[]) this.W, iArr2);
            this.W = iArr2;
        }
    }

    public void g(int i) {
        rs rsVar = (rs) this.X;
        int i2 = this.V;
        int i3 = i - i2;
        if (i3 < 0 || i3 >= 131072) {
            int iMax = Math.max(i - (((int[]) this.W).length / 2), 0);
            this.V = iMax;
            int i4 = iMax - i2;
            int[] iArr = (int[]) this.W;
            if (i4 >= 0) {
                if (i4 < iArr.length) {
                    bt.j(0, i4, iArr.length, iArr, iArr);
                }
                int[] iArr2 = (int[]) this.W;
                Arrays.fill(iArr2, Math.max(0, iArr2.length - i4), ((int[]) this.W).length, 0);
            } else {
                int i5 = -i4;
                if (iArr.length + i5 < 131072) {
                    f(iArr.length + i5 + 1, i5);
                } else {
                    if (i5 < iArr.length) {
                        bt.j(i5, 0, iArr.length - i5, iArr, iArr);
                    }
                    int[] iArr3 = (int[]) this.W;
                    Arrays.fill(iArr3, 0, Math.min(iArr3.length, i5), 0);
                }
            }
        } else {
            f(i3 + 1, 0);
        }
        while (!rsVar.isEmpty() && ((ia4) rsVar.first()).a < this.V) {
            rsVar.removeFirst();
        }
        while (!rsVar.isEmpty() && ((ia4) rsVar.last()).a > this.V + ((int[]) this.W).length) {
            rsVar.removeLast();
        }
    }

    public int h(int i, int i2) {
        do {
            i--;
            if (-1 >= i) {
                return -1;
            }
        } while (!c(i, i2));
        return i;
    }

    public cz3 i(int i) {
        if (i < 0 || i >= this.V) {
            yv3.e("Index " + i + ", size " + this.V);
        }
        cz3 cz3Var = (cz3) this.X;
        if (cz3Var != null) {
            int i2 = cz3Var.a;
            if (i < cz3Var.b + i2 && i2 <= i) {
                return cz3Var;
            }
        }
        ty4 ty4Var = (ty4) this.W;
        cz3 cz3Var2 = (cz3) ty4Var.U[n6a.a(i, ty4Var)];
        this.X = cz3Var2;
        return cz3Var2;
    }

    @Override // defpackage.gg8
    public boolean j(Parcel parcel, int i) {
        int callingUid = Binder.getCallingUid();
        int i2 = this.V;
        if (callingUid == i2) {
            return ((gg8) this.X).j(parcel, i);
        }
        Logger logger = (Logger) this.W;
        Level level = Level.WARNING;
        StringBuilder sb = new StringBuilder(String.valueOf(callingUid).length() + 20 + String.valueOf(i2).length());
        sb.append("dropped txn from ");
        sb.append(callingUid);
        sb.append(" !=");
        sb.append(i2);
        logger.logp(level, "io.grpc.binder.internal.TransactionUtils$1", "handleTransaction", sb.toString());
        return false;
    }

    public int[] k(int i) {
        rs rsVar = (rs) this.X;
        ia4 ia4Var = (ia4) df1.I(t(i, rsVar), rsVar);
        if (ia4Var != null) {
            return ia4Var.b;
        }
        return null;
    }

    public int l(Object obj) {
        ux4 ux4Var = (ux4) this.W;
        int iD = ux4Var.d(obj);
        if (iD >= 0) {
            return ux4Var.c[iD];
        }
        return -1;
    }

    public Object m(int i) {
        Object[] objArr = (Object[]) this.X;
        int i2 = i - this.V;
        if (i2 < 0 || i2 >= objArr.length) {
            return null;
        }
        return objArr[i2];
    }

    public int n(int i) {
        int i2 = this.V;
        if (i < i2) {
            return -1;
        }
        int[] iArr = (int[]) this.W;
        if (i >= iArr.length + i2) {
            return -1;
        }
        return iArr[i - i2] - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int o(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, boolean z3) {
        int i8 = i & 33554431;
        long[] jArr = (long[]) this.W;
        int i9 = this.V;
        int i10 = i9 + 3;
        this.V = i10;
        int length = jArr.length;
        if (length <= i10) {
            int iMax = Math.max(length * 2, i10);
            this.W = Arrays.copyOf(jArr, iMax);
            this.X = Arrays.copyOf((long[]) this.X, iMax);
        }
        long[] jArr2 = (long[]) this.W;
        jArr2[i9] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
        jArr2[i9 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
        int i11 = i6 & 33554431;
        jArr2[i9 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | 1152921504606846976L | (((long) Math.min(0, 1023)) << 50) | (((long) i11) << 25) | ((long) (i & 33554431));
        if (i6 == -1) {
            return i9;
        }
        if ((i7 != -4) == false) {
            vv3.b("Inserted child " + i8 + " without valid parent index");
        }
        int i12 = i7 + 2;
        long j = jArr2[i12];
        if (!((33554431 & ((int) j)) == i11)) {
            vv3.b("Inserted child " + i8 + " without valid parent index or parent " + i11 + " not found");
        }
        int i13 = y16.b;
        jArr2[i12] = ((-1151795604700004353L) & j) | (((long) Math.min((i9 - i7) / 3, 1023)) << 50);
        return i9;
    }

    public boolean p() {
        ColorStateList colorStateList;
        return ((Shader) this.W) == null && (colorStateList = (ColorStateList) this.X) != null && colorStateList.isStateful();
    }

    public void q(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.W;
        Context context = imageView.getContext();
        int[] iArr = iz5.f;
        uu4 uu4VarS = uu4.S(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) uu4VarS.W;
        Context context2 = imageView.getContext();
        TypedArray typedArray2 = (TypedArray) uu4VarS.W;
        WeakHashMap weakHashMap = vt7.a;
        tt7.b(imageView, context2, iArr, attributeSet, typedArray2, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = a3a.d(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                int i2 = wj2.a;
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(uu4VarS.B(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(wj2.a(typedArray.getInt(3, -1), null));
            }
        } finally {
            uu4VarS.T();
        }
    }

    public void r(Object obj, String str) {
        int i = (this.V + 1) * 2;
        Object[] objArr = (Object[]) this.W;
        if (i > objArr.length) {
            int length = objArr.length;
            if (i < 0) {
                ev2.o("cannot store more than MAX_VALUE elements");
                return;
            }
            if (i > length) {
                length = length + (length >> 1) + 1;
                if (length < i) {
                    length = Integer.highestOneBit(i - 1) << 1;
                }
                if (length < 0) {
                    length = Integer.MAX_VALUE;
                }
            }
            this.W = Arrays.copyOf(objArr, length);
        }
        if (obj == null) {
            throw new NullPointerException("null value in entry: " + ((Object) str) + "=null");
        }
        Object[] objArr2 = (Object[]) this.W;
        int i2 = this.V;
        int i3 = i2 * 2;
        objArr2[i3] = str;
        objArr2[i3 + 1] = obj;
        this.V = i2 + 1;
    }

    public void s() {
        bt.t(0, 0, 6, (int[]) this.W);
        ((rs) this.X).clear();
    }

    public String toString() {
        switch (this.U) {
            case 11:
                StringBuilder sb = new StringBuilder();
                if (((cx5) this.W) == cx5.W) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.V);
                sb.append(' ');
                sb.append((String) this.X);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(int[] iArr, int i) {
        rs rsVar = (rs) this.X;
        int iT = t(i, rsVar);
        if (iT < 0) {
            if (iArr == null) {
                return;
            }
            rsVar.add(-(iT + 1), new ia4(iArr, i));
        } else if (iArr == null) {
            rsVar.c(iT);
        } else {
            ((ia4) rsVar.get(iT)).b = iArr;
        }
    }

    public void v(int i, int i2) {
        if (i < 0) {
            yv3.a("Negative lanes are not supported");
        }
        g(i);
        ((int[]) this.W)[i - this.V] = i2 + 1;
    }

    public void w(int i, int i2, int i3, long j) {
        long j2;
        char c;
        int i4;
        char c2 = '2';
        if ((((int) (j >> 50)) & 1023) > 0) {
            int i5 = y16.b;
            long j3 = -1125899873288193L;
            int i6 = 33554431;
            char c3 = 25;
            long[] jArr = (long[]) this.W;
            long[] jArr2 = (long[]) this.X;
            int i7 = this.V;
            jArr2[0] = (j & (-1125899873288193L)) | (((long) (i & 33554431)) << 25);
            int i8 = 1;
            while (i8 > 0) {
                i8--;
                long j4 = jArr2[i8];
                int i9 = ((int) j4) & i6;
                int i10 = ((int) (j4 >> c3)) & i6;
                int i11 = ((int) (j4 >> c2)) & 1023;
                int i12 = i11 == 1023 ? i7 : (i11 * 3) + i10;
                if (i10 < 0) {
                    return;
                }
                while (i10 < i7 - 2 && i10 <= i12) {
                    int i13 = i10 + 2;
                    long j5 = jArr[i13];
                    char c4 = c2;
                    int i14 = i6;
                    if ((((int) (j5 >> c3)) & i14) == i9) {
                        long j6 = jArr[i10];
                        int i15 = i10 + 1;
                        j2 = j3;
                        long j7 = jArr[i15];
                        c = c3;
                        i4 = i12;
                        jArr[i10] = (((long) (((int) j6) + i3)) & 4294967295L) | (((long) (((int) (j6 >> 32)) + i2)) << 32);
                        jArr[i15] = (((long) (((int) j7) + i3)) & 4294967295L) | (((long) (((int) (j7 >> 32)) + i2)) << 32);
                        jArr[i13] = (((j5 >> 63) & 1) << 60) | j5;
                        if ((((int) (j5 >> c4)) & 1023) > 0) {
                            int i16 = y16.b;
                            jArr2[i8] = (j5 & j2) | (((long) ((i10 + 3) & i14)) << c);
                            i8++;
                        }
                    } else {
                        j2 = j3;
                        c = c3;
                        i4 = i12;
                    }
                    i10 += 3;
                    i12 = i4;
                    c3 = c;
                    i6 = i14;
                    c2 = c4;
                    j3 = j2;
                }
                c3 = c3;
                i6 = i6;
                c2 = c2;
                j3 = j3;
            }
        }
    }

    public void x(String str, my2 my2Var) {
        int i = this.V + 1;
        Object[] objArr = (Object[]) this.W;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            if (i2 < 0) {
                ev2.o("cannot store more than Integer.MAX_VALUE elements");
                return;
            }
            if (i2 > length) {
                length = length + (length >> 1) + 1;
                if (length < i2) {
                    int iHighestOneBit = Integer.highestOneBit(i2 - 1);
                    length = iHighestOneBit + iHighestOneBit;
                }
                if (length < 0) {
                    length = Integer.MAX_VALUE;
                }
            }
            this.W = Arrays.copyOf(objArr, length);
        }
        Object[] objArr2 = (Object[]) this.W;
        int i3 = this.V;
        int i4 = i3 + i3;
        objArr2[i4] = str;
        objArr2[i4 + 1] = my2Var;
        this.V = i3 + 1;
    }

    public byte[] y() {
        z09 z09Var = z09.d0;
        ((ev1) this.X).i = false;
        ev1 ev1Var = (ev1) this.X;
        ev1Var.g = Boolean.FALSE;
        c58 c58Var = new c58(ev1Var);
        kf1 kf1Var = (kf1) this.W;
        kf1Var.V = c58Var;
        g68.i();
        p4a p4aVar = new p4a(kf1Var);
        h49 h49Var = new h49();
        h49Var.U = new HashMap();
        h49Var.V = new HashMap();
        h49Var.W = na8.g;
        h49Var.b(p4a.class, bo9.a);
        h49Var.b(c58.class, gz9.a);
        h49Var.b(r4a.class, do9.a);
        h49Var.b(x4a.class, ho9.a);
        h49Var.b(t4a.class, fo9.a);
        h49Var.b(v4a.class, jo9.a);
        h49Var.b(r1a.class, ek9.a);
        h49Var.b(p1a.class, bk9.a);
        h49Var.b(n3a.class, ym9.a);
        h49Var.b(n9a.class, uu9.a);
        h49Var.b(n1a.class, yj9.a);
        h49Var.b(l1a.class, vj9.a);
        h49Var.b(z6a.class, hr9.a);
        h49Var.b(y58.class, hm9.a);
        h49Var.b(f3a.class, om9.a);
        h49Var.b(c3a.class, fm9.a);
        h49Var.b(a7a.class, jr9.a);
        h49Var.b(k9a.class, pu9.a);
        h49Var.b(l9a.class, qu9.a);
        h49Var.b(j9a.class, nu9.a);
        h49Var.b(f5a.class, vo9.a);
        h49Var.b(x58.class, th9.a);
        h49Var.b(g5a.class, xo9.a);
        h49Var.b(o7a.class, fs9.a);
        h49Var.b(r7a.class, ls9.a);
        h49Var.b(q7a.class, js9.a);
        h49Var.b(p7a.class, hs9.a);
        h49Var.b(a8a.class, dt9.a);
        h49Var.b(c8a.class, ft9.a);
        h49Var.b(g8a.class, jt9.a);
        h49Var.b(e8a.class, ht9.a);
        h49Var.b(d5a.class, to9.a);
        h49Var.b(i8a.class, lt9.a);
        h49Var.b(k8a.class, nt9.a);
        h49Var.b(m8a.class, pt9.a);
        h49Var.b(o8a.class, rt9.a);
        h49Var.b(w8a.class, cu9.a);
        h49Var.b(u8a.class, du9.a);
        h49Var.b(z7a.class, vs9.a);
        h49Var.b(y3a.class, pn9.a);
        h49Var.b(x7a.class, zs9.a);
        h49Var.b(w7a.class, xs9.a);
        h49Var.b(y7a.class, bt9.a);
        h49Var.b(m9a.class, su9.a);
        h49Var.b(k58.class, sz9.a);
        h49Var.b(p0a.class, li9.a);
        h49Var.b(l0a.class, ei9.a);
        h49Var.b(j0a.class, bi9.a);
        h49Var.b(n0a.class, ii9.a);
        h49Var.b(t0a.class, ri9.a);
        h49Var.b(r0a.class, oi9.a);
        h49Var.b(v0a.class, vi9.a);
        h49Var.b(x0a.class, zi9.a);
        h49Var.b(z0a.class, cj9.a);
        h49Var.b(b1a.class, gj9.a);
        h49Var.b(d1a.class, jj9.a);
        h49Var.b(db9.class, zg9.a);
        h49Var.b(jb9.class, nh9.a);
        h49Var.b(gb9.class, ch9.a);
        h49Var.b(r3a.class, ln9.a);
        h49Var.b(t1a.class, gk9.a);
        h49Var.b(y59.class, qb9.a);
        h49Var.b(u59.class, ub9.a);
        h49Var.b(a3a.class, am9.a);
        h49Var.b(g69.class, xb9.a);
        h49Var.b(c69.class, bc9.a);
        h49Var.b(wd5.class, md9.a);
        h49Var.b(v79.class, qd9.a);
        h49Var.b(m69.class, ec9.a);
        h49Var.b(j69.class, ic9.a);
        h49Var.b(o89.class, ke9.a);
        h49Var.b(m89.class, ne9.a);
        h49Var.b(a99.class, xe9.a);
        h49Var.b(x89.class, bf9.a);
        h49Var.b(ua9.class, ng9.a);
        h49Var.b(ra9.class, qg9.a);
        h49Var.b(h99.class, ef9.a);
        h49Var.b(d99.class, hf9.a);
        h49Var.b(p99.class, kf9.a);
        h49Var.b(l99.class, of9.a);
        h49Var.b(s58.class, zu9.a);
        h49Var.b(l58.class, jk9.a);
        h49Var.b(p58.class, ro9.a);
        h49Var.b(o58.class, po9.a);
        h49Var.b(m58.class, km9.a);
        h49Var.b(r58.class, yu9.a);
        h49Var.b(q58.class, wu9.a);
        h49Var.b(t58.class, av9.a);
        h49Var.b(n58.class, an9.a);
        h49Var.b(w58.class, a0a.a);
        h49Var.b(v58.class, c0a.a);
        h49Var.b(u58.class, uz9.a);
        h49Var.b(q9a.class, ev9.a);
        h49Var.b(p3a.class, jn9.a);
        h49Var.b(z3a.class, rn9.a);
        h49Var.b(h0a.class, xh9.a);
        h49Var.b(h3a.class, rm9.a);
        h49Var.b(t3a.class, nn9.a);
        h49Var.b(b3a.class, dm9.a);
        h49Var.b(x1a.class, nk9.a);
        h49Var.b(b2a.class, uk9.a);
        h49Var.b(v1a.class, lk9.a);
        h49Var.b(d2a.class, wk9.a);
        h49Var.b(q6a.class, tq9.a);
        h49Var.b(ab9.class, xg9.a);
        h49Var.b(xa9.class, ug9.a);
        h49Var.b(b5a.class, no9.a);
        h49Var.b(z4a.class, lo9.a);
        h49Var.b(r59.class, nb9.a);
        h49Var.b(xl4.class, mz9.a);
        h49Var.b(g58.class, qz9.a);
        h49Var.b(f58.class, oz9.a);
        h49Var.b(f0a.class, qh9.a);
        h49Var.b(j1a.class, sj9.a);
        h49Var.b(h1a.class, pj9.a);
        h49Var.b(f1a.class, mj9.a);
        h49Var.b(w6a.class, br9.a);
        h49Var.b(y6a.class, fr9.a);
        h49Var.b(x6a.class, dr9.a);
        h49Var.b(s79.class, fd9.a);
        h49Var.b(p79.class, jd9.a);
        h49Var.b(b7a.class, kr9.a);
        h49Var.b(f7a.class, xr9.a);
        h49Var.b(c7a.class, mr9.a);
        h49Var.b(e7a.class, or9.a);
        h49Var.b(d89.class, wd9.a);
        h49Var.b(a89.class, zd9.a);
        h49Var.b(fba.class, yx9.a);
        h49Var.b(eba.class, wx9.a);
        h49Var.b(d58.class, iz9.a);
        h49Var.b(e58.class, kz9.a);
        h49Var.b(s7a.class, ns9.a);
        h49Var.b(v7a.class, ts9.a);
        h49Var.b(t7a.class, ps9.a);
        h49Var.b(u7a.class, rs9.a);
        h49Var.b(l3a.class, wm9.a);
        h49Var.b(u89.class, re9.a);
        h49Var.b(r89.class, ue9.a);
        h49Var.b(j3a.class, um9.a);
        h49Var.b(e3a.class, mm9.a);
        h49Var.b(g7a.class, zr9.a);
        h49Var.b(n7a.class, ds9.a);
        h49Var.b(l7a.class, bs9.a);
        h49Var.b(j89.class, ce9.a);
        h49Var.b(g89.class, ge9.a);
        h49Var.b(h6a.class, hq9.a);
        h49Var.b(j6a.class, jq9.a);
        h49Var.b(m6a.class, lq9.a);
        h49Var.b(f79.class, sc9.a);
        h49Var.b(b79.class, vc9.a);
        h49Var.b(b6a.class, bq9.a);
        h49Var.b(d6a.class, dq9.a);
        h49Var.b(g6a.class, fq9.a);
        h49Var.b(u69.class, mc9.a);
        h49Var.b(q69.class, pc9.a);
        h49Var.b(n6a.class, nq9.a);
        h49Var.b(o6a.class, pq9.a);
        h49Var.b(p6a.class, rq9.a);
        h49Var.b(m79.class, zc9.a);
        h49Var.b(j79.class, cd9.a);
        h49Var.b(cba.class, lx9.a);
        h49Var.b(bba.class, nx9.a);
        h49Var.b(a4a.class, tn9.a);
        h49Var.b(e4a.class, xn9.a);
        h49Var.b(c4a.class, vn9.a);
        h49Var.b(f4a.class, zn9.a);
        h49Var.b(d9a.class, eu9.a);
        h49Var.b(f9a.class, gu9.a);
        h49Var.b(aa9.class, yf9.a);
        h49Var.b(x99.class, cg9.a);
        h49Var.b(y48.class, yy9.a);
        h49Var.b(q8a.class, tt9.a);
        h49Var.b(s8a.class, vt9.a);
        h49Var.b(u99.class, sf9.a);
        h49Var.b(r99.class, vf9.a);
        h49Var.b(dba.class, px9.a);
        h49Var.b(a6a.class, bp9.a);
        h49Var.b(z5a.class, zp9.a);
        h49Var.b(s5a.class, tp9.a);
        h49Var.b(r5a.class, rp9.a);
        h49Var.b(u5a.class, vp9.a);
        h49Var.b(y5a.class, xp9.a);
        h49Var.b(q5a.class, hp9.a);
        h49Var.b(i5a.class, zo9.a);
        h49Var.b(o5a.class, fp9.a);
        h49Var.b(k5a.class, dp9.a);
        h49Var.b(u6a.class, xq9.a);
        h49Var.b(x2a.class, wl9.a);
        h49Var.b(s6a.class, vq9.a);
        h49Var.b(s27.class, zq9.a);
        h49Var.b(w2a.class, ml9.a);
        h49Var.b(z2a.class, yl9.a);
        h49Var.b(o9a.class, cv9.a);
        h49Var.b(u2a.class, tl9.a);
        h49Var.b(q2a.class, pl9.a);
        h49Var.b(o2a.class, kl9.a);
        h49Var.b(s2a.class, rl9.a);
        h49Var.b(g9a.class, iu9.a);
        h49Var.b(b58.class, ez9.a);
        h49Var.b(i9a.class, mu9.a);
        h49Var.b(h9a.class, ku9.a);
        h49Var.b(z48.class, az9.a);
        h49Var.b(na9.class, fg9.a);
        h49Var.b(ja9.class, jg9.a);
        h49Var.b(a58.class, cz9.a);
        h49Var.b(m2a.class, il9.a);
        h49Var.b(k2a.class, gl9.a);
        h49Var.b(i2a.class, dl9.a);
        h49Var.b(g2a.class, zk9.a);
        h49Var.b(f2a.class, bl9.a);
        h49Var.b(xaa.class, dx9.a);
        h49Var.b(yaa.class, fx9.a);
        h49Var.b(maa.class, lw9.a);
        h49Var.b(qaa.class, tw9.a);
        h49Var.b(naa.class, nw9.a);
        h49Var.b(uaa.class, zw9.a);
        h49Var.b(raa.class, vw9.a);
        h49Var.b(waa.class, cx9.a);
        h49Var.b(vaa.class, bx9.a);
        h49Var.b(paa.class, rw9.a);
        h49Var.b(oaa.class, pw9.a);
        h49Var.b(taa.class, yw9.a);
        h49Var.b(saa.class, xw9.a);
        h49Var.b(laa.class, jw9.a);
        h49Var.b(kaa.class, na8.e);
        h49Var.b(haa.class, na8.d);
        h49Var.b(daa.class, bw9.a);
        h49Var.b(gaa.class, fw9.a);
        h49Var.b(eaa.class, dw9.a);
        h49Var.b(s9a.class, gv9.a);
        h49Var.b(aba.class, jx9.a);
        h49Var.b(z9a.class, qv9.a);
        h49Var.b(faa.class, ew9.a);
        h49Var.b(caa.class, zv9.a);
        h49Var.b(aaa.class, sv9.a);
        h49Var.b(baa.class, uv9.a);
        h49Var.b(zaa.class, hx9.a);
        h49Var.b(l48.class, cy9.a);
        h49Var.b(p48.class, gy9.a);
        h49Var.b(n48.class, ey9.a);
        h49Var.b(gba.class, ay9.a);
        h49Var.b(r48.class, ky9.a);
        h49Var.b(t48.class, oy9.a);
        h49Var.b(s48.class, my9.a);
        h49Var.b(q48.class, iy9.a);
        h49Var.b(v48.class, sy9.a);
        h49Var.b(x48.class, wy9.a);
        h49Var.b(w48.class, uy9.a);
        h49Var.b(u48.class, qy9.a);
        h49Var.b(x9a.class, mv9.a);
        h49Var.b(y9a.class, ov9.a);
        h49Var.b(w9a.class, kv9.a);
        h49Var.b(u9a.class, iv9.a);
        HashMap map = new HashMap((HashMap) h49Var.U);
        HashMap map2 = new HashMap((HashMap) h49Var.V);
        na8 na8Var = (na8) h49Var.W;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            a49 a49Var = new a49(byteArrayOutputStream, map, map2, na8Var);
            w85 w85Var = (w85) map.get(p4a.class);
            if (w85Var == null) {
                throw new bs2("No encoder for ".concat(String.valueOf(p4a.class)));
            }
            w85Var.a(p4aVar, a49Var);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
        }
    }

    public byte[] z(int i) {
        lo8 lo8Var = lo8.e0;
        xo xoVar = (xo) this.W;
        ((ev1) this.X).i = Boolean.valueOf(1 == (i ^ 1));
        ev1 ev1Var = (ev1) this.X;
        ev1Var.g = Boolean.FALSE;
        xoVar.a = new b4a(ev1Var);
        try {
            m7a.B();
            if (i == 0) {
                gw9 gw9Var = new gw9(xoVar);
                v14 v14Var = new v14();
                lo8Var.a(v14Var);
                v14Var.X = true;
                StringWriter stringWriter = new StringWriter();
                try {
                    b34 b34Var = new b34(stringWriter, v14Var.U, v14Var.V, v14Var.W, v14Var.X);
                    b34Var.e(gw9Var);
                    b34Var.g();
                    b34Var.b.flush();
                } catch (IOException unused) {
                }
                return stringWriter.toString().getBytes("utf-8");
            }
            gw9 gw9Var2 = new gw9(xoVar);
            ic1 ic1Var = new ic1(3);
            lo8Var.a(ic1Var);
            HashMap map = new HashMap((HashMap) ic1Var.V);
            HashMap map2 = new HashMap((HashMap) ic1Var.W);
            na8 na8Var = (na8) ic1Var.X;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                uy8 uy8Var = new uy8(byteArrayOutputStream, map, map2, na8Var);
                w85 w85Var = (w85) map.get(gw9.class);
                if (w85Var == null) {
                    throw new bs2("No encoder for ".concat(String.valueOf(gw9.class)));
                }
                w85Var.a(gw9Var2, uy8Var);
                return byteArrayOutputStream.toByteArray();
            } catch (IOException unused2) {
            }
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    public cf(int i, Logger logger, gg8 gg8Var) {
        this.U = 14;
        this.V = i;
        this.W = logger;
        this.X = gg8Var;
    }

    public /* synthetic */ cf(int i, boolean z) {
        this.U = i;
    }

    public cf(xo xoVar, int i) {
        this.U = 18;
        this.X = new ev1();
        this.W = xoVar;
        m7a.B();
        this.V = i;
    }

    public cf(kf1 kf1Var, int i) {
        this.U = 13;
        this.X = new ev1();
        this.W = kf1Var;
        g68.i();
        this.V = i;
    }

    public cf(cx5 cx5Var, int i, String str) {
        this.U = 11;
        this.W = cx5Var;
        this.V = i;
        this.X = str;
    }

    public cf(ArrayList arrayList, int i, MotionEvent motionEvent) {
        this.U = 0;
        this.W = arrayList;
        this.V = i;
        this.X = motionEvent;
        if (arrayList.isEmpty()) {
            ev2.o("changes cannot be empty");
            throw null;
        }
    }

    public cf(ImageView imageView) {
        this.U = 1;
        this.V = 0;
        this.W = imageView;
    }

    public cf(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.U = 16;
        this.V = i;
        this.X = str;
        this.W = arrayList;
    }

    public cf(Shader shader, ColorStateList colorStateList, int i) {
        this.U = 3;
        this.W = shader;
        this.X = colorStateList;
        this.V = i;
    }

    public cf(int i) {
        this.U = i;
        switch (i) {
            case 6:
                this.W = new int[16];
                this.X = new rs();
                break;
            case 7:
                this.W = new ty4(new cz3[16]);
                break;
            case 12:
                this.W = new Object[8];
                this.V = 0;
                break;
            default:
                this.W = new float[48];
                this.X = new float[12];
                break;
        }
    }

    public cf(yt7 yt7Var) {
        this.U = 2;
        this.W = yt7Var;
    }
}
