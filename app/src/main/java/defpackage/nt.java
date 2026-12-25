package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nt implements cz2 {
    public final /* synthetic */ int a;
    public final ko7 b;
    public final sd5 c;

    public /* synthetic */ nt(ko7 ko7Var, sd5 sd5Var, int i) {
        this.a = i;
        this.b = ko7Var;
        this.c = sd5Var;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x033f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:225:0x0523  */
    /* JADX WARN: Code duplicated, block: B:238:0x05a4  */
    @Override // defpackage.cz2
    public final Object a(fs2 fs2Var) throws XmlPullParserException, IOException {
        String mimeTypeFromExtension;
        List listE;
        int size;
        Bundle bundle;
        Object obj;
        AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile;
        int iD;
        int i;
        int i2;
        byte[] bArr;
        boolean z;
        int i3;
        Integer numU;
        String mimeTypeFromExtension2;
        Drawable drawable;
        int i4 = this.a;
        char c = 6;
        int i5 = 0;
        nv1 nv1Var = nv1.W;
        ko7 ko7Var = this.b;
        sd5 sd5Var = this.c;
        String mimeTypeFromExtension3 = null;
        switch (i4) {
            case 0:
                String strO = df1.O(df1.A(w58.e(ko7Var), 1), "/", null, null, null, 62);
                mx6 mx6Var = new mx6(new k06(f79.k(sd5Var.a.getAssets().open(strO))), sd5Var.f, new lt(strO));
                if (r27.G(strO)) {
                    mimeTypeFromExtension = null;
                } else {
                    String strW = r27.W(r27.W(strO, '#'), '?');
                    String strU = r27.U('.', r27.U('/', strW, strW), "");
                    if (r27.G(strU)) {
                        mimeTypeFromExtension = null;
                    } else {
                        String lowerCase = strU.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        mimeTypeFromExtension = (String) sr4.a.get(lowerCase);
                        if (mimeTypeFromExtension == null) {
                            mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                        }
                    }
                }
                return new lx6(mx6Var, mimeTypeFromExtension, nv1Var);
            case 1:
                Uri uri = Uri.parse(ko7Var.a);
                ContentResolver contentResolver = sd5Var.a.getContentResolver();
                String str = ko7Var.d;
                if (oz3.d(str, "com.android.contacts") && oz3.d(df1.Q(w58.e(ko7Var)), "display_photo")) {
                    assetFileDescriptorOpenTypedAssetFile = contentResolver.openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenTypedAssetFile == null) {
                        ev2.p("Unable to find a contact photo associated with '", uri, "'.");
                        return null;
                    }
                } else if (oz3.d(str, "media") && (size = (listE = w58.e(ko7Var)).size()) >= 3 && oz3.d(listE.get(size - 3), "audio") && oz3.d(listE.get(size - 2), "albums")) {
                    gt6 gt6Var = sd5Var.b;
                    he2 he2Var = gt6Var.a;
                    fe2 fe2Var = he2Var instanceof fe2 ? (fe2) he2Var : null;
                    if (fe2Var != null) {
                        int i6 = fe2Var.a;
                        he2 he2Var2 = gt6Var.b;
                        fe2 fe2Var2 = he2Var2 instanceof fe2 ? (fe2) he2Var2 : null;
                        if (fe2Var2 != null) {
                            int i7 = fe2Var2.a;
                            Bundle bundle2 = new Bundle(1);
                            bundle2.putParcelable("android.content.extra.SIZE", new Point(i6, i7));
                            bundle = bundle2;
                        } else {
                            bundle = null;
                        }
                    } else {
                        bundle = null;
                    }
                    obj = null;
                    assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
                    if (assetFileDescriptorOpenTypedAssetFile == null) {
                        ev2.p("Unable to find a music thumbnail associated with '", uri, "'.");
                        return obj;
                    }
                } else {
                    obj = null;
                    assetFileDescriptorOpenTypedAssetFile = contentResolver.openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenTypedAssetFile == null) {
                        ev2.p("Unable to open '", uri, "'.");
                        return obj;
                    }
                }
                return new lx6(new mx6(new k06(f79.k(assetFileDescriptorOpenTypedAssetFile.createInputStream())), sd5Var.f, new ko1(assetFileDescriptorOpenTypedAssetFile)), contentResolver.getType(uri), nv1Var);
            case 2:
                String str2 = ko7Var.a;
                String str3 = ko7Var.a;
                int iE = r27.E(str2, ";base64,", 0, false, 6);
                if (iE == -1 || (iD = r27.D(str3, ':', 0, 6)) == -1) {
                    e83.t(ko7Var, "invalid data uri: ");
                } else {
                    String strSubstring = str3.substring(iD + 1, iE);
                    l00 l00Var = n00.c;
                    int i8 = iE + 8;
                    int length = str3.length();
                    l00Var.getClass();
                    boolean z2 = l00Var.b;
                    py9.e(i8, length, str3.length());
                    byte[] bytes = str3.substring(i8, length).getBytes(fa1.b);
                    bytes.getClass();
                    int length2 = bytes.length;
                    py9.e(0, length2, bytes.length);
                    int i9 = -2;
                    if (length2 == 0) {
                        i2 = 0;
                    } else if (length2 != 1) {
                        if (z2) {
                            i = length2;
                            int i10 = 0;
                            while (true) {
                                char c2 = c;
                                if (i10 < length2) {
                                    int i11 = o00.a[bytes[i10] & 255];
                                    if (i11 < 0) {
                                        if (i11 == -2) {
                                            i -= length2 - i10;
                                        } else {
                                            i--;
                                        }
                                    }
                                    i10++;
                                    c = c2;
                                }
                            }
                        } else if (bytes[length2 - 1] == 61) {
                            i = length2 - 1;
                            if (bytes[length2 - 2] == 61) {
                                i = length2 - 2;
                            }
                        } else {
                            i = length2;
                        }
                        i2 = (int) ((((long) i) * 6) / 8);
                    } else {
                        ev2.o(kq5.n("Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: ", length2));
                    }
                    byte[] bArr2 = new byte[i2];
                    int[] iArr = l00Var.a ? o00.b : o00.a;
                    int i12 = -8;
                    int i13 = 8;
                    int i14 = 0;
                    int i15 = -8;
                    int i16 = 0;
                    while (true) {
                        if (i16 < length2) {
                            if (i15 != i12 || (i3 = i16 + 3) >= length2) {
                                bArr = bytes;
                            } else {
                                bArr = bytes;
                                int i17 = i16 + 4;
                                int i18 = (iArr[bArr[i16 + 2] & 255] << 6) | (iArr[bytes[i16 + 1] & 255] << 12) | (iArr[bytes[i16] & 255] << 18) | iArr[bArr[i3] & 255];
                                if (i18 >= 0) {
                                    bArr2[i5] = (byte) (i18 >> 16);
                                    int i19 = i5 + 2;
                                    bArr2[i5 + 1] = (byte) (i18 >> 8);
                                    i5 += 3;
                                    bArr2[i19] = (byte) i18;
                                    bytes = bArr;
                                    i16 = i17;
                                }
                                i9 = -2;
                                i12 = -8;
                            }
                            int i20 = bArr[i16] & 255;
                            int i21 = iArr[i20];
                            if (i21 >= 0) {
                                i16++;
                                i14 = (i14 << 6) | i21;
                                int i22 = i15 + 6;
                                if (i22 >= 0) {
                                    bArr2[i5] = (byte) (i14 >>> i22);
                                    i14 &= (1 << i22) - 1;
                                    i15 -= 2;
                                    i5++;
                                } else {
                                    i15 = i22;
                                }
                                bytes = bArr;
                                i9 = -2;
                                i12 = -8;
                                i13 = 8;
                            } else if (i21 == -2) {
                                if (i15 == -8) {
                                    ev2.o(kq5.n("Redundant pad character at index ", i16));
                                } else if (i15 == -6) {
                                    i16++;
                                    z = true;
                                    i9 = -2;
                                } else if (i15 == -4) {
                                    int i23 = i16 + 1;
                                    if (z2) {
                                        while (i23 < length2) {
                                            if (o00.a[bArr[i23] & 255] == -1) {
                                                i23++;
                                            }
                                        }
                                    }
                                    if (i23 == length2 || bArr[i23] != 61) {
                                        ev2.o(kq5.n("Missing one pad character at index ", i23));
                                    } else {
                                        i16 = i23 + 1;
                                        z = true;
                                        i9 = -2;
                                    }
                                } else if (i15 == -2) {
                                    i16++;
                                    z = true;
                                    i9 = -2;
                                } else {
                                    ev2.r("Unreachable");
                                }
                            } else {
                                if (!z2) {
                                    char c3 = (char) i20;
                                    n58.b(i13);
                                    String string = Integer.toString(i20, i13);
                                    string.getClass();
                                    throw new IllegalArgumentException("Invalid symbol '" + c3 + "'(" + string + ") at index " + i16);
                                }
                                i16++;
                                bytes = bArr;
                                i9 = -2;
                                i12 = -8;
                            }
                        } else {
                            bArr = bytes;
                            z = false;
                        }
                    }
                    if (i15 == i9) {
                        ev2.o("The last unit of input does not have enough bits");
                    } else if (i15 != -8 && !z) {
                        ev2.o("The padding option is set to PRESENT, but the input is not properly padded");
                    } else if (i14 == 0) {
                        if (z2) {
                            while (i16 < length2) {
                                if (o00.a[bArr[i16] & 255] == -1) {
                                    i16++;
                                }
                            }
                        }
                        if (i16 < length2) {
                            int i24 = bArr[i16] & 255;
                            StringBuilder sb = new StringBuilder("Symbol '");
                            sb.append((char) i24);
                            sb.append("'(");
                            n58.b(8);
                            String string2 = Integer.toString(i24, 8);
                            string2.getClass();
                            sb.append(string2);
                            sb.append(") at index ");
                            ev2.o(hi0.j(i16 - 1, " is prohibited after the pad character", sb));
                        } else {
                            if (i5 == i2) {
                                c90 c90Var = new c90();
                                c90Var.write(bArr2, 0, i2);
                                return new lx6(new mx6(c90Var, sd5Var.f, null), strSubstring, nv1.V);
                            }
                            ev2.r("Check failed.");
                        }
                    } else {
                        ev2.o("The pad bits must be zeros");
                    }
                }
                return null;
            case 3:
                String str4 = aj5.V;
                String strC = w58.c(ko7Var);
                if (strC == null) {
                    ev2.r("filePath == null");
                    return null;
                }
                aj5 aj5VarL = sv4.l(strC, false);
                jz2 jz2VarB = i5a.b(aj5VarL, sd5Var.f, null, null, 28);
                String strU2 = r27.U('.', aj5VarL.b(), "");
                if (!r27.G(strU2)) {
                    String lowerCase2 = strU2.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    mimeTypeFromExtension3 = (String) sr4.a.get(lowerCase2);
                    if (mimeTypeFromExtension3 == null) {
                        mimeTypeFromExtension3 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase2);
                    }
                }
                return new lx6(jz2VarB, mimeTypeFromExtension3, nv1Var);
            case 4:
                String str5 = ko7Var.e;
                if (str5 == null) {
                    str5 = "";
                }
                int iD2 = r27.D(str5, '!', 0, 6);
                if (iD2 == -1) {
                    e83.t(ko7Var, "Invalid jar:file URI: ");
                    return null;
                }
                String str6 = aj5.V;
                aj5 aj5VarL2 = sv4.l(str5.substring(0, iD2), false);
                aj5 aj5VarL3 = sv4.l(str5.substring(iD2 + 1, str5.length()), false);
                tz2 tz2Var = sd5Var.f;
                tz2Var.getClass();
                jz2 jz2VarB2 = i5a.b(aj5VarL3, u59.j(aj5VarL2, tz2Var, new nr7(22)), null, null, 28);
                String strU3 = r27.U('.', aj5VarL3.b(), "");
                if (!r27.G(strU3)) {
                    String lowerCase3 = strU3.toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                    mimeTypeFromExtension3 = (String) sr4.a.get(lowerCase3);
                    if (mimeTypeFromExtension3 == null) {
                        mimeTypeFromExtension3 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase3);
                    }
                }
                return new lx6(jz2VarB2, mimeTypeFromExtension3, nv1Var);
            default:
                String str7 = ko7Var.d;
                if (str7 != null) {
                    if (r27.G(str7)) {
                        str7 = null;
                    }
                    if (str7 != null) {
                        String str8 = (String) df1.Q(w58.e(ko7Var));
                        if (str8 == null || (numU = y27.u(str8)) == null) {
                            e83.z(ko7Var, "Invalid android.resource URI: ");
                            return null;
                        }
                        int iIntValue = numU.intValue();
                        Context context = sd5Var.a;
                        Resources resources = str7.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(str7);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(iIntValue, typedValue, true);
                        String string3 = typedValue.string.toString();
                        if (r27.G(string3)) {
                            mimeTypeFromExtension2 = null;
                        } else {
                            String strW2 = r27.W(r27.W(string3, '#'), '?');
                            String strU4 = r27.U('.', r27.U('/', strW2, strW2), "");
                            if (r27.G(strU4)) {
                                mimeTypeFromExtension2 = null;
                            } else {
                                String lowerCase4 = strU4.toLowerCase(Locale.ROOT);
                                lowerCase4.getClass();
                                mimeTypeFromExtension2 = (String) sr4.a.get(lowerCase4);
                                if (mimeTypeFromExtension2 == null) {
                                    mimeTypeFromExtension2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase4);
                                }
                            }
                        }
                        if (!oz3.d(mimeTypeFromExtension2, "text/xml")) {
                            return new lx6(new mx6(new k06(f79.k(resources.openRawResource(iIntValue, new TypedValue()))), sd5Var.f, new q56(str7, iIntValue)), mimeTypeFromExtension2, nv1Var);
                        }
                        if (str7.equals(context.getPackageName())) {
                            drawable = a3a.d(context, iIntValue);
                            if (drawable == null) {
                                e83.f(kq5.n("Invalid resource ID: ", iIntValue));
                                return null;
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(iIntValue);
                            int next = xml.next();
                            while (next != 2 && next != 1) {
                                next = xml.next();
                            }
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found.");
                            }
                            Resources.Theme theme = context.getTheme();
                            ThreadLocal threadLocal = t56.a;
                            drawable = resources.getDrawable(iIntValue, theme);
                            if (drawable == null) {
                                e83.f(kq5.n("Invalid resource ID: ", iIntValue));
                                return null;
                            }
                        }
                        Bitmap.Config[] configArr = ar7.a;
                        boolean z3 = (drawable instanceof VectorDrawable) || (drawable instanceof xr7);
                        if (z3) {
                            drawable = new BitmapDrawable(context.getResources(), jf9.b(drawable, (Bitmap.Config) gx9.c(sd5Var, ft3.b), sd5Var.b, sd5Var.c, (gt6) gx9.c(sd5Var, et3.b), sd5Var.d == rr5.V));
                        }
                        return new hs3(j5a.e(drawable), z3, nv1Var);
                    }
                }
                e83.z(ko7Var, "Invalid android.resource URI: ");
                return null;
        }
    }
}
