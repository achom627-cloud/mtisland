package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ev2;
import defpackage.vs7;
import defpackage.ws7;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(vs7 vs7Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = -1;
        iconCompat.c = null;
        iconCompat.d = null;
        iconCompat.e = 0;
        iconCompat.f = 0;
        iconCompat.g = null;
        iconCompat.h = IconCompat.k;
        iconCompat.i = null;
        iconCompat.a = vs7Var.f(-1, 1);
        byte[] bArr = iconCompat.c;
        if (vs7Var.e(2)) {
            Parcel parcel = ((ws7) vs7Var).e;
            int i = parcel.readInt();
            if (i < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = vs7Var.g(iconCompat.d, 3);
        iconCompat.e = vs7Var.f(iconCompat.e, 4);
        iconCompat.f = vs7Var.f(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) vs7Var.g(iconCompat.g, 6);
        String string = iconCompat.i;
        if (vs7Var.e(7)) {
            string = ((ws7) vs7Var).e.readString();
        }
        iconCompat.i = string;
        String string2 = iconCompat.j;
        if (vs7Var.e(8)) {
            string2 = ((ws7) vs7Var).e.readString();
        }
        iconCompat.j = string2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable != null) {
                    iconCompat.b = parcelable;
                    return iconCompat;
                }
                ev2.o("Invalid icon");
                return null;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.c;
                iconCompat.b = bArr3;
                iconCompat.a = 3;
                iconCompat.e = 0;
                iconCompat.f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, vs7 vs7Var) {
        vs7Var.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            vs7Var.j(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            vs7Var.i(2);
            Parcel parcel = ((ws7) vs7Var).e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            vs7Var.k(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            vs7Var.j(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            vs7Var.j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            vs7Var.k(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            vs7Var.i(7);
            ((ws7) vs7Var).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            vs7Var.i(8);
            ((ws7) vs7Var).e.writeString(str2);
        }
    }
}
