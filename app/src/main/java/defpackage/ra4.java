package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ra4 {
    public final /* synthetic */ int a = 2;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;
    public final Object g;
    public Object h;
    public final Object i;

    public ra4(List list, List list2) {
        Object next;
        String strConcat;
        String str;
        String str2;
        boolean zA;
        list2.getClass();
        Object obj = gx.h;
        obj.getClass();
        this.c = list2;
        this.d = obj;
        this.e = qr2.U;
        this.f = kr2.U;
        List listM0 = df1.m0(df1.q0(list));
        this.g = listM0;
        this.h = new v01(6);
        ii3 ii3VarG = faa.g();
        ii3VarG.getClass();
        this.i = ii3VarG;
        if (!obj.equals(obj)) {
            Iterator it = listM0.iterator();
            while (it.hasNext()) {
                if (((to7) it.next()).f.a(qp7.I)) {
                    ev2.o("Can't set target frame rate on a UseCase (by Preview.Builder.setTargetFrameRate() or VideoCapture.Builder.setTargetFrameRate()) if the frame rate range has already been set in the SessionConfig.");
                    throw null;
                }
            }
        }
        List list3 = (List) this.f;
        Set set = (Set) this.e;
        if (!set.isEmpty() || !list3.isEmpty()) {
            Set set2 = set;
            ArrayList arrayList = new ArrayList(ye1.r(set2, 10));
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((jh3) it2.next()).a());
            }
            for (wy2 wy2Var : df1.m0(df1.q0(arrayList))) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : set2) {
                    if (((jh3) obj2).a() == wy2Var) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.size() > 1) {
                    e83.v(arrayList2, "requiredFeatures has conflicting feature values: ");
                    throw null;
                }
            }
            if (df1.z(list3).size() != list3.size()) {
                e83.k("Duplicate values in preferredFeatures(", list3, 41);
                throw null;
            }
            LinkedHashSet linkedHashSetL = df1.L(set2, list3);
            if (!linkedHashSetL.isEmpty()) {
                e83.v(linkedHashSetL, "requiredFeatures and preferredFeatures have duplicate values: ");
                throw null;
            }
            for (to7 to7Var : (List) this.g) {
                lo8 lo8Var = dq7.V;
                lo8Var.getClass();
                if (lo8.f(to7Var) == dq7.UNDEFINED) {
                    e83.g(to7Var, " is not supported with feature group");
                    throw null;
                }
                String str3 = to7Var instanceof zs5 ? "Preview" : to7Var instanceof es3 ? "ImageCapture" : to7Var instanceof rr3 ? "ImageAnalysis" : bg8.d(to7Var) ? "VideoCapture" : "UseCase";
                Iterator it3 = wy2.V.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                    lo8Var.getClass();
                    int iOrdinal = ((wy2) next).ordinal();
                    if (iOrdinal == 0) {
                        zA = to7Var.f.a(ks3.m);
                    } else if (iOrdinal == 1) {
                        zA = to7Var.f.a(qp7.I);
                    } else if (iOrdinal == 2) {
                        zA = to7Var.f.a(qp7.O) || to7Var.f.a(qp7.P);
                    } else if (iOrdinal == 3) {
                        zA = to7Var.f.a(fs3.Y);
                    } else {
                        if (iOrdinal != 4) {
                            ev2.m();
                            throw null;
                        }
                        zA = oz3.d(to7Var.f.c(qp7.Q, Boolean.TRUE), Boolean.FALSE);
                    }
                } while (!zA);
                wy2 wy2Var2 = (wy2) next;
                if (wy2Var2 != null) {
                    StringBuilder sb = new StringBuilder("A ");
                    sb.append(wy2Var2.name());
                    sb.append(" value is set to ");
                    sb.append(str3);
                    sb.append(" despite using feature groups. Do not use APIs like ");
                    int iOrdinal2 = wy2Var2.ordinal();
                    if (iOrdinal2 == 0) {
                        strConcat = str3.concat(".Builder.setDynamicRange");
                    } else if (iOrdinal2 == 1) {
                        strConcat = str3.concat(".Builder.setTargetFrameRateRange");
                    } else if (iOrdinal2 == 2) {
                        strConcat = bg8.d(to7Var) ? str3.concat(".Builder.setVideoStabilizationEnabled") : str3.concat(".Builder.setPreviewStabilizationEnabled");
                    } else if (iOrdinal2 == 3) {
                        strConcat = str3.concat(".Builder.setOutputFormat");
                    } else {
                        if (iOrdinal2 != 4) {
                            ev2.m();
                            throw null;
                        }
                        strConcat = "Recorder.Builder.setQualitySelector";
                    }
                    sb.append(strConcat);
                    sb.append(" while using feature groups. If, for example, ");
                    int iOrdinal3 = wy2Var2.ordinal();
                    if (iOrdinal3 == 0) {
                        str = "HDR";
                    } else if (iOrdinal3 == 1) {
                        str = "60 FPS";
                    } else if (iOrdinal3 == 2) {
                        str = "stabilization";
                    } else if (iOrdinal3 == 3) {
                        str = "JPEG_R output format";
                    } else {
                        if (iOrdinal3 != 4) {
                            ev2.m();
                            throw null;
                        }
                        str = "UHD recording quality";
                    }
                    sb.append(str);
                    sb.append(" is required, instead set ");
                    int iOrdinal4 = wy2Var2.ordinal();
                    if (iOrdinal4 == 0) {
                        str2 = "GroupableFeature.HDR_HLG10";
                    } else if (iOrdinal4 == 1) {
                        str2 = "GroupableFeature.FPS_60";
                    } else if (iOrdinal4 == 2) {
                        str2 = "GroupableFeature.PREVIEW_STABILIZATION";
                    } else if (iOrdinal4 == 3) {
                        str2 = "GroupableFeature.IMAGE_ULTRA_HDR";
                    } else {
                        if (iOrdinal4 != 4) {
                            ev2.m();
                            throw null;
                        }
                        str2 = "GroupableFeatures.UHD_RECORDING";
                    }
                    ev2.g(kq5.q(sb, str2, " as either a required or preferred feature."));
                    throw null;
                }
            }
        }
        this.b = true;
    }

    public static int a(int[] iArr) {
        int i = Integer.MAX_VALUE;
        for (int i2 : iArr) {
            if (i2 <= 0) {
                return 0;
            }
            if (i > i2) {
                i = i2;
            }
        }
        if (i == Integer.MAX_VALUE) {
            return 0;
        }
        return i;
    }

    public static int b(int[] iArr, int[] iArr2) {
        int iA = a(iArr);
        int length = iArr2.length;
        int iMin = Integer.MAX_VALUE;
        for (int i = 0; i < length; i++) {
            if (iArr[i] == iA) {
                iMin = Math.min(iMin, iArr2[i]);
            }
        }
        if (iMin == Integer.MAX_VALUE) {
            return 0;
        }
        return iMin;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "SessionConfig@" + Integer.toHexString(System.identityHashCode(this)) + " {useCases=" + ((List) this.g) + ", frameRateRange=" + ((Range) this.d) + ", requiredFeatureGroup=" + ((Set) this.e) + ", preferredFeatureGroup=" + ((List) this.f) + ", effects=" + ((List) this.c) + ", viewPort=null}";
            default:
                return super.toString();
        }
    }

    public ra4(int[] iArr, int[] iArr2, mn mnVar) {
        Integer numValueOf;
        this.c = mnVar;
        this.d = iArr;
        this.f = new gi5(a(iArr));
        this.e = iArr2;
        this.g = new gi5(b(iArr, iArr2));
        if (iArr.length == 0) {
            numValueOf = null;
        } else {
            int i = iArr[0];
            int i2 = 1;
            int length = iArr.length - 1;
            if (1 <= length) {
                while (true) {
                    int i3 = iArr[i2];
                    i = i > i3 ? i3 : i;
                    if (i2 == length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            numValueOf = Integer.valueOf(i);
        }
        this.i = new p84(numValueOf != null ? numValueOf.intValue() : 0, 90, 200);
    }

    public ra4(ef1 ef1Var, ef1 ef1Var2, ef1 ef1Var3, ef1 ef1Var4, ch2 ch2Var, ch2 ch2Var2, ch2 ch2Var3, boolean z, int i) {
        ef1Var = (i & 1) != 0 ? null : ef1Var;
        ef1Var2 = (i & 2) != 0 ? null : ef1Var2;
        ef1Var3 = (i & 4) != 0 ? null : ef1Var3;
        ef1Var4 = (i & 8) != 0 ? null : ef1Var4;
        ch2Var = (i & 16) != 0 ? null : ch2Var;
        ch2Var2 = (i & 64) != 0 ? null : ch2Var2;
        ch2Var3 = (i & 128) != 0 ? null : ch2Var3;
        z = (i & 256) != 0 ? false : z;
        this.c = ef1Var;
        this.d = ef1Var2;
        this.e = ef1Var3;
        this.f = ef1Var4;
        this.g = ch2Var;
        this.h = ch2Var2;
        this.i = ch2Var3;
        this.b = z;
    }
}
