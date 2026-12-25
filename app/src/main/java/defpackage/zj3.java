package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zj3 {
    public static final Range f = new Range(120, 120);
    public final vi0 a;
    public final g77 b;
    public final g77 c;
    public final g77 d;
    public final g77 e;

    public zj3(vi0 vi0Var) {
        vi0Var.getClass();
        this.a = vi0Var;
        final int i = 0;
        this.b = new g77(new x83(this) { // from class: yj3
            public final /* synthetic */ zj3 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                zj3 zj3Var = this.V;
                switch (i2) {
                    case 0:
                        vi0 vi0Var2 = zj3Var.a;
                        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        key.getClass();
                        int[] iArr = (int[]) ((if0) vi0Var2).c(key);
                        boolean z = false;
                        if (iArr != null) {
                            for (int i3 : iArr) {
                                if (i3 == 9) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) zj3Var.e.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            e83.b();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = rt6.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = rt6.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    case 2:
                        vi0 vi0Var3 = zj3Var.a;
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key2.getClass();
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((if0) vi0Var3).c(key2);
                        if (streamConfigurationMap != null) {
                            return new n17(streamConfigurationMap, new ne5(vi0Var3));
                        }
                        ev2.o("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
                        return null;
                    default:
                        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((n17) zj3Var.d.getValue()).c.U;
                        Size[] highSpeedVideoSizes = streamConfigurationMap2 != null ? streamConfigurationMap2.getHighSpeedVideoSizes() : null;
                        return highSpeedVideoSizes != null ? bt.I(highSpeedVideoSizes) : kr2.U;
                }
            }
        });
        final int i2 = 1;
        this.c = new g77(new x83(this) { // from class: yj3
            public final /* synthetic */ zj3 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                zj3 zj3Var = this.V;
                switch (i3) {
                    case 0:
                        vi0 vi0Var2 = zj3Var.a;
                        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        key.getClass();
                        int[] iArr = (int[]) ((if0) vi0Var2).c(key);
                        boolean z = false;
                        if (iArr != null) {
                            for (int i4 : iArr) {
                                if (i4 == 9) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) zj3Var.e.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            e83.b();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = rt6.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = rt6.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    case 2:
                        vi0 vi0Var3 = zj3Var.a;
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key2.getClass();
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((if0) vi0Var3).c(key2);
                        if (streamConfigurationMap != null) {
                            return new n17(streamConfigurationMap, new ne5(vi0Var3));
                        }
                        ev2.o("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
                        return null;
                    default:
                        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((n17) zj3Var.d.getValue()).c.U;
                        Size[] highSpeedVideoSizes = streamConfigurationMap2 != null ? streamConfigurationMap2.getHighSpeedVideoSizes() : null;
                        return highSpeedVideoSizes != null ? bt.I(highSpeedVideoSizes) : kr2.U;
                }
            }
        });
        final int i3 = 2;
        this.d = new g77(new x83(this) { // from class: yj3
            public final /* synthetic */ zj3 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i4 = i3;
                zj3 zj3Var = this.V;
                switch (i4) {
                    case 0:
                        vi0 vi0Var2 = zj3Var.a;
                        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        key.getClass();
                        int[] iArr = (int[]) ((if0) vi0Var2).c(key);
                        boolean z = false;
                        if (iArr != null) {
                            for (int i5 : iArr) {
                                if (i5 == 9) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) zj3Var.e.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            e83.b();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = rt6.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = rt6.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    case 2:
                        vi0 vi0Var3 = zj3Var.a;
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key2.getClass();
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((if0) vi0Var3).c(key2);
                        if (streamConfigurationMap != null) {
                            return new n17(streamConfigurationMap, new ne5(vi0Var3));
                        }
                        ev2.o("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
                        return null;
                    default:
                        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((n17) zj3Var.d.getValue()).c.U;
                        Size[] highSpeedVideoSizes = streamConfigurationMap2 != null ? streamConfigurationMap2.getHighSpeedVideoSizes() : null;
                        return highSpeedVideoSizes != null ? bt.I(highSpeedVideoSizes) : kr2.U;
                }
            }
        });
        final int i4 = 3;
        this.e = new g77(new x83(this) { // from class: yj3
            public final /* synthetic */ zj3 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i5 = i4;
                zj3 zj3Var = this.V;
                switch (i5) {
                    case 0:
                        vi0 vi0Var2 = zj3Var.a;
                        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        key.getClass();
                        int[] iArr = (int[]) ((if0) vi0Var2).c(key);
                        boolean z = false;
                        if (iArr != null) {
                            for (int i6 : iArr) {
                                if (i6 == 9) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) zj3Var.e.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            e83.b();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = rt6.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = rt6.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    case 2:
                        vi0 vi0Var3 = zj3Var.a;
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key2.getClass();
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((if0) vi0Var3).c(key2);
                        if (streamConfigurationMap != null) {
                            return new n17(streamConfigurationMap, new ne5(vi0Var3));
                        }
                        ev2.o("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
                        return null;
                    default:
                        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((n17) zj3Var.d.getValue()).c.U;
                        Size[] highSpeedVideoSizes = streamConfigurationMap2 != null ? streamConfigurationMap2.getHighSpeedVideoSizes() : null;
                        return highSpeedVideoSizes != null ? bt.I(highSpeedVideoSizes) : kr2.U;
                }
            }
        });
    }

    public static List a(List list) {
        if (list.isEmpty()) {
            return kr2.U;
        }
        ArrayList arrayListO0 = df1.o0((Collection) df1.F(list));
        Iterator it = df1.A(list, 1).iterator();
        while (it.hasNext()) {
            arrayListO0.retainAll((List) it.next());
        }
        return arrayListO0;
    }

    public final Range[] b(List list) {
        int size = list.size();
        if (1 <= size && size < 3 && df1.m0(df1.q0(list)).size() == 1) {
            List listC = c((Size) list.get(0));
            if (listC.isEmpty()) {
                listC = null;
            }
            if (listC != null) {
                if (list.size() == 2) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listC) {
                        Range range = (Range) obj;
                        if (oz3.d(range.getLower(), range.getUpper())) {
                            arrayList.add(obj);
                        }
                    }
                    listC = arrayList;
                }
                return (Range[]) listC.toArray(new Range[0]);
            }
        }
        return null;
    }

    public final List c(Size size) {
        Object g66Var;
        try {
            n17 n17Var = (n17) this.d.getValue();
            n17Var.getClass();
            size.getClass();
            zm4 zm4Var = n17Var.c;
            zm4Var.getClass();
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) zm4Var.U;
            g66Var = streamConfigurationMap != null ? streamConfigurationMap.getHighSpeedVideoFpsRangesFor(size) : null;
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        Range[] rangeArr = (Range[]) (g66Var instanceof g66 ? null : g66Var);
        return rangeArr != null ? df1.m0(bt.w(rangeArr)) : kr2.U;
    }
}
