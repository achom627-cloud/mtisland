package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class if0 implements vi0 {
    public final String U;
    public final CameraCharacteristics V;
    public final cg0 W;
    public final Set X;
    public final ArrayMap Y;
    public final ArrayMap Z;
    public final m74 a0;
    public final m74 b0;

    public if0(String str, CameraCharacteristics cameraCharacteristics, cg0 cg0Var, Set set) {
        str.getClass();
        set.getClass();
        this.U = str;
        this.V = cameraCharacteristics;
        this.W = cg0Var;
        this.X = set;
        this.Y = new ArrayMap();
        this.Z = new ArrayMap();
        final int i = 0;
        x83 x83Var = new x83(this) { // from class: hf0
            public final /* synthetic */ if0 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                List list = kr2.U;
                qr2 qr2Var = qr2.U;
                if0 if0Var = this.V;
                switch (i2) {
                    case 0:
                        String str2 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) ii0.b(str2)) + "#supportedExtensions");
                                cg0 cg0Var2 = if0Var.W;
                                str2.getClass();
                                List<Integer> supportedExtensions = cg0Var2.e(str2).getSupportedExtensions();
                                supportedExtensions.getClass();
                                return df1.r0(supportedExtensions);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) ii0.b(str2)), e);
                            return qr2Var;
                        }
                    case 1:
                        String str3 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = if0Var.V.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) ii0.b(str3)) + '}', e2);
                            return qr2Var;
                        }
                    case 2:
                        String str4 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = if0Var.V.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) ii0.b(str4)), e3);
                            return qr2Var;
                        }
                    case 3:
                        String str5 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = if0Var.V.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) ii0.b(str5)), e4);
                            return qr2Var;
                        }
                    case 4:
                        String str6 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str6)) + "#physicalCameraIds");
                                Set<String> physicalCameraIds = if0Var.V.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + ((Object) ii0.b(str6)) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(ye1.r(set2, 10));
                                for (String str7 : set2) {
                                    ii0.a(str7);
                                    arrayList.add(new ii0(str7));
                                }
                                return df1.r0(arrayList);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e5);
                            return qr2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e6);
                            return qr2Var;
                        }
                    case 5:
                        String str8 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List<CaptureRequest.Key<?>> availablePhysicalCameraRequestKeys = if0Var.V.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    list = availablePhysicalCameraRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return qr2Var;
                        }
                    case 6:
                        String str9 = if0Var.U;
                        if (Build.VERSION.SDK_INT < 35) {
                            return qr2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List availableSessionCharacteristicsKeys = if0Var.V.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    list = availableSessionCharacteristicsKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return qr2Var;
                        }
                    default:
                        String str10 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List<CaptureRequest.Key<?>> availableSessionKeys = if0Var.V.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    list = availableSessionKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return qr2Var;
                        }
                }
            }
        };
        ya4 ya4Var = ya4.U;
        this.a0 = u8a.d(ya4Var, x83Var);
        final int i2 = 1;
        u8a.d(ya4Var, new x83(this) { // from class: hf0
            public final /* synthetic */ if0 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                List list = kr2.U;
                qr2 qr2Var = qr2.U;
                if0 if0Var = this.V;
                switch (i3) {
                    case 0:
                        String str2 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) ii0.b(str2)) + "#supportedExtensions");
                                cg0 cg0Var2 = if0Var.W;
                                str2.getClass();
                                List<Integer> supportedExtensions = cg0Var2.e(str2).getSupportedExtensions();
                                supportedExtensions.getClass();
                                return df1.r0(supportedExtensions);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) ii0.b(str2)), e);
                            return qr2Var;
                        }
                    case 1:
                        String str3 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = if0Var.V.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) ii0.b(str3)) + '}', e2);
                            return qr2Var;
                        }
                    case 2:
                        String str4 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = if0Var.V.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) ii0.b(str4)), e3);
                            return qr2Var;
                        }
                    case 3:
                        String str5 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = if0Var.V.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) ii0.b(str5)), e4);
                            return qr2Var;
                        }
                    case 4:
                        String str6 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str6)) + "#physicalCameraIds");
                                Set<String> physicalCameraIds = if0Var.V.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + ((Object) ii0.b(str6)) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(ye1.r(set2, 10));
                                for (String str7 : set2) {
                                    ii0.a(str7);
                                    arrayList.add(new ii0(str7));
                                }
                                return df1.r0(arrayList);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e5);
                            return qr2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e6);
                            return qr2Var;
                        }
                    case 5:
                        String str8 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List<CaptureRequest.Key<?>> availablePhysicalCameraRequestKeys = if0Var.V.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    list = availablePhysicalCameraRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return qr2Var;
                        }
                    case 6:
                        String str9 = if0Var.U;
                        if (Build.VERSION.SDK_INT < 35) {
                            return qr2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List availableSessionCharacteristicsKeys = if0Var.V.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    list = availableSessionCharacteristicsKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return qr2Var;
                        }
                    default:
                        String str10 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List<CaptureRequest.Key<?>> availableSessionKeys = if0Var.V.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    list = availableSessionKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return qr2Var;
                        }
                }
            }
        });
        final int i3 = 2;
        u8a.d(ya4Var, new x83(this) { // from class: hf0
            public final /* synthetic */ if0 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i4 = i3;
                List list = kr2.U;
                qr2 qr2Var = qr2.U;
                if0 if0Var = this.V;
                switch (i4) {
                    case 0:
                        String str2 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) ii0.b(str2)) + "#supportedExtensions");
                                cg0 cg0Var2 = if0Var.W;
                                str2.getClass();
                                List<Integer> supportedExtensions = cg0Var2.e(str2).getSupportedExtensions();
                                supportedExtensions.getClass();
                                return df1.r0(supportedExtensions);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) ii0.b(str2)), e);
                            return qr2Var;
                        }
                    case 1:
                        String str3 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = if0Var.V.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) ii0.b(str3)) + '}', e2);
                            return qr2Var;
                        }
                    case 2:
                        String str4 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = if0Var.V.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) ii0.b(str4)), e3);
                            return qr2Var;
                        }
                    case 3:
                        String str5 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = if0Var.V.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) ii0.b(str5)), e4);
                            return qr2Var;
                        }
                    case 4:
                        String str6 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str6)) + "#physicalCameraIds");
                                Set<String> physicalCameraIds = if0Var.V.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + ((Object) ii0.b(str6)) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(ye1.r(set2, 10));
                                for (String str7 : set2) {
                                    ii0.a(str7);
                                    arrayList.add(new ii0(str7));
                                }
                                return df1.r0(arrayList);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e5);
                            return qr2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e6);
                            return qr2Var;
                        }
                    case 5:
                        String str8 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List<CaptureRequest.Key<?>> availablePhysicalCameraRequestKeys = if0Var.V.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    list = availablePhysicalCameraRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return qr2Var;
                        }
                    case 6:
                        String str9 = if0Var.U;
                        if (Build.VERSION.SDK_INT < 35) {
                            return qr2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List availableSessionCharacteristicsKeys = if0Var.V.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    list = availableSessionCharacteristicsKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return qr2Var;
                        }
                    default:
                        String str10 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List<CaptureRequest.Key<?>> availableSessionKeys = if0Var.V.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    list = availableSessionKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return qr2Var;
                        }
                }
            }
        });
        final int i4 = 3;
        u8a.d(ya4Var, new x83(this) { // from class: hf0
            public final /* synthetic */ if0 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i5 = i4;
                List list = kr2.U;
                qr2 qr2Var = qr2.U;
                if0 if0Var = this.V;
                switch (i5) {
                    case 0:
                        String str2 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) ii0.b(str2)) + "#supportedExtensions");
                                cg0 cg0Var2 = if0Var.W;
                                str2.getClass();
                                List<Integer> supportedExtensions = cg0Var2.e(str2).getSupportedExtensions();
                                supportedExtensions.getClass();
                                return df1.r0(supportedExtensions);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) ii0.b(str2)), e);
                            return qr2Var;
                        }
                    case 1:
                        String str3 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = if0Var.V.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) ii0.b(str3)) + '}', e2);
                            return qr2Var;
                        }
                    case 2:
                        String str4 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = if0Var.V.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) ii0.b(str4)), e3);
                            return qr2Var;
                        }
                    case 3:
                        String str5 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = if0Var.V.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) ii0.b(str5)), e4);
                            return qr2Var;
                        }
                    case 4:
                        String str6 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str6)) + "#physicalCameraIds");
                                Set<String> physicalCameraIds = if0Var.V.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + ((Object) ii0.b(str6)) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(ye1.r(set2, 10));
                                for (String str7 : set2) {
                                    ii0.a(str7);
                                    arrayList.add(new ii0(str7));
                                }
                                return df1.r0(arrayList);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e5);
                            return qr2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e6);
                            return qr2Var;
                        }
                    case 5:
                        String str8 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List<CaptureRequest.Key<?>> availablePhysicalCameraRequestKeys = if0Var.V.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    list = availablePhysicalCameraRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return qr2Var;
                        }
                    case 6:
                        String str9 = if0Var.U;
                        if (Build.VERSION.SDK_INT < 35) {
                            return qr2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List availableSessionCharacteristicsKeys = if0Var.V.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    list = availableSessionCharacteristicsKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return qr2Var;
                        }
                    default:
                        String str10 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List<CaptureRequest.Key<?>> availableSessionKeys = if0Var.V.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    list = availableSessionKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return qr2Var;
                        }
                }
            }
        });
        final int i5 = 4;
        u8a.d(ya4Var, new x83(this) { // from class: hf0
            public final /* synthetic */ if0 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i6 = i5;
                List list = kr2.U;
                qr2 qr2Var = qr2.U;
                if0 if0Var = this.V;
                switch (i6) {
                    case 0:
                        String str2 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) ii0.b(str2)) + "#supportedExtensions");
                                cg0 cg0Var2 = if0Var.W;
                                str2.getClass();
                                List<Integer> supportedExtensions = cg0Var2.e(str2).getSupportedExtensions();
                                supportedExtensions.getClass();
                                return df1.r0(supportedExtensions);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) ii0.b(str2)), e);
                            return qr2Var;
                        }
                    case 1:
                        String str3 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = if0Var.V.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) ii0.b(str3)) + '}', e2);
                            return qr2Var;
                        }
                    case 2:
                        String str4 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = if0Var.V.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) ii0.b(str4)), e3);
                            return qr2Var;
                        }
                    case 3:
                        String str5 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = if0Var.V.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) ii0.b(str5)), e4);
                            return qr2Var;
                        }
                    case 4:
                        String str6 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str6)) + "#physicalCameraIds");
                                Set<String> physicalCameraIds = if0Var.V.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + ((Object) ii0.b(str6)) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(ye1.r(set2, 10));
                                for (String str7 : set2) {
                                    ii0.a(str7);
                                    arrayList.add(new ii0(str7));
                                }
                                return df1.r0(arrayList);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e5);
                            return qr2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e6);
                            return qr2Var;
                        }
                    case 5:
                        String str8 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List<CaptureRequest.Key<?>> availablePhysicalCameraRequestKeys = if0Var.V.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    list = availablePhysicalCameraRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return qr2Var;
                        }
                    case 6:
                        String str9 = if0Var.U;
                        if (Build.VERSION.SDK_INT < 35) {
                            return qr2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List availableSessionCharacteristicsKeys = if0Var.V.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    list = availableSessionCharacteristicsKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return qr2Var;
                        }
                    default:
                        String str10 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List<CaptureRequest.Key<?>> availableSessionKeys = if0Var.V.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    list = availableSessionKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return qr2Var;
                        }
                }
            }
        });
        final int i6 = 5;
        u8a.d(ya4Var, new x83(this) { // from class: hf0
            public final /* synthetic */ if0 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i7 = i6;
                List list = kr2.U;
                qr2 qr2Var = qr2.U;
                if0 if0Var = this.V;
                switch (i7) {
                    case 0:
                        String str2 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) ii0.b(str2)) + "#supportedExtensions");
                                cg0 cg0Var2 = if0Var.W;
                                str2.getClass();
                                List<Integer> supportedExtensions = cg0Var2.e(str2).getSupportedExtensions();
                                supportedExtensions.getClass();
                                return df1.r0(supportedExtensions);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) ii0.b(str2)), e);
                            return qr2Var;
                        }
                    case 1:
                        String str3 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = if0Var.V.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) ii0.b(str3)) + '}', e2);
                            return qr2Var;
                        }
                    case 2:
                        String str4 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = if0Var.V.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) ii0.b(str4)), e3);
                            return qr2Var;
                        }
                    case 3:
                        String str5 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = if0Var.V.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) ii0.b(str5)), e4);
                            return qr2Var;
                        }
                    case 4:
                        String str6 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str6)) + "#physicalCameraIds");
                                Set<String> physicalCameraIds = if0Var.V.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + ((Object) ii0.b(str6)) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(ye1.r(set2, 10));
                                for (String str7 : set2) {
                                    ii0.a(str7);
                                    arrayList.add(new ii0(str7));
                                }
                                return df1.r0(arrayList);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e5);
                            return qr2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e6);
                            return qr2Var;
                        }
                    case 5:
                        String str8 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List<CaptureRequest.Key<?>> availablePhysicalCameraRequestKeys = if0Var.V.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    list = availablePhysicalCameraRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return qr2Var;
                        }
                    case 6:
                        String str9 = if0Var.U;
                        if (Build.VERSION.SDK_INT < 35) {
                            return qr2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List availableSessionCharacteristicsKeys = if0Var.V.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    list = availableSessionCharacteristicsKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return qr2Var;
                        }
                    default:
                        String str10 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List<CaptureRequest.Key<?>> availableSessionKeys = if0Var.V.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    list = availableSessionKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return qr2Var;
                        }
                }
            }
        });
        final int i7 = 6;
        u8a.d(ya4Var, new x83(this) { // from class: hf0
            public final /* synthetic */ if0 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i8 = i7;
                List list = kr2.U;
                qr2 qr2Var = qr2.U;
                if0 if0Var = this.V;
                switch (i8) {
                    case 0:
                        String str2 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) ii0.b(str2)) + "#supportedExtensions");
                                cg0 cg0Var2 = if0Var.W;
                                str2.getClass();
                                List<Integer> supportedExtensions = cg0Var2.e(str2).getSupportedExtensions();
                                supportedExtensions.getClass();
                                return df1.r0(supportedExtensions);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) ii0.b(str2)), e);
                            return qr2Var;
                        }
                    case 1:
                        String str3 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = if0Var.V.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) ii0.b(str3)) + '}', e2);
                            return qr2Var;
                        }
                    case 2:
                        String str4 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = if0Var.V.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) ii0.b(str4)), e3);
                            return qr2Var;
                        }
                    case 3:
                        String str5 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = if0Var.V.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) ii0.b(str5)), e4);
                            return qr2Var;
                        }
                    case 4:
                        String str6 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str6)) + "#physicalCameraIds");
                                Set<String> physicalCameraIds = if0Var.V.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + ((Object) ii0.b(str6)) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(ye1.r(set2, 10));
                                for (String str7 : set2) {
                                    ii0.a(str7);
                                    arrayList.add(new ii0(str7));
                                }
                                return df1.r0(arrayList);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e5);
                            return qr2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e6);
                            return qr2Var;
                        }
                    case 5:
                        String str8 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List<CaptureRequest.Key<?>> availablePhysicalCameraRequestKeys = if0Var.V.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    list = availablePhysicalCameraRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return qr2Var;
                        }
                    case 6:
                        String str9 = if0Var.U;
                        if (Build.VERSION.SDK_INT < 35) {
                            return qr2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List availableSessionCharacteristicsKeys = if0Var.V.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    list = availableSessionCharacteristicsKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return qr2Var;
                        }
                    default:
                        String str10 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List<CaptureRequest.Key<?>> availableSessionKeys = if0Var.V.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    list = availableSessionKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return qr2Var;
                        }
                }
            }
        });
        final int i8 = 7;
        this.b0 = u8a.d(ya4Var, new x83(this) { // from class: hf0
            public final /* synthetic */ if0 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i9 = i8;
                List list = kr2.U;
                qr2 qr2Var = qr2.U;
                if0 if0Var = this.V;
                switch (i9) {
                    case 0:
                        String str2 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + ((Object) ii0.b(str2)) + "#supportedExtensions");
                                cg0 cg0Var2 = if0Var.W;
                                str2.getClass();
                                List<Integer> supportedExtensions = cg0Var2.e(str2).getSupportedExtensions();
                                supportedExtensions.getClass();
                                return df1.r0(supportedExtensions);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) ii0.b(str2)), e);
                            return qr2Var;
                        }
                    case 1:
                        String str3 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str3)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = if0Var.V.getKeys();
                                if (keys != null) {
                                    list = keys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + ((Object) ii0.b(str3)) + '}', e2);
                            return qr2Var;
                        }
                    case 2:
                        String str4 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str4)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = if0Var.V.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    list = availableCaptureRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) ii0.b(str4)), e3);
                            return qr2Var;
                        }
                    case 3:
                        String str5 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str5)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = if0Var.V.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    list = availableCaptureResultKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) ii0.b(str5)), e4);
                            return qr2Var;
                        }
                    case 4:
                        String str6 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection(((Object) ii0.b(str6)) + "#physicalCameraIds");
                                Set<String> physicalCameraIds = if0Var.V.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + ((Object) ii0.b(str6)) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(ye1.r(set2, 10));
                                for (String str7 : set2) {
                                    ii0.a(str7);
                                    arrayList.add(new ii0(str7));
                                }
                                return df1.r0(arrayList);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e5);
                            return qr2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) ii0.b(str6)), e6);
                            return qr2Var;
                        }
                    case 5:
                        String str8 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                List<CaptureRequest.Key<?>> availablePhysicalCameraRequestKeys = if0Var.V.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    list = availablePhysicalCameraRequestKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return qr2Var;
                        }
                    case 6:
                        String str9 = if0Var.U;
                        if (Build.VERSION.SDK_INT < 35) {
                            return qr2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                List availableSessionCharacteristicsKeys = if0Var.V.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    list = availableSessionCharacteristicsKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return qr2Var;
                        }
                    default:
                        String str10 = if0Var.U;
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                List<CaptureRequest.Key<?>> availableSessionKeys = if0Var.V.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    list = availableSessionKeys;
                                }
                                return df1.r0(list);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return qr2Var;
                        }
                }
            }
        });
    }

    public final Object c(CameraCharacteristics.Key key) {
        Object obj;
        if (this.X.contains(key)) {
            try {
                return this.V.get(key);
            } catch (AssertionError unused) {
                ev2.s("Failed to get characteristic for ", key, ": Framework throw an AssertionError");
                return null;
            }
        }
        synchronized (this.Y) {
            obj = this.Y.get(key);
        }
        if (obj != null) {
            return obj;
        }
        try {
            Object obj2 = this.V.get(key);
            if (obj2 == null) {
                return obj2;
            }
            synchronized (this.Y) {
                this.Y.put(key, obj2);
            }
            return obj2;
        } catch (AssertionError unused2) {
            ev2.s("Failed to get characteristic for ", key, ": Framework throw an AssertionError");
            return null;
        }
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        if (pb1Var.equals(m26.a(CameraCharacteristics.class))) {
            return this.V;
        }
        return null;
    }
}
