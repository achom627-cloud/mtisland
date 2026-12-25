package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sw6 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    public static tw6 a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = sw6.class.getClassLoader();
        }
        int i = parcel.readInt();
        if (i == 0) {
            return new tw6();
        }
        cl5 cl5VarI = nv6.V.i();
        for (int i2 = 0; i2 < i; i2++) {
            cl5VarI.add(parcel.readValue(classLoader));
        }
        return new tw6(cl5VarI.e());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return a(parcel, null);
            default:
                return new mm4(parcel, null);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new tw6[i];
            default:
                return new mm4[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return a(parcel, classLoader);
            default:
                return new mm4(parcel, classLoader);
        }
    }
}
