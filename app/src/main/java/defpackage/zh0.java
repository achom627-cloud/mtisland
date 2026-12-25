package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.media.MediaCodec;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.SurfaceHolder;
import androidx.camera.camera2.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.compat.quirk.CloseCameraDeviceOnCameraGraphCloseQuirk;
import androidx.camera.camera2.compat.quirk.DisableAbortCapturesOnStopQuirk;
import androidx.camera.camera2.compat.quirk.DisableAbortCapturesOnStopWithSessionProcessorQuirk;
import androidx.camera.camera2.compat.quirk.QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zh0 {
    public final pg0 a;
    public final yh1 b;
    public final v2 c;
    public final tj0 d;
    public final f18 e;
    public final y87 f;
    public final vi0 g;
    public final ol0 h;
    public final fw3 i;
    public final i36 j;
    public final DynamicRangeProfiles k;

    public zh0(pg0 pg0Var, yh1 yh1Var, v2 v2Var, tj0 tj0Var, f18 f18Var, y87 y87Var, vi0 vi0Var, ol0 ol0Var, fw3 fw3Var) {
        i86 i86VarC;
        pg0Var.getClass();
        yh1Var.getClass();
        v2Var.getClass();
        tj0Var.getClass();
        f18Var.getClass();
        this.a = pg0Var;
        this.b = yh1Var;
        this.c = v2Var;
        this.d = tj0Var;
        this.e = f18Var;
        this.f = y87Var;
        this.g = vi0Var;
        this.h = ol0Var;
        this.i = fw3Var;
        this.j = new i36(14);
        int i = Build.VERSION.SDK_INT;
        DynamicRangeProfiles dynamicRangeProfilesB = null;
        if (i >= 33 && vi0Var != null && (i86VarC = wg9.c(vi0Var)) != null) {
            if (i < 33) {
                e83.f(j33.m(i, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher. is not supported on API ", " (requires API 33)"));
                throw null;
            }
            dynamicRangeProfilesB = ((yl2) i86VarC.V).b();
        }
        this.k = dynamicRangeProfilesB;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0388  */
    /* JADX WARN: Code duplicated, block: B:210:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0144  */
    /* JADX WARN: Code duplicated, block: B:50:0x0150  */
    /* JADX WARN: Code duplicated, block: B:52:0x0155  */
    /* JADX WARN: Code duplicated, block: B:54:0x015d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0160  */
    /* JADX WARN: Code duplicated, block: B:57:0x0168  */
    /* JADX WARN: Code duplicated, block: B:58:0x016b  */
    /* JADX WARN: Code duplicated, block: B:60:0x016f  */
    /* JADX WARN: Code duplicated, block: B:62:0x017f  */
    /* JADX WARN: Code duplicated, block: B:64:0x018b  */
    /* JADX WARN: Code duplicated, block: B:73:0x01af  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x0216  */
    /* JADX WARN: Code duplicated, block: B:91:0x022f  */
    /* JADX WARN: Code duplicated, block: B:93:0x023b  */
    /* JADX WARN: Code duplicated, block: B:94:0x024d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0253  */
    /* JADX WARN: Code duplicated, block: B:98:0x025b  */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x01b7, please report this as an issue */
    public final yh0 a(int i, jm6 jm6Var, boolean z, qg3 qg3Var, Integer num, Map map, Map map2) {
        jm6 jm6Var2;
        LinkedHashMap linkedHashMap;
        boolean z2;
        int i2;
        boolean z3;
        LinkedHashMap linkedHashMap2;
        rk0 rk0Var;
        ArrayList arrayList;
        rk0 rk0Var2;
        String str;
        te5 te5Var;
        te5 te5Var2;
        rk0 rk0Var3;
        se5 se5Var;
        String str2;
        te5 te5Var3;
        te5 te5Var4;
        fa6 fa6Var;
        LinkedHashMap linkedHashMap3;
        ue5 ue5Var;
        ve5 ve5Var;
        re5 re5VarQ;
        ArrayList arrayListV;
        int size;
        int i3;
        db2 db2Var;
        rk0 rk0Var4;
        f18 f18Var;
        List list;
        Long l;
        ve5 ve5Var2;
        Long l2;
        ue5 ue5Var2;
        Class cls;
        fa6 fa6Var2;
        jm6 jm6Var3 = jm6Var;
        fa6 fa6Var3 = fa6.Z;
        Integer num2 = 0;
        map.getClass();
        map2.getClass();
        boolean z4 = i == 2;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        boolean z5 = z4;
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        if (jm6Var3 != null) {
            q01 q01Var = jm6Var3.g;
            fw3 fw3Var = this.i;
            if (fw3Var != null) {
                ti0 ti0Var = (ti0) fw3Var.V;
                ti0Var.getClass();
                ou ouVar = ti0Var.a;
                List list2 = jm6Var3.c;
                list2.getClass();
                ouVar.a = df1.m0(list2);
                fw3 fw3Var2 = (fw3) fw3Var.W;
                fw3Var2.getClass();
                ou ouVar2 = (ou) fw3Var2.W;
                List list3 = jm6Var3.d;
                list3.getClass();
                ouVar2.a = df1.m0(list3);
            }
            int i4 = q01Var.c;
            if (i4 == -1) {
                i4 = 1;
            }
            linkedHashMap5.putAll(this.f.b(new c56(i4)));
            linkedHashMap5.putAll(n9a.d(q01Var.b));
            if (i == 2) {
                cr4 cr4Var = dj0.a;
                num.getClass();
                linkedHashMap5.put(cr4Var, num);
            }
            td5 td5Var = jm6Var3.g.b;
            new bg0(td5Var);
            String str3 = (String) td5Var.c(bg0.f0, null);
            ArrayList arrayList3 = jm6Var3.a;
            int size2 = arrayList3.size();
            rk0 rk0Var5 = null;
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                int i6 = i5 + 1;
                int i7 = i4;
                ex exVar = (ex) obj;
                String str4 = str3;
                db2 db2Var2 = exVar.a;
                int i8 = exVar.d;
                db2Var2.getClass();
                String str5 = str4 == null ? null : str4;
                ul2 ul2Var = exVar.e;
                ul2Var.getClass();
                boolean z6 = z5;
                int i9 = exVar.c;
                ArrayList arrayList4 = arrayList3;
                int i10 = Build.VERSION.SDK_INT;
                int i11 = size2;
                if (i10 >= 33) {
                    rk0Var3 = rk0Var5;
                    se5 se5Var2 = new se5(1L);
                    DynamicRangeProfiles dynamicRangeProfiles = this.k;
                    if (dynamicRangeProfiles == null) {
                        se5Var = se5Var2;
                    } else {
                        Long lA = wl2.a(ul2Var, dynamicRangeProfiles);
                        if (lA != null) {
                            se5Var = new se5(lA.longValue());
                        } else {
                            if (cba.f("CXCP", 6)) {
                                Log.e("CXCP", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n " + ul2Var);
                            }
                            se5Var = se5Var2;
                        }
                    }
                } else {
                    rk0Var3 = rk0Var5;
                    se5Var = null;
                }
                Size size3 = db2Var2.h;
                size3.getClass();
                int i12 = db2Var2.i;
                if (str5 == null) {
                    str2 = null;
                } else {
                    ii0.a(str5);
                    str2 = str5;
                }
                if (i9 != 0) {
                    if (i9 != 1) {
                        te5Var4 = null;
                    } else {
                        te5Var3 = new te5(2);
                    }
                    if (z) {
                        cls = exVar.a.j;
                        if (oz3.d(cls, MediaCodec.class)) {
                            fa6Var2 = fa6.d0;
                        } else if (oz3.d(cls, SurfaceHolder.class)) {
                            fa6Var2 = fa6.a0;
                        } else if (oz3.d(cls, SurfaceTexture.class)) {
                            fa6Var2 = fa6.b0;
                        } else {
                            fa6Var = fa6Var3;
                        }
                        fa6Var = fa6Var2;
                    } else {
                        fa6Var = fa6Var3;
                    }
                    if (z6) {
                        linkedHashMap3 = linkedHashMap5;
                        ue5Var = null;
                    } else {
                        vi0 vi0Var = this.g;
                        l2 = (Long) map.get(db2Var2);
                        if (l2 != null) {
                            ue5Var2 = new ue5(l2.longValue());
                        } else {
                            ue5Var2 = null;
                        }
                        if (i10 >= 33 || ue5Var2 == null || vi0Var == null) {
                            linkedHashMap3 = linkedHashMap5;
                            if (cba.f("CXCP", 5)) {
                                Log.w("CXCP", "Expected stream use case for " + db2Var2 + ", " + ue5Var2 + " cannot be set!");
                            }
                            ue5Var2 = null;
                        } else {
                            CameraCharacteristics.Key key = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                            key.getClass();
                            long[] jArr = (long[]) ((if0) vi0Var).c(key);
                            if (jArr != null) {
                                linkedHashMap3 = linkedHashMap5;
                                if (!bt.f(jArr, ue5Var2.a)) {
                                }
                            } else {
                                linkedHashMap3 = linkedHashMap5;
                            }
                            if (cba.f("CXCP", 5)) {
                                Log.w("CXCP", "Expected stream use case for " + db2Var2 + ", " + ue5Var2 + " cannot be set!");
                            }
                            ue5Var2 = null;
                        }
                        ue5Var = ue5Var2;
                    }
                    if (z6) {
                        ve5Var = null;
                    } else {
                        l = (Long) map2.get(db2Var2);
                        if (l != null) {
                            ve5Var2 = new ve5(l.longValue());
                        } else {
                            ve5Var2 = null;
                        }
                        ve5Var = ve5Var2;
                    }
                    re5VarQ = cn2.q(i12, 544, se5Var, te5Var4, ue5Var, ve5Var, fa6Var, size3, str2);
                    List list4 = exVar.b;
                    list4.getClass();
                    arrayListV = df1.V(list4, db2Var2);
                    size = arrayListV.size();
                    i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayListV.get(i3);
                        i3++;
                        db2Var = (db2) obj2;
                        linkedHashMap3 = linkedHashMap3;
                        rk0Var4 = new rk0(qz8.k(re5VarQ));
                        linkedHashMap6.put(rk0Var4, db2Var);
                        if (i8 == -1) {
                            list = (List) linkedHashMap4.get(Integer.valueOf(i8));
                            if (list == null) {
                                linkedHashMap4.put(Integer.valueOf(i8), qz8.m(rk0Var4));
                            } else {
                                list.add(rk0Var4);
                            }
                        }
                        if (oz3.d(db2Var, db2Var2)) {
                            f18Var = this.e;
                            db2Var.getClass();
                            if (f18Var.d(db2Var, jm6Var)) {
                                rk0Var3 = rk0Var4;
                            }
                        }
                    }
                    jm6Var3 = jm6Var;
                    str3 = str4;
                    linkedHashMap5 = linkedHashMap3;
                    i5 = i6;
                    i4 = i7;
                    z5 = z6;
                    arrayList3 = arrayList4;
                    size2 = i11;
                    rk0Var5 = rk0Var3;
                } else {
                    te5Var3 = new te5(1);
                }
                te5Var4 = te5Var3;
                if (z) {
                    cls = exVar.a.j;
                    if (oz3.d(cls, MediaCodec.class)) {
                        fa6Var2 = fa6.d0;
                    } else if (oz3.d(cls, SurfaceHolder.class)) {
                        fa6Var2 = fa6.a0;
                    } else if (oz3.d(cls, SurfaceTexture.class)) {
                        fa6Var2 = fa6.b0;
                    } else {
                        fa6Var = fa6Var3;
                    }
                    fa6Var = fa6Var2;
                } else {
                    fa6Var = fa6Var3;
                }
                if (z6) {
                    vi0 vi0Var2 = this.g;
                    l2 = (Long) map.get(db2Var2);
                    if (l2 != null) {
                        ue5Var2 = new ue5(l2.longValue());
                    } else {
                        ue5Var2 = null;
                    }
                    if (i10 >= 33) {
                        linkedHashMap3 = linkedHashMap5;
                        if (cba.f("CXCP", 5)) {
                            Log.w("CXCP", "Expected stream use case for " + db2Var2 + ", " + ue5Var2 + " cannot be set!");
                        }
                        ue5Var2 = null;
                    } else {
                        linkedHashMap3 = linkedHashMap5;
                        if (cba.f("CXCP", 5)) {
                            Log.w("CXCP", "Expected stream use case for " + db2Var2 + ", " + ue5Var2 + " cannot be set!");
                        }
                        ue5Var2 = null;
                    }
                    ue5Var = ue5Var2;
                } else {
                    linkedHashMap3 = linkedHashMap5;
                    ue5Var = null;
                }
                if (z6) {
                    l = (Long) map2.get(db2Var2);
                    if (l != null) {
                        ve5Var2 = new ve5(l.longValue());
                    } else {
                        ve5Var2 = null;
                    }
                    ve5Var = ve5Var2;
                } else {
                    ve5Var = null;
                }
                re5VarQ = cn2.q(i12, 544, se5Var, te5Var4, ue5Var, ve5Var, fa6Var, size3, str2);
                List list5 = exVar.b;
                list5.getClass();
                arrayListV = df1.V(list5, db2Var2);
                size = arrayListV.size();
                i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayListV.get(i3);
                    i3++;
                    db2Var = (db2) obj3;
                    linkedHashMap3 = linkedHashMap3;
                    rk0Var4 = new rk0(qz8.k(re5VarQ));
                    linkedHashMap6.put(rk0Var4, db2Var);
                    if (i8 == -1) {
                        list = (List) linkedHashMap4.get(Integer.valueOf(i8));
                        if (list == null) {
                            linkedHashMap4.put(Integer.valueOf(i8), qz8.m(rk0Var4));
                        } else {
                            list.add(rk0Var4);
                        }
                    }
                    if (oz3.d(db2Var, db2Var2)) {
                        f18Var = this.e;
                        db2Var.getClass();
                        if (f18Var.d(db2Var, jm6Var)) {
                            rk0Var3 = rk0Var4;
                        }
                    }
                }
                jm6Var3 = jm6Var;
                str3 = str4;
                linkedHashMap5 = linkedHashMap3;
                i5 = i6;
                i4 = i7;
                z5 = z6;
                arrayList3 = arrayList4;
                size2 = i11;
                rk0Var5 = rk0Var3;
            }
            rk0 rk0Var6 = rk0Var5;
            int i13 = i4;
            linkedHashMap = linkedHashMap5;
            z2 = z5;
            jm6Var2 = jm6Var3;
            if (jm6Var2.i != null && rk0Var6 != null) {
                arrayList2.add(new lw3(rk0Var6, ((re5) df1.d0(rk0Var6.a)).b));
            }
            i2 = i13;
        } else {
            jm6Var2 = jm6Var3;
            linkedHashMap = linkedHashMap5;
            z2 = z5;
            i2 = 1;
        }
        tj0 tj0Var = this.d;
        if (tj0Var.a().a(CaptureSessionStuckQuirk.class) && cba.f("CXCP", 3)) {
            Log.d("CXCP", "CameraPipe should be enabling CaptureSessionStuckQuirk by default");
        }
        String str6 = Build.MODEL;
        str6.getClass();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str6.toLowerCase(locale);
        lowerCase.getClass();
        boolean zT = y27.t(lowerCase, "cph", false);
        if (((CloseCameraDeviceOnCameraGraphCloseQuirk) this.j.V) != null) {
            z3 = (CloseCameraDeviceOnCameraGraphCloseQuirk.c || !(!CloseCameraDeviceOnCameraGraphCloseQuirk.e || CloseCameraDeviceOnCameraGraphCloseQuirk.a || CloseCameraDeviceOnCameraGraphCloseQuirk.b)) ? z2 : true;
        } else {
            z3 = false;
        }
        wh0 wh0Var = new wh0((!z2 || xc2.a().b(DisableAbortCapturesOnStopWithSessionProcessorQuirk.class) == null) && xc2.a().b(DisableAbortCapturesOnStopQuirk.class) == null, new ko6(tj0Var.a().a(QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk.class) ? 1 : 0, xh0.U), zT ? 1 : 0, z3, 9);
        if (jm6Var2 != null) {
            q01 q01Var2 = jm6Var2.g;
            q01Var2.getClass();
            Integer num3 = (Integer) q01Var2.b.c(qp7.O, num2);
            Objects.requireNonNull(num3);
            int iIntValue = num3.intValue();
            Integer num4 = (Integer) q01Var2.b.c(qp7.P, num2);
            Objects.requireNonNull(num4);
            int iIntValue2 = num4.intValue();
            if (iIntValue != 1 && iIntValue2 != 1) {
                if (iIntValue == 2) {
                    num2 = 2;
                } else if (iIntValue2 == 2) {
                    num2 = 1;
                } else {
                    num2 = null;
                }
            }
        } else {
            num2 = null;
        }
        Range rangeA = jm6Var2 != null ? jm6Var2.g.a() : null;
        if (oz3.d(rangeA, gx.h)) {
            rangeA = null;
        }
        jl4 jl4Var = new jl4();
        if (z2) {
            jl4Var.put(dj0.c, Boolean.TRUE);
        }
        if (num2 != null) {
            jl4Var.put(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, Integer.valueOf(num2.intValue()));
        }
        jl4Var.put(dj0.b, "android.hardware.camera2.CaptureRequest.setTag.CX");
        if (rangeA != null) {
            jl4Var.put(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeA);
        }
        jl4 jl4VarB = jl4Var.b();
        if (rangeA != null) {
            linkedHashMap2 = linkedHashMap;
            linkedHashMap2.put(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeA);
        } else {
            linkedHashMap2 = linkedHashMap;
        }
        if (num2 != null) {
            linkedHashMap2.put(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, num2);
        }
        if (jm6Var2 != null) {
            td5 td5Var2 = jm6Var2.g.b;
            new bg0(td5Var2);
            String str7 = (String) td5Var2.c(bg0.f0, null);
            ex exVar2 = jm6Var2.b;
            if (exVar2 != null) {
                db2 db2Var3 = exVar2.a;
                db2Var3.getClass();
                if (str7 == null) {
                    str7 = null;
                }
                int i14 = exVar2.c;
                Size size4 = db2Var3.h;
                size4.getClass();
                int i15 = db2Var3.i;
                if (str7 == null) {
                    str = null;
                } else {
                    ii0.a(str7);
                    str = str7;
                }
                if (i14 != 0) {
                    if (i14 != 1) {
                        te5Var2 = null;
                    } else {
                        te5Var = new te5(2);
                    }
                    rk0Var2 = new rk0(qz8.k(cn2.q(i15, 1000, null, te5Var2, null, null, null, size4, str)));
                    linkedHashMap6.put(rk0Var2, db2Var3);
                } else {
                    te5Var = new te5(1);
                }
                te5Var2 = te5Var;
                rk0Var2 = new rk0(qz8.k(cn2.q(i15, 1000, null, te5Var2, null, null, null, size4, str)));
                linkedHashMap6.put(rk0Var2, db2Var3);
            } else {
                rk0Var2 = null;
            }
            rk0Var = rk0Var2;
        } else {
            rk0Var = null;
        }
        ol0 ol0Var = this.h;
        if (ol0Var != null) {
            fw fwVar = mf0.a;
            arrayList = null;
            if (ol0Var.U.c(mf0.a, null) != null) {
                e83.s();
                return null;
            }
        } else {
            arrayList = null;
        }
        String str8 = this.c.b;
        List listM0 = df1.m0(linkedHashMap6.keySet());
        List listM1 = df1.m0(linkedHashMap4.values());
        if (arrayList2.isEmpty()) {
            arrayList2 = arrayList;
        }
        return new yh0(new uh0(str8, listM0, listM1, arrayList2, rk0Var, i2, linkedHashMap2, i, jl4VarB, qz8.l(this.a, this.b), qg3Var != null ? qz8.k(qg3Var) : kr2.U, wh0Var), xl4.j(linkedHashMap6));
    }

    public final String toString() {
        return "CameraGraphConfigProvider<" + ((Object) ii0.b(this.c.b)) + '>';
    }
}
