package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ii5 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    public /* synthetic */ ii5(int i) {
        this.a = i;
    }

    public static ji5 a(Parcel parcel, ClassLoader classLoader) {
        pw6 pw6Var;
        if (classLoader == null) {
            classLoader = ii5.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            pw6Var = lo8.Z;
        } else if (i == 1) {
            pw6Var = z09.b0;
        } else {
            if (i != 2) {
                ev2.r(j33.m(i, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            pw6Var = hu4.a0;
        }
        return new ji5(value, pw6Var);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return a(parcel, classLoader);
            case 1:
                if (parcel.readParcelable(classLoader) == null) {
                    return h.V;
                }
                ev2.r("superState must be null");
                return null;
            default:
                return new kg7(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ji5[i];
            case 1:
                return new h[i];
            default:
                return new kg7[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return a(parcel, null);
            case 1:
                if (parcel.readParcelable(null) == null) {
                    return h.V;
                }
                ev2.r("superState must be null");
                return null;
            default:
                return new kg7(parcel, null);
        }
    }
}
