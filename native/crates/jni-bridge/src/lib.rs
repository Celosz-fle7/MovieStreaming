pub mod home;
pub mod playback;
pub mod telemetry;

use jni::objects::JObject;
use jni::sys::jstring;
use jni::JNIEnv;

fn to_jstring(env: &mut JNIEnv, value: String) -> jstring {
    env.new_string(value)
        .map(|s| s.into_raw())
        .unwrap_or(std::ptr::null_mut())
}

#[no_mangle]
pub extern "system" fn Java_com_streaming_nativebridge_NativeBridge_version(
    mut env: JNIEnv,
    _this: JObject,
) -> jstring {
    to_jstring(&mut env, home::version())
}

#[no_mangle]
pub extern "system" fn Java_com_streaming_nativebridge_NativeBridge_deviceFingerprint(
    mut env: JNIEnv,
    _this: JObject,
    input: jni::objects::JString,
) -> jstring {
    let value: String = env
        .get_string(&input)
        .map(|s| s.into())
        .unwrap_or_default();
    to_jstring(&mut env, home::device_fingerprint(&value))
}

#[no_mangle]
pub extern "system" fn Java_com_streaming_nativebridge_NativeBridge_extractMetadataHeader(
    mut env: JNIEnv,
    _this: JObject,
    path: jni::objects::JString,
) -> jstring {
    let value: String = env
        .get_string(&path)
        .map(|s| s.into())
        .unwrap_or_default();
    to_jstring(&mut env, playback::metadata_header(&value))
}

#[no_mangle]
pub extern "system" fn Java_com_streaming_nativebridge_NativeBridge_processEvent(
    mut env: JNIEnv,
    _this: JObject,
    name: jni::objects::JString,
    payload: jni::objects::JString,
) -> jstring {
    let name: String = env.get_string(&name).map(|s| s.into()).unwrap_or_default();
    let payload: String = env.get_string(&payload).map(|s| s.into()).unwrap_or_default();
    to_jstring(&mut env, telemetry::process(&name, &payload))
}
