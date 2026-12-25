package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum j4a implements j39 {
    V("NO_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("INCOMPATIBLE_INPUT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("INCOMPATIBLE_OUTPUT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF4("INCOMPATIBLE_TFLITE_VERSION"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("MISSING_OP"),
    /* JADX INFO: Fake field, exist only in values array */
    EF6("DATA_TYPE_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("TFLITE_INTERNAL_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("TFLITE_UNKNOWN_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF9("MEDIAPIPE_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF10("TIME_OUT_FETCHING_MODEL_METADATA"),
    /* JADX INFO: Fake field, exist only in values array */
    EF11("MODEL_NOT_DOWNLOADED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("URI_EXPIRED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF13("NO_NETWORK_CONNECTION"),
    /* JADX INFO: Fake field, exist only in values array */
    EF12("METERED_NETWORK"),
    /* JADX INFO: Fake field, exist only in values array */
    EF15("DOWNLOAD_FAILED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("MODEL_INFO_DOWNLOAD_UNSUCCESSFUL_HTTP_STATUS"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("MODEL_INFO_DOWNLOAD_NO_HASH"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("MODEL_INFO_DOWNLOAD_CONNECTION_FAILED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("NO_VALID_MODEL"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("LOCAL_MODEL_INVALID"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("REMOTE_MODEL_INVALID"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("REMOTE_MODEL_LOADER_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("REMOTE_MODEL_LOADER_LOADS_NO_MODEL"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("SMART_REPLY_LANG_ID_DETECTAION_FAILURE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("MODEL_NOT_REGISTERED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("MODEL_TYPE_MISUSE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("MODEL_HASH_MISMATCH"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("OPTIONAL_MODULE_NOT_AVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("OPTIONAL_MODULE_INIT_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("OPTIONAL_MODULE_INFERENCE_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("OPTIONAL_MODULE_RELEASE_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("OPTIONAL_TFLITE_MODULE_INIT_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("NATIVE_LIBRARY_LOAD_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("OPTIONAL_MODULE_CREATE_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("CAMERAX_SOURCE_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("CAMERA1_SOURCE_CANT_START_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("CAMERA1_SOURCE_NO_SUITABLE_SIZE_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("CAMERA1_SOURCE_NO_SUITABLE_FPS_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("CAMERA1_SOURCE_NO_BYTE_SOURCE_FOUND_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("CODE_SCANNER_UNAVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("CODE_SCANNER_CANCELLED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("CODE_SCANNER_APP_NAME_UNAVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("CODE_SCANNER_TASK_IN_PROGRESS"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("CODE_SCANNER_PIPELINE_INFERENCE_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE"),
    W("PERMISSION_DENIED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("CANCELLED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("LOW_MEMORY"),
    X("SAPI_BUSY"),
    Y("SAPI_CANCELLED"),
    Z("SAPI_NEEDS_SYSTEM_UPDATE"),
    a0("SAPI_NOT_AVAILABLE"),
    b0("SAPI_NOT_ENOUGH_DISK_SPACE"),
    c0("SAPI_REQUEST_PROCESSING_ERROR"),
    d0("SAPI_REQUEST_TOO_LARGE"),
    e0("SAPI_RESPONSE_GENERATION_ERROR"),
    f0("SAPI_RESPONSE_PROCESSING_ERROR"),
    g0("SAPI_REQUEST_TOO_SMALL"),
    h0("SAPI_BAD_DATA"),
    i0("SAPI_BAD_REQUEST"),
    j0("SAPI_COMPUTE_ERROR"),
    k0("SAPI_IPC_ERROR"),
    l0("SAPI_SERVICE_PROCESSING_ERROR"),
    m0("SAPI_SUSPENDED"),
    n0("SAPI_INTERNAL_ERROR"),
    o0("SAPI_NOT_SUPPORTED"),
    p0("SAPI_SUSPENDED_STATELESS"),
    q0("SAPI_INTERNAL_ERROR_DOUBLE_MODEL_LOAD_ATTEMPT"),
    r0("SAPI_BINDING_FAILURE"),
    s0("SAPI_SERVICE_DISCONNECTED"),
    t0("SAPI_BINDING_DIED"),
    u0("SAPI_NULL_BINDING"),
    v0("SAPI_FEATURE_NOT_FOUND"),
    w0("SAPI_APK_SERVING_GROUP_MISMATCH"),
    x0("SAPI_AICORE_INCOMPATIBLE"),
    y0("SAPI_INVALID_INPUT_IMAGE"),
    z0("SAPI_PER_APP_BATTERY_USE_QUOTA_EXCEEDED"),
    A0("SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED"),
    B0("SAPI_BACKGROUND_USE_BLOCKED"),
    C0("SAPI_OUT_OF_MEMORY_EXCEPTION"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("SAPI_CONTEXT_LENGTH_EXCEEDED"),
    D0("SAPI_RESOURCE_EXHAUSTED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("SAPI_MODEL_DOWNLOAD_FAILED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("SAPI_MODEL_SIGNATURE_VERIFICATION_FAILED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("SAPI_MODEL_LOAD_TIMED_OUT"),
    E0("SAPI_MODEL_LOAD_FAILED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("SAPI_MODEL_CORRUPTED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("SAPI_HARDWARE_EXECUTION_FAILURE"),
    F0("SAPI_EXECUTION_TIMED_OUT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("SAPI_HARDWARE_FALLBACK"),
    G0("SAPI_POWER_SAVE_MODE_BLOCKED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("SAPI_INPUT_SAFETY_BLOCKED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("SAPI_OUTPUT_SAFETY_BLOCKED"),
    H0("SAPI_TRANSACTION_TOO_LARGE_EXCEPTION"),
    I0("SAPI_CLIENT_ARGUMENT_ERROR"),
    J0("SAPI_INDEX_OUT_OF_BOUNDS_EXCEPTION"),
    K0("SAPI_CACHE_PROCESSING_ERROR"),
    L0("SAPI_STRUCTURED_OUTPUT_REQUEST_ERROR"),
    M0("SAPI_STRUCTURED_OUTPUT_RESPONSE_ERROR"),
    N0("SAPI_STRUCTURED_OUTPUT_MAX_TOKENS_ERROR"),
    O0("SAPI_AUDIO_BUFFER_OVERFLOW"),
    P0("SAPI_MODEL_NOT_LOADED"),
    Q0("SAPI_UNAUTHENTICATED"),
    R0("SAPI_INTERNAL_ERROR_SECURITY_KEY_UNAVAILABLE"),
    S0("SAPI_NOT_SUPPORTED_SESSION_STATE_CACHING"),
    T0("SAPI_INTERNAL_ERROR_RPC_CANCELLED"),
    U0("SAPI_INTERNAL_ERROR_RPC_ABORTED"),
    V0("SAPI_INTERNAL_ERROR_RPC_UNKNOWN"),
    W0("SAPI_MAX_TURNS_EXCEEDED"),
    X0("UNKNOWN_ERROR");

    public final int U;

    j4a(String str) {
        this.U = i;
    }

    @Override // defpackage.j39
    public final int zza() {
        return this.U;
    }
}
